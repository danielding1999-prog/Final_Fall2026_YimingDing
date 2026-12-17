package model;

import java.sql.Date;

public class Customer {
    private int booking_id;
    private int customer_id;
    private String cusotmer_name;
    private String phone_number;
    private String vehicle_registration;
    private String vehicle_model;
    private String service_type;
    private Date appointment_date;
    private String appointment_time;

    public Customer(int booking_id, int customer_id, String cusotmer_name, String phone_number,
                    String vehicle_registration, String vehicle_model, String service_type,
                    Date appointment_date, String appointment_time) {
        this.booking_id = booking_id;
        this.customer_id = customer_id;
        this.cusotmer_name = cusotmer_name;
        this.phone_number = phone_number;
        this.vehicle_registration = vehicle_registration;
        this.vehicle_model = vehicle_model;
        this.service_type = service_type;
        this.appointment_date = appointment_date;
        this.appointment_time = appointment_time;
    }

    public int getBooking_id() {
        return booking_id;
    }

    public void setBooking_id(int booking_id) {
        this.booking_id = booking_id;
    }

    public int getCustomer_id() {
        return customer_id;
    }

    public void setCustomer_id(int customer_id) {
        this.customer_id = customer_id;
    }

    public String getCusotmer_name() {
        return cusotmer_name;
    }

    public void setCusotmer_name(String cusotmer_name) {
        this.cusotmer_name = cusotmer_name;
    }

    public String getPhone_number() {
        return phone_number;
    }

    public void setPhone_number(String phone_number) {
        this.phone_number = phone_number;
    }

    public String getVehicle_registration() {
        return vehicle_registration;
    }

    public void setVehicle_registration(String vehicle_registration) {
        this.vehicle_registration = vehicle_registration;
    }

    public String getVehicle_model() {
        return vehicle_model;
    }

    public void setVehicle_model(String vehicle_model) {
        this.vehicle_model = vehicle_model;
    }

    public String getService_type() {
        return service_type;
    }

    public void setService_type(String service_type) {
        this.service_type = service_type;
    }

    public Date getAppointment_date() {
        return appointment_date;
    }

    public void setAppointment_date(Date appointment_date) {
        this.appointment_date = appointment_date;
    }

    public String getAppointment_time() {
        return appointment_time;
    }

    public void setAppointment_time(String appointment_time) {
        this.appointment_time = appointment_time;
    }
}
