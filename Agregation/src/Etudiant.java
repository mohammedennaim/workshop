import java.util.*;

final class Etudiant {
    private final String id;
    private final String nom;

    public Etudiant(String id, String nom) {
        this.id = id;
        this.nom = nom;
    }

    public String id() { return id; }
    public String nom() { return nom; }

    @Override public String toString() { return "Etudiant(" + id + ", " + nom + ")"; }
}