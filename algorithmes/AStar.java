package algorithmes;

import modeles.*;
import java.util.*;

/**
 * Algorithme A* (A-Star) - Le plus efficace avec heuristique.
 * Utilise une fonction d'évaluation f(n) = g(n) + h(n)
 * où g(n) = coût depuis le départ, h(n) = estimation jusqu'à l'arrivée
 * 
 * Implémente l'interface AlgorithmePlusCourtChemin pour le polymorphisme.
 */
public class AStar implements AlgorithmePlusCourtChemin {
    private Reseau reseau;
    
    public AStar(Reseau reseau) {
        this.reseau = reseau;
    }
    
    @Override
    public String getNom() {
        return "A*";
    }
    
    @Override
    public Resultat calculerPlusCourtChemin(Station depart, Station arrivee) {
        // Maps pour stocker les distances et prédécesseurs
        Map<Station, Double> gScore = new HashMap<>();  // Distance réelle depuis départ
        Map<Station, Double> fScore = new HashMap<>();  // g + heuristique
        Map<Station, Station> predecesseurs = new HashMap<>();
        Set<Station> visites = new HashSet<>();
        
        // File de priorité basée sur fScore
        PriorityQueue<Station> openSet = new PriorityQueue<>(
            Comparator.comparingDouble(s -> fScore.getOrDefault(s, Double.POSITIVE_INFINITY))
        );
        
        // Initialisation
        for (Station s : reseau.getStations()) {
            gScore.put(s, Double.POSITIVE_INFINITY);
            fScore.put(s, Double.POSITIVE_INFINITY);
        }
        
        gScore.put(depart, 0.0);
        fScore.put(depart, heuristique(depart, arrivee));
        openSet.add(depart);
        
        // Boucle principale
        while (!openSet.isEmpty()) {
            Station current = openSet.poll();
            
            // Si on a atteint l'arrivée, terminé!
            if (current.equals(arrivee)) {
                return new Resultat(depart, arrivee, gScore, predecesseurs);
            }
            
            visites.add(current);
            
            // Explorer les voisins
            for (Connexion c : reseau.getConnexions(current)) {
                Station voisin = c.getArrivee();
                
                if (visites.contains(voisin)) {
                    continue;  // Déjà traité
                }
                
                // Calculer le nouveau gScore
                double tentativeGScore = gScore.get(current) + c.getDistance();
                
                if (tentativeGScore < gScore.get(voisin)) {
                    // Ce chemin est meilleur
                    predecesseurs.put(voisin, current);
                    gScore.put(voisin, tentativeGScore);
                    fScore.put(voisin, tentativeGScore + heuristique(voisin, arrivee));
                    
                    if (!openSet.contains(voisin)) {
                        openSet.add(voisin);
                    }
                }
            }
        }
        
        // Pas de chemin trouvé
        return new Resultat(depart, arrivee, gScore, predecesseurs);
    }
    
    /**
     * Fonction heuristique h(n) - estimation de la distance restante.
     * Dans notre cas simplifié, on retourne 0 (équivalent à Dijkstra).
     * 
     * Pour une vraie implémentation, on pourrait utiliser:
     * - Distance euclidienne si on a des coordonnées
     * - Distance de Manhattan pour une grille
     * - Nombre de connexions minimales restantes
     * 
     * L'heuristique doit être "admissible": ne jamais surestimer la distance réelle.
     */
    private double heuristique(Station current, Station arrivee) {
        // Version simplifiée: heuristique nulle (A* devient Dijkstra)
        // Dans un vrai cas, on utiliserait les coordonnées GPS par exemple
        return 0.0;
        
        // Exemple si on avait des coordonnées:
        // double dx = current.getX() - arrivee.getX();
        // double dy = current.getY() - arrivee.getY();
        // return Math.sqrt(dx*dx + dy*dy);
    }
}
