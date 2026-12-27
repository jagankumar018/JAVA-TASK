import java.util.ArrayList;
import java.util.Scanner;
public class ContactManagementApplication {
    public static void main(String[] args) {
        ArrayList<String> Contact=new ArrayList<>();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Number Of Contacts:");
        int n=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Contact Name:");
        for(int i=0;i<n;i++){
            String N=sc.nextLine();
            Contact.add(N);

        }
        System.out.println("Enter a Contact to Search:");
        String Search=sc.nextLine();
        System.out.println("Enter old Contact:");
        String old=sc.nextLine();
        System.out.println("Enter new Contact:");
        String New=sc.nextLine();
        System.out.println("Enter contact to delete");
        String Del=sc.nextLine();

        if(Contact.contains(Search)){
            System.out.println("Contact found"+Search);
        }
        else{
            System.out.println("Contact Not found"+Search);

        }
        int index=Contact.indexOf(old);
        Contact.set(index,New);
        System.out.println("Contact Updated Successfully");
        
        index=Contact.indexOf(Del);
        Contact.remove(index);
        System.out.println("Conatact Deleted Successfully");

        System.out.println("Final Contacts"+Contact);

    }
}
