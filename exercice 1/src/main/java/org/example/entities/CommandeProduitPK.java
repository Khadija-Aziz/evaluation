package org.example.entities;



import java.io.Serializable;
import javax.persistence.Embeddable;
import java.util.Objects;

/**
 * Clé composite pour LigneCommandeProduit : commande + produit
 */
@Embeddable
public class CommandeProduitPK implements Serializable {

    private int commandeId;
    private int produitId;

    public CommandeProduitPK() {
    }

    public CommandeProduitPK(int commandeId, int produitId) {
        this.commandeId = commandeId;
        this.produitId = produitId;
    }

    public int getCommandeId() {
        return commandeId;
    }

    public void setCommandeId(int commandeId) {
        this.commandeId = commandeId;
    }

    public int getProduitId() {
        return produitId;
    }

    public void setProduitId(int produitId) {
        this.produitId = produitId;
    }

    // Obligatoire pour clé composite
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CommandeProduitPK)) return false;
        CommandeProduitPK that = (CommandeProduitPK) o;
        return commandeId == that.commandeId && produitId == that.produitId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(commandeId, produitId);
    }
}
