package ma.projet.test;

import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.service.FemmeService;
import ma.projet.service.HommeService;
import ma.projet.service.MariageService;
import ma.projet.util.Formats;
import ma.projet.util.HibernateUtil;

import java.time.LocalDate;

/**
 * 练习 3 主测试程序：按题目“Programme de test”的顺序验证每个功能。
 * 运行：mvn -pl exercice3-etat-civil exec:java
 */
public class TestEtatCivil {

    public static void main(String[] args) {
        HommeService hommeService = new HommeService();
        FemmeService femmeService = new FemmeService();
        MariageService mariageService = new MariageService();

        // 0. 创建 10 名女性、5 名男性及婚姻记录
        titre("0. Création de 10 femmes, 5 hommes et des mariages");
        JeuDeDonnees.charger();
        System.out.println(femmeService.findAll().size() + " femmes, "
                + hommeService.findAll().size() + " hommes, "
                + mariageService.findAll().size() + " mariages insérés.");

        // 1. 显示所有女性
        titre("1. Liste des femmes");
        femmeService.afficher(femmeService.findAll());

        // 2. 年龄最大的女性
        titre("2. Femme la plus âgée");
        Femme plusAgee = femmeService.findPlusAgee();
        System.out.println(plusAgee + " (née le " + Formats.date(plusAgee.getDateNaissance()) + ")");

        // 3. 某男人在两个日期之间的妻子
        titre("3. Épouses d'un homme donné entre deux dates");
        Homme safi = hommeService.findById(1);
        hommeService.afficherEpousesEntreDates(safi, LocalDate.of(1989, 1, 1), LocalDate.of(1999, 12, 31));

        // 4. 命名原生查询：某女性在两个日期之间的子女数
        titre("4. Nombre d'enfants d'une femme entre deux dates (requête native nommée)");
        LocalDate d1 = LocalDate.of(1970, 1, 1);
        LocalDate d2 = LocalDate.of(2000, 12, 31);
        for (Femme f : new Femme[]{femmeService.findById(5), femmeService.findById(1)}) {
            System.out.println(f + " : " + femmeService.nombreEnfantsEntreDates(f, d1, d2)
                    + " enfant(s) entre le " + Formats.date(d1) + " et le " + Formats.date(d2));
        }

        // 5. 命名查询：至少结过两次婚的女性
        titre("5. Femmes mariées deux fois ou plus (requête nommée)");
        femmeService.afficher(femmeService.findMarieesAuMoinsDeuxFois());

        // 6. Criteria API：在两个日期之间娶了四个妻子的男人
        titre("6. Hommes mariés à quatre femmes entre deux dates (API Criteria)");
        LocalDate c1 = LocalDate.of(1985, 1, 1);
        LocalDate c2 = LocalDate.of(2005, 12, 31);
        System.out.println("Période : " + Formats.date(c1) + " -> " + Formats.date(c2));
        System.out.println("Nombre d'hommes : " + hommeService.nombreHommesMariesAQuatreFemmes(c1, c2));
        hommeService.findHommesMariesAQuatreFemmes(c1, c2).forEach(h -> System.out.println("  - " + h));

        // 7. 某男人的全部婚姻详情
        titre("7. Mariages d'un homme avec tous les détails");
        hommeService.afficherMariages(safi);

        HibernateUtil.getSessionFactory().close();
    }

    /** 打印分节标题 */
    private static void titre(String t) {
        System.out.println();
        System.out.println("======================================================================");
        System.out.println(t);
        System.out.println("======================================================================");
    }
}
