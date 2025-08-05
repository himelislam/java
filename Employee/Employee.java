public class Employee {
    private String name;
    private int id;
    private String department;
    private String position;
    private int salary;
    

    public Employee(String name, int id, String department, String position, int salary) {
        this.name = name;
        this.id = id;
        this.department = department;
        this.position = position;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }
    
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Department: " + department);
        System.out.println("Position: " + position);
        System.out.println("Salary: " + salary);
    }

    public void raiseSalary(int percentage) {
        salary += (salary * percentage) / 100;
    }
    public void transfer(String newDepartment) {
        department = newDepartment;
    }
    public void promote(String newPosition, int salaryIncrease) {
        position = newPosition;
        salary += salaryIncrease;
    }
    public void terminate() {
        name = null;
        id = 0;
        department = null;
        position = null;
        salary = 0;
    }
}

