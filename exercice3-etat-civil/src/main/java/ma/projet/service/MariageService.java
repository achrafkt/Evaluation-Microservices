package ma.projet.service;

import ma.projet.beans.Mariage;
import ma.projet.dao.IDao;

/**
 * 婚姻服务：提供 Mariage 的 CRUD 操作。
 */
public class MariageService extends AbstractService<Mariage> implements IDao<Mariage> {

    public MariageService() {
        super(Mariage.class);
    }
}
