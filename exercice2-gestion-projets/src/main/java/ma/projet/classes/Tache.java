package ma.projet.classes;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * 实体：任务。
 * 每个任务属于一个项目，带有计划起止日期和价格。
 * 定义命名查询：查找价格高于指定值的任务。
 */
@Entity
@Table(name = "tache")
@NamedQuery(
        name = "Tache.findByPrixSuperieur",
        query = "from Tache t where t.prix > :prix order by t.prix"
)
public class Tache {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false)
    private String nom;

    /** 计划开始日期 */
    @Column(name = "date_debut")
    private LocalDate dateDebut;

    /** 计划结束日期 */
    @Column(name = "date_fin")
    private LocalDate dateFin;

    /** 任务价格（单位：DH） */
    private double prix;

    /** 所属项目 */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "projet_id", nullable = false)
    private Projet projet;

    /** 执行该任务的员工（含实际日期） */
    @OneToMany(mappedBy = "tache")
    private List<EmployeTache> employeTaches = new ArrayList<>();

    public Tache() {
    }

    public Tache(String nom, LocalDate dateDebut, LocalDate dateFin, double prix, Projet projet) {
        this.nom = nom;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.prix = prix;
        this.projet = projet;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }
    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }
    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }
    public Projet getProjet() { return projet; }
    public void setProjet(Projet projet) { this.projet = projet; }
    public List<EmployeTache> getEmployeTaches() { return employeTaches; }
    public void setEmployeTaches(List<EmployeTache> employeTaches) { this.employeTaches = employeTaches; }

    @Override
    public String toString() {
        return "Tache{id=" + id + ", nom='" + nom + "', prix=" + prix + "}";
    }
}
