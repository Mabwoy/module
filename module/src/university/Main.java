package university;

import ITDepartment.FSTDepartment;
import EngDepartment.EngineeringDepartment;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- UNIVERSITY MANAGEMENT SYSTEM ---\n");

        FSTDepartment fst = new FSTDepartment("Information Technology", 1010, 3, "Nciolas Nickson", 129);
        fst.displayFSTDetails();

        System.out.println();

        EngineeringDepartment eng = new EngineeringDepartment("Civil Engineering", 2201, 4, "Structural Engineering Lab", "Kanson Wasana");
        eng.displayEngineeringDetails();

        System.out.println("\n=== END OF DEPARTMENT REPORT ===");
    }
}
