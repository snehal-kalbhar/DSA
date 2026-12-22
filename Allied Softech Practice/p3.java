import java.util.*;

class Demo{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array :");
		int size=sc.nextInt();
		int arr[]=new int[size];
		int freq[]=new int[arr.length];
		System.out.println("Enter Array Elements : ");
		for(int i=0; i<arr.length; i++){
			arr[i]=sc.nextInt();
			System.out.println();
		}
		int pos=0;
		int neg=1;
		int end=arr.length-1;
		for(int i=0; i<arr.length; i++){
			if(arr[i]>=0 && pos<arr.length){
				freq[pos]=arr[i];
				pos+=2;
			}else if(arr[i]<0 && neg<arr.length){
				freq[neg]=arr[i];
				neg+=2;
			}else{
				freq[end]=arr[i];
				end--;
			}

		}
		System.out.println(Arrays.toString(freq));
	}
}