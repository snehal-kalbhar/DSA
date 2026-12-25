import java.util.*;
class MajorityElement_N_By_Three{
	public static ArrayList<Integer> majorityElement(int arr[]){
		int cand1=0;
		int cand2=0;
		int vote1=0;
		int vote2=0;
		for(Integer num:arr){
			if(vote1==0){
				cand1=num;
			}
			if(vote2==0 && (cand1)!=num){
				cand2=num;
			}
			if(cand1==num){
				vote1++;
			}else if(cand2==num){
				vote2++;
			}else{
				vote1--;
				vote2--;
			}
		}
		vote1=0;
		vote2=0;
		for(Integer num:arr){
			if(num==cand1){
				vote1++;
			}
			if(num==cand2){
				vote2++;
			}
		}
		ArrayList<Integer> al=new ArrayList();
		if(vote1>(arr.length/3)){
			al.add(cand1);
		}
		if(vote2>(arr.length/3)){
			al.add(cand2);
		}
		return al;
	}
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter Size of Array (n) : ");
		int n=sc.nextInt();
		int arr[]=new int[n];
		System.out.print("Enter Array Elements : ");
		for(int i=0; i<arr.length; i++){
			arr[i]=sc.nextInt();
		}
		System.out.println(majorityElement(arr));
	}
}