public final class LabCourse extends Course
        implements Registerable, Assessable {

    public LabCourse(String code, String name) {
        super(code, name);
    }

    @Override
    public String getCourseType() {
        return "Laboratory Course";
    }

    @Override
    public void registerStudent(String studentId) {
        System.out.println(studentId + " registered for lab " + courseName);
    }

    @Override
    public void submitAssessment(String studentId, int marks) {
        System.out.println("Lab practical assessment submitted by "
                + studentId + ". Marks: " + marks);
    }
}