package Lab2;

public class Train {
    private String destination;
    private int trainNumber;
    private String departureTime; // формат "HH:MM"
    private int commonSeats;
    private int coupeSeats;
    private int reservedSeats;
    private int luxurySeats;


    public Train(String destination, int trainNumber, String departureTime,
                 int commonSeats, int coupeSeats, int reservedSeats, int luxurySeats) {
        this.destination = destination;
        this.trainNumber = trainNumber;
        this.departureTime = departureTime;
        this.commonSeats = commonSeats;
        this.coupeSeats = coupeSeats;
        this.reservedSeats = reservedSeats;
        this.luxurySeats = luxurySeats;
    }

    // Getters
    public String getDestination() { return destination; }
    public int getTrainNumber() { return trainNumber; }
    public String getDepartureTime() { return departureTime; }
    public int getCommonSeats() { return commonSeats; }
    public int getCoupeSeats() { return coupeSeats; }
    public int getReservedSeats() { return reservedSeats; }
    public int getLuxurySeats() { return luxurySeats; }

    // Setters
    public void setDestination(String destination) { this.destination = destination; }
    public void setTrainNumber(int trainNumber) { this.trainNumber = trainNumber; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }
    public void setCommonSeats(int commonSeats) { this.commonSeats = commonSeats; }
    public void setCoupeSeats(int coupeSeats) { this.coupeSeats = coupeSeats; }
    public void setReservedSeats(int reservedSeats) { this.reservedSeats = reservedSeats; }
    public void setLuxurySeats(int luxurySeats) { this.luxurySeats = luxurySeats; }

    @Override
    public String toString() {
        return "LB2.Train.LB2.Train N%" + trainNumber +
                " -> " + destination +
                ", Departure: " + departureTime +
                ", Seats: [Common=" + commonSeats +
                ", Coupe=" + coupeSeats +
                ", Reserved=" + reservedSeats +
                ", Luxury=" + luxurySeats + "]";
    }
}

