import java.util.List;

void main() {
    Cinema cinema = new Cinema("Chaplin Cinemas", "ТРЦ Хан Шатыр", 3);

    // Создаем обычные фильмы и спецпоказ (полиморфизм)
    Film film1 = new Film("Интерстеллар", "Фантастика", 169, 2500.0);
    Film film2 = new Film("Бэтмен", "Боевик", 176, 2200.0);
    Film film3 = new SpecialScreening("Дюна 2", "Фантастика", 166, 2500.0, "IMAX", 1000.0);
    Film film4 = new Film("Интерстеллар", "Фантастика", 169, 2500.0);

    // Добавляем в пул данных
    cinema.addFilm(film1);
    cinema.addFilm(film2);
    cinema.addFilm(film3);

    IO.println("=== КИНОТЕАТР И СПИСОК ФИЛЬМОВ ===");
    IO.println(cinema.toString());
    cinema.printAllFilms();

    // Поиск по названию
    IO.println("\n=== ПОИСК ФИЛЬМА 'Бэтмен' ===");
    Film found = cinema.findByTitle("Бэтмен");
    IO.println(found != null ? found.toString() : "Фильм не найден");

    // Фильтрация по жанру
    IO.println("\n=== ФИЛЬТРАЦИЯ ПО ЖАНРУ 'Фантастика' ===");
    List<Film> sciFiFilms = cinema.filterByGenre("Фантастика");
    for (Film f : sciFiFilms) {
        IO.println(f.toString());
    }

    // Сортировка по цене
    IO.println("\n=== СОРТИРОВКА ПО ЦЕНЕ (ОТ ДЕШЕВОГО К ДОРОГОМУ) ===");
    cinema.sortByPrice();
    cinema.printAllFilms();

    // Проверка equals() и hashCode()
    IO.println("\n=== ПРОВЕРКА EQUALS И HASHCODE ===");
    IO.println("film1 равен film4? " + film1.equals(film4));
    IO.println("hashCode film1: " + film1.hashCode());
    IO.println("hashCode film4: " + film4.hashCode());

    // Проверка зрителя
    Viewer viewer1 = new Viewer("Али", 18, "Ряд 5, Место 12");
    IO.println("\n" + viewer1.toString());
}
