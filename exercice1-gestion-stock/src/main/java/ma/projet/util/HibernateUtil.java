package ma.projet.util;

import ma.projet.classes.Categorie;
import ma.projet.classes.Commande;
import ma.projet.classes.LigneCommandeProduit;
import ma.projet.classes.Produit;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.io.InputStream;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Hibernate 工具类：读取 application.properties，
 * 注册实体类，并创建唯一的 SessionFactory（单例）。
 */
public final class HibernateUtil {

    /** 保持对日志器的强引用，防止被垃圾回收后日志级别失效 */
    private static final Logger HIBERNATE_LOGGER = Logger.getLogger("org.hibernate");

    private static final SessionFactory SESSION_FACTORY;

    static {
        // 只显示严重错误，保持控制台输出整洁
        HIBERNATE_LOGGER.setLevel(Level.SEVERE);
        try {
            // 1. 从 classpath 加载配置文件
            Properties props = new Properties();
            try (InputStream in = HibernateUtil.class.getClassLoader()
                    .getResourceAsStream("application.properties")) {
                if (in == null) {
                    throw new IllegalStateException("Fichier application.properties introuvable");
                }
                props.load(in);
            }
            // 2. 构建配置并注册所有实体
            Configuration configuration = new Configuration()
                    .addProperties(props)
                    .addAnnotatedClass(Categorie.class)
                    .addAnnotatedClass(Produit.class)
                    .addAnnotatedClass(Commande.class)
                    .addAnnotatedClass(LigneCommandeProduit.class);
            // 3. 创建 SessionFactory（会根据 hbm2ddl.auto 生成表结构）
            SESSION_FACTORY = configuration.buildSessionFactory();
        } catch (Exception e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    private HibernateUtil() {
        // 工具类，禁止实例化
    }

    /** 获取全局唯一的 SessionFactory */
    public static SessionFactory getSessionFactory() {
        return SESSION_FACTORY;
    }
}
