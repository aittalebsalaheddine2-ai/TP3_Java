package parking;


public class Voiture extends vehicule {
    private int nbPortes;

    public Voiture(String matricule, String marque, int nbPortes) {
        super(matricule, marque);
        this.nbPortes = nbPortes;
    }

    @Override
    public void stationner() {
        System.out.println("La voiture se gare dans une place standard.");
    }

    @Override
    public void afficher() {
        super.afficher();
        System.out.println("Nombre de portes : " + nbPortes);
    }
}