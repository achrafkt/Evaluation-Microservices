package ma.projet.service;

import ma.projet.classes.Employe;
import ma.projet.classes.EmployeTache;
import ma.projet.classes.Projet;
import ma.projet.dao.IDao;
import ma.projet.util.Formats;

import java.util.List;

/**
 * 员工服务：除 CRUD 外，提供员工相关的任务与项目查询。
 */
public class EmployeService extends AbstractService<Employe> implements IDao<Employe> {

    public EmployeService() {
        super(Employe.class);
    }

    // =====================================================================
    // 1. 员工执行过的任务
    // =====================================================================

    /** 返回某员工执行过的任务（含实际日期），同时加载任务及其项目 */
    public List<EmployeTache> findTachesRealisees(Employe employe) {
        return lire(session -> session
                .createQuery("from EmployeTache et join fetch et.tache t join fetch t.projet "
                        + "where et.employe.id = :id order by et.dateDebutReelle", EmployeTache.class)
                .setParameter("id", employe.getId())
                .list());
    }

    /** 显示某员工执行过的任务 */
    public void afficherTachesRealisees(Employe employe) {
        System.out.println("Employé : " + employe.getNom() + " " + employe.getPrenom());
        System.out.println("Liste des tâches réalisées :");
        System.out.printf("%-5s%-16s%-20s%-20s%-20s%n", "Num", "Nom", "Projet", "Date Début Réelle", "Date Fin Réelle");
        for (EmployeTache et : findTachesRealisees(employe)) {
            System.out.printf("%-5d%-16s%-20s%-20s%-20s%n", et.getTache().getId(), et.getTache().getNom(),
                    et.getTache().getProjet().getNom(),
                    Formats.dateCourte(et.getDateDebutReelle()), Formats.dateCourte(et.getDateFinReelle()));
        }
    }

    // =====================================================================
    // 2. 员工负责管理的项目
    // =====================================================================

    /** 返回某员工作为负责人管理的项目 */
    public List<Projet> findProjetsGeres(Employe employe) {
        return lire(session -> session
                .createQuery("from Projet p where p.chefProjet.id = :id order by p.dateDebut", Projet.class)
                .setParameter("id", employe.getId())
                .list());
    }

    /** 显示某员工管理的项目 */
    public void afficherProjetsGeres(Employe employe) {
        System.out.println("Chef de projet : " + employe.getNom() + " " + employe.getPrenom());
        System.out.println("Liste des projets gérés :");
        System.out.printf("%-5s%-22s%-18s%-18s%n", "Num", "Nom", "Date Début", "Date Fin");
        for (Projet p : findProjetsGeres(employe)) {
            System.out.printf("%-5d%-22s%-18s%-18s%n", p.getId(), p.getNom(),
                    Formats.dateCourte(p.getDateDebut()), Formats.dateCourte(p.getDateFin()));
        }
    }
}
