package PresentationLayer;

public class TransportScreen {
    private TransportController transportController;

    public TransportScreen() {
        this.transportController = new TransportController();
    }

    public void displayTransportForm() {
        // Show GUI form logic
    }

    public void showAlert(String message) {
        System.out.println("Alert: " + message);
    }

    public void refresh() {
        System.out.println("Screen refreshed.");
    }
}