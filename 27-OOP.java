public class Car {
    String colour = "Red";

    public static void main(String[] args) {
        Car c1 = new Car();
        Car c2 = new Car();

        c2.colour = "Blue";

        System.out.println(c1.colour);
        System.out.println(c2.colour);
    }

}
