package Exercice_2;

public class CompteBancaire {
    private String numeroCompte;
    protected double solde;
    protected String titulaire;

    public CompteBancaire(String numeroCompte, String titulaire, double solde) {
        this.numeroCompte = numeroCompte;
        this.titulaire = titulaire;
        this.solde = solde;
    }

    public void deposer(double montant) {

        solde += montant;
    }

    public void retirer(double montant)
            throws FondsInsuffisantsException {

        if(montant > solde) {
            throw new FondsInsuffisantsException(
                    "Solde insuffisant");
        }

        solde -= montant;
    }

    public void afficherSolde() {

        System.out.println(
                "Solde : " + solde);
    }

    public void transferer(CompteBancaire destination, double montant)

            throws FondsInsuffisantsException,
            CompteInexistantException {

        if(destination == null) {

            throw new CompteInexistantException("Compte introuvable");
        }

        retirer(montant);

        destination.deposer(montant);
    }
}
