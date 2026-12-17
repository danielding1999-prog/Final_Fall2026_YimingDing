package service;

import java.sql.Date;
import java.sql.SQLException;
import java.util.List;

import dao.RegisterDao;
import model.Customer;

public class RegistrationServices {

    private final RegisterDao registerDao = new RegisterDao();

    public void registerBooking(int customer_id, String cusotmer_name, String phone_number,
                                String vehicle_registration, String vehicle_model, String service_type,
                                Date appointment_date, String appointment_time) throws SQLException {

        if (customer_id <= 0) {
            throw new IllegalArgumentException("Customer ID must be greater than 0.");
        }
        if (cusotmer_name == null || cusotmer_name.isBlank()) {
            throw new IllegalArgumentException("Customer name is required.");
        }
        if (phone_number == null || phone_number.isBlank()) {
            throw new IllegalArgumentException("Phone number is required.");
        }
        if (vehicle_registration == null || vehicle_registration.isBlank()) {
            throw new IllegalArgumentException("Vehicle registration is required.");
        }
        if (vehicle_model == null || vehicle_model.isBlank()) {
            throw new IllegalArgumentException("Vehicle model is required.");
        }
        if (service_type == null || service_type.isBlank()) {
            throw new IllegalArgumentException("Service type is required.");
        }
        if (appointment_date == null) {
            throw new IllegalArgumentException("Appointment date is required.");
        }
        if (appointment_time == null || appointment_time.isBlank()) {
            throw new IllegalArgumentException("Appointment time is required.");
        }

        registerDao.insertBooking(customer_id, cusotmer_name, phone_number,
                vehicle_registration, vehicle_model, service_type, appointment_date, appointment_time);
    }

    public List<Customer> showHistory() throws SQLException {
        return registerDao.showRegisteredCustomer();
    }
}
