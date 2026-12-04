public class ResultatEtudiant {
    public static void main(String[] args) {
        double moyenne = Double.parseDouble(args[0]);

        if (moyenne < 0 || moyenne > 20) {
            System.out.println("Erreur : la moyenne doit etre comprise entre 0 et 20.");
        } else if (moyenne < 10) {
            System.out.println("Resultat : Ajourne");
        } else if (moyenne < 12) {
            System.out.println("Resultat : Admis");
            System.out.println("Mention : Passable");
        } else if (moyenne < 14) {
            System.out.println("Resultat : Admis");
            System.out.println("Mention : Assez bien");
        } else if (moyenne < 16) {
            System.out.println("Resultat : Admis");
            System.out.println("Mention : Bien");
        } else {
            System.out.println("Resultat : Admis");
            System.out.println("Mention : Tres bien");
        }
    }
}
