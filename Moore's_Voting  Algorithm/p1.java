class Demo{
	public static void main(String[]args){
		int arr[]={1,1,1,2};
		int vote=0;
		int cand=0;
		for(int i=0; i<arr.length; i++){
			if(vote==0){
				cand=arr[i];
			}
			if(cand==arr[i]){
				vote++;
			}else{
				vote--;
			}
		}
		System.out.println(cand);
	}
}