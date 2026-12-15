package ma.projet.service;

import ma.projet.classes.Categorie;
import ma.projet.classes.Commande;
import ma.projet.classes.LigneCommandeProduit;
import ma.projet.classes.Produit;
import ma.projet.dao.IDao;
import ma.projet.util.Formats;

import java.time.LocalDate;
import java.util.List;

/**
 * 产品服务：除 CRUD 外，提供题目要求的业务查询方法。
 */
public class ProduitService extends AbstractService<Produit> implements IDao<Produit> {

    public ProduitService() {
        super(Produit.class);
    }

    // =====================================================================
    // 1. 按类别查询产品
    // =====================================================================

    /** 返回某个类别下的所有产品 */
    public List<Produit> findByCategorie(Categorie categorie) {
        return lire(session -> session
                .createQuery("from Produit p where p.categorie.id = :id order by p.reference", Produit.class)
                .setParameter("id", categorie.getId())
                .list());
    }

    /** 显示某个类别下的产品列表 */
    public void afficherProduitsParCategorie(Categorie categorie) {
        System.out.println("Catégorie : " + categorie.getCode() + " - " + categorie.getLibelle());
        System.out.printf("%-12s%-12s%n", "Référence", "Prix");
        for (Produit p : findByCategorie(categorie)) {
            System.out.printf("%-12s%-12s%n", p.getReference(), Formats.prix(p.getPrix()));
        }
    }

    // =====================================================================
    // 2. 两个日期之间被订购的产品
    // =====================================================================

    /** 返回在 [debut, fin] 期间的订单中出现过的产品（去重） */
    public List<Produit> findProduitsCommandesEntre(LocalDate debut, LocalDate fin) {
        return lire(session -> session
                .createQuery("select distinct l.produit from LigneCommandeProduit l "
                        + "where l.commande.date between :d1 and :d2", Produit.class)
                .setParameter("d1", debut)
                .setParameter("d2", fin)
                .list());
    }

    /** 显示两个日期之间被订购的产品 */
    public void afficherProduitsCommandesEntre(LocalDate debut, LocalDate fin) {
        System.out.println("Produits commandés entre le " + Formats.dateLongue(debut)
                + " et le " + Formats.dateLongue(fin) + " :");
        System.out.printf("%-12s%-12s%-15s%n", "Référence", "Prix", "Catégorie");
        for (Produit p : findProduitsCommandesEntre(debut, fin)) {
            System.out.printf("%-12s%-12s%-15s%n", p.getReference(),
                    Formats.prix(p.getPrix()), p.getCategorie().getLibelle());
        }
    }

    // =====================================================================
    // 3. 某个订单中的产品（按题目示例格式输出）
    // =====================================================================

    /** 返回某个订单的明细（产品 + 数量） */
    public List<LigneCommandeProduit> findLignesParCommande(Commande commande) {
        return new LigneCommandeService().findByCommande(commande);
    }

    /**
     * 显示某个订单中的产品，格式：
     * <pre>
     * Commande : 4     Date : 14 Mars 2013
     * Liste des produits :
     * Référence   Prix    Quantité
     * ES12        120 DH  7
     * </pre>
     */
    public void afficherProduitsParCommande(Commande commande) {
        System.out.printf("Commande : %-5d Date : %s%n", commande.getId(), Formats.dateLongue(commande.getDate()));
        System.out.println("Liste des produits :");
        System.out.printf("%-12s%-8s%s%n", "Référence", "Prix", "Quantité");
        for (LigneCommandeProduit l : findLignesParCommande(commande)) {
            System.out.printf("%-12s%-8s%d%n", l.getProduit().getReference(),
                    Formats.prix(l.getProduit().getPrix()), l.getQuantite());
        }
    }

    // =====================================================================
    // 4. 价格高于某值的产品（使用命名查询 Produit.findByPrixSuperieur）
    // =====================================================================

    /** 通过命名查询返回价格大于 prix 的产品 */
    public List<Produit> findByPrixSuperieur(float prix) {
        return lire(session -> session
                .createNamedQuery("Produit.findByPrixSuperieur", Produit.class)
                .setParameter("prix", prix)
                .list());
    }

    /** 显示价格大于 prix 的产品（题目要求 100 DH） */
    public void afficherProduitsPrixSuperieur(float prix) {
        System.out.println("Produits dont le prix est supérieur à " + Formats.prix(prix) + " :");
        System.out.printf("%-12s%-12s%n", "Référence", "Prix");
        for (Produit p : findByPrixSuperieur(prix)) {
            System.out.printf("%-12s%-12s%n", p.getReference(), Formats.prix(p.getPrix()));
        }
    }
}
