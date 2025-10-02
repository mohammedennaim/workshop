public class Main {
    public static void main(String[] args) {
        Animal a = new Animal("Bêta");
        Animal b = new Chien("Rex"); // upcast: un Chien est un Animal (is-a)
        Chien c = new Chien("Max");

        // Polymorphisme (overriding): résolu à l'exécution
        System.out.println(a.parler()); // "Je suis un animal."
        System.out.println(b.parler()); // "Rex aboie: Wouf!"

        // Surcharge (overloading): résolue à la compilation
        System.out.println(a.manger());           // "Bêta mange."
        System.out.println(a.manger(120));        // "Bêta mange 120g."
        System.out.println(c.manger("croquettes"));// "Max mange croquettes."

        // Attention: sur une variable de type Animal, seules les méthodes
        // connues du type statique sont accessibles (mais l'impl. est dynamique)
        // b.manger("croquettes"); // ne compile pas: Animal n'a pas cette signature
    }
}