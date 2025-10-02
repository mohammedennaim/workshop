class Animal {
    private final String nom;

    public Animal(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    // Méthode destinée à être redéfinie
    public String parler() {
        return "Je suis un animal.";
    }

    // Surcharge: on fournit des variantes de "manger"
    public String manger() {
        return getNom() + " mange.";
    }

    public String manger(int quantiteGrammes) {
        return getNom() + " mange " + quantiteGrammes + "g.";
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" + nom + ")";
    }
}