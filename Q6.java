class Institution {
    String name;
    String location;

    Institution(String name, String location) {
        this.name = name;
        this.location = location;
        System.out.println("Institution Created");
    }

    void cleanup() {
        System.out.println("Institution Cleaned");
    }
}

class College extends Institution {
    String university;
    int departments;

    College(String name, String location,
            String university, int departments) {

        super(name, location);
        this.university = university;
        this.departments = departments;

        System.out.println("College Created");
    }

    void cleanup() {
        System.out.println("College Cleaned");
        super.cleanup();
    }
}

class Department extends College {
    String deptName;
    String hod;

    Department(String name, String location,
               String university, int departments,
               String deptName, String hod) {

        super(name, location, university, departments);

        this.deptName = deptName;
        this.hod = hod;

        System.out.println("Department Created");
    }

    void cleanup() {
        System.out.println("Department Cleaned");
        super.cleanup();
    }
}

public class Main {
    public static void main(String[] args) {

        Department d = new Department(
            "ABC Institution",
            "Coimbatore",
            "Anna University",
            5,
            "Information Technology",
            "Dr. Kumar"
        );

        System.out.println("\nCleaning:");

        d.cleanup();
    }
}

/*
Creation order:
Institution -> College -> Department

Cleanup order:
Department -> College -> Institution

Reason:
The parent must be initialized before the child.
Cleanup is performed from the child towards the parent
so that child resources can be handled before parent resources.

Java does not automatically call cleanup() or destroy objects.
Here cleanup() is explicitly called to demonstrate the order.
*/