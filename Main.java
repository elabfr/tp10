public class Main {

    public static void main(String[] args) {

        // Test exception : oiseau sans couleur
        try {
            Couleur[] vide = {};
            Oiseau o = new Cigogne(Bec.cisaille, 80, vide);
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur capturée : " + e.getMessage());
        }

        // Cigogne
        Oiseau cig = new Cigogne(Bec.cisaille, 120);
        System.out.println(cig.faireNid());

        // Pingouin
        Oiseau ping = new Pingouin(Bec.crochet, 30);
        System.out.println(ping.faireNid());

        // Canari
        Canari ca = new Canari(Bec.spatule, 15, new Couleur[]{Couleur.jaune});
        System.out.println(ca.siffler());
        System.out.println(ca.voler());
    }
}
