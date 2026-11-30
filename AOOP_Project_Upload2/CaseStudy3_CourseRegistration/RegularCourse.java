public final class RegularCourse extends Course
        implements Registerable, Assessable {

    public RegularCourse(String code, String name) {
        super(code, name);
    }

    @Override
    public String getCourseType() {
        return "Regular Course";
    }

    @Override
    public void registerStudent(String studentId) {
        System.out.println(studentId + " registered for " + courseName);
    }

    @Override
    public void submitAssessment(String studentId, int marks) {
        System.out.println("Regular assessment submitted by "
                + studentId + ". Marks: " + marks);
    }
}