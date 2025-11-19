public class Canari extends Oiseau implements Volant, Siffleur {

    private final double surfaceCage;   // en m²
    private final int nbOiseaux;        // nombre total d'oiseaux

    // Constructeur complet à 5 paramètres
    public Canari(Bec formeBec, int tailleAile, Couleur[] couleurs,
                  double surface, int nbOiseaux) {
        super(couleurs, formeBec, tailleAile);
        this.surfaceCage = surface;
        this.nbOiseaux = nbOiseaux;
    }

    // Constructeur à 3 paramètres
    public Canari(Bec formeBec, int tailleAile, Couleur[] couleurs) {
        super(couleurs, formeBec, tailleAile);
        this.surfaceCage = 1.0;   // surface minimale
        this.nbOiseaux = 2;       // vit en couple
    }

    @Override
    public String pondreOeuf() {
        return "un canari pond un œuf";
    }

    @Override
    public String faireNid() {
        return "un canari construit un petit nid";
    }

    @Override
    public String voler() {
        return "le canari vole dans sa cage";
    }

    @Override
    public String siffler() {
        return "le canari siffle joyeusement";
    }
}
