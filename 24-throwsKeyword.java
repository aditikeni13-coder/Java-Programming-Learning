public class Main {

    static void check() throws InterruptedException {
        Thread.sleep(2000);
        System.out.println("Hello Java");
    }

    public static void main(String[] args) {

        try {
            check();
        }
        catch (InterruptedException e) {
            System.out.println("An error occurred");
        }
    }
}
