public class NavigationService {

    private final LocationProvider locationProvider;
    private final RouteRepository routeRepository;
    private final NotificationService notificationService;
    private final RouteCalculator routeCalculator;

    public NavigationService(
            LocationProvider locationProvider,
            RouteRepository routeRepository,
            NotificationService notificationService,
            RouteCalculator routeCalculator) {

        this.locationProvider = locationProvider;
        this.routeRepository = routeRepository;
        this.notificationService = notificationService;
        this.routeCalculator = routeCalculator;
    }

    public String navigate() {

        String location = locationProvider.getCurrentLocation();

        String route = routeCalculator.calculateRoute(location);

        routeRepository.saveRoute(route);

        notificationService.sendNotification(
                "Delivery route is ready: " + route
        );

        System.out.println(route);

        return route;
    }
}