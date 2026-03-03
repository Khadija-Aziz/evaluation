package org.example;

import org.example.entities.*;
import org.example.services.*;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class App{

    public static void main(String[] args) throws Exception {

        CategorieService cs = new CategorieService();
        ProduitService ps = new ProduitService();
        CommandeService cms = new CommandeService();
        LigneCommandeProduitService ls = new LigneCommandeProduitService();

        //  Création Catégorie
        Categorie c1 = new Categorie("EL", "Electronique");
        cs.create(c1);

        //  Création Produits
        Produit p1 = new Produit("ES12", 120, c1);
        Produit p2 = new Produit("ZR85", 100, c1);
        Produit p3 = new Produit("EE85", 200, c1);

        ps.create(p1);
        ps.create(p2);
        ps.create(p3);

        //  Création Commande (14 Mars 2013)
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        Date dateCommande = sdf.parse("14/03/2013");

        Commande cmd = new Commande(dateCommande);
        cms.create(cmd);


        cmd = cms.findAll().get(0);

        //  Lignes de commande
        LigneCommandeProduit l1 = new LigneCommandeProduit(7, p1, cmd);
        LigneCommandeProduit l2 = new LigneCommandeProduit(14, p2, cmd);
        LigneCommandeProduit l3 = new LigneCommandeProduit(5, p3, cmd);

        ls.create(l1);
        ls.create(l2);
        ls.create(l3);

        // Recharger la commande avec ses lignes
        cmd = cms.findById(cmd.getId());

        //  Affichage format demandé
        ps.afficherProduitsCommande(cmd);


        //  Test produits prix > 100 DH


        System.out.println("\nProduits dont le prix est supérieur à 100 DH :");

        List<Produit> produits = ps.findPrixSuperieur(100);

        for (Produit p : produits) {
            System.out.println(p.getReference() + " - " + p.getPrix() + " DH");
        }
    }
}
