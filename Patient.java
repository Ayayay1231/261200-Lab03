//680610762 Nitittorn Sansri

public class Patient {
    private int id;
    private String name;
    private int birthYear;
    private double height;
    private double weight;
    int currentY = 2026;

    private String bloodGroup;
    private String phoneNumber;


    public Patient(int id,String name, int birthYear,double height, double weight, String  bloodGroup ,String phoneNumber){
    this.id = id ;
    this.name = name ;
    if(birthYear < 1900 || birthYear >currentY){    // assume that default birthyear is 2026
        this.birthYear= currentY;
    }else {
        this.birthYear = birthYear ;
    }
    if (height < 300 && height > 30){               // Ppl height range 30-300 cm
        this.height = height;
    }else{
        this.height = 165 ;                          // Average ppl height
    }
    if (weight > 0.5 && weight < 500){                  //ppl weight range 0.5-500 kg
        this.weight = weight;

    }else {
        this.weight = 45 ;                              // Average ppl weight
    }
    if (bloodGroup.equals("A") || bloodGroup.equals("B") || bloodGroup.equals("O") || bloodGroup.equals("AB")) {
        this.bloodGroup = bloodGroup;
    }else {
        this.bloodGroup = "Unknown" ;
    }
    if(phoneNumber != null && phoneNumber.trim().isEmpty())
    this.phoneNumber = phoneNumber;

    else
        this.phoneNumber = "Unknown";


    }


    public Patient(){
        this(99, "Unknown",2000,150,54,"A","676767676767");
    }

    public int getID(){
    return this.id ;
    }
    public String getName(){
        return this.name;
    }
    public int getBirthYear(){
        return this.birthYear;
    }
    public double getHeight(){
        return this.height;
    }
    public double getWeight(){
        return this.weight;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public int getAge(int currentYear) {
        // TODO: Validate that currentYear is NOT less than publicationYear.
       // int age ;
        if (currentYear >= currentY){                           // assumption is that the system is used after 2026
            return currentYear - this.birthYear ;
        }else {
            return  -1 ;                                        // neg 1 is our flag
        }
        // If valid, calculate and return the age.
        // If invalid, return -1 (do not use System.out.println).
    }

    public String getDetails(int currentYear) {
        return "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight;
    }

    public double  getBMI(){
        double heightIn = ((this.height)*(this.height)*0.0001);
    return this.weight/heightIn    ;

    }
}

