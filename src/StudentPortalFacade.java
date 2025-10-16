import java.util.HashMap;
import java.util.Map;

public class StudentPortalFacade {
    private String studentName;
    private Map<String, Course> enrolledCourses = new HashMap<>();

    public StudentPortalFacade(String studentName) {
        this.studentName = studentName;
    }

    public void enrollInCourse(String courseName, Course course) {
        enrolledCourses.put(courseName, course);
        System.out.println(studentName + " enrolled in " + courseName + ".");
    }

    public void startLearning(String courseName) {
        Course course = enrolledCourses.get(courseName);
        if (course != null) {
            System.out.println(studentName + " started " + courseName + ".");
            System.out.println(course.deliverContent());
        }
    }

    public void completeCourse(String courseName) {
        if (enrolledCourses.containsKey(courseName)) {
            System.out.println(studentName + " completed " + courseName + ".");
        }
    }
}
