package controller;

import java.sql.Date;

import application.Main;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import model.Customer;
import service.RegistrationServices;
import thread.InsertBookingRunnable;
import thread.LoadHistoryRunnable;

public class RegisterController {

    private final BorderPane registration_pane = new BorderPane();
    private final TextField customer_id_Field;
    private final TextField cusotmer_name_Field;
    private final TextField phone_number_Field;
    private final TextField vehicle_registration_Field;
    private final TextField vehicle_model_Field;
    private final ComboBox<String> service_type_Field;
    private final DatePicker appointment_date;
    private final TextField appointment_time_Field;
    private final Label message;
    private final RegistrationServices services = new RegistrationServices();
    private final TableView<Customer> tableView;
    private final ObservableList<Customer> tableData;

    public RegisterController(Main app) {
        HBox button_bar = new HBox(10);
        GridPane registration_form = new GridPane();
        registration_form.setHgap(8);
        registration_form.setVgap(8);

        Label customer_id_label = new Label("Customer ID:");
        this.customer_id_Field = new TextField();
        Label cusotmer_name_label = new Label("Customer Name:");
        this.cusotmer_name_Field = new TextField();
        Label phone_number_label = new Label("Phone Number:");
        this.phone_number_Field = new TextField();
        Label vehicle_registration_label = new Label("Vehicle Plate:");
        this.vehicle_registration_Field = new TextField();
        Label vehicle_model_label = new Label("Vehicle Label:");
        this.vehicle_model_Field = new TextField();
        Label service_type_Label = new Label("Vehicle Service:");
        this.service_type_Field = new ComboBox<>();
        Label appointment_date_Label = new Label("Appointment Date:");
        this.appointment_date = new DatePicker();
        Label appointment_time_Label = new Label("Appointment Time:");
        this.appointment_time_Field = new TextField();
        this.message = new Label();

        this.tableData = FXCollections.observableArrayList();
        this.tableView = new TableView<>(tableData);
        setupTableColumns();

        service_type_Field.getItems().addAll("Oil Change", "Tire Service", "Brake Inspection", "General Maintenance");

        Button register = new Button("Register");
        register.setOnAction(e -> register());

        Button show_register_history = new Button("Show Register History");
        show_register_history.setOnAction(e -> showHistory());

        registration_form.add(customer_id_label, 0, 0);
        registration_form.add(customer_id_Field, 1, 0);
        registration_form.add(cusotmer_name_label, 0, 1);
        registration_form.add(cusotmer_name_Field, 1, 1);
        registration_form.add(phone_number_label, 0, 2);
        registration_form.add(phone_number_Field, 1, 2);
        registration_form.add(vehicle_registration_label, 0, 3);
        registration_form.add(vehicle_registration_Field, 1, 3);
        registration_form.add(vehicle_model_label, 0, 4);
        registration_form.add(vehicle_model_Field, 1, 4);
        registration_form.add(service_type_Label, 0, 5);
        registration_form.add(service_type_Field, 1, 5);
        registration_form.add(appointment_date_Label, 0, 6);
        registration_form.add(appointment_date, 1, 6);
        registration_form.add(appointment_time_Label, 0, 7);
        registration_form.add(appointment_time_Field, 1, 7);

        registration_pane.setCenter(registration_form);
        button_bar.getChildren().addAll(register, show_register_history, message);
        registration_pane.setBottom(button_bar);
        registration_pane.setRight(tableView);
    }

    private void setupTableColumns() {
        TableColumn<Customer, Integer> bookingIdCol = new TableColumn<>("Booking ID");
        bookingIdCol.setCellValueFactory(cell -> new SimpleObjectProperty<>(cell.getValue().getBooking_id()));

        TableColumn<Customer, Integer> custIdCol = new TableColumn<>("Customer ID");
        custIdCol.setCellValueFactory(cell -> new SimpleObjectProperty<>(cell.getValue().getCustomer_id()));

        TableColumn<Customer, String> nameCol = new TableColumn<>("Customer Name");
        nameCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getCusotmer_name()));

        TableColumn<Customer, String> phoneCol = new TableColumn<>("Phone");
        phoneCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getPhone_number()));

        TableColumn<Customer, String> plateCol = new TableColumn<>("Vehicle Plate");
        plateCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getVehicle_registration()));

        TableColumn<Customer, String> modelCol = new TableColumn<>("Vehicle Model");
        modelCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getVehicle_model()));

        TableColumn<Customer, String> serviceCol = new TableColumn<>("Service Type");
        serviceCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getService_type()));

        TableColumn<Customer, Date> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(cell -> new SimpleObjectProperty<>(cell.getValue().getAppointment_date()));

        TableColumn<Customer, String> timeCol = new TableColumn<>("Time");
        timeCol.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getAppointment_time()));

        tableView.getColumns().addAll(
                bookingIdCol, custIdCol, nameCol, phoneCol, plateCol, modelCol, serviceCol, dateCol, timeCol
        );
    }

    public Parent showView() {
        return registration_pane;
    }

    public void register() {
        if (customer_id_Field.getText().isBlank() || appointment_date.getValue() == null) {
            message.setText("Please enter Customer ID and select an Appointment Date.");
            return;
        }

        final int customerID;
        try {
            customerID = Integer.parseInt(customer_id_Field.getText().trim());
        } catch (NumberFormatException e) {
            message.setText("Customer ID must be a valid integer.");
            return;
        }

        InsertBookingRunnable task = new InsertBookingRunnable(
                services,
                tableData,
                message,
                customerID,
                cusotmer_name_Field.getText(),
                phone_number_Field.getText(),
                vehicle_registration_Field.getText(),
                vehicle_model_Field.getText(),
                service_type_Field.getValue(),
                Date.valueOf(appointment_date.getValue()),
                appointment_time_Field.getText()
        );

        Thread t = new Thread(task);
        t.setDaemon(true);
        t.start();
    }

    public void showHistory() {
        Thread t = new Thread(new LoadHistoryRunnable(services, tableData, message));
        t.setDaemon(true);
        t.start();
    }
}
