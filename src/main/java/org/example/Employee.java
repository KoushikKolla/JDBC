package org.example;

public class Employee {
    private long id;
    private String name;
    private String department;
    private int salary;

    public Employee(long id, String name, String department, int salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public long getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public int getSalary() { return salary; }
}
