package ma.projet.classes;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

/**
 * 订单明细的复合主键：(产品ID, 订单ID)。
 * 复合主键类必须实现 Serializable 并重写 equals / hashCode。
 */
@Embeddable
public class LigneCommandePK implements Serializable {

    @Column(name = "produit_id")
    private int produitId;

    @Column(name = "commande_id")
    private int commandeId;

    public LigneCommandePK() {
    }

    public LigneCommandePK(int produitId, int commandeId) {
        this.produitId = produitId;
        this.commandeId = commandeId;
    }

    public int getProduitId() { return produitId; }
    public void setProduitId(int produitId) { this.produitId = produitId; }
    public int getCommandeId() { return commandeId; }
    public void setCommandeId(int commandeId) { this.commandeId = commandeId; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LigneCommandePK that)) return false;
        return produitId == that.produitId && commandeId == that.commandeId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(produitId, commandeId);
    }
}
