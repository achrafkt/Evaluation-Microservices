package ma.projet.service;

import ma.projet.dao.IDao;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.io.Serializable;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

/**
 * 抽象服务基类：统一实现 IDao 的 CRUD 方法，
 * 并集中管理 Session 与事务，避免在每个服务中重复代码。
 *
 * @param <T> 实体类型
 */
public abstract class AbstractService<T> implements IDao<T> {

    /** 实体的 Class 对象，用于 get() 与 HQL 查询 */
    private final Class<T> type;

    protected AbstractService(Class<T> type) {
        this.type = type;
    }

    @Override
    public boolean create(T o) {
        // persist：将新对象保存到数据库
        return executer(session -> session.persist(o));
    }

    @Override
    public boolean update(T o) {
        // merge：把游离对象的状态合并到持久化上下文
        return executer(session -> session.merge(o));
    }

    @Override
    public boolean delete(T o) {
        // 先确保对象处于托管状态，再删除
        return executer(session -> session.remove(session.contains(o) ? o : session.merge(o)));
    }

    @Override
    public T findById(Serializable id) {
        return lire(session -> session.get(type, id));
    }

    @Override
    public List<T> findAll() {
        return lire(session -> session.createQuery("from " + type.getSimpleName(), type).list());
    }

    /**
     * 在事务中执行写操作；出现异常时回滚并返回 false。
     */
    protected boolean executer(Consumer<Session> action) {
        // 注意：catch 必须位于 Session 作用域内，否则回滚时 Session 已关闭
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            try {
                action.accept(session);
                tx.commit();
                return true;
            } catch (Exception e) {
                if (tx.isActive()) {
                    tx.rollback(); // 回滚事务
                }
                System.err.println("Erreur : " + e.getMessage());
                return false;
            }
        }
    }

    /**
     * 在只读事务中执行查询并返回结果。
     * 注意：结果在 Session 关闭前已加载完毕（需要时使用 join fetch）。
     */
    protected <R> R lire(Function<Session, R> requete) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction tx = session.beginTransaction();
            R resultat = requete.apply(session);
            tx.commit();
            return resultat;
        }
    }
}
