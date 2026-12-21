public class NavigationDemo {

    public static void main(String[] args) {

        // Composition Root: create and connect dependencies
        LocationProvider gps = new GpsAdapter();

        RouteRepository database =
                new DatabaseRouteAdapter();

        NotificationService notifier =
                new EmailNotificationAdapter();

        RouteCalculator calculator =
                new RouteCalculator();

        NavigationService navigation =
                new NavigationService(
                        gps,
                        database,
                        notifier,
                        calculator
                );

        navigation.navigate();
    }
}