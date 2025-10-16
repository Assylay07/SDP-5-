public class GamificationDecorator extends CourseDecorator {
    public GamificationDecorator(Course decoratedCourse) {
        super(decoratedCourse);
    }

    @Override
    public String deliverContent() {
        return super.deliverContent() + " You can earn points and compete on a leaderboard.";
    }
}
