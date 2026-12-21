import java.util.Scanner;

public class Ex14 {
    public static void main() {
        Scanner input = new Scanner(System.in);

        try{
            String gender = input.next();
            checkGender(gender);
        }catch (Exception e){
            System.out.println(e.getMessage());
        }finally {
            System.out.println("Program finished!");
        }
    }
    public static void checkGender(String gender) throws Exception{
        if(!gender.equalsIgnoreCase("m") && !gender.equalsIgnoreCase("f")) {
            throw new Exception("Only men or women are allowed!");
        }else System.out.println("Access granted!");
    }

}
