import java.util.ArrayList;
import java.util.List;

public class CourseRegistrationTest {

    public static void testRegistration(Registerable course, String studentId) {
        course.registerStudent(studentId);
    }

    public static void testAssessment(Assessable course,
                                      String studentId, int marks) {
        course.submitAssessment(studentId, marks);
    }

    public static void testPrerequisite(PrerequisiteCheckable course,
                                        String qualification) {
        course.checkPrerequisite(qualification);
    }

    public static void main(String[] args) {

        RegularCourse regular =
                new RegularCourse("C101", "Java Programming");

        LabCourse lab =
                new LabCourse("C102", "Java Laboratory");

        ElectiveCourse elective =
                new ElectiveCourse("C103", "Artificial Intelligence");

        ResearchCourse research =
                new ResearchCourse("C104", "Machine Learning Research");

        System.out.println("UNIVERSITY COURSE REGISTRATION SYSTEM");
        System.out.println("--------------------------------------");

        List<Course> courses = new ArrayList<>();

        courses.add(regular);
        courses.add(lab);
        courses.add(elective);
        courses.add(research);

        System.out.println("\nCOURSE DETAILS:");

        for (Course course : courses) {
            course.displayInfo();
            System.out.println();
        }

        System.out.println("REGISTRATION TEST:");
        testRegistration(regular, "ST101");
        testRegistration(lab, "ST102");
        testRegistration(elective, "ST103");
        testRegistration(research, "ST104");

        System.out.println("\nASSESSMENT TEST:");
        testAssessment(regular, "ST101", 85);
        testAssessment(lab, "ST102", 90);
        testAssessment(research, "ST104", 95);

        System.out.println("\nPREREQUISITE TEST:");
        testPrerequisite(elective, "Eligible");
        testPrerequisite(research, "Not Eligible");

        System.out.println("\nAll course registration tests completed.");
    }
}