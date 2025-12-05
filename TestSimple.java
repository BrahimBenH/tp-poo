import modeles.*;
import algorithmes.*;

/**
 * Programme principal - Démo simple.
 */
public class TestSimple {
    public static void main(String[] args) {
        // Créer le réseau
        Reseau reseau = new Reseau();
        
        // Créer les stations
        Station A = new Station("A");
        Station B = new Station("B");
        Station C = new Station("C");
        Station D = new Station("D");
        Station E = new Station("E");
        Station F = new Station("F");
        
        // Ajouter les connexions (même graphe que l'original)
        reseau.ajouterConnexion(A, B, 4.8);
        reseau.ajouterConnexion(A, C, 2.0);
        reseau.ajouterConnexion(B, C, 5.0);
        reseau.ajouterConnexion(B, D, 10.12);
        reseau.ajouterConnexion(C, E, 3.58);
        reseau.ajouterConnexion(E, D, 4.0);
        reseau.ajouterConnexion(D, F, 11.0);
        
        // Afficher le réseau
        reseau.afficher();
        
        System.out.println("\n===================================");
        System.out.println("DEMONSTRATION DU POLYMORPHISME");
        System.out.println("===================================");
        
        // POLYMORPHISME : Utilisation d'une interface commune
        // Les trois algorithmes implémentent AlgorithmePlusCourtChemin
        AlgorithmePlusCourtChemin[] algorithmes = {
            new BellmanFord(reseau),
            new Dijkstra(reseau),
            new AStar(reseau)
        };
        
        // Boucle sur les algorithmes - POLYMORPHISME EN ACTION!
        for (int i = 0; i < algorithmes.length; i++) {
            AlgorithmePlusCourtChemin algo = algorithmes[i];
            System.out.println("\nTEST " + (i+1) + ": Algorithme " + algo.getNom());
            System.out.println("-----------------------------------");
            Resultat resultat = algo.calculerPlusCourtChemin(A, F);
            resultat.afficher();
        }
        
        System.out.println("\n===================================");
        System.out.println("EXPLICATION DU POLYMORPHISME");
        System.out.println("===================================");
        System.out.println("Grace a l'interface AlgorithmePlusCourtChemin:");
        System.out.println("- Meme type (AlgorithmePlusCourtChemin)");
        System.out.println("- Comportements differents (BellmanFord, Dijkstra, A*)");
        System.out.println("- Traitement uniforme dans la boucle");
        System.out.println("=> C'est ca le POLYMORPHISME!");
        System.out.println("\nTous trouvent le meme chemin optimal: A -> C -> E -> D -> F (20.58 km)");
    }
}
