package EngDepartment;

public class EngineeringDepartment {
    private String programName;
    private int programID;
    private int duration;

    public EngineeringDepartment(String programName, int programID, int duration) {
        this.programName = programName;
        this.programID = programID;
        this.duration = duration;
    }

    public void displayEngineeringDetails() {
        System.out.println("--- ENGINEERING DEPARTMENT ---");
        System.out.println("Program Name: " + programName);
        System.out.println("Program ID: " + programID);
        System.out.println("Duration: " + duration + " years");
    }
}

