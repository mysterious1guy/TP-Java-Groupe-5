public class Conditions {
    public static void main(String[] args) {
        int age = 20;
        boolean inscrit = true;
        boolean boursier = false;

        boolean majeurEtInscrit = (age >= 18) && inscrit;
        boolean inscritOuBoursier = inscrit || boursier;
        boolean nonInscrit = !inscrit;
        boolean majeurInscritNonBoursier = (age >= 18) && inscrit && !boursier;

        System.out.println("Majeur et inscrit : " + majeurEtInscrit);
        System.out.println("Inscrit ou boursier : " + inscritOuBoursier);
        System.out.println("N'est pas inscrit : " + nonInscrit);
        System.out.println("Majeur, inscrit et non boursier : " + majeurInscritNonBoursier);
    }
}
