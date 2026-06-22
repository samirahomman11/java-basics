
public class Etudiant {
    // Attributs privés (encapsulation)
    private String nom;
    private int age;
    private double moyenne;

    // Constructeur
    public Etudiant(String nom, int age, double moyenne) {
        this.nom = nom;
        this.age = age;
        this.moyenne = moyenne;
    }

    // Getters (pour lire les données)
    public String getNom() {
        return nom;
    }

    public int getAge() {
        return age;
    }

    public double getMoyenne() {
        return moyenne;
    }

    // Méthode personnalisée
    public String getMention() {
        if (moyenne >= 16) {
            return "Très Bien";
        } else if (moyenne >= 14) {
            return "Bien";
        } else if (moyenne >= 12) {
            return "Assez Bien";
        } else {
            return "Passable";
        }
    }
}