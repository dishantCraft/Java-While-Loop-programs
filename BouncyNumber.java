package whileLoop;

import java.util.Scanner;
public class BouncyNumber {
public static void main(String[]args) {
Scanner sc=new Scanner(System.in);
System.out.println("Enter the value :");
int num=sc.nextInt();
boolean isIncreasingOrder=true;
boolean isDecreasingOrder=true;
int previous=num%10;
num=num/10;

while(num!=0) {
	int lastd=num%10;
	if(lastd>previous)isIncreasingOrder=false;
	if(lastd<previous)isDecreasingOrder=false;
	previous=lastd;
	num=num/10;
}
if(!isIncreasingOrder && !isDecreasingOrder) {
    System.out.println("Bouncy Number");
}
else {
    System.out.println("Not a Bouncy Number");
}

}
}
