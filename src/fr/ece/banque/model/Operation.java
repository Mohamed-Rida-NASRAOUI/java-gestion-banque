package fr.ece.banque.model;

import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Operation {
    private static final DateTimeFormatter FORMAT_DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private static final NumberFormat FORMAT_EURO = NumberFormat.getCurrencyInstance(Locale.FRANCE);

    private final LocalDateTime date;
    private final OperationType type;          // DEPOT, RETRAIT ou INTERETS
    private final double montant;              // montant demandé, positif
    private final double frais;
    private final double soldeApresOperation;

    public Operation(LocalDateTime date, OperationType type, double montant, double frais, double soldeApresOperation) {
        this.date = date;
        this.type = type;
        this.montant = montant;
        this.frais = frais;
        this.soldeApresOperation = soldeApresOperation;
    }

    public LocalDateTime getDate() { return date; }
    public OperationType getType() { return type; }
    public double getMontant() { return montant; }
    public double getFrais() { return frais; }
    public double getSoldeApresOperation() { return soldeApresOperation; }

    @Override
    public String toString() {
        String signe = (type == OperationType.RETRAIT) ? "-" : "+";
        return String.format("%s  %-8s %s%s  %s  %s",
                date.format(FORMAT_DATE),
                type,
                signe, FORMAT_EURO.format(montant),
                FORMAT_EURO.format(frais),
                FORMAT_EURO.format(soldeApresOperation));
    }
}
