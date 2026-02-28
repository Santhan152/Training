class Student {
    String name;

    void display() {
        System.out.println("Student name: " + name);
    }
}

public class object {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        s1.name = "Alice";
        s2.name = "Bob";

        s1.display();
        s2.display();
    }
}