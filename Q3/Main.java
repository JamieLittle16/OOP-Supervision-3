import java.util.*;

public class Main {
  public static void main(String[] args) {
    List<Car> garage = new ArrayList<>();
    garage.add(new Car("Ford", 5));
    garage.add(new Car("Toyota", 2));
    garage.add(new Car("Ford", 2));

    Comparator<Car> customComparator = Comparator
        .comparing(Car::getManufacturer)
        .thenComparingInt(Car::getAge);

    garage.sort(customComparator);
    for (Car c : garage) {
      System.out.println(c);
    }
  }
}
