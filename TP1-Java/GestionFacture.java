public class GestionFacture {
    public static void main(String[] args) {
        String nomProduit = args[0];
        double prixUnitaire = Double.parseDouble(args[1]);
        int quantite = Integer.parseInt(args[2]);

        double montantTotal = prixUnitaire * quantite;

        System.out.println("--- FACTURE ---");
        System.out.println("Produit : " + nomProduit);
        System.out.println("Prix unitaire : " + prixUnitaire + " FCFA");
        System.out.println("Quantite : " + quantite);
        System.out.println("Montant total : " + montantTotal + " FCFA");
    }
}
