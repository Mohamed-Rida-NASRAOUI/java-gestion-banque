package fr.ece.banque.model;

import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public abstract class Compte {
    private static int nombreComptes = 0;

    private String numero;
    private String titulaire;
    protected double solde;
    private List<Operation> operations;

    protected Compte(String numero, String titulaire, double soldeInitial) {
        if (numero == null || numero.isBlank())
            throw new IllegalArgumentException("Le numéro est obligatoire.");
        if (titulaire == null || titulaire.isBlank())
            throw new IllegalArgumentException("Le titulaire est obligatoire.");
        if (soldeInitial < 0)
            throw new IllegalArgumentException("Le solde initial ne peut pas être négatif.");

        this.numero = numero;
        this.titulaire = titulaire;
        this.solde = soldeInitial;
        this.operations = new ArrayList<>();
        nombreComptes++;
    }

    public void deposer(double montant) {
        if (montant <= 0) {
            System.out.println("Dépôt refusé : le montant doit être strictement positif.");
            return;
        }
        solde += montant;
        operations.add(new Operation(LocalDateTime.now(), OperationType.DEPOT, montant, 0, solde));
    }

    public void retirer(double montant) {
        if (montant <= 0) {
            System.out.println("Retrait refusé : le montant doit être strictement positif.");
            return;
        }
        double frais = calculerFrais(OperationType.RETRAIT, montant);
        double debitTotal = montant + frais;
        if (!retraitAutorise(debitTotal)) {
            System.out.println("Retrait refusé sur " + numero + ".");
            return;
        }
        solde -= debitTotal;
        operations.add(new Operation(LocalDateTime.now(), OperationType.RETRAIT, montant, frais, solde));
    }

    protected abstract double calculerFrais(OperationType typeOperation, double montant);
    protected abstract boolean retraitAutorise(double debitTotal);

    public void afficherSolde() {
        System.out.println(numero + " - " + titulaire + " : " + euros(solde));
    }

    public void afficherExtrait() {
        System.out.println();
        System.out.println("EXTRAIT DE COMPTE — " + numero);
        System.out.println("Titulaire : " + titulaire);
        System.out.println("Date/heure        Type      Montant       Frais       Solde");
        for (Operation op : operations) {
            System.out.println(op);
        }
        System.out.println("Solde final : " + euros(solde));
    }

    public static int getNombreComptes() {
        return nombreComptes;
    }

    // Bonus : génère un numéro du type CC004, CE005... à partir du compteur commun
    public static String genererNumero(String prefixe) {
        return prefixe + String.format("%03d", nombreComptes + 1);
    }

    // Utilisée par les classes filles pour enregistrer une opération (ex. INTERETS)
    protected void enregistrerOperation(OperationType type, double montant, double frais) {
        operations.add(new Operation(LocalDateTime.now(), type, montant, frais, solde));
    }

    public String getNumero() { return numero; }
    public String getTitulaire() { return titulaire; }

    private static String euros(double valeur) {
        return NumberFormat.getCurrencyInstance(Locale.FRANCE).format(valeur);
    }
}
