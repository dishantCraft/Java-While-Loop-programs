package whileLoop;

import java.util.Scanner;
public class ArmstrongNumber {
public static void main(String[]args) {
Scanner sc=new Scanner(System.in);
System.out.println("ENter the value :");
int num=sc.nextInt();
int temp=num;
int count=0;
while(num!=0) {
	count++;
	num=num/10;
}
num=temp;
int sum=0;
while(num!=0) {
	int product=1;
	int lastd=num%10;
	for(int i=1;i<=count;i++) {
		product=product*lastd;	
	}
	sum=sum+product;
	num=num/10;
}
if(sum == temp) {
    System.out.println("Armstrong Number");
} else {
    System.out.println("Not Armstrong Number");
}
	
}
}
