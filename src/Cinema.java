import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Cinema {
    private String cinemaName;
    private String address;
    private int hallNumber;
    private List<Film> films = new ArrayList<>(); // Пул данных

    public Cinema(String cinemaName, String address, int hallNumber) {
        this.cinemaName = cinemaName;
        this.address = address;
        this.hallNumber = hallNumber;
    }

    public void addFilm(Film film) {
        films.add(film);
    }

    public void printAllFilms() {
        for (Film film : films) {
            IO.println(film.toString());
        }
    }

    // 1. Поиск по названию
    public Film findByTitle(String title) {
        for (Film film : films) {
            if (film.getTitle().equalsIgnoreCase(title)) {
                return film;
            }
        }
        return null;
    }

    // 2. Фильтрация по жанру
    public List<Film> filterByGenre(String genre) {
        List<Film> result = new ArrayList<>();
        for (Film film : films) {
            if (film.getGenre().equalsIgnoreCase(genre)) {
                result.add(film);
            }
        }
        return result;
    }

    // 3. Сортировка по итоговой цене
    public void sortByPrice() {
        films.sort(Comparator.comparingDouble(Film::getFinalPrice));
    }

    @Override
    public String toString() {
        return "Кинотеатр: " + cinemaName + " (" + address + "), Зал №" + hallNumber;
    }
}
