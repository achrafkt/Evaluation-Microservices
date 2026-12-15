package ma.projet.test;

import ma.projet.classes.Employe;
import ma.projet.classes.EmployeTache;
import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.service.EmployeService;
import ma.projet.service.EmployeTacheService;
import ma.projet.service.ProjetService;
import ma.projet.service.TacheService;

import java.time.LocalDate;

/**
 * 测试数据集。
 * 插入顺序经过设计，使项目 4（Gestion de stock，2013-01-14 开始）
 * 的任务编号为 12、13、14，与题目示例一致。
 */
public final class JeuDeDonnees {

    private static final EmployeService employeService = new EmployeService();
    private static final ProjetService projetService = new ProjetService();
    private static final TacheService tacheService = new TacheService();
    private static final EmployeTacheService etService = new EmployeTacheService();

    private JeuDeDonnees() {
    }

    /** 快捷方法：创建 LocalDate */
    private static LocalDate d(int annee, int mois, int jour) {
        return LocalDate.of(annee, mois, jour);
    }

    /** 快捷方法：创建并保存任务 */
    private static Tache tache(String nom, LocalDate debut, LocalDate fin, double prix, Projet projet) {
        Tache t = new Tache(nom, debut, fin, prix, projet);
        tacheService.create(t);
        return t;
    }

    /** 快捷方法：记录员工执行任务的实际日期 */
    private static void realise(Employe e, Tache t, LocalDate debut, LocalDate fin) {
        etService.create(new EmployeTache(e, t, debut, fin));
    }

    public static void charger() {
        // ---------- 员工 ----------
        Employe alami = new Employe("ALAMI", "Karim", "0661000001");
        Employe rami = new Employe("RAMI", "Sara", "0661000002");
        Employe bennani = new Employe("BENNANI", "Youssef", "0661000003");
        Employe tazi = new Employe("TAZI", "Nadia", "0661000004");
        for (Employe e : new Employe[]{alami, rami, bennani, tazi}) {
            employeService.create(e);
        }

        // ---------- 项目 ----------
        Projet p1 = new Projet("Site e-commerce", d(2012, 3, 1), d(2012, 9, 30), alami);
        Projet p2 = new Projet("Application mobile", d(2012, 6, 1), d(2012, 12, 31), rami);
        Projet p3 = new Projet("Migration ERP", d(2012, 10, 1), d(2013, 1, 31), bennani);
        Projet p4 = new Projet("Gestion de stock", d(2013, 1, 14), d(2013, 5, 31), alami);
        for (Projet p : new Projet[]{p1, p2, p3, p4}) {
            projetService.create(p);
        }

        // ---------- 任务（编号 1 ~ 15）----------
        // 项目 1
        Tache t1 = tache("Analyse", d(2012, 3, 1), d(2012, 3, 20), 800, p1);
        Tache t2 = tache("Conception", d(2012, 3, 21), d(2012, 4, 15), 1200, p1);
        Tache t3 = tache("Développement", d(2012, 4, 16), d(2012, 8, 31), 4500, p1);
        Tache t4 = tache("Tests", d(2012, 9, 1), d(2012, 9, 30), 900, p1);
        // 项目 2
        Tache t5 = tache("Maquettes", d(2012, 6, 1), d(2012, 6, 30), 700, p2);
        Tache t6 = tache("Développement", d(2012, 7, 1), d(2012, 11, 30), 3800, p2);
        Tache t7 = tache("Déploiement", d(2012, 12, 1), d(2012, 12, 31), 600, p2);
        // 项目 3
        Tache t8 = tache("Audit", d(2012, 10, 1), d(2012, 10, 20), 1500, p3);
        Tache t9 = tache("Paramétrage", d(2012, 10, 21), d(2012, 12, 15), 2500, p3);
        Tache t10 = tache("Migration", d(2012, 12, 16), d(2013, 1, 5), 1800, p3);
        Tache t11 = tache("Formation", d(2013, 1, 7), d(2013, 1, 31), 950, p3);
        // 项目 4（与题目示例一致：12 Analyse、13 Conception、14 Développement）
        Tache t12 = tache("Analyse", d(2013, 2, 1), d(2013, 2, 28), 1000, p4);
        Tache t13 = tache("Conception", d(2013, 3, 1), d(2013, 3, 31), 1300, p4);
        Tache t14 = tache("Développement", d(2013, 4, 1), d(2013, 4, 30), 5000, p4);
        tache("Recette", d(2013, 5, 1), d(2013, 5, 31), 900, p4); // 计划中但尚未执行

        // ---------- 实际执行记录 ----------
        realise(alami, t1, d(2012, 3, 1), d(2012, 3, 22));
        realise(rami, t2, d(2012, 3, 23), d(2012, 4, 20));
        realise(bennani, t3, d(2012, 4, 21), d(2012, 9, 5));
        realise(tazi, t3, d(2012, 5, 1), d(2012, 9, 5));
        realise(tazi, t4, d(2012, 9, 6), d(2012, 9, 30));
        realise(rami, t5, d(2012, 6, 1), d(2012, 6, 28));
        realise(tazi, t6, d(2012, 7, 2), d(2012, 12, 5));
        realise(rami, t7, d(2012, 12, 6), d(2012, 12, 28));
        realise(bennani, t8, d(2012, 10, 1), d(2012, 10, 18));
        realise(bennani, t9, d(2012, 10, 22), d(2012, 12, 20));
        realise(alami, t10, d(2012, 12, 21), d(2013, 1, 6));
        realise(bennani, t11, d(2013, 1, 7), d(2013, 1, 25));
        realise(rami, t12, d(2013, 2, 10), d(2013, 2, 20));
        realise(alami, t12, d(2013, 2, 12), d(2013, 2, 18));
        realise(tazi, t13, d(2013, 3, 10), d(2013, 3, 15));
        realise(tazi, t14, d(2013, 4, 10), d(2013, 4, 25));
        realise(bennani, t14, d(2013, 4, 12), d(2013, 4, 25));
    }
}
