public class Main {
    public static void main(String[] args) {
        // Créer des étudiants (objets)
        Etudiant e1 = new Etudiant("Samira", 21, 17.5);
        Etudiant e2 = new Etudiant("Ahmed", 22, 12.0);

        // Utiliser les méthodes
        System.out.println(e1.getNom() + " a " + e1.getMention());
        System.out.println(e2.getNom() + " a " + e2.getMention());
    }
}