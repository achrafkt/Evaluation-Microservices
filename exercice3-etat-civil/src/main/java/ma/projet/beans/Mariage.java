package ma.projet.beans;

import jakarta.persistence.*;

import java.time.LocalDate;

/**
 * 实体：婚姻。
 * 连接一个男人与一个女人，记录开始日期、结束日期（离婚时）与子女数量。
 * dateFin 为 null 表示婚姻仍在进行中。
 */
@Entity
@Table(name = "mariage")
public class Mariage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "homme_id", nullable = false)
    private Homme homme;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "femme_id", nullable = false)
    private Femme femme;

    /** 结婚日期 */
    @Column(name = "date_debut", nullable = false)
    private LocalDate dateDebut;

    /** 婚姻结束日期（仍在进行中则为 null） */
    @Column(name = "date_fin")
    private LocalDate dateFin;

    /** 子女数量 */
    @Column(name = "nbr_enfant")
    private int nbrEnfant;

    public Mariage() {
    }

    public Mariage(Homme homme, Femme femme, LocalDate dateDebut, LocalDate dateFin, int nbrEnfant) {
        this.homme = homme;
        this.femme = femme;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.nbrEnfant = nbrEnfant;
    }

    /** 婚姻是否仍在进行中 */
    public boolean isEnCours() {
        return dateFin == null;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Homme getHomme() { return homme; }
    public void setHomme(Homme homme) { this.homme = homme; }
    public Femme getFemme() { return femme; }
    public void setFemme(Femme femme) { this.femme = femme; }
    public LocalDate getDateDebut() { return dateDebut; }
    public void setDateDebut(LocalDate dateDebut) { this.dateDebut = dateDebut; }
    public LocalDate getDateFin() { return dateFin; }
    public void setDateFin(LocalDate dateFin) { this.dateFin = dateFin; }
    public int getNbrEnfant() { return nbrEnfant; }
    public void setNbrEnfant(int nbrEnfant) { this.nbrEnfant = nbrEnfant; }

    @Override
    public String toString() {
        return "Mariage{" + homme + " & " + femme + ", debut=" + dateDebut
                + ", fin=" + dateFin + ", enfants=" + nbrEnfant + "}";
    }
}
