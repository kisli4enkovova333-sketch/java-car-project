import java.util.Calendar;

public class Main {
    public static void main(String[] args){
        Car[] cars = {
            new Car(1, "Toyota", "Camry", 2020, "Black", 25000, "2AD"),
            new Car(2, "Honda", "Civic", 2021, "Red", 22000, "3AD"),
            new Car(3, "Toyota", "RAV4", 2019, "Blue", 28000, "M3C")
        };
        Car[] toyotaCars = getCarByBrend(cars, "Toyota");
        System.out.println("Машины марки Toyota:");
        for (Car car : toyotaCars) {
            System.out.println(car.getBrand() + " " + car.getModel() + " " + car.getYear());
        }
    } 
    public static Car[] getCarByBrend(Car[] cars, String brend) {
        int count = 0;
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brend)) {
                count++;
            }
        }
        Car[] result = new Car[count];
        int index = 0;
        
        for (Car car : cars) {
            if (car.getBrand().equalsIgnoreCase(brend)) {
                result[index] = car;
                index++;
            }
        }

        return result;
    }
    public static Car[] getCarByBrendAndYearOperational(Car[] cars, String brend, int years) {
    int currentYear = getCurrentYear();
    int count = 0;
    for (Car car : cars) {
            int yearsOperational = currentYear - car.getYear();
            if (car.getBrand().equalsIgnoreCase(brend) && yearsOperational > years) {
                count++;
            }
        }
    Car[] result = new Car[count];
        int index = 0;
        
        for (Car car : cars) {
            int yearsOperational = currentYear - car.getYear();
            if (car.getBrand().equalsIgnoreCase(brend) && yearsOperational > years) {
                result[index] = car;
                index++;
            }
        }

        return result;
    }
    private static int getCurrentYear() {
        return Calendar.getInstance().get(Calendar.YEAR);
    }
}