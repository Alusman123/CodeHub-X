public class Admin extends Person {

    private String department;
    private String username;
    private String password;

    public Admin(String fname, String lname, int age, String department, String username, String password) {
        super(fname, lname, age);
        this.department = department;
        this.username = username;
        this.password = password;
    }

    public String getDepartment() {
        return department;
    }

    public String getUsername() {
        return username;
    }

    public boolean checkPassword(String inputPassword) {
        return this.password.equals(inputPassword);
    }

    @Override
    public String getRole() {
        return "Administrator";
    }

    @Override
    public void displayInfo() {
        System.out.println("Role: " + getRole() +
                "\nName: " + getFullName() +
                "\nAge: " + getAge() +
                "\nUsername: " + username +
                "\nDepartment: " + department + "\n");
    }
}