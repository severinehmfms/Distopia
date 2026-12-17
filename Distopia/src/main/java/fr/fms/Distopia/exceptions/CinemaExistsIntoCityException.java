package fr.fms.Distopia.exceptions;

/**
 * Exception si on essaie de supprimer une ville alors qu'au moins un cinéma y est rattaché.
 */
public class CinemaExistsIntoCityException extends Exception {
    public CinemaExistsIntoCityException() {
        super("Il n'est pas possible de supprimer cette ville car un cinéma y est rattaché.");
    }
}
