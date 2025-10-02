
class Chien extends Animal {
    public Chien(String nom) {
        super(nom);
    }

    // Redéfinition: polymorphisme à l'exécution
    @Override
    public String parler() {
        return getNom() + " aboie: Wouf!";
    }

    // Surcharge spécifique à Chien (ne masque pas la version int)
    public String manger(String aliment) {
        return getNom() + " mange " + aliment + ".";
    }
}
