import java.util.Scanner;

public class SumArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no. of Elements : ");
		int n=sc.nextInt();
		System.out.println("Enter Array Elements : ");
		int arr[]=new int[n];
		
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			sum+=arr[i];
		}
		System.out.println("Sum of Array elements is : " + sum);

	}

}
