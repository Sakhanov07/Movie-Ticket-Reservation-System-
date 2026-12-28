public class SpecialScreening extends Film {
    private String format;
    private double extraFee;

    public SpecialScreening(String title, String genre, int durationMinutes, double ticketPrice, String format, double extraFee) {
        super(title, genre, durationMinutes, ticketPrice);
        this.format = format;
        this.extraFee = extraFee;
    }

    public String getFormat() {
        return format;
    }

    public void setFormat(String format) {
        this.format = format;
    }

    public double getExtraFee() {
        return extraFee;
    }

    public void setExtraFee(double extraFee) {
        this.extraFee = extraFee;
    }

    @Override
    public double getFinalPrice() {
        return getTicketPrice() + extraFee;
    }

    @Override
    public String toString() {
        return "Спецпоказ [" + format + "]: " + getTitle() + " | Жанр: " + getGenre() +
                " | Длительность: " + getDurationMinutes() + " мин. | Итоговая цена: " + getFinalPrice() + " тг";
    }
}
