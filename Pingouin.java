public class Pingouin extends Oiseau {

    public Pingouin(Bec formeBec, int longueurAile, Couleur[] couleurs) {
        super(couleurs, formeBec, longueurAile);
    }

    // Couleurs par défaut
    public Pingouin(Bec formeBec, int longueurAile) {
        super(new Couleur[]{Couleur.noir, Couleur.blanc}, formeBec, longueurAile);
    }

    @Override
    public String pondreOeuf() {
        return "un pingouin pond un œuf";
    }

    @Override
    public String faireNid() {
        return "un pingouin construit son nid sur la banquise";
    }
}
