package fr.ece.banque.model;

public class CompteEpargne extends Compte {
    private double tauxInteret;   // en % annuel : 2.5 = 2,5 %

    public CompteEpargne(String numero, String titulaire, double soldeInitial, double tauxInteret) {
        super(numero, titulaire, soldeInitial);
        this.tauxInteret = tauxInteret;
    }

    @Override
    protected double calculerFrais(OperationType typeOperation, double montant) {
        return 0.0;
    }

    @Override
    protected boolean retraitAutorise(double debitTotal) {
        return solde - debitTotal >= 0;
    }

    public double calculerInterets() {
        return solde * tauxInteret / 100.0;
    }

    // Bonus : crédite les intérêts annuels et enregistre une opération INTERETS
    public void verserInterets() {
        double interets = calculerInterets();
        if (interets <= 0) {
            System.out.println("Aucun intérêt à verser sur " + getNumero() + ".");
            return;
        }
        solde += interets;
        enregistrerOperation(OperationType.INTERETS, interets, 0);
    }
}
