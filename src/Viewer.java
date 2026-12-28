import java.util.Objects;

public class Viewer {
    private String name;
    private int age;
    private String seatNumber;

    public Viewer(String name, int age, String seatNumber) {
        this.name = name;
        this.age = age;
        this.seatNumber = seatNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void setSeatNumber(String seatNumber) {
        this.seatNumber = seatNumber;
    }

    @Override
    public String toString() {
        return "Зритель: " + name + ", Возраст: " + age + ", Место: " + seatNumber;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Viewer viewer = (Viewer) o;
        return age == viewer.age &&
               Objects.equals(name, viewer.name) &&
               Objects.equals(seatNumber, viewer.seatNumber);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age, seatNumber);
    }
}
