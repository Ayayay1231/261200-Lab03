public class Main {

    public static void main(String[] args){

        int currentYear = 2026;
        Patient Yu = new Patient(67,"Yu",2006,150.67,100.5,"AB", "087126531");
    System.out.println(Yu.getDetails(currentYear));


        Patient patient = new Patient(1001, "John Doe", 1978, 175.5, 78.0, "A", "123-456-7890");
        System.out.printf("Patient BMI: %.2f%n", patient.getBMI());




    /*    // Test valid patient
        Patient validPt = new Patient(1001, "John Doe", 1978, 175.5, 78.0);
        System.out.println(validPt.getDetails(currentYear));

        // Test invalid patient
        Patient invalidPt = new Patient(1002, "Joe Dohn", 1990, -160.0, -65.0);
        System.out.println(invalidPt.getDetails(currentYear));

        // Test invalid currentYear
        currentYear = 1026;
        System.out.println(validPt.getDetails(currentYear));
*/
    }


}