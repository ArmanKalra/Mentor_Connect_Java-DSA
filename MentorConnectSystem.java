import java.util.*;

public class MentorConnectSystem {
    private static final List<Mentor> mentors = new ArrayList<>();
    private static final List<Mentee> mentees = new ArrayList<>();
    private static final Map<String, User> users = new HashMap<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        printWelcomeBanner();
        mainMenu();
    }

    private static void printWelcomeBanner() {
        System.out.println("=============================================");
        System.out.println("         WELCOME TO MENTOR CONNECT           ");
        System.out.println("=============================================");
    }

    private static void mainMenu() {
        while (true) {
            System.out.println("\nMain Menu:");
            System.out.println("1. Register as Mentor");
            System.out.println("2. Register as Mentee");
            System.out.println("3. Login");
            System.out.println("4. Exit");
            System.out.print("Enter your choice (1-4): ");

            String input = scanner.nextLine();
            int choice;

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number between 1 and 4.");
                continue;
            }

            switch (choice) {
                case 1 -> registerMentor();
                case 2 -> registerMentee();
                case 3 -> login();
                case 4 -> {
                    System.out.println("\nThank you for using Mentor Connect. Goodbye!");
                    return;
                }
                default -> System.out.println("Please choose a valid option (1-4).");
            }
        }
    }

    private static void registerMentor() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();
        if (email.isEmpty()) {
            System.out.println("Email cannot be empty.");
            return;
        }

        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        System.out.print("Enter years of experience: ");
        int experience = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter skills (comma-separated): ");
        String[] skillsArray = scanner.nextLine().split(",");
        List<String> skills = new ArrayList<>();
        for (String skill : skillsArray) skills.add(skill.trim());

        Mentor mentor = new Mentor(name, email, password, skills, experience);
        mentors.add(mentor);
        users.put(email, mentor);
        System.out.println("Mentor registered successfully.");
    }

    private static void registerMentee() {
        System.out.print("Enter name: ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Name cannot be empty.");
            return;
        }

        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();
        if (email.isEmpty()) {
            System.out.println("Email cannot be empty.");
            return;
        }

        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        Mentee mentee = new Mentee(name, email, password);
        mentees.add(mentee);
        users.put(email, mentee);
        System.out.println("Mentee registered successfully.");
    }

    private static void login() {
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        User user = users.get(email);
        if (user != null && user.getPassword().equals(password)) {
            if (user instanceof Mentor mentor) {
                mentorMenu(mentor);
            } else if (user instanceof Mentee mentee) {
                menteeMenu(mentee);
            }
        } else {
            System.out.println("Invalid credentials. Please try again.");
        }
    }

    private static void mentorMenu(Mentor mentor) {
        while (true) {
            System.out.println("\n--- Mentor Dashboard ---");
            System.out.println("1. View Profile");
            System.out.println("2. View Average Rating");
            System.out.println("3. Edit Skills");
            System.out.println("4. Edit Experience");
            System.out.println("5. Logout");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1 -> mentor.printProfile();
                case 2 -> System.out.printf("Your average rating: %.1f%n", mentor.getRating());
                case 3 -> {
                    System.out.print("Enter new skills (comma-separated): ");
                    String[] newSkills = scanner.nextLine().split(",");
                    List<String> skillList = new ArrayList<>();
                    for (String skill : newSkills) {
                        if (!skill.trim().isEmpty()) skillList.add(skill.trim());
                    }
                    if (!skillList.isEmpty()) {
                        mentor.setSkills(skillList);
                        System.out.println("Skills updated successfully.");
                    } else {
                        System.out.println("No valid skills entered.");
                    }
                }
                case 4 -> {
                    System.out.print("Enter updated years of experience: ");
                    try {
                        int experience = Integer.parseInt(scanner.nextLine());
                        mentor.setExperienceYears(experience);
                        System.out.println("Experience updated successfully.");
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Please enter a number.");
                    }
                }
                case 5 -> {
                    System.out.println("Logging out...");
                    return;
                }
                default -> System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private static void menteeMenu(Mentee mentee) {
        while (true) {
            System.out.println("\n--- Mentee Menu ---");
            System.out.println("1. View All Mentors");
            System.out.println("2. Search Mentor by Skill");
            System.out.println("3. Book Session with Mentor");
            System.out.println("4. View Session History");
            System.out.println("5. Logout");
            System.out.print("Choose an option: ");
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1 -> printMentorsTable(mentors);
                case 2 -> {
                    System.out.print("Enter skill to search: ");
                    String skill = scanner.nextLine().toLowerCase();
                    List<Mentor> filtered = new ArrayList<>();
                    for (Mentor mentor : mentors) {
                        for (String s : mentor.getSkills()) {
                            if (s.toLowerCase().contains(skill)) {
                                filtered.add(mentor);
                                break;
                            }
                        }
                    }
                    if (filtered.isEmpty()) {
                        System.out.println("No mentors found with that skill.");
                    } else {
                        printMentorsTable(filtered);
                    }
                }
                case 3 -> {
                    System.out.print("Enter mentor name to book session: ");
                    String mentorName = scanner.nextLine().toLowerCase();
                    boolean found = false;
                    for (Mentor mentor : mentors) {
                        if (mentor.getName().toLowerCase().contains(mentorName)) {
                            mentee.addSession("Session with " + mentor.getName());
                            System.out.println("Session booked with " + mentor.getName());

                            System.out.print("Rate your session with " + mentor.getName() + " (1-5): ");
                            int rating;
                            try {
                                rating = Integer.parseInt(scanner.nextLine());
                                if (rating >= 1 && rating <= 5) {
                                    mentor.addRating(rating);
                                    System.out.println("Thank you for rating!");
                                } else {
                                    System.out.println("Invalid rating. Must be between 1 and 5.");
                                }
                            } catch (NumberFormatException e) {
                                System.out.println("Invalid input. Please enter a number.");
                            }

                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Mentor not found.");
                    }
                }
                case 4 -> mentee.viewSessionHistory();
                case 5 -> {
                    System.out.println("Logging out...");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void printMentorsTable(List<Mentor> mentors) {
        System.out.printf("+------------------+-------------------------+-------------+--------+%n");
        System.out.printf("| %-16s | %-23s | %-11s | %-6s |%n", "Name", "Skills", "Experience", "Rating");
        System.out.printf("+------------------+-------------------------+-------------+--------+%n");
        for (Mentor m : mentors) {
            String skills = String.join(", ", m.getSkills());
            if (skills.length() > 23) skills = skills.substring(0, 20) + "...";
            System.out.printf("| %-16s | %-23s | %-11s | %-6.1f |%n",
                    m.getName(), skills, m.getExperienceYears() + " yrs", m.getRating());
        }
        System.out.printf("+------------------+-------------------------+-------------+--------+%n");
    }
}
