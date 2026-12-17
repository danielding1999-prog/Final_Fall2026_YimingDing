package thread;

import java.sql.Date;
import java.sql.SQLException;

import javafx.application.Platform;
import javafx.collections.ObservableList;
import javafx.scene.control.Label;
import model.Customer;
import service.RegistrationServices;

public class InsertBookingRunnable implements Runnable {

    private final RegistrationServices services;
    private final ObservableList<Customer> tableData;
    private final Label message;
    private final int customerId;
    private final String customerName;
    private final String phoneNumber;
    private final String vehicleRegistration;
    private final String vehicleModel;
    private final String serviceType;
    private final Date appointmentDate;
    private final String appointmentTime;

    public InsertBookingRunnable(RegistrationServices services, ObservableList<Customer> tableData,
                               Label message, int customerId, String customerName, String phoneNumber,
                               String vehicleRegistration, String vehicleModel, String serviceType,
                               Date appointmentDate, String appointmentTime) {
        this.services = services;
        this.tableData = tableData;
        this.message = message;
        this.customerId = customerId;
        this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.vehicleRegistration = vehicleRegistration;
        this.vehicleModel = vehicleModel;
        this.serviceType = serviceType;
        this.appointmentDate = appointmentDate;
        this.appointmentTime = appointmentTime;
    }

    @Override
    public void run() {
        try {
            services.registerBooking(customerId, customerName, phoneNumber, vehicleRegistration,
                    vehicleModel, serviceType, appointmentDate, appointmentTime);
            Platform.runLater(() -> {
                message.setText("Success");
                Thread refreshThread = new Thread(new LoadHistoryRunnable(services, tableData, message));
                refreshThread.setDaemon(true);
                refreshThread.start();
            });
        } catch (SQLException | IllegalArgumentException e) {
            Platform.runLater(() -> message.setText("Database error: " + e.getMessage()));
        }
    }
}
