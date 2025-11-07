// src/Employee.java
public class Employee extends Person {
    private String employeeId;
    private String position;

    public Employee() {
        super();
        this.employeeId = "EMP-000";
        this.position = "Staff";
    }

    public Employee(String name, int age, String id, String employeeId, String position) {
        super(name, age, id);
        this.employeeId = employeeId;
        this.position = position;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getPosition() {
        return position;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    @Override
    public String toString() {
        return "Employee: " + super.toString() + ", Employee ID: " + employeeId + ", Position: " + position;
    }
}