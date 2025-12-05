package modeles;

import java.util.*;

/**
 * Représente le réseau de transport.
 */
public class Reseau {
    private Map<Station, List<Connexion>> connexions;
    
    public Reseau() {
        this.connexions = new HashMap<>();
    }
    
    public void ajouterStation(Station station) {
        if (!connexions.containsKey(station)) {
            connexions.put(station, new ArrayList<>());
        }
    }
    
    public void ajouterConnexion(Station depart, Station arrivee, double distance) {
        ajouterStation(depart);
        ajouterStation(arrivee);
        connexions.get(depart).add(new Connexion(depart, arrivee, distance));
    }
    
    public List<Connexion> getConnexions(Station station) {
        return connexions.getOrDefault(station, new ArrayList<>());
    }
    
    public Set<Station> getStations() {
        return connexions.keySet();
    }
    
    public void afficher() {
        System.out.println("=== RESEAU ===");
        for (Station station : connexions.keySet()) {
            System.out.println(station + " -> " + getConnexions(station));
        }
    }
}
