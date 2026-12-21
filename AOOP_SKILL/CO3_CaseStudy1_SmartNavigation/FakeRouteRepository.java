public class FakeRouteRepository implements RouteRepository {

    private String savedRoute;

    @Override
    public void saveRoute(String route) {
        savedRoute = route;
        System.out.println("Fake save: " + route);
    }

    public String getSavedRoute() {
        return savedRoute;
    }
}