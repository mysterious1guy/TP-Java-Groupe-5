public class GestionFacture {
    public static void main(String[] args) {
        if (args.length != 4) {
            System.out.println("Erreur : le programme doit recevoir exactement 4 arguments (produit, prix, quantite, typeClient).");
            return;
        }

        String nomProduit = args[0];
        double prixUnitaire = Double.parseDouble(args[1]);
        int quantite = Integer.parseInt(args[2]);
        String typeClient = args[3];

        if (prixUnitaire <= 0) {
            System.out.println("Erreur : le prix unitaire doit etre strictement positif.");
            return;
        }

        if (quantite <= 0) {
            System.out.println("Erreur : la quantite doit etre strictement positive.");
            return;
        }

        if (!typeClient.equals("Standard") && !typeClient.equals("Fidele") && !typeClient.equals("Premium")) {
            System.out.println("Erreur : type de client invalide. Valeurs acceptees : Standard, Fidele, Premium.");
            return;
        }

        double montantInitial = prixUnitaire * quantite;
        double tauxRemiseCommerciale = 0;

        if (montantInitial < 25000) {
            tauxRemiseCommerciale = 0;
        } else if (montantInitial < 50000) {
            tauxRemiseCommerciale = 5;
        } else if (montantInitial < 100000) {
            tauxRemiseCommerciale = 10;
        } else {
            tauxRemiseCommerciale = 15;
        }

        double tauxRemiseClient = 0;

        switch (typeClient) {
            case "Standard":
                tauxRemiseClient = 0;
                break;

            case "Fidele":
                tauxRemiseClient = 5;
                break;

            case "Premium":
                tauxRemiseClient = 10;
                break;
        }

        double remiseCommerciale = montantInitial * tauxRemiseCommerciale / 100;
        double remiseSupplementaire = montantInitial * tauxRemiseClient / 100;
        double totalRemises = remiseCommerciale + remiseSupplementaire;
        double montantFinal = montantInitial - totalRemises;

        System.out.println("--- FACTURE ---");
        System.out.println("Produit : " + nomProduit);
        System.out.println("Prix unitaire : " + prixUnitaire + " FCFA");
        System.out.println("Quantite : " + quantite);
        System.out.println("Type de client : " + typeClient);
        System.out.println("Montant initial : " + montantInitial + " FCFA");
        System.out.println("Remise commerciale (" + tauxRemiseCommerciale + " %) : " + remiseCommerciale + " FCFA");
        System.out.println("Remise supplementaire (" + tauxRemiseClient + " %) : " + remiseSupplementaire + " FCFA");
        System.out.println("Montant total des remises : " + totalRemises + " FCFA");
        System.out.println("Montant final a payer : " + montantFinal + " FCFA");
    }
}
