public class NavigationTest {

    public static void main(String[] args) {

        // Fake infrastructure for testing
        FakeGpsAdapter gps = new FakeGpsAdapter();

        FakeRouteRepository repository =
                new FakeRouteRepository();

        FakeNotificationService notifier =
                new FakeNotificationService();

        RouteCalculator calculator =
                new RouteCalculator();

        NavigationService navigation =
                new NavigationService(
                        gps,
                        repository,
                        notifier,
                        calculator
                );

        String result = navigation.navigate();

        String expected =
                "Route calculated from Test Location";

        if (expected.equals(result)) {
            System.out.println("TEST PASSED");
        } else {
            System.out.println("TEST FAILED");
        }

        if (expected.equals(repository.getSavedRoute())) {
            System.out.println("Repository test passed");
        } else {
            System.out.println("Repository test failed");
        }

        if (notifier.getLastMessage() != null) {
            System.out.println("Notification test passed");
        } else {
            System.out.println("Notification test failed");
        }
    }
}