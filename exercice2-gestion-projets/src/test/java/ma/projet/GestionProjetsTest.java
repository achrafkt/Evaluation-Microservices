package ma.projet;

import ma.projet.classes.Employe;
import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.service.EmployeService;
import ma.projet.service.ProjetService;
import ma.projet.service.TacheService;
import ma.projet.test.JeuDeDonnees;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 练习 2 单元测试：用断言自动验证每个业务方法的结果。
 * 需要本地 MySQL 运行在 3306 端口。
 */
class GestionProjetsTest {

    private static final EmployeService employeService = new EmployeService();
    private static final ProjetService projetService = new ProjetService();
    private static final TacheService tacheService = new TacheService();

    @BeforeAll
    static void init() {
        JeuDeDonnees.charger();
    }

    /** 将任务列表转换为编号集合 */
    private static Set<Integer> ids(List<Tache> taches) {
        return taches.stream().map(Tache::getId).collect(Collectors.toSet());
    }

    @Test
    void crudEmploye() {
        Employe e = new Employe("JUNIT", "Test", "0600000000");
        assertTrue(employeService.create(e));
        e.setNom("JUNIT2");
        assertTrue(employeService.update(e));
        assertEquals("JUNIT2", employeService.findById(e.getId()).getNom());
        assertTrue(employeService.delete(e));
        assertNull(employeService.findById(e.getId()));
    }

    @Test
    void tachesRealiseesParEmploye() {
        Employe tazi = employeService.findById(4);
        // TAZI 参与了任务 3、4、6、13、14
        Set<Integer> res = employeService.findTachesRealisees(tazi).stream()
                .map(et -> et.getTache().getId()).collect(Collectors.toSet());
        assertEquals(Set.of(3, 4, 6, 13, 14), res);
    }

    @Test
    void projetsGeresParEmploye() {
        Employe alami = employeService.findById(1);
        Set<String> noms = employeService.findProjetsGeres(alami).stream()
                .map(Projet::getNom).collect(Collectors.toSet());
        assertEquals(Set.of("Site e-commerce", "Gestion de stock"), noms);
    }

    @Test
    void tachesPlanifieesDUnProjet() {
        assertEquals(Set.of(12, 13, 14, 15), ids(projetService.findTachesPlanifiees(projetService.findById(4))));
    }

    @Test
    void tachesRealiseesDUnProjetAvecDatesReelles() {
        List<ProjetService.TacheRealisee> res = projetService.findTachesRealisees(projetService.findById(4));
        assertEquals(3, res.size()); // "Recette" 尚未执行
        ProjetService.TacheRealisee analyse = res.get(0);
        assertEquals(12, analyse.num());
        // 两名员工执行：取最早开始与最晚结束
        assertEquals(LocalDate.of(2013, 2, 10), analyse.dateDebutReelle());
        assertEquals(LocalDate.of(2013, 2, 20), analyse.dateFinReelle());
    }

    @Test
    void tachesPrixSuperieurA1000() {
        assertEquals(Set.of(2, 3, 6, 8, 9, 10, 13, 14), ids(tacheService.findByPrixSuperieur(1000)));
    }

    @Test
    void tachesRealiseesEntreDeuxDates() {
        List<Tache> res = tacheService.findTachesRealiseesEntre(LocalDate.of(2013, 1, 1), LocalDate.of(2013, 3, 31));
        assertEquals(Set.of(11, 12, 13), ids(res));
    }
}
