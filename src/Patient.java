public class Patient {
    private int id;             // patient's ID
    private String name;        // patient's full name
    private int birthYear;      // patient's year of birth (CE)
    private double height;      // patient's height in centimeters
    private double weight;      // patient's weight in kilograms
    private String bloodGroup;  // patient's blood group
    private String phoneNumber; // patient's phone number

    public Patient(int id, String name, int birthYear, double height, double weight, String bloodGroup, String phoneNumber) {
        // TODO: Initialize fields with validation
        // Consider: What makes a valid birthYear? What are valid ranges for height and weight?
        this.id = (id > 0) ? id : 1;
        this.name = name;
        this.birthYear = (birthYear >= 1900 && birthYear <= 2026) ? birthYear : 2000;
        this.height = (height >= 30 && height <= 300) ? height : 150.0;
        this.weight = (weight >= 0.5 && weight <= 500) ? weight : 50.0;
        this.bloodGroup = bloodGroup;
        this.phoneNumber = phoneNumber;
    }

    // TODO: Implement getters for other fields
    public int getId() {
        return this.id;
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
    public String getBloodGroup() {
        return bloodGroup;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }

    public int getAge(int currentYear) {
        // TODO: Validate that currentYear is NOT less than birthYear.
        // If valid, calculate and return the age.
        // If invalid, return -1 (do not use System.out.println).

        if (currentYear >= this.birthYear){
            return currentYear - this.birthYear;
        }
        else {
            System.out.println("Invalid current year!");
            return -1;
        }
    }

    public double getBMI(){
        // Calculate BMI from weight and height
        return this.weight / ((this.height / 100)*(this.height / 100)); // formula: BMI = weight (in kg) / (height (in m))^2
    }

    public String getDetails(int currentYear) {
        return  "Patient ID: " + id + "\n" +
                "Patient Name: " + name + "\n" +
                "Patient Age: " + getAge(currentYear) + "\n" +
                "Patient Height (cm): " + height + "\n" +
                "Patient Weight (kg): " + weight + "\n" +
                "Patient Blood Group: " + bloodGroup + "\n" +
                "Patient Phone Number: " + phoneNumber;
    }
}