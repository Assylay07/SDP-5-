public class MentorSupportDecorator extends CourseDecorator {
    public MentorSupportDecorator(Course decoratedCourse) {
        super(decoratedCourse);
    }

    @Override
    public String deliverContent() {
        return super.deliverContent() + " Includes help from a mentor.";
    }
}
