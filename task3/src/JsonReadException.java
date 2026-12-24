public class JsonReadException extends RuntimeException {
    private final String path;

    public JsonReadException(String path, String message, Throwable cause) {
        super(message + ": " + path, cause);
        this.path = path;
    }

    public String getPath() {
        return path;
    }
}
