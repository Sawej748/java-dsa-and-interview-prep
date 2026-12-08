package array;

/*
* Problem: Find the Kth largest and Kth smallest element in an array based on user input.
* Time Complexity: O(n log n) due to sorting
* Space Complexity: O(1)
*/

import java.util.Arrays;
import java.util.Scanner;

public class KthLargestAndSmallest {
	
	public static void kthLargestAndSmallest(int arr[],int k) {
		if(arr==null || arr.length==0) {
			System.out.println("array is empty");
			return;
		}
		
		if(k<=0||k>arr.length) {
			System.out.println("invalid input");
			return;
		}
		
		Arrays.sort(arr);
		int max=arr[arr.length-k];
		int min=arr[k-1];
		
		System.out.println(k+"th  max element of array is : "+max);
		System.out.println(k+"th  min element of array is : "+min);

	}
	
public static void main(String[] args) {
	
	int arr[]= {1,2,3,4,5,6};
	Scanner sc = new Scanner(System.in);
    System.out.print("Enter the value of K (1 to " + arr.length +")");
    int k = sc.nextInt();
    kthLargestAndSmallest(arr,k);
    
}
}
