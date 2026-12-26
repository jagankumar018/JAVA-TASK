import java.util.Scanner;

public class ShoppingDiscountCalc {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("purchase Amount: ");
        int amount=sc.nextInt();
        System.out.println("Member or Not: ");
        boolean membership=sc.nextBoolean();
        int discount;
        int total;

        if(amount<1000){
            total=amount;
            if(membership){
                total=amount-amount*5/100;
            }
            System.out.println("Purchase Amount"+amount);
            System.out.println("Discount:0%");
            System.out.println("premium Discount:"+(membership?"5%":"0%"));
            System.out.println("Final Amount:"+total);
        }
        else if(amount>=1000 && amount<5000){
            total=amount-amount*10/100;
            if(membership){
                total=total-total*5/100;
            }
            System.out.println("Purchase Amount"+amount);
            System.out.println("Discount:10%");
            System.out.println("premium Discount:"+(membership?"5%":"0%"));
            System.out.println("Final Amount:"+total);
        }
        
        else if(amount>=5000 && amount<10000){
            total=amount-amount*20/100;
            if(membership){
                total=total-total*5/100;
            }
            System.out.println("Purchase Amount"+amount);
            System.out.println("Discount:20%");
            System.out.println("premium Discount:"+(membership?"5%":"0%"));
            System.out.println("Final Amount:"+total);
           

        }
        else{
             total=amount-amount*30/100;
            if(membership){
                total=total-total*5/100;
            }
            System.out.println("Purchase Amount"+amount);
            System.out.println("Discount:30%");
            System.out.println("premium Discount:"+(membership?"5%":"0%"));
            System.out.println("Final Amount:"+total);

        }
    }
}
