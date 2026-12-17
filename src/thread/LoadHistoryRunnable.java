package thread;

import java.sql.SQLException;
import java.util.List;

import javafx.application.Platform;
import javafx.collections.ObservableList;
import javafx.scene.control.Label;
import model.Customer;
import service.RegistrationServices;

public class LoadHistoryRunnable implements Runnable {

    private final RegistrationServices services;
    private final ObservableList<Customer> tableData;
    private final Label message;

    public LoadHistoryRunnable(RegistrationServices services, ObservableList<Customer> tableData, Label message) {
        this.services = services;
        this.tableData = tableData;
        this.message = message;
    }

    @Override
    public void run() {
        try {
            List<Customer> customers = services.showHistory();
            Platform.runLater(() -> {
                tableData.setAll(customers);
                message.setText("Records found: " + customers.size());
            });
        } catch (SQLException e) {
            Platform.runLater(() -> message.setText("Database error: " + e.getMessage()));
        }
    }
}
