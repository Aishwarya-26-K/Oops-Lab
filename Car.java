public class Car {
 String model;
 String color;
 public Car(String model, String color) {
 this.model = model;
 this.color = color;
 }

 void start() {
 if (model == null || model.trim().isEmpty()) {
 System.out.println("Car started (but model not shown)");
 } else {
 System.out.println("Car started");
 }
 }

 void stop() {
 System.out.println("Car stopped");
 }

 public static void main(String[] args) {

 Car car1 = new Car("Tesla", "Red");
 car1.start();

 Car car2 = new Car("BMW", "Black");
 car2.start();

 Car car3 = new Car("", "Blue");
 car3.start();

 Car car4 = new Car("Audi", "White");
 System.out.println("nothing");

 Car car5 = new Car("Honda", "Silver");
 car5.stop();
 }
}