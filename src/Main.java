public class Main {
    public static void main(String[] args) {
        Car car1 = new Car("GLE", "BMW", 2020, 350000, "white", 5);
        Car car2 = new Car("GLC", "BMW", 2023, 200000, "silver", 3);
        System.out.println(car1);
        System.out.println(car2);
        System.out.println("Color of car1: " + car1.getColor());
        car1.setColor("black");
        System.out.println("Are these objects equal? " + car1.equals(car2));
        System.out.println("The HashCode of car1 is: " + car1.hashCode());
        System.out.println("The HashCode of car2 is: " + car2.hashCode());
    }
}