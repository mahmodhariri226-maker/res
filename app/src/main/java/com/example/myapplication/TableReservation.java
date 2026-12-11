package com.example.myapplication;

import java.io.Serializable;

public class TableReservation implements Serializable {
    private String id;
    private String restaurantId;
    private String restaurantName;
    private String customerName;
    private String customerPhone;
    private int numberOfGuests;
    private String reservationDate;
    private String reservationTime;
    private String specialNotes;
    private String status;

    public TableReservation() {}

    public TableReservation(String id, String restaurantId, String restaurantName, String customerName, String customerPhone, int numberOfGuests, String reservationDate, String reservationTime, String specialNotes) {
        this.id = id;
        this.restaurantId = restaurantId;
        this.restaurantName = restaurantName;
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.numberOfGuests = numberOfGuests;
        this.reservationDate = reservationDate;
        this.reservationTime = reservationTime;
        this.specialNotes = specialNotes;
        this.status = "مؤكد (Confirmed)";
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getRestaurantId() { return restaurantId; }
    public void setRestaurantId(String restaurantId) { this.restaurantId = restaurantId; }
    public String getRestaurantName() { return restaurantName; }
    public void setRestaurantName(String restaurantName) { this.restaurantName = restaurantName; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public String getCustomerPhone() { return customerPhone; }
    public void setCustomerPhone(String customerPhone) { this.customerPhone = customerPhone; }
    public int getNumberOfGuests() { return numberOfGuests; }
    public void setNumberOfGuests(int numberOfGuests) { this.numberOfGuests = numberOfGuests; }
    public String getReservationDate() { return reservationDate; }
    public void setReservationDate(String reservationDate) { this.reservationDate = reservationDate; }
    public String getReservationTime() { return reservationTime; }
    public void setReservationTime(String reservationTime) { this.reservationTime = reservationTime; }
    public String getSpecialNotes() { return specialNotes; }
    public void setSpecialNotes(String specialNotes) { this.specialNotes = specialNotes; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
