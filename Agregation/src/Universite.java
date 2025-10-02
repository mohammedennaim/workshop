import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class Universite {
    // Agrégation: l'université référence des étudiants qui vivent indépendamment
    private final List<Etudiant> etudiants;

    public Universite(List<Etudiant> etudiants) {
        // Copie défensive pour éviter un partage non contrôlé de la liste
        this.etudiants = new ArrayList<>(etudiants);
    }

    public void inscrire(Etudiant e) {
        etudiants.add(e);
    }

    public void desinscrire(Etudiant e) {
        etudiants.remove(e);
    }

    public List<Etudiant> getEtudiants() {
        // Exposer une vue non modifiable
        return Collections.unmodifiableList(etudiants);
    }
}
