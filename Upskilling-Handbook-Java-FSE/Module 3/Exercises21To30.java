import java.util.*;

// 21. Class and Object
class Student {
    String name;
    int age;

    Student(String n, int a) {
        name = n;
        age = a;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

// 22. Constructor
class Employee {
    String name;

    Employee(String name) {
        this.name = name;
    }

    void show() {
        System.out.println("Employee: " + name);
    }
}

// 23. Inheritance
class Animal {
    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog barks");
    }
}

// 24. Method Overriding
class Parent {
    void message() {
        System.out.println("Parent Method");
    }
}

class Child extends Parent {
    @Override
    void message() {
        System.out.println("Child Method");
    }
}

// 25. Interface
interface Shape {
    double area();
}

class Circle implements Shape {
    double r;

    Circle(double r) {
        this.r = r;
    }

    public double area() {
        return 3.14 * r * r;
    }
}

public class Exercises21To30 {

    public static void main(String[] args) {

        // 21
        System.out.println("===== Exercise 21 =====");
        Student s = new Student("Nithya", 20);
        s.display();

        // 22
        System.out.println("\n===== Exercise 22 =====");
        Employee e = new Employee("John");
        e.show();

        // 23
        System.out.println("\n===== Exercise 23 =====");
        Dog d = new Dog();
        d.sound();
        d.bark();

        // 24
        System.out.println("\n===== Exercise 24 =====");
        Child c = new Child();
        c.message();

        // 25
        System.out.println("\n===== Exercise 25 =====");
        Circle cir = new Circle(5);
        System.out.println("Area = " + cir.area());

        // 26. Exception Handling
        System.out.println("\n===== Exercise 26 =====");
        try {
            int x = 10 / 0;
        } catch (Exception ex) {
            System.out.println("Exception Caught");
        }

        // 27. ArrayList
        System.out.println("\n===== Exercise 27 =====");
        ArrayList<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("C++");

        for(String item : list)
            System.out.println(item);

        // 28. HashMap
        System.out.println("\n===== Exercise 28 =====");
        HashMap<Integer,String> map = new HashMap<>();
        map.put(1,"One");
        map.put(2,"Two");

        System.out.println(map);

        // 29. StringBuilder
        System.out.println("\n===== Exercise 29 =====");
        StringBuilder sb = new StringBuilder("Java");
        sb.append(" Programming");
        System.out.println(sb);

        // 30. Enum
        System.out.println("\n===== Exercise 30 =====");
        Day today = Day.MONDAY;
        System.out.println(today);
    }

    enum Day {
        MONDAY, TUESDAY, WEDNESDAY,
        THURSDAY, FRIDAY, SATURDAY, SUNDAY
    }
}