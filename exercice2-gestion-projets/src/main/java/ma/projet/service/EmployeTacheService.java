package ma.projet.service;

import ma.projet.classes.EmployeTache;
import ma.projet.dao.IDao;

/**
 * 员工-任务关联服务：提供 EmployeTache 的 CRUD 操作。
 * findById 需要传入复合主键 EmployeTachePK。
 */
public class EmployeTacheService extends AbstractService<EmployeTache> implements IDao<EmployeTache> {

    public EmployeTacheService() {
        super(EmployeTache.class);
    }

    /**
     * 新增关联记录。
     * 由于使用了 @MapsId，关联的员工/任务为游离对象时 persist 会失败，
     * 因此改用 merge，由 Hibernate 根据主键重新关联已存在的实体。
     */
    @Override
    public boolean create(EmployeTache et) {
        return executer(session -> session.merge(et));
    }
}
