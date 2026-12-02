import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       /* Customer customer = new Customer(1,"Aura","Laura","+1234567890", "aura@gmail.com");
        Customer customer1 = new Customer(2,"Alice","Nowname","+0987654321","alice@gmail.com");
        Car car = new Car("WBA3B1C50DF123456","bmw","m3", 2019, "AAA231CD", customer);
        Car car1 = new Car("WBA3B1C50DF123457","audi","", 2000, "BBB1234W",customer );
        Car car2 = new Car("WBA3B1C50DF123458", "toyota", "", 2019, "CCC123WW", customer1);
        System.out.println(car.toString());
        System.out.println(car2.toString());
        System.out.println(customer1.toString());*/

        Customer customer = new Customer(1,"Jan","Kowalski", "+481233257","jankowalski@gmail.com");
        Car car = new Car("WBA3B1C50DF123450","bmw","x5", 2020,"BCA1878B", customer);
        Mechanic mechanic = new Mechanic(1,"Laur","Dion","engines", 5);
        Part part = new Part(1,"filter", "w21", 100.0, 3);
        Part part2 = new Part(2,"oil", "b2", 130.0, 2);
        Repair repair = new Repair(1,car,mechanic,"Oil change", 150,RepairStatus.IN_PROGRESS, LocalDate.now());
        repair.addPart(part);
        repair.addPart(part2);
        System.out.println( repair.toString());

    }
}