import java.util.Scanner;


class Node{
    int PatientId;
    Node next;

    Node(int PatientId){
        this.PatientId=PatientId;
        this.next=null;
    }
}

class queue{
    Node head=null;

    void Addfront(int PatientId){
        Node newpatient=new Node(PatientId);

        if(head==null){
            head=newpatient;
            System.out.println("Patient registered Successfully");
            return ;

        }

        else{
            Node temp=head;
            head=newpatient;
            head.next=temp;
            System.out.println("Patient registered Successfully");
        }
    }


    void AddEnd(int PatientId){
        Node newpatient=new Node(PatientId);

        if(head==null){
            head=newpatient;
            System.out.println("Patient registered Successfully");
            return ;
            

        }

        else{
            Node temp=head;
            while(temp.next!=null){
                temp=temp.next;
            }
            temp.next=newpatient;
            System.out.println("Patient registered Successfully");


        }
        
            

    }

    void Discharge(int PatientId){
        
        if(head.PatientId==PatientId){
            head=head.next;
            System.out.println("patient Discharged Successfully");
        }

        else{
            Node temp=head;
            while(temp.next.PatientId!=PatientId){
                temp=temp.next;
            }
            temp.next=temp.next.next;
            System.out.println("patient Discharged Successfully");
            
        }
    }

    void search(int patientId){
        int position=0;
        Node temp=head;
        while(temp!=null){
             position++;
            if(temp.PatientId==patientId){
                System.out.println("patient Found");
                System.out.println("patient Id "+patientId);
                System.out.println("Queue position "+position);
                return;
            }
           
            else{
                temp=temp.next;
            }

        }
        System.out.println("Patient Not Found");
    }

    void display(){
        Node temp=head;

        while(temp!=null){
            System.out.println(temp.PatientId+"--->");
            temp=temp.next;



        }
        System.out.println("null");
    }
}

public class Hospital{
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        int ch;

        queue p =new queue();

        System.out.println("1.Emergency Registeration");
        System.out.println("2.Normal registeration");
        System.out.println("3.patient Discharge");
        System.out.println("4.Search patient");
        System.out.println("5.Display Queue");
        System.out.println("Exit");
        while (true) { 
            System.out.println("Enter Your Choice:");
            ch=sc.nextInt();
            if(ch!=6){
                switch(ch){
                    case 1:
                    System.out.println("Enter Patient Id:");
                    int patientId=sc.nextInt();
                    p.Addfront(patientId);
                    break;

                    case 2:
                    System.out.println("Enter Patient Id:");
                    patientId=sc.nextInt();
                    p.AddEnd(patientId);
                    break;

                    case 3:
                    System.out.println("Enter Patient Id:");
                    patientId=sc.nextInt();
                    p.Discharge(patientId);
                    break;

                    case 4:
                    System.out.println("Enter Patient Id:");
                    patientId=sc.nextInt();
                    p.search(patientId);
                    break;

                    case 5:
                    p.display();
                    break;

                    default:
                    System.out.println("Enter a Valid choice !!!");
                    break;
                }
            }
            else{
                System.out.println("Exit");
                break;
            }
        }
    }
}
