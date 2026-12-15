package ma.projet.service;

import ma.projet.classes.Commande;
import ma.projet.classes.LigneCommandeProduit;
import ma.projet.dao.IDao;

import java.util.List;

/**
 * 订单明细服务：提供 LigneCommandeProduit 的 CRUD 操作。
 * findById 需要传入复合主键 LigneCommandePK。
 */
public class LigneCommandeService extends AbstractService<LigneCommandeProduit>
        implements IDao<LigneCommandeProduit> {

    public LigneCommandeService() {
        super(LigneCommandeProduit.class);
    }

    /**
     * 新增订单明细。
     * 由于使用了 @MapsId，关联的 Produit / Commande 是游离对象时 persist 会失败，
     * 因此这里改用 merge：Hibernate 会根据主键重新关联已存在的产品与订单。
     */
    @Override
    public boolean create(LigneCommandeProduit ligne) {
        return executer(session -> session.merge(ligne));
    }

    /** 查询某个订单的全部明细（同时加载产品，避免懒加载异常） */
    public List<LigneCommandeProduit> findByCommande(Commande commande) {
        return lire(session -> session
                .createQuery("from LigneCommandeProduit l join fetch l.produit "
                                + "where l.commande.id = :id order by l.produit.id",
                        LigneCommandeProduit.class)
                .setParameter("id", commande.getId())
                .list());
    }
}
