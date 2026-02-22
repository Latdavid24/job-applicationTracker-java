package model;

public class Application {
    public String company;
    public String jobTitle;
    public int yearsExperience;
    public boolean hasResume;

    public Application(String company, String jobTitle, int yearsExperience, boolean hasResume) {
        this.company = company;
        this.jobTitle = jobTitle;
        this.yearsExperience = yearsExperience;
        this.hasResume = hasResume;
    }
}
