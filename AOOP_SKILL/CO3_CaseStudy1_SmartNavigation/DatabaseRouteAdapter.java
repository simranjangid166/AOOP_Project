public class DatabaseRouteAdapter implements RouteRepository {

    @Override
    public void saveRoute(String route) {
        System.out.println("Saved in database: " + route);
    }
}