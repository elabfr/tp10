public abstract class Oiseau {

    private Couleur[] couleur;
    private Bec formeBec;
    private int longueurAile;

    public Oiseau(Couleur[] couleur, Bec formeBec, int longueurAile) {
        if (couleur == null || couleur.length == 0) {
            throw new IllegalArgumentException("Un oiseau doit avoir au moins une couleur.");
        }
        this.couleur = couleur;
        this.formeBec = formeBec;
        this.longueurAile = longueurAile;
    }

    // Getters
    public Couleur[] getCouleur() {
        return couleur;
    }

    public Bec getFormeBec() {
        return formeBec;
    }

    public int getLongueurAile() {
        return longueurAile;
    }

    // Setter : nouvelle longueur > ancienne
    public void setLongueurAile(int nouvelleLongueur) {
        if (nouvelleLongueur > this.longueurAile) {
            this.longueurAile = nouvelleLongueur;
        }
    }

    // Méthodes abstraites
    public abstract String pondreOeuf();
    public abstract String faireNid();
}
