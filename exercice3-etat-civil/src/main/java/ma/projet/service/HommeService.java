package ma.projet.service;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.Subquery;
import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.dao.IDao;
import ma.projet.util.Formats;
import org.hibernate.Session;

import java.time.LocalDate;
import java.util.List;

/**
 * 男性服务：除 CRUD 外，提供妻子查询、Criteria 统计与婚姻详情显示。
 */
public class HommeService extends AbstractService<Homme> implements IDao<Homme> {

    /** 题目要求统计的妻子数量 */
    public static final long QUATRE_FEMMES = 4;

    public HommeService() {
        super(Homme.class);
    }

    // =====================================================================
    // 1. 某男人在两个日期之间娶的妻子
    // =====================================================================

    /** 返回结婚日期在 [debut, fin] 内的妻子 */
    public List<Femme> findEpousesEntreDates(Homme homme, LocalDate debut, LocalDate fin) {
        return lire(session -> session
                .createQuery("select m.femme from Mariage m where m.homme.id = :id "
                        + "and m.dateDebut between :d1 and :d2 order by m.dateDebut", Femme.class)
                .setParameter("id", homme.getId())
                .setParameter("d1", debut)
                .setParameter("d2", fin)
                .list());
    }

    /** 显示某男人在两个日期之间娶的妻子 */
    public void afficherEpousesEntreDates(Homme homme, LocalDate debut, LocalDate fin) {
        System.out.println("Épouses de " + homme + " entre le " + Formats.date(debut)
                + " et le " + Formats.date(fin) + " :");
        int i = 1;
        for (Femme f : findEpousesEntreDates(homme, debut, fin)) {
            System.out.println("  " + (i++) + ". " + f);
        }
    }

    // =====================================================================
    // 2. Criteria API：在两个日期之间娶了四个妻子的男人数量
    // =====================================================================

    /**
     * 构建 Criteria 子查询：
     * select count(distinct m.femme) from Mariage m
     * where m.homme = h and m.dateDebut between :debut and :fin
     */
    private Subquery<Long> nombreEpousesSubquery(CriteriaBuilder cb, CriteriaQuery<?> cq, Root<Homme> h,
                                                  LocalDate debut, LocalDate fin) {
        Subquery<Long> sq = cq.subquery(Long.class);
        Root<Mariage> m = sq.from(Mariage.class);
        sq.select(cb.countDistinct(m.get("femme")))
                .where(cb.equal(m.get("homme"), h),
                        cb.between(m.<LocalDate>get("dateDebut"), debut, fin));
        return sq;
    }

    /** 使用 Criteria API 统计在 [debut, fin] 内娶了四个妻子的男人数量 */
    public long nombreHommesMariesAQuatreFemmes(LocalDate debut, LocalDate fin) {
        return lire((Session session) -> {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<Long> cq = cb.createQuery(Long.class);
            Root<Homme> h = cq.from(Homme.class);
            cq.select(cb.count(h))
                    .where(cb.equal(nombreEpousesSubquery(cb, cq, h, debut, fin), QUATRE_FEMMES));
            return session.createQuery(cq).getSingleResult();
        });
    }

    /** 使用同样的 Criteria 条件返回这些男人（用于显示姓名） */
    public List<Homme> findHommesMariesAQuatreFemmes(LocalDate debut, LocalDate fin) {
        return lire((Session session) -> {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<Homme> cq = cb.createQuery(Homme.class);
            Root<Homme> h = cq.from(Homme.class);
            cq.select(h)
                    .where(cb.equal(nombreEpousesSubquery(cb, cq, h, debut, fin), QUATRE_FEMMES));
            return session.createQuery(cq).list();
        });
    }

    // =====================================================================
    // 3. 某男人的婚姻详情（按题目示例格式）
    // =====================================================================

    /** 返回某男人的全部婚姻（按结婚日期排序，同时加载妻子） */
    public List<Mariage> findMariages(Homme homme) {
        return lire(session -> session
                .createQuery("from Mariage m join fetch m.femme where m.homme.id = :id order by m.dateDebut",
                        Mariage.class)
                .setParameter("id", homme.getId())
                .list());
    }

    /**
     * 显示格式：
     * <pre>
     * Nom : SAFI SAID
     * Mariages En Cours :
     * 1. Femme : SALIMA RAMI   Date Début : 03/09/1990    Nbr Enfants : 4
     *
     * Mariages échoués :
     * 1. Femme : KARIMA ALAMI  Date Début : 03/09/1989
     * Date Fin : 03/09/1990    Nbr Enfants : 0
     * </pre>
     */
    public void afficherMariages(Homme homme) {
        List<Mariage> mariages = findMariages(homme);
        System.out.println("Nom : " + homme);

        System.out.println("Mariages En Cours :");
        int i = 1;
        for (Mariage m : mariages) {
            if (m.isEnCours()) {
                System.out.printf("%d. Femme : %-14s Date Début : %-13s Nbr Enfants : %d%n",
                        i++, m.getFemme(), Formats.date(m.getDateDebut()), m.getNbrEnfant());
            }
        }

        System.out.println();
        System.out.println("Mariages échoués :");
        i = 1;
        for (Mariage m : mariages) {
            if (!m.isEnCours()) {
                System.out.printf("%d. Femme : %-14s Date Début : %s%n",
                        i++, m.getFemme(), Formats.date(m.getDateDebut()));
                System.out.printf("Date Fin : %-13s Nbr Enfants : %d%n",
                        Formats.date(m.getDateFin()), m.getNbrEnfant());
            }
        }
    }
}
