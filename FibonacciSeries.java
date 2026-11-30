package whileLoop;

import java.util.Scanner;
public class FibonacciSeries {
public static void main(String[]args) {
Scanner sc= new Scanner(System.in);
IO.println("Enter how many terms");
int n = sc.nextInt();
int a=1;
int b=0;
int sum=1;
for(int i=0;i<n;i++) {
	System.out.println(sum+" ");
	sum = a+b;
	b=a;
	a=sum;
}
   

}
}
