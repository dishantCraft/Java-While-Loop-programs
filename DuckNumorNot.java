package whileLoop;

import java.util.Scanner;
public class DuckNumorNot {
public static void main(String[]args) {

Scanner sc=new Scanner(System.in);
System.out.println("Enter the value :");
int num=sc.nextInt();

boolean isDuck=false;
while(num!=0) {
	int lastd=num%10;
	if(lastd==0) {
		isDuck=true;
		break;
	}
	num=num/10;
}
if(isDuck) {
    System.out.println("Duck Number");
}
else {
    System.out.println("Not Duck Number");
}
	
}
}
