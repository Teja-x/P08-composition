package org.studyeasy;

public class Employee {

    private double salary;
    private double bonus;
    private PersonalInfo personalInfo;
    private Company company;

    public Employee(double salary, double bonus, PersonalInfo personalInfo, Company company) {
        this.salary = salary;
        this.bonus = bonus;
        this.personalInfo = personalInfo;
        this.company = company;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "salary=" + salary +
                ", bonus=" + bonus +
                ", personalInfo=" + personalInfo +
                ", company=" + company +
                '}';
    }
}
