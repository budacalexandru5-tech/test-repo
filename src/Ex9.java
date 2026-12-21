public class Ex9 {
    public static void main() {
        Ex9 obj = new Ex9();
        System.out.println("Perimetrul dreptunghiului cu L = 2 si l = 3: " + obj.perimetru(2, 3));
    }
    public int perimetru(int L, int l){
        return 2 * (L + l);
    }
}
