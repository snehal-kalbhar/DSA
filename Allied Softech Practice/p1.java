import java.util.*;

class Demo{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array :");
		int size=sc.nextInt();
		int arr[]=new int[size];
		System.out.println("Enter Array Elements : ");
		for(int i=0; i<arr.length; i++){
			arr[i]=sc.nextInt();
			System.out.println();
		}
		System.out.println("Enter Target");
		int target=sc.nextInt();
		ArrayList al=new ArrayList();
		for(int start=0; start<arr.length; start++){
			for(int end=start; end<arr.length; end++){
				int sum=0;
				for(int k=start; k<=end; k++){
					sum+=arr[k];
					al.add(arr[k]);
				}
				if(sum==target){
					System.out.println(al);	
				}
				al.clear();
			}
		}
	}
}