package algorithmes;

import modeles.*;
import java.util.*;

/**
 * Algorithme de Bellman-Ford (version originale améliorée).
 * Implémente l'interface AlgorithmePlusCourtChemin pour le polymorphisme.
 */
public class BellmanFord implements AlgorithmePlusCourtChemin {
    private Reseau reseau;
    
    public BellmanFord(Reseau reseau) {
        this.reseau = reseau;
    }
    
    @Override
    public String getNom() {
        return "Bellman-Ford";
    }
    
    @Override
    public Resultat calculerPlusCourtChemin(Station depart, Station arrivee) {
        Map<Station, Double> distances = new HashMap<>();
        Map<Station, Station> predecesseurs = new HashMap<>();
        
        // Initialisation
        for (Station s : reseau.getStations()) {
            distances.put(s, Double.POSITIVE_INFINITY);
        }
        distances.put(depart, 0.0);
        
        // Relaxation
        int n = reseau.getStations().size();
        for (int i = 0; i < n - 1; i++) {
            for (Station station : reseau.getStations()) {
                for (Connexion c : reseau.getConnexions(station)) {
                    double nouvelleDist = distances.get(c.getDepart()) + c.getDistance();
                    if (nouvelleDist < distances.get(c.getArrivee())) {
                        distances.put(c.getArrivee(), nouvelleDist);
                        predecesseurs.put(c.getArrivee(), c.getDepart());
                    }
                }
            }
        }
        
        return new Resultat(depart, arrivee, distances, predecesseurs);
    }
}
