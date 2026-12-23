import java.util.*;
class Demo{
	public static void main(String[]args){
		int arr[]={2,8,2,9,2,9,2};
		for(int i=0; i<arr.length; i++){
			for(int j=0; j<arr.length-i-1; j++){
				if(arr[j]>arr[j+1]){
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
		int start=0;
		int end=0;
		for(int i=1; i<arr.length; i++){
			if(arr[i]==arr[i-1]){
				end=i;
			}else{
				start=i;
			}
			if(((end-start)+1)>(arr.length/2)){
				System.out.println("Majority Element : "+arr[i-1]);
				break;
			}
		}
	}
}