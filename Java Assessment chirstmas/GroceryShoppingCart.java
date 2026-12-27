import java.util.ArrayList;
import java.util.Scanner;

public class GroceryShoppingCart {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int total=0;
        ArrayList<Integer> ProductPrices=new ArrayList<>();
        System.out.println("Enter number of products:");
        int n=sc.nextInt();

        for(int i=0;i<n;i++){
            int e=sc.nextInt();
            ProductPrices.add(e);
        }
        int max=ProductPrices.get(0);
        int min=ProductPrices.get(0);
        for(int num:ProductPrices){
            total+=num;
            if(num>max){
                max=num;
            }
            if(num<min){
                min=num;
            }
        }
        System.out.println("Product Prices:"+ProductPrices);
        System.out.println("Total Price:"+total);
        System.out.println("Highest Price"+max);
        System.out.println("Lowest Price:"+min);


    
        

    }
}
