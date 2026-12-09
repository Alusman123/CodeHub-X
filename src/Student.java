import java.util.Random;

public class Student extends Person {

    private String studentID;
    private String course;
    private String section;

    public Student(String fname, String lname, int age, String course, String section) {
        super(fname, lname, age);
        this.studentID = generateStudentID();
        this.course = course;
        this.section = section;
    }

    public String getStudentID() {
        return studentID;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getSection() {
        return section;
    }

    public void setSection(String section) {
        this.section = section;
    }

    private String generateStudentID() {
        String prefix = "02000";
        Random random = new Random();
        int randomPart = random.nextInt(900000) + 100000;
        return prefix + String.format("%06d", randomPart);
    }

    public String getRole() {
        return "Student";
    }

    public void displayInfo() {
        System.out.println("Role: " + getRole() +
                "\nName: " + getFullName() +
                "\nAge: " + getAge() +
                "\nStudent ID: " + studentID +
                "\nCourse: " + course +
                "\nSection: " + section + "\n");
    }
}