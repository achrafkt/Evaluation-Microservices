package ma.projet;

import ma.projet.classes.Categorie;
import ma.projet.classes.Commande;
import ma.projet.classes.LigneCommandeProduit;
import ma.projet.classes.Produit;
import ma.projet.service.CategorieService;
import ma.projet.service.CommandeService;
import ma.projet.service.ProduitService;
import ma.projet.test.JeuDeDonnees;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 练习 1 单元测试：用断言自动验证每个业务方法的结果。
 * 需要本地 MySQL 运行在 3306 端口。
 */
class GestionStockTest {

    private static final ProduitService produitService = new ProduitService();
    private static final CategorieService categorieService = new CategorieService();
    private static final CommandeService commandeService = new CommandeService();

    @BeforeAll
    static void init() {
        // 表结构在 SessionFactory 启动时重新创建，然后插入测试数据
        JeuDeDonnees.charger();
    }

    /** 将产品列表转换为参考编号集合，便于比较 */
    private static Set<String> refs(List<Produit> produits) {
        return produits.stream().map(Produit::getReference).collect(Collectors.toSet());
    }

    @Test
    void crudProduit() {
        Produit p = new Produit("JUNIT", 10, categorieService.findByCode("ACC"));
        assertTrue(produitService.create(p));
        p.setPrix(20);
        assertTrue(produitService.update(p));
        assertEquals(20, produitService.findById(p.getId()).getPrix());
        assertTrue(produitService.delete(p));
        assertNull(produitService.findById(p.getId()));
    }

    @Test
    void produitsParCategorie() {
        Categorie acc = categorieService.findByCode("ACC");
        assertEquals(Set.of("ES12", "ZR85", "MS10"), refs(produitService.findByCategorie(acc)));
    }

    @Test
    void produitsCommandesEntreDeuxDates() {
        List<Produit> res = produitService.findProduitsCommandesEntre(
                LocalDate.of(2013, 3, 1), LocalDate.of(2013, 3, 31));
        assertEquals(Set.of("MS10", "ES12", "ZR85", "EE85"), refs(res));
    }

    @Test
    void produitsDUneCommande() {
        Commande c4 = commandeService.findById(4);
        List<LigneCommandeProduit> lignes = produitService.findLignesParCommande(c4);
        assertEquals(3, lignes.size());
        int totalQuantite = lignes.stream().mapToInt(LigneCommandeProduit::getQuantite).sum();
        assertEquals(7 + 14 + 5, totalQuantite);
    }

    @Test
    void produitsPrixSuperieurA100() {
        assertEquals(Set.of("ES12", "EE85", "HP22", "PC01"), refs(produitService.findByPrixSuperieur(100)));
    }
}
