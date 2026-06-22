public class TestExceptions {
    public static void main(String[] args) {
        // Exemple 1 : Division par zéro (erreur classique)
        try {
            int resultat = 10 / 0;
            System.out.println("Résultat : " + resultat);
        } catch (ArithmeticException e) {
            System.out.println("Erreur : Division par zéro !");
        }

        // Exemple 2 : Accéder à un étudiant qui n'existe pas
        try {
            java.util.List<Etudiant> liste = new java.util.ArrayList<>();
            liste.add(new Etudiant("Samira", 21, 17.5));

            // On essaie d'accéder à l'index 5 (n'existe pas)
            Etudiant e = liste.get(5);
            System.out.println(e.getNom());
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Erreur : Cet étudiant n'existe pas !");
        }

        System.out.println("\nLe programme continue sans planter ✅");
    }
}