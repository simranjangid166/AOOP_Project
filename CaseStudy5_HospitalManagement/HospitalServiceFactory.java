public class HospitalServiceFactory {
    public static DiagnosticService getService(String type) {
        if (type.equalsIgnoreCase("lab")) {
            return new LabService();
        } else if (type.equalsIgnoreCase("radiology")) {
            return new RadiologyService();
        }

        throw new IllegalArgumentException("Invalid service type.");
    }
}