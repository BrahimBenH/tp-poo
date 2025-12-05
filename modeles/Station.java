package modeles;

/**
 * Représente une station dans le réseau.
 */
public class Station {
    private String nom;
    
    public Station(String nom) {
        this.nom = nom;
    }
    
    public String getNom() {
        return nom;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Station) {
            return this.nom.equals(((Station) obj).nom);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return nom.hashCode();
    }
    
    @Override
    public String toString() {
        return nom;
    }
}
