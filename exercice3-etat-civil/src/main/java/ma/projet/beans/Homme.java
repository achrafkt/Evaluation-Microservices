package ma.projet.beans;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * 实体：男性公民。
 * 一个男人可以有多段婚姻（一对多 → Mariage）。
 */
@Entity
@Table(name = "homme")
public class Homme extends Personne {

    /** 该男人的全部婚姻（进行中 + 已结束） */
    @OneToMany(mappedBy = "homme")
    private List<Mariage> mariages = new ArrayList<>();

    public Homme() {
    }

    public Homme(String nom, String prenom, String telephone, String adresse, LocalDate dateNaissance) {
        super(nom, prenom, telephone, adresse, dateNaissance);
    }

    public List<Mariage> getMariages() { return mariages; }
    public void setMariages(List<Mariage> mariages) { this.mariages = mariages; }

    @Override
    public String toString() {
        // 男性显示格式：姓 名（例如 SAFI SAID）
        return getNom() + " " + getPrenom();
    }
}
