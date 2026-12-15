package ma.projet.classes;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/**
 * 实体：产品类别（例如：笔记本电脑、打印机、配件）。
 * 一个类别包含多个产品（一对多）。
 */
@Entity
@Table(name = "categorie")
public class Categorie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    /** 类别代码，唯一 */
    @Column(nullable = false, unique = true, length = 20)
    private String code;

    /** 类别名称 */
    @Column(nullable = false)
    private String libelle;

    /** 该类别下的产品（由 Produit.categorie 维护关系） */
    @OneToMany(mappedBy = "categorie")
    private List<Produit> produits = new ArrayList<>();

    public Categorie() {
    }

    public Categorie(String code, String libelle) {
        this.code = code;
        this.libelle = libelle;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getLibelle() { return libelle; }
    public void setLibelle(String libelle) { this.libelle = libelle; }
    public List<Produit> getProduits() { return produits; }
    public void setProduits(List<Produit> produits) { this.produits = produits; }

    @Override
    public String toString() {
        return "Categorie{id=" + id + ", code='" + code + "', libelle='" + libelle + "'}";
    }
}
