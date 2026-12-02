
interface Registerable {
    void register(String studentName);
}

interface Assessable {
    double calculateGrade(double marks);
}

interface PrerequisiteCheckable {
    boolean checkPrerequisite(String studentName);
}

// Sealed class restricts which classes can extend it.
sealed abstract class Course
        permits RegularCourse, LabCourse, ElectiveCourse {

    protected String courseName;

    Course(String courseName) {
        this.courseName = courseName;
    }

    public void displayCourse() {
        System.out.println("Course: " + courseName);
    }
}

final class RegularCourse extends Course
        implements Registerable, Assessable {

    RegularCourse(String name) {
        super(name);
    }

    public void register(String studentName) {
        System.out.println(studentName +
                " registered for " + courseName);
    }

    public double calculateGrade(double marks) {
        return marks;
    }
}

final class LabCourse extends Course
        implements Registerable, Assessable {

    LabCourse(String name) {
        super(name);
    }

    public void register(String studentName) {
        System.out.println(studentName +
                " registered for lab " + courseName);
    }

    public double calculateGrade(double marks) {
        return marks;
    }
}

final class ElectiveCourse extends Course
        implements Registerable, Assessable,
                   PrerequisiteCheckable {

    ElectiveCourse(String name) {
        super(name);
    }

    public void register(String studentName) {
        if (checkPrerequisite(studentName)) {
            System.out.println(studentName +
                    " registered for elective " + courseName);
        } else {
            System.out.println("Prerequisite not satisfied.");
        }
    }

    public double calculateGrade(double marks) {
        return marks;
    }

    public boolean checkPrerequisite(String studentName) {
        System.out.println("Checking prerequisites for "
                + studentName);
        return true;
    }
}

public class Main {
    public static void main(String[] args) {

        RegularCourse regular =
                new RegularCourse("Java Programming");

        LabCourse lab =
                new LabCourse("Java Lab");

        ElectiveCourse elective =
                new ElectiveCourse("Artificial Intelligence");

        System.out.println("UNIVERSITY COURSE REGISTRATION");
        System.out.println("--------------------------------");

        regular.displayCourse();
        regular.register("Sreshta");
        System.out.println("Grade: "
                + regular.calculateGrade(85));

        System.out.println();

        lab.displayCourse();
        lab.register("Sreshta");
        System.out.println("Grade: "
                + lab.calculateGrade(90));

        System.out.println();

        elective.displayCourse();
        elective.register("Sreshta");
        System.out.println("Grade: "
                + elective.calculateGrade(95));
    }
}
