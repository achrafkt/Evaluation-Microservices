package ma.projet.service;

import ma.projet.classes.Commande;
import ma.projet.dao.IDao;

import java.time.LocalDate;
import java.util.List;

/**
 * 订单服务：提供 Commande 的 CRUD 操作。
 */
public class CommandeService extends AbstractService<Commande> implements IDao<Commande> {

    public CommandeService() {
        super(Commande.class);
    }

    /** 查询两个日期之间（含边界）的订单 */
    public List<Commande> findBetweenDates(LocalDate debut, LocalDate fin) {
        return lire(session -> session
                .createQuery("from Commande c where c.date between :d1 and :d2 order by c.date",
                        Commande.class)
                .setParameter("d1", debut)
                .setParameter("d2", fin)
                .list());
    }
}
