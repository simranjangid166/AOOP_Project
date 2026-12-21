public class FakeGpsAdapter implements LocationProvider {

    @Override
    public String getCurrentLocation() {
        return "Test Location";
    }
}