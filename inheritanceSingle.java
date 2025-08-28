
class Employee {
    String name;
    int empId;

    Employee(String name, int empId) {
        this.name = name;
        this.empId = empId;
    }

    void displayDetails() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + name);
    }
}                           

class Faculty extends Employee {
    String department;
    String subject;

    Faculty(String name, int empId, String department, String subject) {
        super(name, empId);
        this.department = department;
        this.subject = subject;
    }

    void displayDetails() {
        super.displayDetails();
        System.out.println("Department: " + department);
        System.out.println("Subject: " + subject);
    }
}

public class inheritanceSingle {
    public static void main(String[] args) {
        Faculty f1 = new Faculty("Satyam", 101, "Computer Science", "Java Programming");
        f1.displayDetails();
    }
}
