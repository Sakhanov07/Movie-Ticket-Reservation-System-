void main() {
    Film film1 = new Film("Интерстеллар", "Фантастика", 169, 2500.0);
    Film film2 = new Film("Бэтмен", "Боевик", 176, 2200.0);

    Viewer viewer1 = new Viewer("Али", 18, "Ряд 5, Место 12");
    Viewer viewer2 = new Viewer("Аскар", 19, "Ряд 5, Место 13");

    Cinema cinema1 = new Cinema("Chaplin Cinemas", "ТРЦ Хан Шатыр", 3);

    IO.println("=== ИНФОРМАЦИЯ О КИНОТЕАТРЕ ===");
    cinema1.printCinemaInfo();

    IO.println("\n=== СПИСОК ФИЛЬМОВ ===");
    film1.printFilmInfo();
    film2.printFilmInfo();

    IO.println("\n=== ЗРИТЕЛИ ===");
    viewer1.printViewerInfo();
    viewer2.printViewerInfo();

    IO.println("\n=== ОБНОВЛЕНИЕ ЦЕНЫ ===");
    film2.setTicketPrice(2500.0);
    IO.println("Новая цена на фильм '" + film2.getTitle() + "': " + film2.getTicketPrice() + " тг");

    IO.println("\n=== СРАВНЕНИЕ ФИЛЬМОВ ===");
    if (film1.getTicketPrice() == film2.getTicketPrice()) {
        IO.println("Билеты на фильмы '" + film1.getTitle() + "' и '" + film2.getTitle() + "' стоят одинаково.");
    } else if (film1.getTicketPrice() > film2.getTicketPrice()) {
        IO.println("Билет на '" + film1.getTitle() + "' дороже, чем на '" + film2.getTitle() + "'.");
    } else {
        IO.println("Билет на '" + film2.getTitle() + "' дороже, чем на '" + film1.getTitle() + "'.");
    }

    if (film1.getDurationMinutes() > film2.getDurationMinutes()) {
        IO.println("Фильм '" + film1.getTitle() + "' идет дольше.");
    } else {
        IO.println("Фильм '" + film2.getTitle() + "' идет дольше.");
    }
}