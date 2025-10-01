package model;

import observer.OccupancyObserver;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Room {
    private int roomNumber;
    private int maxCapacity = 10;
    private int occupants = 0;
    private boolean lightsOn = false;
    private boolean acOn = false;

    private LocalTime bookingStart = null;
    private int bookingDuration = 0;
    private String bookedUser;

    private List<OccupancyObserver> observers = new ArrayList<>();
    private LocalDateTime lastUnoccupiedTime = null;
    private UsageStats usageStats = new UsageStats();

    public Room(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public int getRoomNumber() { return roomNumber; }

    public void addObserver(OccupancyObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(OccupancyObserver observer) {
        observers.remove(observer);
    }

    public void notifyObservers() {
        for (OccupancyObserver obs : observers) {
            obs.update(this, occupants);
        }
    }

    public boolean isBooked() {
        return bookedUser != null;
    }

    public String getBookedUser() {
        return bookedUser;
    }

    public boolean isBookedDuring(LocalTime startTime, int durationMinutes) {
        if (bookingStart == null) return false;
        LocalTime bookedEnd = bookingStart.plusMinutes(bookingDuration);
        LocalTime requestedEnd = startTime.plusMinutes(durationMinutes);
        return !(requestedEnd.isBefore(bookingStart) || startTime.isAfter(bookedEnd));
    }

    public void book(LocalTime startTime, int durationMinutes, String user) {
        bookingStart = startTime;
        bookingDuration = durationMinutes;
        bookedUser = user;
        usageStats.incrementBookingCount();
    }

    public void cancelBooking() {
        bookingStart = null;
        bookingDuration = 0;
        bookedUser = null;
    }

    public void addOccupants(int count) {
        occupants = count;
        notifyObservers();
        if (occupants < 2) lastUnoccupiedTime = LocalDateTime.now();
        else lastUnoccupiedTime = null;
    }

    public int getOccupants() { return occupants; }

    public void setMaxCapacity(int capacity) {
        if (capacity > 0) maxCapacity = capacity;
    }

    public LocalDateTime getLastUnoccupiedTime() {
        return lastUnoccupiedTime;
    }

    public void setLightsOn(boolean on) { lightsOn = on; }
    public void setAcOn(boolean on) { acOn = on; }

    public boolean isLightsOn() { return lightsOn; }
    public boolean isAcOn() { return acOn; }

    public UsageStats getUsageStats() { return usageStats; }
}
