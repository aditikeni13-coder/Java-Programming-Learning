class Student {

    private int age = 18;

    public int getAge() {
        return age;
    }

    public void setAge(int a) {
        age = a;
    }
}

public class Main {
    public static void main(String[] args) {

        Student s = new Student();

        System.out.println(s.getAge());

    }
}
