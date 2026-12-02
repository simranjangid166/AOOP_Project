public final class ResearchCourse extends Course
        implements Registerable, Assessable, PrerequisiteCheckable {

    public ResearchCourse(String code, String name) {
        super(code, name);
    }

    @Override
    public String getCourseType() {
        return "Research Course";
    }

    @Override
    public void registerStudent(String studentId) {
        System.out.println(studentId + " registered for research " + courseName);
    }

    @Override
    public void submitAssessment(String studentId, int marks) {
        System.out.println("Research evaluation submitted by "
                + studentId + ". Marks: " + marks);
    }

    @Override
    public boolean checkPrerequisite(String qualification) {
        boolean eligible = qualification.equalsIgnoreCase("Eligible");
        System.out.println("Research prerequisite: "
                + (eligible ? "Satisfied" : "Not satisfied"));
        return eligible;
    }
}