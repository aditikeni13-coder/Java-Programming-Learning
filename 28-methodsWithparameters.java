public class Student {

    void greet(String name) {
        System.out.println("Hello " + name);
    }

    public static void main(String[] args) {
        Student s1 = new Student();

        s1.greet("Rahul");
        s1.greet("Priya");
    }

}
