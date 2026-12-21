public class CouplingCohesionDemo {

    public static void main(String[] args) {

        System.out.println("METHOD-FIELD RELATIONSHIP MATRIX");
        System.out.println("--------------------------------");

        System.out.printf("%-25s %-10s %-12s %-10s %-15s%n",
                "Method", "GPS", "Database",
                "Route", "Notification");

        System.out.printf("%-25s %-10s %-12s %-10s %-15s%n",
                "getGPSLocation()", "X", "-", "-", "-");

        System.out.printf("%-25s %-10s %-12s %-10s %-15s%n",
                "saveLocation()", "-", "X", "-", "-");

        System.out.printf("%-25s %-10s %-12s %-10s %-15s%n",
                "calculateRoute()", "-", "-", "X", "-");

        System.out.printf("%-25s %-10s %-12s %-10s %-15s%n",
                "sendNotification()", "-", "-", "-", "X");

        System.out.println();
        System.out.println("Observation:");
        System.out.println("Each method has a separate responsibility.");
        System.out.println("The original NavigationManager has low cohesion.");
        System.out.println("Separate classes improve cohesion and reduce coupling.");
    }
}