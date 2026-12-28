public abstract class MediaItem {
    private String title;
    private int durationMinutes;

    public MediaItem(String title, int durationMinutes) {
        this.title = title;
        this.durationMinutes = durationMinutes;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    // Абстрактный метод — наследники обязаны реализовать его сами
    public abstract double getFinalPrice();
}
