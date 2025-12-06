package pattern;
import java.util.Scanner;
public class InvertedPyramid {
	public static void main(String[]args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number is : ");
		int n=sc.nextInt();
		//int n=5;
		// UPPER PYRAMID
		for(int i=1;i<=n;i++) {
			for(int s=1;s<=n-i;s++)
				System.out.print(" ");
			for(int j=1;j<2*i;j++)
				System.out.print("*");
			System.out.println();
		}
		// LOWER PYRAMID
		for(int i=n-1;i>=1;i--) {
			for(int s=1;s<=n-i;s++)
				System.out.print(" ");
			for(int j=1;j<=2*i-1;j++)
				System.out.print("*");
			System.out.println();
		}
		sc.close();
	}
}
