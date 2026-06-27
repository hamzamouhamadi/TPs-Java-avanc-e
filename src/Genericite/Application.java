import java.util.List;
import java.util.Scanner;

public class Application {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        MetierProduitImpl metier = new MetierProduitImpl();

        int choix;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Afficher la liste des produits");
            System.out.println("2. Rechercher un produit par son id");
            System.out.println("3. Ajouter un nouveau produit dans la liste");
            System.out.println("4. Supprimer un produit par id");
            System.out.println("5. Quitter ce programme");
            System.out.print("Votre choix : ");

            choix = scanner.nextInt();
            scanner.nextLine();

            switch (choix) {

                case 1:
                    List<Produit> produits = metier.getAll();

                    if (produits.isEmpty()) {
                        System.out.println("La liste des produits est vide.");
                    } else {
                        System.out.println("Liste des produits :");
                        for (Produit p : produits) {
                            System.out.println(p);
                        }
                    }
                    break;

                case 2:
                    System.out.print("Donner l'id du produit à rechercher : ");
                    long idRecherche = scanner.nextLong();

                    Produit produitTrouve = metier.findById(idRecherche);

                    if (produitTrouve != null) {
                        System.out.println("Produit trouvé : " + produitTrouve);
                    } else {
                        System.out.println("Aucun produit trouvé avec cet id.");
                    }
                    break;

                case 3:
                    System.out.print("Id : ");
                    long id = scanner.nextLong();
                    scanner.nextLine();

                    System.out.print("Nom : ");
                    String nom = scanner.nextLine();

                    System.out.print("Marque : ");
                    String marque = scanner.nextLine();

                    System.out.print("Prix : ");
                    double prix = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.print("Description : ");
                    String description = scanner.nextLine();

                    System.out.print("Nombre en stock : ");
                    int nombreEnStock = scanner.nextInt();

                    Produit nouveauProduit = new Produit(
                            id,
                            nom,
                            marque,
                            prix,
                            description,
                            nombreEnStock
                    );

                    metier.add(nouveauProduit);

                    System.out.println("Produit ajouté avec succès.");
                    break;

                case 4:
                    System.out.print("Donner l'id du produit à supprimer : ");
                    long idSuppression = scanner.nextLong();

                    metier.delete(idSuppression);
                    break;

                case 5:
                    System.out.println("Fin du programme.");
                    break;

                default:
                    System.out.println("Choix invalide. Essayez encore.");
            }

        } while (choix != 5);

        scanner.close();
        Produit p = new Produit(1, "PC", "HP", 7500, "Ordinateur portable", 10);
    }
}