package fr.fms.Distopia.exceptions;

public class CinemaExistsIntoCityException extends Exception {
    public CinemaExistsIntoCityException() {
        super("Il n'est pas possible de supprimer cette ville car un cinéma y est rattaché.");
    }
}
