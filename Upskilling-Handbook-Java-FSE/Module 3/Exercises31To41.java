import java.io.*;
import java.time.*;
import java.util.*;
import java.util.stream.*;

record StudentRecord(int id, String name) {}

public class Exercises31To41 {

    public static void main(String[] args) throws Exception {

        // 31. File Writing
        System.out.println("===== Exercise 31 =====");
        FileWriter fw = new FileWriter("sample.txt");
        fw.write("Hello File Handling");
        fw.close();
        System.out.println("Data Written");

        // 32. File Reading
        System.out.println("\n===== Exercise 32 =====");
        BufferedReader br =
                new BufferedReader(new FileReader("sample.txt"));
        String line;
        while((line = br.readLine()) != null)
            System.out.println(line);
        br.close();

        // 33. Thread Creation
        System.out.println("\n===== Exercise 33 =====");
        Thread t = new Thread(() ->
                System.out.println("Thread Running"));
        t.start();
        t.join();

        // 34. Lambda Expression
        System.out.println("\n===== Exercise 34 =====");
        Runnable r = () ->
                System.out.println("Lambda Executed");
        r.run();

        // 35. Stream API
        System.out.println("\n===== Exercise 35 =====");
        List<Integer> nums =
                Arrays.asList(1,2,3,4,5,6);

        nums.stream()
            .filter(x -> x % 2 == 0)
            .forEach(System.out::println);

        // 36. Optional
        System.out.println("\n===== Exercise 36 =====");
        Optional<String> name =
                Optional.of("Java");
        System.out.println(name.orElse("Empty"));

        // 37. LocalDate
        System.out.println("\n===== Exercise 37 =====");
        LocalDate today = LocalDate.now();
        System.out.println(today);

        // 38. LocalTime
        System.out.println("\n===== Exercise 38 =====");
        LocalTime time = LocalTime.now();
        System.out.println(time);

        // 39. Record Class
        System.out.println("\n===== Exercise 39 =====");
        StudentRecord s =
                new StudentRecord(1,"Nithya");
        System.out.println(s);

        // 40. Parallel Stream
        System.out.println("\n===== Exercise 40 =====");
        IntStream.range(1,10)
                 .parallel()
                 .forEach(System.out::println);

        // 41. Virtual Thread (Java 21+)
        System.out.println("\n===== Exercise 41 =====");
        Thread vt = Thread.startVirtualThread(() ->
                System.out.println("Virtual Thread Running"));
        vt.join();
    }
}