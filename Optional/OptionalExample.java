
import java.util.Optional;

public class OptionalExample {

    public static void main(String[] args) {

        Optional<String> name = Optional.of("Tharun");

        System.out.println("Name: " + name);

        System.out.println("Present: " + name.isPresent());

        System.out.println("Value: " + name.get());
      
        Optional<String> empty = Optional.empty();

        System.out.println("Empty: " + empty);

        System.out.println("Default: " +
                empty.orElse("Guest"));

        name.ifPresent(n ->
                System.out.println("Welcome " + n));

        System.out.println("Uppercase: " +
                name.map(String::toUpperCase).get());

        System.out.println("Filter: " +
                name.filter(n -> n.startsWith("T")));
    }
}
