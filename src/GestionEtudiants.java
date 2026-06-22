import java.util.ArrayList;
import java.util.List;

public class GestionEtudiants {
    public static void main(String[] args) {
        // Liste d'étudiants
        List<Etudiant> liste = new ArrayList<>();

        liste.add(new Etudiant("Samira", 21, 17.5));
        liste.add(new Etudiant("Youssef", 20, 14.0));
        liste.add(new Etudiant("Sara", 22, 18.0));
        liste.add(new Etudiant("Omar", 19, 11.5));

        // Filtrer avec Stream (moyenne >= 15)
        System.out.println("--- Étudiants avec moyenne >= 15 ---");
        liste.stream()
                .filter(e -> e.getMoyenne() >= 15)
                .forEach(e -> System.out.println(e.getNom() + " : " + e.getMoyenne()));

        // Calculer la moyenne générale
        System.out.println("\n--- Moyenne générale ---");
        double moyenneGenerale = liste.stream()
                .mapToDouble(Etudiant::getMoyenne)
                .average()
                .orElse(0);
        System.out.println("Moyenne : " + moyenneGenerale);
    }
}