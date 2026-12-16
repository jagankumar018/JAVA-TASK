import java.util.Scanner;
public class Main{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.print("Enter a number:");
int num=sc.nextInt();
System.out.println("=====NUMBER ANALYSIS=====");

System.out.println("Original Number:"+num);
int temp=num;
int original=num;
int count=0;
int sum=0;
int reverse=0;
int fact=1;
int temp1=num;
int c=0;
int arm=0;
while(temp>0)
{
int digit=temp%10;
sum+=digit;
reverse=reverse*10+digit;
temp=temp/10;
count+=1;
}
System.out.println("sum:"+sum);
System.out.println("reverse of number:"+reverse);
System.out.println("digit count:"+count);

if(reverse==original)
{
System.out.println("palindrome:yes");
}
else
{
System.out.println("palindrome:no");
}

//armstrong
while (temp1>0)
{
int digit=temp1%10;
arm+=Math.pow(digit,count);
temp1=temp1/10;
}
System.out.println(arm);
if(arm==original)
{
System.out.println("Armstrong: yes");
}
else
{
System.out.println("Armstrong:No");
}



//prime
for(int i=1;i<=original;i++)
{
if(original%i==0)
{
c+=1;
}
}
if(c==2)
{
System.out.println("prime:yes");
}
else
{
System.out.println("prime:no");
}


//factorial
for(int i=1;i<=sum;i++)
{
fact*=i;
}
System.out.println("Factorial of Digit Sum:"+fact);

}}


