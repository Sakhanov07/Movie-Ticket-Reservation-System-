public class Cinema {
    private String cinemaName;
    private String address;
    private int hallNumber;

    public Cinema(String cinemaName, String address, int hallNumber) {
        this.cinemaName = cinemaName;
        this.address = address;
        this.hallNumber = hallNumber;
    }

    public String getCinemaName() {
        return cinemaName;
    }

    public void setCinemaName(String cinemaName) {
        this.cinemaName = cinemaName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getHallNumber() {
        return hallNumber;
    }

    public void setHallNumber(int hallNumber) {
        this.hallNumber = hallNumber;
    }

    public void printCinemaInfo() {
        IO.println("Кинотеатр: " + cinemaName + " (" + address + "), Зал №" + hallNumber);
    }
}