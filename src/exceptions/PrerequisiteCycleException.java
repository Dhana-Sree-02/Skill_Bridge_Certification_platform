package exceptions;

public class PrerequisiteCycleException
        extends Exception {

    public PrerequisiteCycleException(
            String message) {

        super(message);
    }
}