package ma.projet.beans;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * 实体：女性公民。
 * 一个女人也可以有多段婚姻（一对多 → Mariage）。
 *
 * 定义两个查询：
 *  - 命名原生 SQL 查询：统计某女性在两个日期之间（婚姻开始日期）所生子女数；
 *  - 命名 HQL 查询：查找至少结过两次婚的女性。
 */
@Entity
@Table(name = "femme")
@NamedNativeQuery(
        name = "Femme.nombreEnfantsEntreDates",
        query = "SELECT COALESCE(SUM(m.nbr_enfant), 0) FROM mariage m "
                + "WHERE m.femme_id = :femmeId AND m.date_debut BETWEEN :dateDebut AND :dateFin",
        resultClass = Long.class // 结果为单个标量：子女总数
)
@NamedQuery(
        name = "Femme.marieesAuMoinsDeuxFois",
        query = "select f from Femme f "
                + "where (select count(m) from Mariage m where m.femme = f) >= 2 "
                + "order by f.nom"
)
public class Femme extends Personne {

    /** 该女人的全部婚姻 */
    @OneToMany(mappedBy = "femme")
    private List<Mariage> mariages = new ArrayList<>();

    public Femme() {
    }

    public Femme(String nom, String prenom, String telephone, String adresse, LocalDate dateNaissance) {
        super(nom, prenom, telephone, adresse, dateNaissance);
    }

    public List<Mariage> getMariages() { return mariages; }
    public void setMariages(List<Mariage> mariages) { this.mariages = mariages; }

    @Override
    public String toString() {
        // 女性显示格式：名 姓（例如 SALIMA RAMI，与题目示例一致）
        return getPrenom() + " " + getNom();
    }
}
