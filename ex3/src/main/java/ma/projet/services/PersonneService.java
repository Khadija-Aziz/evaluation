package ma.projet.services;



import ma.projet.beans.Personne;
import ma.projet.services.AbstractFacade;

public class PersonneService extends AbstractFacade<Personne> {

    public PersonneService() {
        super(Personne.class);
    }

}
