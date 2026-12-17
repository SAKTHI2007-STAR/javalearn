public class StudentRecord {

    static class Student {
        int rollNo;
        String name;
        String course;
        double fees;
        String email;

        Student(int rollNo, String name) {
            this(rollNo, name, "General");
        }

        Student(int rollNo, String name, String course) {
            this(rollNo, name, course, 50000.0);
        }

        Student(int rollNo, String name, String course, double fees) {
            this(rollNo, name, course, fees,
                    name.toLowerCase().replace(" ", "") + "@college.com");
        }

        Student(int rollNo, String name, String course,
                double fees, String email) {
            this.rollNo = rollNo;
            this.name = name;
            this.course = course;
            this.fees = fees;
            this.email = email;
        }

        Student(Student other) {
            this(other.rollNo, other.name, other.course,
                    other.fees, other.email);
        }

        void display() {
            System.out.println(rollNo + " " + name + " " +
                    course + " " + fees + " " + email);
        }
    }

    public static void main(String[] args) {

        Student s1 = new Student(101, "Arun");
        Student s2 = new Student(102, "Bala", "Java");
        Student s3 = new Student(103, "Charan", "Python", 60000);
        Student s4 = new Student(104, "David", "C", 45000,
                "david@gmail.com");

        Student s5 = new Student(s4);

        s1.display();
        s2.display();
        s3.display();
        s4.display();
        s5.display();

        System.out.println("\nAfter changing original student:");

        s4.name = "David Kumar";

        s4.display();
        s5.display();
    }
}