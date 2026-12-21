import java.util.Scanner;
import java.util.Arrays;
public class Main{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("Enter number of rooms:");
int n=sc.nextInt();
System.out.println("enter room key number");
int[] key=new int[n];

for(int i=0;i<10;i++){
key[i]=sc.nextInt();
}
for(int i=0;i<key.length;i++)
{
for(int j=i+1;j<key.length;j++)
{
if(key[i]==key[j]){
if(key[i]<key[i+1]){
System.out.println("Duplicate key:"+key[i]);
System.out.println("missing key:"+(j+1));
}
else{
System.out.println("Duplicate key:"+key[i]);
System.out.println("missing key:"+(i+1));
}

}
}
}
}}


