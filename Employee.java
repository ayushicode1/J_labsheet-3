class Employee {
    String name;
    double salary;

    Employee(String n, double s) {
        name = n;
        salary = s;
    }

    void display() {
        System.out.println(name + " : " + salary);
    }
}

class Test {
    void updateSalary(Employee e) {
        e.salary += 5000;
    }

    public static void main(String[] args) {
        Employee e = new Employee("Ayushi", 30000);
        Test t = new Test();

        t.updateSalary(e);
        e.display();
    }
}
