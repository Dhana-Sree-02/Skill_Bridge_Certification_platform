package exceptions;

public class AssessmentErrorException
        extends Exception {

    public AssessmentErrorException(
            String message) {

        super(message);
    }
}