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

    public void printViewerInfo() {
        IO.println("Зритель: " + name + ", Возраст: " + age + ", Место: " + seatNumber);
    }
}