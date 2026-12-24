public class JsonWriteException extends RuntimeException {
    private final String path;

    public JsonWriteException(String path ,String message, Throwable cause) {
        super(message + ": " + path, cause);
        this.path = path;
    }

    public String getPath() {
        return path;
    }
}
