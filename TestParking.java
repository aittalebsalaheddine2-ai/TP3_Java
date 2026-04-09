package parking;

public class TestParking {
    public static void main(String[] args) {
        vehicule[] vehicules = new vehicule[4];

        vehicules[0] = new Voiture("A48-48", "TOYOTA", 5);
        vehicules[1] = new Voiture("MOAHED-33", "LAMBORGUINE", 3);
        vehicules[2] = new Moto("39D-2004", "Yamaha", true);
        vehicules[3] = new Camion("SAT-4", "Mercedes", 18.5);

        System.out.println("=== Tous les véhicules ===");
        for (vehicule v : vehicules) {
            v.afficher();
            v.stationner();
            System.out.println("--------------------");
        }

        System.out.println("\n=== Uniquement les voitures ===");
        for (vehicule v : vehicules) {
            if (v instanceof Voiture) {
                v.afficher();
                v.stationner();
                System.out.println("--------------------");
            }
        }

        System.out.println("\n=== Test downcasting ===");
        vehicule x = new Moto("11C22", "Yamaha", true);
        
        if (x instanceof Voiture) {
            Voiture v1 = (Voiture) x;
            System.out.println("Downcasting réussi !");
        } else {
            System.out.println("Downcasting impossible : ce n'est pas une Voiture.");
        }
    }
}