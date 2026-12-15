package ma.projet;

import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.service.FemmeService;
import ma.projet.service.HommeService;
import ma.projet.test.JeuDeDonnees;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 练习 3 单元测试：用断言自动验证每个业务方法的结果。
 * 需要本地 MySQL 运行在 3306 端口。
 */
class EtatCivilTest {

    private static final HommeService hommeService = new HommeService();
    private static final FemmeService femmeService = new FemmeService();

    @BeforeAll
    static void init() {
        JeuDeDonnees.charger();
    }

    /** 将人员列表转为字符串列表，便于比较 */
    private static List<String> noms(List<?> personnes) {
        return personnes.stream().map(Object::toString).collect(Collectors.toList());
    }

    @Test
    void dixFemmesEtCinqHommes() {
        assertEquals(10, femmeService.findAll().size());
        assertEquals(5, hommeService.findAll().size());
    }

    @Test
    void femmeLaPlusAgee() {
        assertEquals("NADIA BENNIS", femmeService.findPlusAgee().toString());
    }

    @Test
    void epousesDUnHommeEntreDeuxDates() {
        Homme safi = hommeService.findById(1);
        List<Femme> res = hommeService.findEpousesEntreDates(safi, LocalDate.of(1989, 1, 1), LocalDate.of(1999, 12, 31));
        assertEquals(List.of("KARIMA ALAMI", "SALIMA RAMI", "AMAL ALI"), noms(res));
    }

    @Test
    void nombreEnfantsRequeteNativeNommee() {
        Femme nadia = femmeService.findById(5);
        // 1975 年婚姻 2 个孩子 + 1993 年婚姻 1 个孩子
        assertEquals(3, femmeService.nombreEnfantsEntreDates(nadia, LocalDate.of(1970, 1, 1), LocalDate.of(2000, 12, 31)));
        assertEquals(1, femmeService.nombreEnfantsEntreDates(nadia, LocalDate.of(1990, 1, 1), LocalDate.of(2000, 12, 31)));
    }

    @Test
    void femmesMarieesAuMoinsDeuxFois() {
        assertEquals(List.of("KARIMA ALAMI", "NADIA BENNIS", "LAILA CHAOUI"), noms(femmeService.findMarieesAuMoinsDeuxFois()));
    }

    @Test
    void hommesMariesAQuatreFemmesCriteria() {
        LocalDate d1 = LocalDate.of(1985, 1, 1);
        LocalDate d2 = LocalDate.of(2005, 12, 31);
        assertEquals(1, hommeService.nombreHommesMariesAQuatreFemmes(d1, d2));
        assertEquals(List.of("SAFI SAID"), noms(hommeService.findHommesMariesAQuatreFemmes(d1, d2)));
        // 区间缩小后，SAFI 只娶了 3 位妻子
        assertEquals(0, hommeService.nombreHommesMariesAQuatreFemmes(LocalDate.of(1990, 1, 1), d2));
    }

    @Test
    void mariagesDUnHomme() {
        List<Mariage> mariages = hommeService.findMariages(hommeService.findById(1));
        assertEquals(4, mariages.size());
        assertEquals(3, mariages.stream().filter(Mariage::isEnCours).count());
        assertEquals("KARIMA ALAMI", mariages.stream().filter(m -> !m.isEnCours()).findFirst().orElseThrow().getFemme().toString());
    }
}
