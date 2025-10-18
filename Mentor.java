import java.util.ArrayList;
import java.util.List;

public class Mentor extends User {
    private List<String> skills;
    private int experienceYears;
    private List<Integer> ratings;

    public Mentor(String name, String email, String password, List<String> skills, int experienceYears) {
        super(name, email, password);
        this.skills = skills;
        this.experienceYears = experienceYears;
        this.ratings = new ArrayList<>();
    }

    public List<String> getSkills() {
        return skills;
    }

    public int getExperienceYears() {
        return experienceYears;
    }

    public void addRating(int rating) {
        ratings.add(rating);
    }

    public double getRating() {
        if (ratings.isEmpty()) return 0.0;
        return ratings.stream().mapToInt(r -> r).average().orElse(0.0);
    }

    public void printProfile() {
        System.out.println("----- Mentor Profile -----");
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Experience: " + experienceYears + " years");
        System.out.println("Skills: " + String.join(", ", skills));
        System.out.printf("Average Rating: %.1f\n", getRating());
    }
    public void setSkills(List<String> newSkills) {
        this.skills = newSkills;
    }

    public void setExperienceYears(int experienceYears) {
        this.experienceYears = experienceYears;
    }

}
