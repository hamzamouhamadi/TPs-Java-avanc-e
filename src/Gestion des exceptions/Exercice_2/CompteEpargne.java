package Exercice_2;

public class CompteEpargne
        extends CompteBancaire {

    private double tauxInteret;

    public CompteEpargne(
            String num,
            String titulaire,
            double solde,
            double tauxInteret) {

        super(num, titulaire, solde);

        this.tauxInteret = tauxInteret;
    }

    public void ajouterInterets() {

        solde += solde * tauxInteret / 100;
    }
}
