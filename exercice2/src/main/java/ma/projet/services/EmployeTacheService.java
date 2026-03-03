package ma.projet.services;


import ma.projet.classes.EmployeTache;
import ma.projet.util.HibernateUtil;
import org.hibernate.HibernateException;
import org.hibernate.Session;

import javax.transaction.Transaction;
import java.util.List;

public class EmployeTacheService extends AbstractFacade<EmployeTache> {

    public EmployeTacheService() {
        super(EmployeTache.class);
    }

    public List<EmployeTache> findRealiseesByProjet(int projetId) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<EmployeTache> list =
                session.getNamedQuery("EmployeTache.findRealiseesByProjet")
                        .setParameter("pid", projetId)
                        .list();

        session.close();
        return list;
    }
}
