package org.studyeasy;

public class PersonalInfo {
    private String fullName;
    private int age;
    private String gender;

    public PersonalInfo(){

    }

    public PersonalInfo(String fullName, int age, String gender) {
        this.fullName = fullName;
        this.age = age;
        this.gender = gender;
    }

    @Override
    public String toString() {
        return "Person{" +
                "fullName='" + fullName + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                '}';
    }
}
