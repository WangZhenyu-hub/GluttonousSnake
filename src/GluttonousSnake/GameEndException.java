package GluttonousSnake;
public class GameEndException extends Exception {
    public GameEndException() {
    }

    public GameEndException(String message) {
        super(message);
    }
}
