package org.example.services;

import org.example.entities.*;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Date;
import java.util.List;

public class ProduitService extends AbstractFacade<Produit> {

    public ProduitService() {
        super(Produit.class);
    }

    //  Produits par catégorie
    public List<Produit> findByCategorie(Categorie categorie) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Produit> list = session
                .createNamedQuery("Produit.findByCategory", Produit.class)
                .setParameter("categorie", categorie)
                .getResultList();
        session.close();
        return list;
    }

    //  Produits commandés entre deux dates
    public List<Produit> findBetweenDates(Date d1, Date d2) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Produit> list = session
                .createNamedQuery("Produit.findBetweenDates", Produit.class)
                .setParameter("d1", d1)
                .setParameter("d2", d2)
                .getResultList();
        session.close();
        return list;
    }

    //  Produits d'une commande donnée (affichage format demandé)
    public void afficherProduitsCommande(Commande commande) {

        System.out.println("Commande : " + commande.getId()
                + "     Date : " + commande.getDate());

        System.out.println("Liste des produits :");
        System.out.println("Référence   Prix    Quantité");

        for (LigneCommandeProduit l : commande.getLignes()) {
            System.out.println(
                    l.getProduit().getReference() + "     " +
                            l.getProduit().getPrix() + " DH     " +
                            l.getQuantite()
            );
        }
    }


    //  Produits prix > 100 DH
    public List<Produit> findPrixSuperieur(double prix) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Produit> produits = session
                .createNamedQuery("Produit.findByPrix", Produit.class)
                .setParameter("prix", prix)
                .getResultList();

        session.close();
        return produits;
    }

}
