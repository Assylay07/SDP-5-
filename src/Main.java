import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        for (int i = 1; i <= 2; i++) {
            System.out.println("\n--- Student " + i + " ---");
            System.out.print("Enter student name: ");
            String name = scanner.nextLine();

            StudentPortalFacade portal = new StudentPortalFacade(name);

            System.out.print("Choose a course (1 - Math, 2 - Programming): ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            Course course;
            String courseName;

            if (choice == 1) {
                course = new CertificateDecorator(new MentorSupportDecorator(new MathCourse()));
                courseName = "Math Course";
            } else {
                course = new GamificationDecorator(new ProgrammingCourse());
                courseName = "Programming Course";
            }

            portal.enrollInCourse(courseName, course);
            portal.startLearning(courseName);
            portal.completeCourse(courseName);
        }

        System.out.println("\nAll students finished their courses.");
        scanner.close();
    }
}
