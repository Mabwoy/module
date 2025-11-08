package ITDepartment;

public class FSTDepartment {
    private String courseName;
    private int courseCode;
    private String lecturername;
    private int duration;
    private int numberofstudents;

    public FSTDepartment(String courseName, int courseCode, int duration, String lecturername, int numberofstudents) {
        this.courseName = courseName;
        this.courseCode = courseCode;
        this.lecturername = lecturername;
        this.duration = duration;
        this.numberofstudents = numberofstudents;
    }

    public void displayFSTDetails() {
        System.out.println("--- FST DEPARTMENT ---");
        System.out.println("Course Name: " +" "+ courseName);
        System.out.println("Course Code: " +" "+ courseCode);
        System.out.println("Lectruer Name: " +" "+ lecturername);
        System.out.println("Duration: " + duration + " years");
        System.out.println("Number of Stduent: "+" "+numberofstudents);
    }
}

