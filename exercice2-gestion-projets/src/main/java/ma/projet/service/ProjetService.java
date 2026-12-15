package ma.projet.service;

import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.dao.IDao;
import ma.projet.util.Formats;

import java.time.LocalDate;
import java.util.List;

/**
 * 项目服务：除 CRUD 外，提供项目的计划任务与已完成任务查询。
 */
public class ProjetService extends AbstractService<Projet> implements IDao<Projet> {

    public ProjetService() {
        super(Projet.class);
    }

    /**
     * 已完成任务的一行结果（record）：
     * 同一任务可能由多名员工执行，因此取最早的实际开始日期与最晚的实际结束日期。
     */
    public record TacheRealisee(int num, String nom, LocalDate dateDebutReelle, LocalDate dateFinReelle) {
    }

    // =====================================================================
    // 1. 项目的计划任务
    // =====================================================================

    /** 返回项目中计划的所有任务（按计划开始日期排序） */
    public List<Tache> findTachesPlanifiees(Projet projet) {
        return lire(session -> session
                .createQuery("from Tache t where t.projet.id = :id order by t.dateDebut", Tache.class)
                .setParameter("id", projet.getId())
                .list());
    }

    /** 显示项目的计划任务（计划日期 + 价格） */
    public void afficherTachesPlanifiees(Projet projet) {
        enTete(projet);
        System.out.println("Liste des tâches planifiées :");
        System.out.printf("%-5s%-16s%-20s%-20s%-10s%n", "Num", "Nom", "Date Début Prévue", "Date Fin Prévue", "Prix");
        for (Tache t : findTachesPlanifiees(projet)) {
            System.out.printf("%-5d%-16s%-20s%-20s%-10s%n", t.getId(), t.getNom(),
                    Formats.dateCourte(t.getDateDebut()), Formats.dateCourte(t.getDateFin()),
                    Formats.prix(t.getPrix()));
        }
    }

    // =====================================================================
    // 2. 项目的已完成任务（实际日期）
    // =====================================================================

    /** 返回项目中已执行的任务及其实际日期（每个任务一行） */
    public List<TacheRealisee> findTachesRealisees(Projet projet) {
        // 使用 HQL 构造器表达式直接生成 record 对象
        return lire(session -> session
                .createQuery("select new ma.projet.service.ProjetService$TacheRealisee("
                        + "t.id, t.nom, min(et.dateDebutReelle), max(et.dateFinReelle)) "
                        + "from EmployeTache et join et.tache t "
                        + "where t.projet.id = :id "
                        + "group by t.id, t.nom "
                        + "order by min(et.dateDebutReelle)", TacheRealisee.class)
                .setParameter("id", projet.getId())
                .list());
    }

    /**
     * 按题目示例格式显示：
     * <pre>
     * Projet : 4      Nom : Gestion de stock     Date début : 14 Janvier 2013
     * Liste des tâches:
     * Num Nom            Date Début Réelle   Date Fin Réelle
     * 12  Analyse        10/02/2013          20/02/2013
     * </pre>
     */
    public void afficherTachesRealisees(Projet projet) {
        enTete(projet);
        System.out.println("Liste des tâches:");
        System.out.printf("%-4s%-15s%-20s%s%n", "Num", "Nom", "Date Début Réelle", "Date Fin Réelle");
        for (TacheRealisee t : findTachesRealisees(projet)) {
            System.out.printf("%-4d%-15s%-20s%s%n", t.num(), t.nom(),
                    Formats.dateCourte(t.dateDebutReelle()), Formats.dateCourte(t.dateFinReelle()));
        }
    }

    /** 打印项目头部信息 */
    private void enTete(Projet projet) {
        System.out.printf("Projet : %-6d Nom : %-18s Date début : %s%n",
                projet.getId(), projet.getNom(), Formats.dateLongue(projet.getDateDebut()));
    }
}
