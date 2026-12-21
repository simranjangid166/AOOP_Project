public class BlastRadiusAnalyzer {

    public static void main(String[] args) {

        int affectedClasses = 5;
        int dependencyDepth = 3;
        int dependentModules = 4;
        int modificationEffort = 12;

        // Illustrative scoring formula
        double blastRadius =
                affectedClasses
                + dependencyDepth
                + dependentModules
                + (modificationEffort / 4.0);

        System.out.println("CHANGE BLAST RADIUS ANALYSIS");
        System.out.println("Affected classes: " + affectedClasses);
        System.out.println("Dependency depth: " + dependencyDepth);
        System.out.println("Dependent modules: " + dependentModules);
        System.out.println("Modification effort: "
                + modificationEffort + " hours");

        System.out.println("Blast radius score: " + blastRadius);
    }
}