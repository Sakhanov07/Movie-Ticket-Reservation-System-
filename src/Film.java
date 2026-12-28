import java.util.Objects;

public class Film extends MediaItem {
    private String genre;
    private double ticketPrice;

    public Film(String title, String genre, int durationMinutes, double ticketPrice) {
        super(title, durationMinutes);
        this.genre = genre;
        this.ticketPrice = ticketPrice;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    @Override
    public double getFinalPrice() {
        return ticketPrice;
    }

    @Override
    public String toString() {
        return "Фильм: " + getTitle() + " | Жанр: " + genre +
               " | Длительность: " + getDurationMinutes() + " мин. | Цена: " + getFinalPrice() + " тг";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Film film = (Film) o;
        return getDurationMinutes() == film.getDurationMinutes() &&
               Double.compare(film.ticketPrice, ticketPrice) == 0 &&
               Objects.equals(getTitle(), film.getTitle()) &&
               Objects.equals(genre, film.genre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getTitle(), genre, getDurationMinutes(), ticketPrice);
    }
}
