import java.util.ArrayList;
import java.util.List;

// Faculty class (Aggregation)
class Faculty {
    private String name;

    public Faculty(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

// Department class (Composition with University)
class Department {
    private String deptName;

    public Department(String deptName) {
        this.deptName = deptName;
    }

    public String getDeptName() {
        return deptName;
    }
}

// University class
class University {
    private String universityName;
    private List<Department> departments; // Composition
    private List<Faculty> faculties;      // Aggregation

    public University(String universityName) {
        this.universityName = universityName;
        this.departments = new ArrayList<>();
        this.faculties = new ArrayList<>();
    }

    // Add Department (Composition)
    public void addDepartment(String deptName) {
        departments.add(new Department(deptName));
    }

    // Add Faculty (Aggregation)
    public void addFaculty(Faculty faculty) {
        faculties.add(faculty);
    }

    public void showDetails() {
        System.out.println("University: " + universityName);

        System.out.println("Departments:");
        for (Department d : departments) {
            System.out.println("- " + d.getDeptName());
        }

        System.out.println("Faculties:");
        for (Faculty f : faculties) {
            System.out.println("- " + f.getName());
        }
    }

    // "Delete" University (Composition effect)
    public void deleteUniversity() {
        System.out.println("Deleting university: " + universityName);
        departments.clear();  // Departments vanish with University
        faculties.clear();    // Faculties detached (aggregation)
    }
}

// Demo Class
public class CompositionAggregationDemo {
    public static void main(String[] args) {
        // Create Faculty independently (aggregation)
        Faculty f1 = new Faculty("Dr. Alice");
        Faculty f2 = new Faculty("Dr. Bob");

        // Faculties exist even before University
        System.out.println("Independent Faculty:");
        System.out.println("- " + f1.getName());
        System.out.println("- " + f2.getName());
        System.out.println();

        // Create University
        University uni = new University("Tech University");

        // Add Departments (Composition)
        uni.addDepartment("Computer Science");
        uni.addDepartment("Mechanical Engineering");

        // Add Faculties (Aggregation)
        uni.addFaculty(f1);
        uni.addFaculty(f2);

        // Show details
        uni.showDetails();

        System.out.println("\n--- Now deleting the University ---");
        uni.deleteUniversity();

        // Faculties still exist independently
        System.out.println("\nFaculty still exist after University deletion:");
        System.out.println("- " + f1.getName());
        System.out.println("- " + f2.getName());
    }
}
