package fr.ece.banque.model;

public class CompteCourant extends Compte {
    private double decouvertAutorise;

    public CompteCourant(String numero, String titulaire, double soldeInitial, double decouvertAutorise) {
        super(numero, titulaire, soldeInitial);
        this.decouvertAutorise = decouvertAutorise;
    }

    @Override
    protected double calculerFrais(OperationType typeOperation, double montant) {
        return typeOperation == OperationType.RETRAIT ? 2.0 : 0.0;
    }

    @Override
    protected boolean retraitAutorise(double debitTotal) {
        return solde - debitTotal >= -decouvertAutorise;
    }
}
