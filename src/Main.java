import java.util.*;

public class Main {3
    static ArrayList<Flight> flights = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        flights.add(new Flight("AA1", "New York", 500));
        flights.add(new Flight("KZ7", "Almaty", 150));
        flights.add(new Flight("TR5", "Istanbul", 300));

        while (true) {
            System.out.println("\n1.Список 2.Поиск 3.Сортировка 4.Бронь 0.Выход");
            System.out.print("Выбор: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                showFlights();
            } else if (choice == 2) {
                search();
            } else if (choice == 3) {
                sort();
            } else if (choice == 4) {
                book();
            } else if (choice == 0) {
                break;
            }
        }
    }

    static void showFlights() {
        for (Flight f : flights) {
            System.out.println(f);
        }
    }

    static void search() {
        System.out.print("Город: ");
        String city = sc.nextLine();
        for (Flight f : flights) {
            if (f.getDestination().equalsIgnoreCase(city)) {
                System.out.println("Найден: " + f);
            }
        }
    }

    static void sort() {
        Collections.sort(flights, new Comparator<Flight>() {
            @Override
            public int compare(Flight f1, Flight f2) {
                return Double.compare(f1.getPrice(), f2.getPrice());
            }
        });
        System.out.println("Отсортировано по цене!");
    }

    static void book() {
        System.out.print("Номер рейса: ");
        String num = sc.nextLine();
        for (Flight f : flights) {
            if (f.getFlightNumber().equals(num)) {
                System.out.print("Имя пассажира: ");
                String name = sc.nextLine();
                Passenger p = new Passenger(name, "test@mail.com", "P123");
                Booking b = new Booking(f, p);
                bookings.add(b);
                System.out.println("Готово!\n" + b);
                return;
            }
        }
        System.out.println("Рейс не найден!");
    }
}