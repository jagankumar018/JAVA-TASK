
import java.lang.classfile.instruction.SwitchCase;
import java.util.Scanner;

class Node{
    int RegId;
    Node next;

    Node(int RegId){
        this.RegId=RegId;
        this.next=null;
    }
}

class LinkedList{
    Node head=null;

    void RegisterAtbeggin(int RegId){
        Node newReg=new Node(RegId);

        if(head==null){
            head=newReg;
            System.out.println("Student Registered Successfully");
        }
        else{
            Node temp=head;
            head=newReg;
            head.next=temp;
            System.out.println("Student Registered Successfully");
        }
    }

    void RegisterAtEnd(int RegId){
        Node newReg=new Node(RegId);

        Node temp=head;

        if(head==null){
            head=newReg;
            System.out.println("Student Registered Successfully");
        }
        

        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newReg;
        System.out.println("Student Registered Successfully");

    }

    void cancel(int RegId){
        Node temp=head;
        
        if(head.RegId==RegId){
            head=head.next;
            
        }
        else{
            while(temp.next.RegId!=RegId){
                temp=temp.next;
            }
            temp.next=temp.next.next;
        }
    }

    void Search(int RegId){

        Node temp=head;

        while(temp!=null){
            if(temp.RegId==RegId){
                System.out.println("Registeration id "+RegId+" Found");
                return ;
            }
            temp=temp.next;
        }
        System.err.println("Registeration id "+RegId+" Not Found");
    }
    void Display(){
        Node temp=head;

        while(temp!=null){
            System.out.print(temp.RegId+"-->");
            temp=temp.next;
        }
        System.out.println("null");
    }
}
public class college{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        LinkedList reg =new LinkedList();

        System.out.println("1. Register at Beginning");
        System.out.println("2. Register at End"); 
        System.out.println("3. Cancel Registration"); 
        System.out.println("4. Search Registration"); 
        System.out.println("5. Display Registrations");     
        System.out.println("6. Exit");
        
        while (true) { 
            System.out.println("Enter your choice:");
            int c= sc.nextInt();
            if(c!=6){
                
                switch(c){
                    case 1:
                    System.out.println("Enter Registration ID:");
                    int RegId=sc.nextInt();
                    reg.RegisterAtbeggin(RegId);
                    break;

                 case 2:
                System.out.println("Enter Registration ID:");
                RegId=sc.nextInt();
                reg.RegisterAtEnd(RegId);
                break;

                case 3:
                System.out.println("Enter Registration ID:");
                RegId=sc.nextInt();
                reg.cancel(RegId);
                break;

                case 4:
                System.out.println("Enter Registration ID:");
                RegId=sc.nextInt();
                reg.Search(RegId);
                break;

                case 5:
                reg.Display();
                break;

                default:
                System.err.println("!!! Invalid Choice !!!");
                break;



            }
                        
        }
        else{
            System.out.println("ThanK You !");
            break;
        }
    }
        

  
        
    }
}