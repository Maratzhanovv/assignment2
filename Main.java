public class Main {
    public static void main(String[] args) {

        Patient p1 = new Patient(1, "Magzhan", 17, "Heart disease");
        Patient p2 = new Patient(2, "Nurai", 17, "Flu");
        Patient p3 = new Patient(3, "Sanzhar", 17, "Allergy");
        Patient p4 = new Patient(4, "Gulsezim", 18, "Simple sick");

        MedicalProfessional d1 = new MedicalProfessional(101, "Dr. Ayaulym",35, "Cardiologist");
        MedicalProfessional d2 = new MedicalProfessional(102, "Dr. Erkenaz", 24, "Nurse");
        MedicalProfessional d3 = new MedicalProfessional(103, "Dr. Marat", 50, "Main Doctor");

        MedicalProfessional m = new MedicalProfessional(104, "Dr. Madi", 44, "Cardio");
        MedicalProfessional n = new MedicalProfessional(104, "Dr. Madi", 44, "Cardio");
        System.out.println(m);
        System.out.println(n.equals(m));
        System.out.println("\n ");
        Hospital h1= new Hospital("City Hospital", "Astana", 2);

        System.out.println("=== Patients ===");
        p1.displayInfo();
        p2.displayInfo();

        System.out.println("\n=== Doctors ===");
        d1.displayInfo();
        d2.displayInfo();
        d3.displayInfo();

        System.out.println("\n=== Hospital ===");
        h1.displayInfo();


        System.out.println("\n=== Comparison ===");
        System.out.println("Hospital capacity:");
        if (h1.getCapacity() > 200) {
            System.out.println("Hospital has large capacity");
        } else {
            System.out.println("Hospital has small capacity");
        }
        System.out.println("\nInformation about patient ages:");
        if (p1.getAge() > p2.getAge()) {
            System.out.println("Peers");
        } else {
            System.out.println("not peers");
        }

    }
}
