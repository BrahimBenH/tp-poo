package modeles;

import java.util.*;

/**
 * Contient le résultat d'un calcul de plus court chemin.
 */
public class Resultat {
    private Station depart;
    private Station arrivee;
    private Map<Station, Double> distances;
    private Map<Station, Station> predecesseurs;
    
    public Resultat(Station depart, Station arrivee, 
                    Map<Station, Double> distances, 
                    Map<Station, Station> predecesseurs) {
        this.depart = depart;
        this.arrivee = arrivee;
        this.distances = distances;
        this.predecesseurs = predecesseurs;
    }
    
    public double getDistance() {
        return distances.get(arrivee);
    }
    
    public List<Station> getChemin() {
        List<Station> chemin = new ArrayList<>();
        Station current = arrivee;
        
        while (current != null) {
            chemin.add(0, current);
            current = predecesseurs.get(current);
        }
        
        return chemin;
    }
    
    public void afficher() {
        System.out.println("\n=== RESULTAT ===");
        System.out.println("De " + depart + " vers " + arrivee);
        System.out.println("Distance: " + String.format("%.2f", getDistance()) + " km");
        System.out.print("Chemin: ");
        
        List<Station> chemin = getChemin();
        for (int i = 0; i < chemin.size(); i++) {
            System.out.print(chemin.get(i));
            if (i < chemin.size() - 1) {
                System.out.print(" -> ");
            }
        }
        System.out.println();
    }
}
