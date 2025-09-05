package org.studyeasy;

public class Company {
    private String companyName;
    private String classification;

    public Company(String companyName, String classification) {
        this.companyName = companyName;
        this.classification = classification;
    }

    @Override
    public String toString() {
        return "Company{" +
                "companyName='" + companyName + '\'' +
                ", classification='" + classification + '\'' +
                '}';
    }
}
