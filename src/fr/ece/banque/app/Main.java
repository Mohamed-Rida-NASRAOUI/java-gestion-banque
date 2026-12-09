package fr.ece.banque.app;

import fr.ece.banque.model.Compte;
import fr.ece.banque.model.CompteCourant;
import fr.ece.banque.model.CompteEpargne;
import fr.ece.banque.service.Banque;

import java.text.NumberFormat;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        // Expérimentation (à décommenter pour voir l'erreur du compilateur) :
        // Compte c = new Compte("X", "Y", 0);   // 'Compte' is abstract; cannot be instantiated

        // 1. Banque
        Banque banque = new Banque();

        // 2-4. Création des comptes (compteur affiché après chaque création)
        CompteCourant cc1 = new CompteCourant("CC001", "DUPONT Alice", 500, 100);
        System.out.println("Nombre de comptes : " + Compte.getNombreComptes());
        CompteCourant cc2 = new CompteCourant("CC002", "MARTIN Paul", 300, 50);
        System.out.println("Nombre de comptes : " + Compte.getNombreComptes());
        CompteEpargne ce1 = new CompteEpargne("CE001", "DURAND Sophie", 1000, 2.5);
        System.out.println("Nombre de comptes : " + Compte.getNombreComptes());

        // 5. Ajout à la banque
        banque.ajouterCompte(cc1);
        banque.ajouterCompte(cc2);
        banque.ajouterCompte(ce1);

        // 6. CC001
        cc1.deposer(200);
        cc1.retirer(100);

        // 7. CC002 : retrait de 400 € refusé
        cc2.retirer(400);

        // 8. CE001
        ce1.deposer(250);
        ce1.retirer(100);

        // 9. Nombre de comptes, soldes, extraits
        System.out.println();
        System.out.println("Nombre total de comptes : " + Compte.getNombreComptes());
        banque.afficherTousLesComptes();
        cc1.afficherExtrait();
        cc2.afficherExtrait();
        ce1.afficherExtrait();

        // 10. Intérêts annuels théoriques de CE001
        System.out.println();
        System.out.println("Intérêts annuels théoriques de CE001 : "
                + NumberFormat.getCurrencyInstance(Locale.FRANCE).format(ce1.calculerInterets()));

        // ===== Bonus =====
        System.out.println();
        System.out.println("===== BONUS =====");

        // Versement des intérêts (opération INTERETS dans l'extrait)
        ce1.verserInterets();
        ce1.afficherExtrait();

        // Numéro en double refusé
        System.out.println();
        banque.ajouterCompte(cc1);

        // Recherche par titulaire
        System.out.println("Comptes dont le titulaire contient \"dupont\" :");
        for (Compte c : banque.rechercherParTitulaire("dupont")) {
            c.afficherSolde();
        }

        // Numéro généré automatiquement
        String numero = Compte.genererNumero("CC");
        CompteCourant cc3 = new CompteCourant(numero, "DUPONT Alice", 50, 0);
        banque.ajouterCompte(cc3);
        System.out.println("Nouveau compte créé avec le numéro généré : " + numero);
        System.out.println("Comptes de DUPONT après création :");
        for (Compte c : banque.rechercherParTitulaire("DUPONT")) {
            c.afficherSolde();
        }
    }
}
