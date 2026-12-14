
public class Main {

    public static Student getTopStudent(Student[] arr) {
        Student top = null;

        for (Student student : arr) {
            if (student != null) {
                if (top == null || student.getGpa() > top.getGpa()) {
                    top = student;
                }
            }
        }

        return top;
    }

    public static int countHonors(Student[] arr) {
        int count = 0;

        for (Student student : arr) {
            if (student != null && student.isHonors()) {
                count++;
            }
        }

        return count;
    }

    public static int totalCredits(Student[] arr) {
        int total = 0;

        for (Student student : arr) {
            if (student != null) {
                total += student.getCredits();
            }
        }

        return total;
    }

    public static void main(String[] args) {

        Student[] students = new Student[5];

        students[0] = new Student("Alice Johnson", "S001", "Computer Science");
        students[1] = new Student("Bob Smith", "S002", "Information Technology");
        students[2] = new Student("Charlie Brown", "S003", "Software Engineering");
        students[3] = new Student("Diana Wilson", "S004", "Cybersecurity");
        students[4] = new Student("Emma Davis", "S005", "Data Science");

        students[0].updateGPA(3.8);
        students[1].updateGPA(3.2);
        students[2].updateGPA(3.9);
        students[3].updateGPA(3.6);
        students[4].updateGPA(3.1);

        students[0].addCredits(45);
        students[1].addCredits(30);
        students[2].addCredits(60);
        students[3].addCredits(50);
        students[4].addCredits(25);

        System.out.println("===== STUDENT MANAGEMENT SYSTEM =====");

        for (Student student : students) {
            System.out.println(student);
        }

        Course course = new Course("Object-Oriented Programming",
                "Dr. Anderson", 5);

        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println("\n===== COURSE INFORMATION =====");
        System.out.println(course);

        System.out.println("\nAverage GPA: " + course.courseAverageGPA());

        System.out.println("\nHighest Credit Student:");
        System.out.println(course.highestCreditStudent());

        System.out.println("\n===== ARRAY PROCESSING =====");

        System.out.println("Top GPA Student:");
        System.out.println(getTopStudent(students));

        System.out.println("Honors Students: " + countHonors(students));

        System.out.println("Total Credits: " + totalCredits(students));
    }
}
