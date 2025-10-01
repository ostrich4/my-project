package models;

public class Task {
    public String name;
    public String description;
    public Employee assignedEmployee;
    
    public Task(Employee assignedEmployee, String name, String description) {
        this.assignedEmployee = assignedEmployee;
        this.name = name;
        this.description = description;
    }
}
