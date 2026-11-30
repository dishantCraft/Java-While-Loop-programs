package whileLoop;

import java.util.Scanner;
public class XylemorPhloemNum {
public static void main(String[]args) {
	Scanner sc=new Scanner (System.in);
	System.out.println("Enter the Digits :");
	int num=sc.nextInt();
	int sum1=0;
	int sum2=0;
	
	 sum1=num%10;
	 num=num/10;
	 
	 while(num>9) {
		 int lastd=num%10;
		 sum2=sum2+lastd;
		 num=num/10;
	 }
	 if(sum1==sum2) {
		 System.out.println("Xylem Number :");
	}else  {
		 System.out.println("Phloem Number :");

	
}
}
}


