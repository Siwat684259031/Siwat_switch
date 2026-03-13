import com.npru.se.Hello;
import java.util.Scanner;

public class  input_number{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        System.out.print("enter number :");
        int num =sc.nextInt();
        System.out.println("You input number :"+num);

        sc.close();

        Hello greet = new Hello();
        greet.greeitng();
        greet.greetingVietnam();
        greet.greetingThailand();
        greet.greetingLaos();
        String resultJapan = greet.greetingJapan();
        IO.print(resultJapan);
    }
}

