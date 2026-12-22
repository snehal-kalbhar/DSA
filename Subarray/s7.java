class Demo{
	public static void main(String[]args){
		int arr[]={2,-1,5,-3};
		int max=Integer.MIN_VALUE;
		int start=-1;
		int sum=0;
		for(int i=0; i<arr.length; i++){
			sum+=arr[i];
			if(sum>max){
				max=sum;
			}
			if(i==arr.length-1){
				i=start++;
				sum=0;
			}
		}
		System.out.println(max);
	}
}