class Demo{
	public static void main(String[]args){
		int arr[]={2,-3,1};
		int max=Integer.MIN_VALUE;
		for(int start=0; start<arr.length; start++){
			for(int end=start; end<arr.length; end++){
				int sum=0;
				for(int k=start; k<=end; k++){
					sum+=arr[k];
				}
				if(sum>max){
					max=sum;
				}
			}
		}
		System.out.println(max);
	}
}