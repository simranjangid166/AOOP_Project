public abstract sealed class Course
        permits RegularCourse, LabCourse, ElectiveCourse, ResearchCourse {

    protected String courseCode;
    protected String courseName;

    public Course(String courseCode, String courseName) {
        this.courseCode = courseCode;
        this.courseName = courseName;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public abstract String getCourseType();

    public void displayInfo() {
        System.out.println("Code: " + courseCode);
        System.out.println("Name: " + courseName);
        System.out.println("Type: " + getCourseType());
    }
}