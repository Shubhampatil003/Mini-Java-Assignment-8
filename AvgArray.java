import java.util.Scanner;

public class AvgArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter no. of elements : ");
		int n=sc.nextInt();
		System.out.println("Enter Array Elements : ");
		int arr[]=new int[n];
		
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		float sum=0;
		for(int i=0;i<arr.length;i++) {
			sum+=arr[i];
			
		}
		double avg=sum/n;
		System.out.println("Sum is : " + sum);
		System.out.println("Average of elements is : " + avg);

	}

}
