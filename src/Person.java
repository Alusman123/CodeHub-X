interface Displayable {
    void displayInfo();
}

public abstract class Person implements Displayable {

    protected String fname;
    protected String lname;
    protected int age;

    public Person(String fname, String lname, int age) {
        this.fname = fname;
        this.lname = lname;
        this.age = age;
    }

    public String getFullName() {
        return fname + " " + lname;
    }

    public int getAge() {
        return age;
    }

    public void setFname(String fname) {
        this.fname = fname;
    }

    public void setLname(String lname) {
        this.lname = lname;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public abstract String getRole();
}