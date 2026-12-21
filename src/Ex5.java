import java.util.Scanner;

public class Ex5 {
    public static void main() {
        Scanner inp = new Scanner(System.in);
        System.out.println("Introduceti nr de el: ");
        int n = inp.nextInt();
        int[] arr = new int[n];
        int s = 0;
        for(int i = 0; i < n; i++){
            System.out.print("Introdu nr " + (i + 1) + ": ");
            int b = inp.nextInt();
            s+=b;
        }
        System.out.println("Suma: " + s);
    }
}
