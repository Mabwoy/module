package EngDepartment;

public class EngineeringDepartment {
    private String programName;
    private int programID;
    private int duration;
    private String labName;
    private String projectSupervisor;

    public EngineeringDepartment(String programName, int programID, int duration, String labName, String projectSupervisor) {
        this.programName = programName;
        this.programID = programID;
        this.duration = duration;
        this.labName = labName;
        this.projectSupervisor = projectSupervisor;
    }

    public void displayEngineeringDetails() {
        System.out.println("--- ENGINEERING DEPARTMENT ---");
        System.out.println("Program Name: " + programName);
        System.out.println("Program ID: " + programID);
        System.out.println("Duration: " + duration + " years");
        System.out.println("Lab Name: "+" "+ labName);
        System.out.println("Project Supervisor: " +" "+ projectSupervisor);
    }
}

