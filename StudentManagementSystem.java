import java.util.*;

class Student {
    int rollNo;
    String name;
    String course;
    double[] marks;

    Student(int rollNo, String name, String course, double[] marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    double getAverage() {
        double sum = 0;
        for (double m : marks) sum += m;
        return sum / marks.length;
    }

    String getGrade() {
        double avg = getAverage();
        if (avg >= 90) return "A+";
        else if (avg >= 75) return "A";
        else if (avg >= 60) return "B";
        else if (avg >= 45) return "C";
        else return "F";
    }

    @Override
    public String toString() {
        return rollNo + " | " + name + " | " + course +
               " | Avg: " + String.format("%.2f", getAverage()) +
               " | Grade: " + getGrade();
    }
}

public class StudentManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {
            System.out.println("\n--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Find Topper");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Roll No: ");
                    int roll = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Course: ");
                    String course = sc.nextLine();

                    double[] marks = new double[3];
                    for (int i = 0; i < 3; i++) {
                        System.out.print("Enter marks for Subject " + (i+1) + ": ");
                        marks[i] = sc.nextDouble();
                    }

                    students.add(new Student(roll, name, course, marks));
                    System.out.println("✅ Student Added!");
                }
                case 2 -> {
                    if (students.isEmpty()) {
                        System.out.println("⚠ No students found.");
                    } else {
                        System.out.println("--- Student List ---");
                        for (Student s : students) System.out.println(s);
                    }
                }
                case 3 -> {
                    System.out.print("Enter Roll No to search: ");
                    int roll = sc.nextInt();
                    boolean found = false;
                    for (Student s : students) {
                        if (s.rollNo == roll) {
                            System.out.println("✅ Found: " + s);
                            found = true;
                            break;
                        }
                    }
                    if (!found) System.out.println("⚠ Student not found.");
                }
                case 4 -> {
                    if (students.isEmpty()) {
                        System.out.println("⚠ No students found.");
                    } else {
                        Student topper = Collections.max(students, Comparator.comparingDouble(Student::getAverage));
                        System.out.println("🏆 Topper: " + topper);
                    }
                }
                case 5 -> {
                    System.out.println("Exiting...");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}