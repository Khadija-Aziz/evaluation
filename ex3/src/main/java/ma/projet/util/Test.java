package ma.projet.util;

import ma.projet.beans.Femme;
import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.services.FemmeService;
import ma.projet.services.HommeService;
import ma.projet.services.MariageService;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class Test {

    public static void main(String[] args) throws Exception {

        FemmeService fs = new FemmeService();
        HommeService hs = new HommeService();
        MariageService ms = new MariageService();

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");


        //  Création des femmes (10 femmes)

        Femme f1 = new Femme("SALIMA", "RAMI", "0611111111", "Casablanca", sdf.parse("12/05/1985"));
        Femme f2 = new Femme("AMAL", "ALI", "0622222222", "Rabat", sdf.parse("18/03/1988"));
        Femme f3 = new Femme("WAFA", "ALAOUI", "0633333333", "Marrakech", sdf.parse("22/07/1990"));
        Femme f4 = new Femme("KARIMA", "ALAMI", "0644444444", "Fes", sdf.parse("01/01/1980"));
        Femme f5 = new Femme("SARA", "IDRISSI", "0655555555", "Tanger", sdf.parse("15/09/1992"));
        Femme f6 = new Femme("NADIA", "TAHIRI", "0666666666", "Agadir", sdf.parse("10/10/1987"));
        Femme f7 = new Femme("IMANE", "EL KHALFI", "0677777777", "Oujda", sdf.parse("05/02/1991"));
        Femme f8 = new Femme("HIND", "BENALI", "0688888888", "Kenitra", sdf.parse("17/11/1989"));
        Femme f9 = new Femme("FATIMA", "ZAHRA", "0699999999", "Tetouan", sdf.parse("30/06/1986"));
        Femme f10 = new Femme("ASMA", "ERRAJI", "0600000000", "Safi", sdf.parse("25/12/1993"));

        fs.create(f1); fs.create(f2); fs.create(f3); fs.create(f4); fs.create(f5);
        fs.create(f6); fs.create(f7); fs.create(f8); fs.create(f9); fs.create(f10);


        //  Création des hommes (5 hommes)

        Homme h1 = new Homme("SAFI", "SAID", "0701111111", "Casablanca", sdf.parse("01/01/1975"));
        Homme h2 = new Homme("YASSINE", "KARIM", "0702222222", "Rabat", sdf.parse("12/04/1980"));
        Homme h3 = new Homme("HAMZA", "EL AMRANI", "0703333333", "Fes", sdf.parse("03/08/1978"));
        Homme h4 = new Homme("ADIL", "BOUKILI", "0704444444", "Marrakech", sdf.parse("19/02/1982"));
        Homme h5 = new Homme("OMAR", "BELHASSAN", "0705555555", "Tanger", sdf.parse("25/09/1979"));

        hs.create(h1); hs.create(h2); hs.create(h3); hs.create(h4); hs.create(h5);


        //  Création des mariages pour SAFI SAID

        // Mariages en cours
        ms.create(new Mariage(sdf.parse("03/09/1990"), null, 4, h1, f1));
        ms.create(new Mariage(sdf.parse("03/09/1995"), null, 2, h1, f2));
        ms.create(new Mariage(sdf.parse("04/11/2000"), null, 3, h1, f3));

        // Mariage échoué
        ms.create(new Mariage(sdf.parse("03/09/1989"), sdf.parse("03/09/1990"), 0, h1, f4));


        //  Afficher la liste des femmes

        System.out.println("\n===== LISTE DES FEMMES =====");
        fs.findAll().forEach(System.out::println);


        //  Femme la plus âgée

        System.out.println("\n===== FEMME LA PLUS ÂGÉE =====");
        System.out.println(fs.femmePlusAgee());


        //  Épouses entre deux dates pour SAFI SAID

        System.out.println("\n===== ÉPOUSES ENTRE 1988 ET 2001 =====");
        hs.findEpousesBetweenDates(
                h1.getId(),
                sdf.parse("01/01/1988"),
                sdf.parse("01/01/2001")
        ).forEach(System.out::println);


        // 7️⃣ Nombre d’enfants (requête native nommée)

        System.out.println("\n===== NOMBRE D'ENFANTS DE SALIMA RAMI =====");
        System.out.println(
                fs.countEnfantsBetweenDates(
                        f1.getId(),
                        sdf.parse("01/01/1988"),
                        sdf.parse("01/01/2025")
                )
        );


        //Femmes mariées au moins deux fois

        System.out.println("\n FEMMES MARIÉES AU MOINS 2 FOIS ");
        fs.femmesMarieesDeuxFois().forEach(System.out::println);


        // 9⃣ Hommes mariés à 4 femmes

        System.out.println("\n HOMMES MARIÉS À 4 FEMMES ");
        System.out.println(
                fs.hommesAvecQuatreFemmes(
                        sdf.parse("01/01/1988"),
                        sdf.parse("01/01/2025")
                )
        );


        //  Détails complets des mariages

        System.out.println("\n===== DÉTAILS DES MARIAGES DE SAFI SAID =====");
        afficherMariagesComplet(h1.getId(), ms, sdf);
    }

    // Méthode pour afficher les mariages en cours et échoués
    private static void afficherMariagesComplet(int hommeId, MariageService ms, SimpleDateFormat sdf) {
        List<Mariage> mariages = ms.findByHomme(hommeId);

        System.out.println("Nom : SAFI SAID");

        // Mariages en cours
        System.out.println("Mariages En Cours :");
        int i = 1;
        for (Mariage m : mariages) {
            if (m.getDateFin() == null) {
                System.out.printf("%d. Femme : %-12s %-12s Date Début : %s    Nbr Enfants : %d%n",
                        i++, m.getFemme().getNom(), m.getFemme().getPrenom(),
                        sdf.format(m.getDateDebut()), m.getNbrEnfant());
            }
        }

        // Mariages échoués
        System.out.println("\nMariages échoués :");
        i = 1;
        for (Mariage m : mariages) {
            if (m.getDateFin() != null) {
                System.out.printf("%d. Femme : %-12s %-12s Date Début : %s    Date Fin : %s    Nbr Enfants : %d%n",
                        i++, m.getFemme().getNom(), m.getFemme().getPrenom(),
                        sdf.format(m.getDateDebut()), sdf.format(m.getDateFin()), m.getNbrEnfant());
            }
        }
    }
}