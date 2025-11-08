package Department;

public class FSTDepartment {
    private String courseName;
    private int courseCode;
    private String lecturername;
    private int duration;

    public FSTDepartment(String courseName, int courseCode, int duration, String lecturername) {
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.lecturername = lecturername;
        this.duration = duration;
    }

    public void displayFSTDetails() {
        System.out.println("--- FST DEPARTMENT ---");
        System.out.println("Course Name: " +" "+ courseName);
        System.out.println("Course Code: " +" "+ courseCode);
        System.out.println("Lectruer Name: " +" "+ lecturername);
        System.out.println("Duration: " + duration + " years");
    }
}

