import java.util.Scanner;

public class  moneyExchange_switch{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        double resultThaiBath ;

        System.out.print("enter money :");
        int money =sc.nextInt();

        System.out.print("enter money country to Japan(type j) or Vietnam(type v) to Thai (Bath) :");
        String country = sc.next();

         final double RATE_VIETANAM = 0.0012;
         final double RATE_JAPAN = 0.20;

        // if(country.equals("j")){
        //     System.out.println("You input money country is "+money+" jpy");
        //      resultThaiBath = money * RATE_JAPAN ;
        //      System.out.println("You money"+money+" jpy = "+resultThaiBath+ " baht Thai");
        // }else if(country.equals("v")){
        //     System.out.println("You input money country is "+money+" vn");
        //      resultThaiBath = money * RATE_VIETANAM ;
        //      System.out.println("You money"+money +" vn = "+resultThaiBath+" baht Thai");
        // }else{
        //     IO.print("You enter incorect country");
        // }

        switch(country){
            case "j","J" : resultThaiBath = money * RATE_JAPAN  ;
            System.out.println("You money"+money+" jpy = "+resultThaiBath+ " baht Thai");
            break ;

            case "v","V" : resultThaiBath = money * RATE_VIETANAM   ;
            System.out.println("You money"+money +" vn = "+resultThaiBath+" baht Thai");
            break ;

            default : IO.print("You enter incorect country");
        }
        
        sc.close();
    }
}