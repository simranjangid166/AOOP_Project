public class LawOfDemeterDemo {

    static class GPS {
        public String getLocation() {
            return "Hyderabad";
        }
    }

    static class DeliveryVehicle {
        private final GPS gps = new GPS();

        public GPS getGPS() {
            return gps;
        }

        public String getCurrentLocation() {
            return gps.getLocation();
        }
    }

    static class Delivery {
        private final DeliveryVehicle vehicle =
                new DeliveryVehicle();

        public DeliveryVehicle getVehicle() {
            return vehicle;
        }

        public String getDeliveryLocation() {
            return vehicle.getCurrentLocation();
        }
    }

    static class BadNavigationManager {

        public void displayLocation(Delivery delivery) {

            // Long object chain: violates Law of Demeter
            String location = delivery
                    .getVehicle()
                    .getGPS()
                    .getLocation();

            System.out.println("Bad design location: " + location);
        }
    }

    static class GoodNavigationManager {

        public void displayLocation(Delivery delivery) {

            // Communicates through immediate collaborator
            String location = delivery.getDeliveryLocation();

            System.out.println("Improved design location: " + location);
        }
    }

    public static void main(String[] args) {

        Delivery delivery = new Delivery();

        BadNavigationManager bad =
                new BadNavigationManager();

        GoodNavigationManager good =
                new GoodNavigationManager();

        bad.displayLocation(delivery);
        good.displayLocation(delivery);
    }
}