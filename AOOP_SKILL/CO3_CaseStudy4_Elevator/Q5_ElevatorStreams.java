// your code goes here
import java.util.*;
import java.util.stream.*;
public class Q5_ElevatorStreams {
    public static void main(String[] args) {
        List<Integer> requests = Arrays.asList(3, 7, 2, 9, 5);
        Stream<Integer> stream = requests.stream().filter(f -> f > 4);
        System.out.println("Stream is lazy until terminal operation:");
        List<Integer> result = stream.toList();
        System.out.println(result);
        System.out.println("Sequential: " + requests.stream().map(f -> f * 2).toList());
        System.out.println("Parallel: " + requests.parallelStream().map(f -> f * 2).toList());
        System.out.println("A stream is single-use. Parallel processing can cause race conditions when shared mutable data is changed.");
    }
}
