package org.studyeasy;

public class Main {
    public static void main(String[] args) {

        PersonalInfo personalInfo = new PersonalInfo("Teja Nayani", 23 , "Male");
        Company company = new Company("Accenture", "Multi National Company");

        Employee employee = new Employee(850000, 25000, personalInfo, company);
        System.out.println(employee.toString());
    }
}