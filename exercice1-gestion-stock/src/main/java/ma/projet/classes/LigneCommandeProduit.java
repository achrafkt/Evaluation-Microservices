package ma.projet.classes;

import jakarta.persistence.*;

/**
 * 实体：订单明细（关联表）。
 * 表示某个订单中某个产品的数量，是 Produit 与 Commande 之间带属性的多对多关系。
 */
@Entity
@Table(name = "ligne_commande_produit")
public class LigneCommandeProduit {

    /** 复合主键 (produit_id, commande_id) */
    @EmbeddedId
    private LigneCommandePK id = new LigneCommandePK();

    /** @MapsId：主键中的 produitId 由该关联提供 */
    @ManyToOne
    @MapsId("produitId")
    @JoinColumn(name = "produit_id")
    private Produit produit;

    /** @MapsId：主键中的 commandeId 由该关联提供 */
    @ManyToOne
    @MapsId("commandeId")
    @JoinColumn(name = "commande_id")
    private Commande commande;

    /** 订购数量 */
    @Column(nullable = false)
    private int quantite;

    public LigneCommandeProduit() {
    }

    public LigneCommandeProduit(Produit produit, Commande commande, int quantite) {
        this.id = new LigneCommandePK(produit.getId(), commande.getId());
        this.produit = produit;
        this.commande = commande;
        this.quantite = quantite;
    }

    public LigneCommandePK getId() { return id; }
    public void setId(LigneCommandePK id) { this.id = id; }
    public Produit getProduit() { return produit; }
    public void setProduit(Produit produit) { this.produit = produit; }
    public Commande getCommande() { return commande; }
    public void setCommande(Commande commande) { this.commande = commande; }
    public int getQuantite() { return quantite; }
    public void setQuantite(int quantite) { this.quantite = quantite; }

    @Override
    public String toString() {
        return "LigneCommandeProduit{produit=" + produit.getReference()
                + ", commande=" + commande.getId() + ", quantite=" + quantite + "}";
    }
}
