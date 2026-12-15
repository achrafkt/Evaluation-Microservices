package ma.projet.classes;

import jakarta.persistence.*;

import java.time.LocalDate;

/**
 * 实体：员工-任务关联（带属性的多对多）。
 * 记录某员工执行某任务的实际开始与结束日期，用于统计实际耗时与成本。
 */
@Entity
@Table(name = "employe_tache")
public class EmployeTache {

    /** 复合主键 (employe_id, tache_id) */
    @EmbeddedId
    private EmployeTachePK id = new EmployeTachePK();

    @ManyToOne
    @MapsId("employeId")
    @JoinColumn(name = "employe_id")
    private Employe employe;

    @ManyToOne
    @MapsId("tacheId")
    @JoinColumn(name = "tache_id")
    private Tache tache;

    /** 实际开始日期 */
    @Column(name = "date_debut_reelle")
    private LocalDate dateDebutReelle;

    /** 实际结束日期 */
    @Column(name = "date_fin_reelle")
    private LocalDate dateFinReelle;

    public EmployeTache() {
    }

    public EmployeTache(Employe employe, Tache tache, LocalDate dateDebutReelle, LocalDate dateFinReelle) {
        this.id = new EmployeTachePK(employe.getId(), tache.getId());
        this.employe = employe;
        this.tache = tache;
        this.dateDebutReelle = dateDebutReelle;
        this.dateFinReelle = dateFinReelle;
    }

    public EmployeTachePK getId() { return id; }
    public void setId(EmployeTachePK id) { this.id = id; }
    public Employe getEmploye() { return employe; }
    public void setEmploye(Employe employe) { this.employe = employe; }
    public Tache getTache() { return tache; }
    public void setTache(Tache tache) { this.tache = tache; }
    public LocalDate getDateDebutReelle() { return dateDebutReelle; }
    public void setDateDebutReelle(LocalDate dateDebutReelle) { this.dateDebutReelle = dateDebutReelle; }
    public LocalDate getDateFinReelle() { return dateFinReelle; }
    public void setDateFinReelle(LocalDate dateFinReelle) { this.dateFinReelle = dateFinReelle; }

    @Override
    public String toString() {
        return "EmployeTache{employe=" + employe.getNom() + ", tache=" + tache.getNom()
                + ", debut=" + dateDebutReelle + ", fin=" + dateFinReelle + "}";
    }
}
