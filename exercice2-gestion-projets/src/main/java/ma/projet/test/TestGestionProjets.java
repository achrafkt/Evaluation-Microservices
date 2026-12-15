package ma.projet.test;

import ma.projet.classes.Employe;
import ma.projet.classes.EmployeTache;
import ma.projet.classes.EmployeTachePK;
import ma.projet.classes.Projet;
import ma.projet.service.EmployeService;
import ma.projet.service.EmployeTacheService;
import ma.projet.service.ProjetService;
import ma.projet.service.TacheService;
import ma.projet.util.HibernateUtil;

import java.time.LocalDate;

/**
 * 练习 2 主测试程序：依次验证每个功能并在控制台输出结果。
 * 运行：mvn -pl exercice2-gestion-projets exec:java
 */
public class TestGestionProjets {

    public static void main(String[] args) {
        EmployeService employeService = new EmployeService();
        ProjetService projetService = new ProjetService();
        TacheService tacheService = new TacheService();
        EmployeTacheService etService = new EmployeTacheService();

        // 0. 插入测试数据
        titre("0. Chargement du jeu de données");
        JeuDeDonnees.charger();
        System.out.println(employeService.findAll().size() + " employés, "
                + projetService.findAll().size() + " projets, "
                + tacheService.findAll().size() + " tâches, "
                + etService.findAll().size() + " affectations employé/tâche insérées.");

        // 1. CRUD 基本操作测试
        titre("1. Test CRUD (IDao)");
        Employe e = new Employe("TEST", "Temp", "0600000000");
        System.out.println("create  -> " + employeService.create(e) + "  " + e);
        e.setPrenom("Modifié");
        System.out.println("update  -> " + employeService.update(e) + "  " + employeService.findById(e.getId()));
        System.out.println("delete  -> " + employeService.delete(e)
                + "  findById = " + employeService.findById(e.getId()));
        EmployeTache et = etService.findById(new EmployeTachePK(4, 13));
        System.out.println("findById(EmployeTachePK(4,13)) -> " + et);

        Employe alami = employeService.findById(1);
        Employe tazi = employeService.findById(4);
        Projet gestionStock = projetService.findById(4);

        // 2. 员工执行过的任务
        titre("2. EmployeService : tâches réalisées par un employé");
        employeService.afficherTachesRealisees(tazi);

        // 3. 员工管理的项目
        titre("3. EmployeService : projets gérés par un employé");
        employeService.afficherProjetsGeres(alami);

        // 4. 项目的计划任务
        titre("4. ProjetService : tâches planifiées pour un projet");
        projetService.afficherTachesPlanifiees(gestionStock);

        // 5. 项目的已完成任务（实际日期）
        titre("5. ProjetService : tâches réalisées avec les dates réelles");
        projetService.afficherTachesRealisees(gestionStock);

        // 6. 命名查询：价格 > 1000 DH 的任务
        titre("6. TacheService : tâches dont le prix > 1000 DH (requête nommée)");
        tacheService.afficherTachesPrixSuperieur(1000);

        // 7. 两个日期之间完成的任务
        titre("7. TacheService : tâches réalisées entre deux dates");
        tacheService.afficherTachesRealiseesEntre(LocalDate.of(2013, 1, 1), LocalDate.of(2013, 3, 31));

        HibernateUtil.getSessionFactory().close();
    }

    /** 打印分节标题 */
    private static void titre(String t) {
        System.out.println();
        System.out.println("==================================================================");
        System.out.println(t);
        System.out.println("==================================================================");
    }
}
