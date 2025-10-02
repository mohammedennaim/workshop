import java.util.List;

public class Main {
    public static void main(String[] args) {
        Etudiant alice = new Etudiant("E001", "Alice");
        Etudiant bob   = new Etudiant("E002", "Bob");

        Universite u = new Universite(List.of(alice));
        u.inscrire(bob);

        System.out.println(u.getEtudiants());

        // L'université peut être collectée, les étudiants peuvent continuer d'exister
        // car ils ont un cycle de vie indépendant (ex. référencés ailleurs).
    }
}