package np.np2024.np2024.GlobalExceptions.models;

public class ServerErrorMessage {

    private int statusCode;
    private String errorMessage;
    private long date;

    public ServerErrorMessage() {
    }

    public ServerErrorMessage(int statusCode, String errorMessage, long date) {
        this.statusCode = statusCode;
        this.errorMessage = errorMessage;
        this.date = date;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public long getDate() {
        return this.date;
    }

    public void setDate(long date) {
        this.date = date;
    }

}
