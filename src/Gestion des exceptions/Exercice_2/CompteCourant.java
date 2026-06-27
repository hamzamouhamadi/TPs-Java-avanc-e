package Exercice_2;

public class CompteCourant
        extends CompteBancaire {

    private double decouvertAutorise;

    public CompteCourant(
            String num,
            String titulaire,
            double solde,
            double decouvert) {

        super(num, titulaire, solde);

        this.decouvertAutorise = decouvert;
    }

    @Override
    public void retirer(double montant)
            throws FondsInsuffisantsException {

        if(solde + decouvertAutorise < montant) {

            throw new FondsInsuffisantsException(
                    "Découvert dépassé");
        }

        solde -= montant;
    }
}
