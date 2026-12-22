import java.util.*;
class Demo{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter size of Array (n) : ");
		int n=sc.nextInt();
		int[] arr = new int[n];
		System.out.print("Enter array elements: ");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		int vote1=0;
		int vote2=0;
		int cand1=0;
		int cand2=0;
		for(int i=0; i<arr.length; i++){
			if(vote1==0){
				cand1=arr[i];
			}
			if(vote2==0 && cand1 != arr[i]){
				cand2=arr[i];
			}
			if(cand1==arr[i]){
				vote1++;
			}else if(cand2==arr[i]){
				vote2++;
			}else{
				vote1--;
				vote2--;
			}
		}
		int count1=0;
		int count2=0;
		for(int i=0; i<arr.length; i++){
			if(arr[i]==cand1){
				count1++;
			}
			if(arr[i]==cand2){
				count2++;
			}
		}
		ArrayList<Integer> al=new ArrayList();
		if(count1>(arr.length/3)){
			al.add(cand1);
		}
		if(count2>(arr.length/3)){
			al.add(cand2);
		}
		System.out.println("Majority Elements : "+al);
	}
}