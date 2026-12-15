package ma.projet.service;

import ma.projet.beans.Femme;
import ma.projet.dao.IDao;
import ma.projet.util.Formats;

import java.time.LocalDate;
import java.util.List;

/**
 * 女性服务：除 CRUD 外，提供基于命名查询与命名原生查询的统计方法。
 */
public class FemmeService extends AbstractService<Femme> implements IDao<Femme> {

    public FemmeService() {
        super(Femme.class);
    }

    // =====================================================================
    // 1. 命名原生 SQL 查询：某女性在两个日期之间的子女数
    // =====================================================================

    /**
     * 执行命名原生查询 Femme.nombreEnfantsEntreDates，
     * 统计结婚日期在 [debut, fin] 内的婚姻所生子女总数。
     */
    public long nombreEnfantsEntreDates(Femme femme, LocalDate debut, LocalDate fin) {
        return lire(session -> session
                .createNamedQuery("Femme.nombreEnfantsEntreDates", Long.class)
                .setParameter("femmeId", femme.getId())
                .setParameter("dateDebut", debut)
                .setParameter("dateFin", fin)
                .getSingleResult());
    }

    // =====================================================================
    // 2. 命名 HQL 查询：至少结过两次婚的女性
    // =====================================================================

    /** 执行命名查询 Femme.marieesAuMoinsDeuxFois */
    public List<Femme> findMarieesAuMoinsDeuxFois() {
        return lire(session -> session
                .createNamedQuery("Femme.marieesAuMoinsDeuxFois", Femme.class)
                .list());
    }

    // =====================================================================
    // 3. 年龄最大的女性
    // =====================================================================

    /** 返回出生日期最早（即年龄最大）的女性 */
    public Femme findPlusAgee() {
        return lire(session -> session
                .createQuery("from Femme f order by f.dateNaissance asc", Femme.class)
                .setMaxResults(1)
                .uniqueResult());
    }

    // =====================================================================
    // 显示方法
    // =====================================================================

    /** 以表格形式显示女性列表 */
    public void afficher(List<Femme> femmes) {
        System.out.printf("%-4s%-22s%-16s%-14s%n", "Id", "Nom complet", "Née le", "Téléphone");
        for (Femme f : femmes) {
            System.out.printf("%-4d%-22s%-16s%-14s%n", f.getId(), f.toString(),
                    Formats.date(f.getDateNaissance()), f.getTelephone());
        }
    }
}
