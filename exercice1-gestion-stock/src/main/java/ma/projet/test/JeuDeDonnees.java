package ma.projet.test;

import ma.projet.classes.Categorie;
import ma.projet.classes.Commande;
import ma.projet.classes.LigneCommandeProduit;
import ma.projet.classes.Produit;
import ma.projet.service.CategorieService;
import ma.projet.service.CommandeService;
import ma.projet.service.LigneCommandeService;
import ma.projet.service.ProduitService;

import java.time.LocalDate;

/**
 * 测试数据集：插入类别、产品、订单与订单明细。
 * 订单 4（2013-03-14）与题目示例完全一致：ES12×7、ZR85×14、EE85×5。
 */
public final class JeuDeDonnees {

    private JeuDeDonnees() {
    }

    public static void charger() {
        CategorieService cs = new CategorieService();
        ProduitService ps = new ProduitService();
        CommandeService cms = new CommandeService();
        LigneCommandeService ls = new LigneCommandeService();

        // ---------- 类别 ----------
        Categorie accessoires = new Categorie("ACC", "Accessoires");
        Categorie imprimantes = new Categorie("IMP", "Imprimantes");
        Categorie ordinateurs = new Categorie("PC", "Ordinateurs");
        cs.create(accessoires);
        cs.create(imprimantes);
        cs.create(ordinateurs);

        // ---------- 产品 ----------
        Produit es12 = new Produit("ES12", 120, accessoires);
        Produit zr85 = new Produit("ZR85", 100, accessoires);
        Produit ms10 = new Produit("MS10", 80, accessoires);
        Produit ee85 = new Produit("EE85", 200, imprimantes);
        Produit hp22 = new Produit("HP22", 1500, imprimantes);
        Produit pc01 = new Produit("PC01", 8500, ordinateurs);
        for (Produit p : new Produit[]{es12, zr85, ms10, ee85, hp22, pc01}) {
            ps.create(p);
        }

        // ---------- 订单 ----------
        Commande c1 = new Commande(LocalDate.of(2013, 1, 10));
        Commande c2 = new Commande(LocalDate.of(2013, 2, 20));
        Commande c3 = new Commande(LocalDate.of(2013, 3, 1));
        Commande c4 = new Commande(LocalDate.of(2013, 3, 14));
        for (Commande c : new Commande[]{c1, c2, c3, c4}) {
            cms.create(c);
        }

        // ---------- 订单明细 ----------
        ls.create(new LigneCommandeProduit(pc01, c1, 2));
        ls.create(new LigneCommandeProduit(ms10, c1, 10));
        ls.create(new LigneCommandeProduit(hp22, c2, 1));
        ls.create(new LigneCommandeProduit(ms10, c3, 4));
        ls.create(new LigneCommandeProduit(es12, c4, 7));
        ls.create(new LigneCommandeProduit(zr85, c4, 14));
        ls.create(new LigneCommandeProduit(ee85, c4, 5));
    }
}
