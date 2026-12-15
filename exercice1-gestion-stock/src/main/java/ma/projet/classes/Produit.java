package ma.projet.classes;

import jakarta.persistence.*;

/**
 * 实体：产品。
 * 每个产品属于一个类别（多对一）。
 * 定义命名查询：查找价格高于指定值的产品。
 */
@Entity
@Table(name = "produit")
@NamedQuery(
        name = "Produit.findByPrixSuperieur",
        query = "from Produit p where p.prix > :prix order by p.prix"
)
public class Produit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    /** 产品参考编号，唯一（例如 ES12） */
    @Column(nullable = false, unique = true, length = 20)
    private String reference;

    /** 单价（单位：DH） */
    @Column(nullable = false)
    private float prix;

    /** 所属类别 */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "categorie_id", nullable = false)
    private Categorie categorie;

    public Produit() {
    }

    public Produit(String reference, float prix, Categorie categorie) {
        this.reference = reference;
        this.prix = prix;
        this.categorie = categorie;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }
    public float getPrix() { return prix; }
    public void setPrix(float prix) { this.prix = prix; }
    public Categorie getCategorie() { return categorie; }
    public void setCategorie(Categorie categorie) { this.categorie = categorie; }

    @Override
    public String toString() {
        return "Produit{id=" + id + ", reference='" + reference + "', prix=" + prix + "}";
    }
}
