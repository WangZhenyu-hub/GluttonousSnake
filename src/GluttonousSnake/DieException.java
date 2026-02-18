package GluttonousSnake;

public class DieException extends RuntimeException {
    public DieException() {
    }

    public DieException(String message) {
        super(message);
    }
}
