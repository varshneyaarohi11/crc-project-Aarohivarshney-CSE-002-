import java.util.*;
class Project13{
public static void main(String args[]){
Scanner s=new Scanner(System.in);

System.out.println("1. USD to INR");
System.out.println("2. INR to USD");
System.out.println("3. USD to EUR");
System.out.println("4. EUR to USD");
System.out.println("5. INR to EUR");
System.out.println("6. EUR to INR");

System.out.print("Enter choice: ");
int ch=s.nextInt();

System.out.print("Enter amount: ");
double a=s.nextDouble();

double r=0;

switch(ch){
case 1:
r=a*83.0;
System.out.println("INR = "+r);
break;

case 2:
r=a/83.0;
System.out.println("USD = "+r);
break;

case 3:
r=a*0.92;
System.out.println("EUR = "+r);
break;

case 4:
r=a/0.92;
System.out.println("USD = "+r);
break;

case 5:
r=a*0.011;
System.out.println("EUR = "+r);
break;

case 6:
r=a/0.011;
System.out.println("INR = "+r);
break;

default:
System.out.println("Invalid choice");
}
}
}