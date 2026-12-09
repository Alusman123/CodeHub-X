interface CourseList {
    void displayCourseAvailable();
}

public class Course implements CourseList {
    public String[] courseName = {"BSIT", "BSCS", "BSAIS", "BSHM", "BSTM", "ACT"};

    public String[] getCourseName() {
        return courseName;
    }

    public void displayCourseAvailable() {
        System.out.println("\nAvailable Courses:");
        for (String course : courseName) {
            System.out.println("- " + course);
        }
    }

    public String selectCourse(String selected) {
        switch (selected.toUpperCase()) {
            case "BSIT":
            case "BSCS":
            case "BSAIS":
            case "BSHM":
            case "BSTM":
            case "ACT":
                System.out.println("You have selected the course: " + selected.toUpperCase());
                return selected.toUpperCase();
            default:
                System.out.println("Invalid course selection: " + selected);
                return null;
        }
    }
}