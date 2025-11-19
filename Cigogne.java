public class Cigogne extends Oiseau implements Volant {

    // Constructeur principal
    public Cigogne(Bec formeBec, int longueurAile, Couleur[] couleurs) {
        super(couleurs, formeBec, longueurAile);
    }

    // Constructeur avec couleurs par défaut
    public Cigogne(Bec formeBec, int longueurAile) {
        super(new Couleur[]{Couleur.blanc, Couleur.noir}, formeBec, longueurAile);
    }

    @Override
    public String pondreOeuf() {
        return "une cigogne pond un œuf";
    }

    @Override
    public String faireNid() {
        return "une cigogne fait son nid sur un clocher";
    }

    @Override
    public String voler() {
        return "la cigogne vole haut dans le ciel";
    }
}
