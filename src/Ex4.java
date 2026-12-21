import java.util.Scanner;

public class Ex4 {
    public static void main() {
        Scanner inp = new Scanner(System.in);
        int a = inp.nextInt();
        int b = inp.nextInt();
        int c = inp.nextInt();
        if(a == b && b == c) System.out.println("Toate egale");
        else if(a != b && b != c) System.out.println("Toate diferite");
        else System.out.println("Nici egale nici diferite");
    }
}
