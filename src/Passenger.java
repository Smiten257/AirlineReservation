public class Passenger extends Person {
    private String passportNumber;

    public Passenger(String name, String email, String passportNumber) {
        super(name, email);
        this.passportNumber = passportNumber;
    }

    @Override
    public String getRole() { return "Пассажир"; }

    @Override
    public String toString() {
        return super.toString() + ", Паспорт: " + passportNumber;
    }
}