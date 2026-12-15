package ma.projet.beans;

import jakarta.persistence.*;

import java.time.LocalDate;

/**
 * 抽象父类：人员。
 * 使用 @MappedSuperclass：其属性被映射到子类（Homme、Femme）各自的表中，
 * 自身不对应任何数据表。
 */
@MappedSuperclass
public abstract class Personne {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    /** 姓 */
    @Column(nullable = false)
    private String nom;

    /** 名 */
    @Column(nullable = false)
    private String prenom;

    private String telephone;

    private String adresse;

    /** 出生日期 */
    @Column(name = "date_naissance")
    private LocalDate dateNaissance;

    protected Personne() {
    }

    protected Personne(String nom, String prenom, String telephone, String adresse, LocalDate dateNaissance) {
        this.nom = nom;
        this.prenom = prenom;
        this.telephone = telephone;
        this.adresse = adresse;
        this.dateNaissance = dateNaissance;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public String getAdresse() { return adresse; }
    public void setAdresse(String adresse) { this.adresse = adresse; }
    public LocalDate getDateNaissance() { return dateNaissance; }
    public void setDateNaissance(LocalDate dateNaissance) { this.dateNaissance = dateNaissance; }
}
