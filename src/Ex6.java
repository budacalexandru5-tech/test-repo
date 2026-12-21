import java.util.Locale;

public class Ex6 {
    public static void main() {
        String prop = "Maine este ziua de marti si este 21 decembrie";
        System.out.println("Prima aparitie : " + prop.toLowerCase(Locale.ROOT).indexOf('m'));
        System.out.println("Ultima aparitie : " + prop.lastIndexOf('m'));

    }
}
