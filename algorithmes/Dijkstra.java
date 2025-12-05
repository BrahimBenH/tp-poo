package algorithmes;

import modeles.*;
import java.util.*;

/**
 * Algorithme de Dijkstra (plus rapide que Bellman-Ford).
 * Implémente l'interface AlgorithmePlusCourtChemin pour le polymorphisme.
 */
public class Dijkstra implements AlgorithmePlusCourtChemin {
    private Reseau reseau;
    
    public Dijkstra(Reseau reseau) {
        this.reseau = reseau;
    }
    
    @Override
    public String getNom() {
        return "Dijkstra";
    }
    
    @Override
    public Resultat calculerPlusCourtChemin(Station depart, Station arrivee) {
        Map<Station, Double> distances = new HashMap<>();
        Map<Station, Station> predecesseurs = new HashMap<>();
        Set<Station> visites = new HashSet<>();
        
        // Initialisation
        for (Station s : reseau.getStations()) {
            distances.put(s, Double.POSITIVE_INFINITY);
        }
        distances.put(depart, 0.0);
        
        while (visites.size() < reseau.getStations().size()) {
            // Trouver la station non visitée avec la plus petite distance
            Station current = null;
            double minDist = Double.POSITIVE_INFINITY;
            for (Station s : reseau.getStations()) {
                if (!visites.contains(s) && distances.get(s) < minDist) {
                    minDist = distances.get(s);
                    current = s;
                }
            }
            
            if (current == null) break;
            visites.add(current);
            
            // Mettre à jour les distances des voisins
            for (Connexion c : reseau.getConnexions(current)) {
                double nouvelleDist = distances.get(current) + c.getDistance();
                if (nouvelleDist < distances.get(c.getArrivee())) {
                    distances.put(c.getArrivee(), nouvelleDist);
                    predecesseurs.put(c.getArrivee(), current);
                }
            }
        }
        
        return new Resultat(depart, arrivee, distances, predecesseurs);
    }
}
