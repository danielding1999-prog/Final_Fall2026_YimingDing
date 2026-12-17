package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.Customer;

public class RegisterDao {

    public void insertBooking(int customer_id, String customer_name, String phone_number,
                              String vehicle_registration, String vehicle_model, String service_type,
                              Date appointment_date, String appointment_time) throws SQLException {
        String sql = "INSERT INTO service_booking "
                + "(customer_id, customer_name, phone_number, vehicle_registration, vehicle_model, service_type, appointment_date, appointment_time) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {

            p.setInt(1, customer_id);
            p.setString(2, customer_name);
            p.setString(3, phone_number);
            p.setString(4, vehicle_registration);
            p.setString(5, vehicle_model);
            p.setString(6, service_type);
            p.setDate(7, appointment_date);
            p.setString(8, appointment_time);
            p.executeUpdate();
        }
    }

    public List<Customer> showRegisteredCustomer() throws SQLException {
        String sql = "SELECT booking_id, customer_id, customer_name, phone_number, "
                + "vehicle_registration, vehicle_model, service_type, appointment_date, appointment_time "
                + "FROM service_booking ORDER BY booking_id DESC";
        List<Customer> customers = new ArrayList<>();

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql);
             ResultSet rs = p.executeQuery()) {

            while (rs.next()) {
                Customer customer = new Customer(
                        rs.getInt("booking_id"),
                        rs.getInt("customer_id"),
                        rs.getString("customer_name"),
                        rs.getString("phone_number"),
                        rs.getString("vehicle_registration"),
                        rs.getString("vehicle_model"),
                        rs.getString("service_type"),
                        rs.getDate("appointment_date"),
                        rs.getString("appointment_time")
                );
                customers.add(customer);
            }
        }

        return customers;
    }
}
