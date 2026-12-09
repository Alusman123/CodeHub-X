import java.util.*;

interface Menu {
    void displayMenu();
}

interface ListStudents {
    void displayListStudents();
}

interface EditStudent {
    void editStudent();
}

class Display implements Menu, ListStudents, EditStudent {

    private ArrayList<Student> studentList = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);
    private static final int MAX_PER_SECTION = 6;

    // Admin credentials for the system
    private Admin systemAdmin = new Admin("System", "Admin", 30, "IT Department", "admin", "adminsti26");
    private Admin loggedInAdmin = null;

    //check if an admin is logged in
    public boolean isAdminLoggedIn() {
        return loggedInAdmin != null;
    }

    // Logout Admin
    public void logoutAdmin() {
        if (loggedInAdmin != null) {
            System.out.println("Logged out of Admin account (" + loggedInAdmin.getUsername() + ").");
            loggedInAdmin = null;
        }
    }

    // 1. Regular User Menu
    public void displayMainMenu() {
        System.out.println("\n=== STUDENT MANAGEMENT SYSTEM ===" +
            "\n1. Register Student" +
            "\n2. View Students" +
            "\n3. Admin Login" +
            "\n4. Exit");
    }

    // 2. Admin Menu
    @Override
    public void displayMenu() {
        System.out.println("\n=== ADMIN MENU ===" +
            "\n1. Register Student" +
            "\n2. Edit / Delete Student" +
            "\n3. View Students (Grouped by Course)" +
            "\n4. View All Users (Polymorphic View)" +
            "\n5. Logout Admin");
    }

    // Direct login check against the single Admin
    public void loginAdmin() {
        System.out.println("\n--- ADMIN LOGIN ---");
        System.out.print("Username: ");
        String inputUser = sc.nextLine().trim();

        System.out.print("Password: ");
        String inputPass = sc.nextLine().trim();

        if (systemAdmin.getUsername().equals(inputUser) && systemAdmin.checkPassword(inputPass)) {
            loggedInAdmin = systemAdmin;
            System.out.println("\nLogin Successful! Welcome, " + systemAdmin.getFullName() + ".");
        } else {
            System.out.println("Invalid username or password.");
        }
    }

    // Helper method to get total students in a specific course
    private int getTotalStudentsInCourse(String courseName) {
        int count = 0;
        for (Student s : studentList) {
            if (s.getCourse().equalsIgnoreCase(courseName)) {
                count++;
            }
        }
        return count;
    }

    // Fills section 101 up to 6 students, then moves to 102, 103, etc. per course
    private String assignSection(String course) {
        int sectionNum = 101;
        while (true) {
            String candidateSection = course.toUpperCase() + sectionNum;
            int countInSection = 0;

            for (Student s : studentList) {
                if (s.getSection().equalsIgnoreCase(candidateSection)) {
                    countInSection++;
                }
            }

            if (countInSection < MAX_PER_SECTION) {
                return candidateSection;
            }
            sectionNum++;
        }
    }

    // 3. Register Student
    public void displayInputInfo() {
        System.out.println("\n--- REGISTER STUDENT ---");
        System.out.print("First Name: ");
        String fname = sc.nextLine().trim();

        System.out.print("Last Name: ");
        String lname = sc.nextLine().trim();
        String fullName = fname + " " + lname;

        for (Student existing : studentList) {
            if (existing.getFullName().equalsIgnoreCase(fullName)) {
                System.out.println("Invalid: \"" + fullName + "\" is already registered.");
                return;
            }
        }

        System.out.print("Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        Course courseObj = new Course();
        courseObj.displayCourseAvailable();

        String validCourse = null;
        while (validCourse == null) {
            System.out.print("Enter Course: ");
            validCourse = courseObj.selectCourse(sc.nextLine().trim());
        }

        String assignedSection = assignSection(validCourse);

        Student student = new Student(fname, lname, age, validCourse, assignedSection);
        studentList.add(student);

        System.out.println("\nStudent Registered Successfully!");
        student.displayInfo();
    }

    // 4. Display Students grouped by course with total count of students
    public void displayListStudents() {
        System.out.println("\n=== REGISTERED STUDENTS (GROUPED BY COURSE) ===");
        System.out.println("WHOLE TOTAL OF REGISTERED STUDENTS: " + studentList.size());

        if (studentList.isEmpty()) {
            System.out.println("No students registered yet.");
            return;
        }

        Course courseObj = new Course();
        String[] courses = courseObj.getCourseName();

        for (String courseName : courses) {
            int totalInCourse = getTotalStudentsInCourse(courseName);

            if (totalInCourse > 0) {
                System.out.println("\n==========================================");
                System.out.println("COURSE: " + courseName + " | Total Students: " + totalInCourse);
                System.out.println("==========================================");

                int studentNumber = 0;
                for (Student s : studentList) {
                    if (s.getCourse().equalsIgnoreCase(courseName)) {
                        studentNumber++;
                        System.out.println("--- " + courseName + " Student #" + studentNumber + " ---");
                        s.displayInfo();
                    }
                }
            }
        }

        // Summary breakdown of total students per course + whole total
        System.out.println("==========================================");
        System.out.println("SUMMARY - TOTAL STUDENTS PER COURSE:");
        for (String courseName : courses) {
            System.out.println("- " + courseName + ": " + getTotalStudentsInCourse(courseName));
        }
        System.out.println("------------------------------------------");
        System.out.println("WHOLE TOTAL OF STUDENTS: " + studentList.size());
        System.out.println("==========================================");
    }

    // Polymorphic display combining systemAdmin and all Students into a Person array
    public void displayAllUsersPolymorphic() {
        System.out.println("\n=== ALL SYSTEM USERS (STUDENTS & ADMIN) ===");
        Person[] allUsers = new Person[studentList.size() + 1];
        allUsers[0] = systemAdmin;

        for (int i = 0; i < studentList.size(); i++) {
            allUsers[i + 1] = studentList.get(i);
        }

        for (int i = 0; i < allUsers.length; i++) {
            Person p = allUsers[i];
            System.out.println("--- User #" + (i + 1) + " [" + p.getRole() + "] ---");
            p.displayInfo();
        }
    }

    // 5. Edit / Delete Student
    public void editStudent() {
        System.out.println("\n=== EDIT / DELETE STUDENT ===");

        System.out.print("Enter Student ID to edit: ");
        String searchID = sc.nextLine().trim();

        Student target = null;
        for (Student std : studentList) {
            if (std.getStudentID().equals(searchID)) {
                target = std;
                break;
            }
        }

        if (target == null) {
            System.out.println("Student ID not found.");
            return;
        }

        System.out.println("\nCurrent Details:");
        target.displayInfo();

        System.out.println("\nWhat would you like to edit or delete?" +
            "\n1. Name" +
            "\n2. Age" +
            "\n3. Course (Auto-updates Section)" +
            "\n4. Delete Student" +
            "\n5. Cancel");
        System.out.print("Enter choice: ");
        int editChoice = sc.nextInt();
        sc.nextLine();

        switch (editChoice) {
            case 1:
                System.out.print("Enter New First Name: ");
                String newFname = sc.nextLine().trim();

                System.out.print("Enter New Last Name: ");
                String newLname = sc.nextLine().trim();
                String newFullName = newFname + " " + newLname;

                for (Student other : studentList) {
                    if (other != target && other.getFullName().equalsIgnoreCase(newFullName)) {
                        System.out.println("Invalid: \"" + newFullName + "\" is already taken.");
                        return;
                    }
                }
                target.setFname(newFname);
                target.setLname(newLname);
                System.out.println("Name updated successfully!");
                break;

            case 2:
                System.out.print("Enter New Age: ");
                int newAge = sc.nextInt();
                sc.nextLine();
                target.setAge(newAge);
                System.out.println("Age updated successfully!");
                break;

            case 3:
                Course courseObj = new Course();
                courseObj.displayCourseAvailable();

                String validCourse = null;
                while (validCourse == null) {
                    System.out.print("Enter New Course: ");
                    validCourse = courseObj.selectCourse(sc.nextLine().trim());
                }
                if (!validCourse.equalsIgnoreCase(target.getCourse())) {
                    String newSection = assignSection(validCourse);
                    target.setCourse(validCourse);
                    target.setSection(newSection);
                    System.out.println("Course updated! Assigned to section: " + newSection);
                } else {
                    System.out.println("Student is already in " + validCourse + ".");
                }
                break;

            case 4:
                System.out.print("Are you sure you want to delete this student? (Y/N): ");
                String confirm = sc.nextLine().trim().toUpperCase();
                if (confirm.equals("Y")) {
                    studentList.remove(target);
                    System.out.println("Student deleted successfully!");
                } else {
                    System.out.println("Deletion cancelled.");
                }
                break;

            case 5:
                System.out.println("Edit cancelled.");
                break;

            default:
                System.out.println("Invalid choice.");
        }
    }
}