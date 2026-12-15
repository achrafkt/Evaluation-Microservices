package ma.projet.service;

import ma.projet.classes.Tache;
import ma.projet.dao.IDao;
import ma.projet.util.Formats;

import java.time.LocalDate;
import java.util.List;

/**
 * 任务服务：除 CRUD 外，提供按价格与按实际日期的任务查询。
 */
public class TacheService extends AbstractService<Tache> implements IDao<Tache> {

    public TacheService() {
        super(Tache.class);
    }

    // =====================================================================
    // 1. 价格高于某值的任务（命名查询 Tache.findByPrixSuperieur）
    // =====================================================================

    /** 通过命名查询返回价格大于 prix 的任务 */
    public List<Tache> findByPrixSuperieur(double prix) {
        return lire(session -> session
                .createNamedQuery("Tache.findByPrixSuperieur", Tache.class)
                .setParameter("prix", prix)
                .list());
    }

    /** 显示价格大于 prix 的任务（题目要求 1000 DH） */
    public void afficherTachesPrixSuperieur(double prix) {
        System.out.println("Tâches dont le prix est supérieur à " + Formats.prix(prix) + " :");
        System.out.printf("%-5s%-16s%-20s%-10s%n", "Num", "Nom", "Projet", "Prix");
        for (Tache t : findByPrixSuperieur(prix)) {
            System.out.printf("%-5d%-16s%-20s%-10s%n", t.getId(), t.getNom(),
                    t.getProjet().getNom(), Formats.prix(t.getPrix()));
        }
    }

    // =====================================================================
    // 2. 在两个日期之间完成的任务
    // =====================================================================

    /** 返回实际执行时间完全落在 [debut, fin] 之间的任务（去重） */
    public List<Tache> findTachesRealiseesEntre(LocalDate debut, LocalDate fin) {
        return lire(session -> session
                .createQuery("select distinct et.tache from EmployeTache et "
                        + "where et.dateDebutReelle >= :d1 and et.dateFinReelle <= :d2", Tache.class)
                .setParameter("d1", debut)
                .setParameter("d2", fin)
                .list());
    }

    /** 显示两个日期之间完成的任务 */
    public void afficherTachesRealiseesEntre(LocalDate debut, LocalDate fin) {
        System.out.println("Tâches réalisées entre le " + Formats.dateCourte(debut)
                + " et le " + Formats.dateCourte(fin) + " :");
        System.out.printf("%-5s%-16s%-20s%n", "Num", "Nom", "Projet");
        for (Tache t : findTachesRealiseesEntre(debut, fin)) {
            System.out.printf("%-5d%-16s%-20s%n", t.getId(), t.getNom(), t.getProjet().getNom());
        }
    }
}
