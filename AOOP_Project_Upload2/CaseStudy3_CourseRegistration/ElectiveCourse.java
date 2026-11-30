public final class ElectiveCourse extends Course
        implements Registerable, PrerequisiteCheckable {

    public ElectiveCourse(String code, String name) {
        super(code, name);
    }

    @Override
    public String getCourseType() {
        return "Elective Course";
    }

    @Override
    public void registerStudent(String studentId) {
        System.out.println(studentId + " registered for elective " + courseName);
    }

    @Override
    public boolean checkPrerequisite(String qualification) {
        boolean eligible = qualification.equalsIgnoreCase("Eligible");
        System.out.println("Elective prerequisite: "
                + (eligible ? "Satisfied" : "Not satisfied"));
        return eligible;
    }
}