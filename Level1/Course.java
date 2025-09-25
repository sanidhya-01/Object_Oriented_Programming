import java.util.ArrayList;
import java.util.List;

// Course Class
class Course {
    private String courseName;
    private List<Student> enrolledStudents;

    public Course(String courseName) {
        this.courseName = courseName;
        this.enrolledStudents = new ArrayList<>();
    }

    public String getCourseName() {
        return courseName;
    }

    // Add student to course
    public void addStudent(Student student) {
        if (!enrolledStudents.contains(student)) {
            enrolledStudents.add(student);
        }
    }

    // Show enrolled students
    public void showEnrolledStudents() {
        System.out.println("Students enrolled in " + courseName + ":");
        for (Student s : enrolledStudents) {
            System.out.println("- " + s.getName());
        }
    }
}

// Student Class
class Student {
    private String name;
    private List<Course> enrolledCourses;

    public Student(String name) {
        this.name = name;
        this.enrolledCourses = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    // Enroll in a course (association)
    public void enrollInCourse(Course course) {
        if (!enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
            course.addStudent(this); // Maintain both sides of association
        }
    }

    // Show courses enrolled
    public void showCourses() {
        System.out.println(name + " is enrolled in:");
        for (Course c : enrolledCourses) {
            System.out.println("- " + c.getCourseName());
        }
    }
}

// School Class (Aggregation with Student)
class School {
    private String schoolName;
    private List<Student> students;

    public School(String schoolName) {
        this.schoolName = schoolName;
        this.students = new ArrayList<>();
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    // Display all students in school
    public void showStudents() {
        System.out.println("Students in " + schoolName + ":");
        for (Student s : students) {
            System.out.println("- " + s.getName());
        }
    }
}

// Main Class for Demo
public class AssociationAggregationDemo {
    public static void main(String[] args) {
        // Create School
        School school = new School("Green Valley School");

        // Create Students
        Student s1 = new Student("Alice");
        Student s2 = new Student("Bob");

        // Add Students to School (Aggregation)
        school.addStudent(s1);
        school.addStudent(s2);

        // Create Courses
        Course math = new Course("Mathematics");
        Course science = new Course("Science");

        // Students enrolling in courses (Association)
        s1.enrollInCourse(math);
        s1.enrollInCourse(science);
        s2.enrollInCourse(math);

        // Display School Students
        school.showStudents();

        System.out.println();

        // Display courses of each student
        s1.showCourses();
        s2.showCourses();

        System.out.println();

        // Display enrolled students for each course
        math.showEnrolledStudents();
        science.showEnrolledStudents();
    }
}
