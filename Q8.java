
class Staff {
    int id;
    String name;
    double salary;

    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    double calculatePay() {
        return salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + calculatePay());
    }
}

class Doctor extends Staff {
    String specialization;
    double consultationFee;

    Doctor(int id, String name, double salary,
           String specialization, double fee) {

        super(id, name, salary);
        this.specialization = specialization;
        consultationFee = fee;
    }

    double calculatePay() {
        return salary + consultationFee * 20;
    }

    void display() {
        super.display();
        System.out.println("Specialization: " + specialization);
        System.out.println("----------------");
    }
}

class Nurse extends Staff {
    String shift;
    int wardNumber;

    Nurse(int id, String name, double salary,
          String shift, int ward) {

        super(id, name, salary);
        this.shift = shift;
        wardNumber = ward;
    }

    double calculatePay() {
        if (shift.equalsIgnoreCase("Night")) {
            return salary + 2000;
        }
        return salary;
    }

    void display() {
        super.display();
        System.out.println("Shift: " + shift);
        System.out.println("Ward: " + wardNumber);
        System.out.println("----------------");
    }
}

class Technician extends Staff {
    String labName;
    int certifications;

    Technician(int id, String name, double salary,
               String lab, int certifications) {

        super(id, name, salary);
        labName = lab;
        this.certifications = certifications;
    }

    double calculatePay() {
        return salary + certifications * 1000;
    }

    void display() {
        super.display();
        System.out.println("Lab: " + labName);
        System.out.println("Certifications: " + certifications);
        System.out.println("----------------");
    }
}

public class Main {
    public static void main(String[] args) {

        Staff[] staff = {
            new Doctor(101, "Arun", 50000, "Cardiology", 500),
            new Nurse(102, "Priya", 25000, "Night", 2),
            new Technician(103, "Kumar", 30000, "Blood Lab", 3)
        };

        System.out.println("HOSPITAL PAYROLL REPORT");

        for (Staff s : staff) {
            s.display();
        }
    }
}