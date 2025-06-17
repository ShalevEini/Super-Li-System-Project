package ServiceLayer.Suppliers;

public class Response<T> {
    private T data;
    private String errorMessage;

    public Response(T data, String errorMessage) {
        this.data = data;
        this.errorMessage = errorMessage;
    }
    public Response(T data) {
        this.data = data;
        this.errorMessage = null;
    }
    public Response(String errorMessage) {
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
