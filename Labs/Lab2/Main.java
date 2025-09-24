package Lab2;

public class Main {
    public static void main(String[] args) {
        // Створення масиву поїздів
        Train[] trains = {
                new Train("Kyiv", 101, "08:30", 50, 20, 40, 10),
                new Train("Lviv", 202, "12:45", 0, 30, 25, 5),
                new Train("Odesa", 303, "15:20", 60, 10, 15, 2),
                new Train("Kyiv", 404, "18:10", 0, 40, 30, 8),
                new Train("Kharkiv", 505, "20:00", 70, 25, 20, 0),
                new Train("Lviv", 606, "22:15", 15, 35, 10, 3)
        };


        // Виклики методів
        System.out.println("a) Trains to Kyiv:");
        printTrainsByDestination(trains, "Kyiv");

        System.out.println("\nb) Trains to Lviv after 18:00:");
        printTrainsByDestinationAfterTime(trains, "Lviv", "18:00");

        System.out.println("\nc) Trains to Odesa with common seats:");
        printTrainsWithCommonSeats(trains, "Odesa");
    }

    // a) список поїздів, які прямують до заданого пункту призначення
    public static void printTrainsByDestination(Train[] trains, String destination) {
        for (Train train : trains) {
            if (train.getDestination().equalsIgnoreCase(destination)) {
                System.out.println(train);
            }
        }
    }

    // b) список поїздів, які прямують до заданого пункту призначення та відправляються після заданої години
    public static void printTrainsByDestinationAfterTime(Train[] trains, String destination, String time) {
        for (Train train : trains) {
            if (train.getDestination().equalsIgnoreCase(destination) &&
                    train.getDepartureTime().compareTo(time) > 0) {
                System.out.println(train);
            }
        }
    }

    // c) список поїздів, які відправляються до заданого пункту призначення та мають загальні місця
    public static void printTrainsWithCommonSeats(Train[] trains, String destination) {
        for (Train train : trains) {
            if (train.getDestination().equalsIgnoreCase(destination) &&
                    train.getCommonSeats() > 0) {
                System.out.println(train);
            }
        }
    }
}
