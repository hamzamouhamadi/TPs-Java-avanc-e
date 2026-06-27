package Exercice_2;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<CompteBancaire> comptes =
                new ArrayList<>();

        CompteCourant c1 =
                new CompteCourant(
                        "C001",
                        "Hamza",
                        5000,
                        1000);

        CompteEpargne c2 =
                new CompteEpargne(
                        "E001",
                        "Ali",
                        3000,
                        5);

        comptes.add(c1);
        comptes.add(c2);

        try {

            c1.retirer(7000);

            c1.transferer(c2, 2000);

            c1.transferer(null, 1000);

        }
        catch(FondsInsuffisantsException e) {

            System.out.println(
                    "Erreur : " + e.getMessage());
        }
        catch(CompteInexistantException e) {

            System.out.println(
                    "Erreur : " + e.getMessage());
        }

        comptes.remove(c2);

        System.out.println(
                "Nombre de comptes : " + comptes.size());
    }
}
