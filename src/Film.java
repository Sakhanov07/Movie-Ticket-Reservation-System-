public class Film {
    private String title;
    private String genre;
    private int durationMinutes;
    private double ticketPrice;

    public Film(String title, String genre, int durationMinutes, double ticketPrice) {
        this.title = title;
        this.genre = genre;
        this.durationMinutes = durationMinutes;
        this.ticketPrice = ticketPrice;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    public void printFilmInfo() {
        IO.println("Фильм: " + title + " | Жанр: " + genre + " | Длительность: " + durationMinutes + " мин. | Цена: " + ticketPrice + " тг");
    }
}
