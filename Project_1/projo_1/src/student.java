public class student {
    String name;
    int admissionNumber;

    student(String name, int admissionNumber) {
        this.name = name;
        this.admissionNumber = admissionNumber;
    }

    void getDetails() {
        System.out.println("Name: " + name);
        System.out.println("Admission Number: " + admissionNumber);
    }

}
