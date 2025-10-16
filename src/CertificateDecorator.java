public class CertificateDecorator extends CourseDecorator {
    public CertificateDecorator(Course decoratedCourse) {
        super(decoratedCourse);
    }

    @Override
    public String deliverContent() {
        return super.deliverContent() + " A certificate will be given after finishing.";
    }
}
