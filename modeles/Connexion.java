package modeles;

/**
 * Représente une connexion entre deux stations.
 */
public class Connexion {
    private Station depart;
    private Station arrivee;
    private double distance;
    
    public Connexion(Station depart, Station arrivee, double distance) {
        this.depart = depart;
        this.arrivee = arrivee;
        this.distance = distance;
    }
    
    public Station getDepart() {
        return depart;
    }
    
    public Station getArrivee() {
        return arrivee;
    }
    
    public double getDistance() {
        return distance;
    }
    
    @Override
    public String toString() {
        return depart + " -> " + arrivee + " (" + distance + " km)";
    }
}
