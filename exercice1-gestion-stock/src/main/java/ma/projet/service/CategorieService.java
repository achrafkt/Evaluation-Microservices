package ma.projet.service;

import ma.projet.classes.Categorie;
import ma.projet.dao.IDao;

/**
 * 类别服务：提供 Categorie 的 CRUD 操作。
 */
public class CategorieService extends AbstractService<Categorie> implements IDao<Categorie> {

    public CategorieService() {
        super(Categorie.class);
    }

    /** 根据类别代码查找类别，找不到时返回 null */
    public Categorie findByCode(String code) {
        return lire(session -> session
                .createQuery("from Categorie c where c.code = :code", Categorie.class)
                .setParameter("code", code)
                .uniqueResult());
    }
}
