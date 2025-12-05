package algorithmes;

import modeles.*;

/**
 * Interface définissant le contrat pour les algorithmes de plus court chemin.
 * Principe OOP : POLYMORPHISME - Permet de traiter différents algorithmes de manière uniforme.
 */
public interface AlgorithmePlusCourtChemin {
    /**
     * Calcule le plus court chemin entre deux stations.
     * @param depart Station de départ
     * @param arrivee Station d'arrivée
     * @return Le résultat contenant le chemin et la distance
     */
    Resultat calculerPlusCourtChemin(Station depart, Station arrivee);
    
    /**
     * Retourne le nom de l'algorithme.
     */
    String getNom();
}
