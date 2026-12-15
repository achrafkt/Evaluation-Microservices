package ma.projet.dao;

import java.io.Serializable;
import java.util.List;

/**
 * 通用数据访问接口（泛型 DAO）。
 * 定义所有服务类都必须实现的基本 CRUD 操作。
 *
 * @param <T> 实体类型
 */
public interface IDao<T> {

    /** 新增一个对象，成功返回 true */
    boolean create(T o);

    /** 更新一个对象，成功返回 true */
    boolean update(T o);

    /** 删除一个对象，成功返回 true */
    boolean delete(T o);

    /** 根据主键查找对象（主键可以是 Integer 或复合主键类） */
    T findById(Serializable id);

    /** 查询该实体的全部记录 */
    List<T> findAll();
}
