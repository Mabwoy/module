package Department;

public class FSTDepartment {
    private String courseName;
    private int courseCode;
    private int duration;

    public FSTDepartment(String courseName, int courseCode, int duration) {
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.duration = duration;
    }

    public void displayFSTDetails() {
        System.out.println("--- FST DEPARTMENT ---");
        System.out.println("Course Name: " + courseName);
        System.out.println("Course Code: " + courseCode);
        System.out.println("Duration: " + duration + " years");
    }
}

