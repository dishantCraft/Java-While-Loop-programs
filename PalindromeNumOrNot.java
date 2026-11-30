package whileLoop;

import java.util.Scanner;
public class PalindromeNumOrNot {
public static void main(String[]args) {
	Scanner sc= new Scanner (System.in);
	
	System.out.println("Enter the Digits :");
	int num=sc.nextInt();
	int fi=num;
	int rev=0;
	
	while(num!=0) {
		int lastd=num%10;
		rev=rev*10+lastd;
		num=num/10;
	}
	if(rev==fi) {
		System.out.println("The Number is a Palindrome");
	}else {
		System.out.println("The Number is not a Palindrome");
	}
}
}
