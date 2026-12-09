package fr.ece.banque.service;

import fr.ece.banque.model.Compte;

import java.util.ArrayList;
import java.util.List;

public class Banque {
    private List<Compte> comptes;

    public Banque() {
        this.comptes = new ArrayList<>();
    }

    public void ajouterCompte(Compte compte) {
        if (compte == null) {
            System.out.println("Ajout refusé : compte nul.");
            return;
        }
        if (rechercherCompte(compte.getNumero()) != null) {
            System.out.println("Ajout refusé : le numéro " + compte.getNumero() + " existe déjà.");
            return;
        }
        comptes.add(compte);
    }

    public Compte rechercherCompte(String numero) {
        for (Compte c : comptes) {
            if (c.getNumero().equals(numero)) {
                return c;
            }
        }
        return null;
    }

    // Bonus : recherche de tous les comptes d'un titulaire (insensible à la casse)
    public List<Compte> rechercherParTitulaire(String nom) {
        List<Compte> resultat = new ArrayList<>();
        if (nom == null || nom.isBlank()) {
            return resultat;
        }
        for (Compte c : comptes) {
            if (c.getTitulaire().toLowerCase().contains(nom.toLowerCase())) {
                resultat.add(c);
            }
        }
        return resultat;
    }

    public void afficherTousLesComptes() {
        for (Compte c : comptes) {
            c.afficherSolde();
        }
    }
}
