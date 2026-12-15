package ma.projet.test;

import ma.projet.classes.Categorie;
import ma.projet.classes.Commande;
import ma.projet.classes.LigneCommandePK;
import ma.projet.classes.LigneCommandeProduit;
import ma.projet.classes.Produit;
import ma.projet.service.CategorieService;
import ma.projet.service.CommandeService;
import ma.projet.service.LigneCommandeService;
import ma.projet.service.ProduitService;
import ma.projet.util.HibernateUtil;

import java.time.LocalDate;

/**
 * 练习 1 主测试程序：依次验证每个功能并在控制台输出结果。
 * 运行：mvn -pl exercice1-gestion-stock exec:java
 */
public class TestGestionStock {

    public static void main(String[] args) {
        CategorieService categorieService = new CategorieService();
        ProduitService produitService = new ProduitService();
        CommandeService commandeService = new CommandeService();
        LigneCommandeService ligneService = new LigneCommandeService();

        // 0. 插入测试数据
        titre("0. Chargement du jeu de données");
        JeuDeDonnees.charger();
        System.out.println(categorieService.findAll().size() + " catégories, "
                + produitService.findAll().size() + " produits, "
                + commandeService.findAll().size() + " commandes, "
                + ligneService.findAll().size() + " lignes de commande insérées.");

        // 1. CRUD 基本操作测试
        titre("1. Test CRUD (IDao)");
        Produit p = new Produit("TMP1", 50, categorieService.findByCode("ACC"));
        System.out.println("create  -> " + produitService.create(p) + "  " + p);
        p.setPrix(55);
        System.out.println("update  -> " + produitService.update(p) + "  " + produitService.findById(p.getId()));
        System.out.println("delete  -> " + produitService.delete(p)
                + "  findById = " + produitService.findById(p.getId()));
        LigneCommandeProduit l = ligneService.findById(new LigneCommandePK(1, 4));
        System.out.println("findById(LigneCommandePK(1,4)) -> " + l);

        // 2. 按类别显示产品
        titre("2. Produits par catégorie");
        for (Categorie c : categorieService.findAll()) {
            produitService.afficherProduitsParCategorie(c);
            System.out.println();
        }

        // 3. 两个日期之间被订购的产品
        titre("3. Produits commandés entre deux dates");
        produitService.afficherProduitsCommandesEntre(LocalDate.of(2013, 3, 1), LocalDate.of(2013, 3, 31));

        // 4. 某个订单中的产品
        titre("4. Produits d'une commande donnée");
        Commande commande4 = commandeService.findById(4);
        produitService.afficherProduitsParCommande(commande4);

        // 5. 命名查询：价格 > 100 DH 的产品
        titre("5. Produits dont le prix > 100 DH (requête nommée)");
        produitService.afficherProduitsPrixSuperieur(100);

        HibernateUtil.getSessionFactory().close();
    }

    /** 打印分节标题 */
    private static void titre(String t) {
        System.out.println();
        System.out.println("==================================================");
        System.out.println(t);
        System.out.println("==================================================");
    }
}
