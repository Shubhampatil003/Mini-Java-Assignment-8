import java.util.Scanner;

public class MaxArray {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter No. of Elements :");
		int n=sc.nextInt();
		System.out.println("Enter Array Elements :");
		int arr[]=new int[n];
		
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		
		int max=Integer.MIN_VALUE;
		for(int i=0;i<arr.length;i++) {
			
			if(arr[i]>max) {
				max=arr[i];
			}
			
		}
		System.out.println("Maximum Element in a given Array is : " + max);
		

	}

}
