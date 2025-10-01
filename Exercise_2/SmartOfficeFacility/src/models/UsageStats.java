package model;

public class UsageStats {
    private int bookingCount = 0;

    public void incrementBookingCount() {
        bookingCount++;
    }

    public int getBookingCount() {
        return bookingCount;
    }
}
