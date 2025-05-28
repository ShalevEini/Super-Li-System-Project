package Service.WorkerMoudle;

public class Result<T> {
    private T data;
    private String errorMessage;
    public Result(T data, String errorMessage) {
        this.data = data;
        this.errorMessage = errorMessage;
    }
    public Result(T data) {
        this.data = data;
        this.errorMessage = null;
    }
    public Result(String errorMessage) {
        this.errorMessage = errorMessage;
        this.data = null;
    }

    public T getData() {
        return data;
    }
    public void setData(T data) {
        this.data = data;
    }
    public String getErrorMessage() {
        return errorMessage;
    }
    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

}
