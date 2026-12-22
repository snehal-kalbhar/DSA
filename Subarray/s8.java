class Demo{
	public static void main(String[]args){
		int arr[]={2,-1,5,-3};
		int max=Integer.MIN_VALUE;
		int start=0;
		int sum=0;
		int first=0;
		int last=0;
		for(int i=0; i<arr.length; i++){
			sum+=arr[i];
			if(sum>max){
				max=sum;
				first=start;
				last=i;
			}
			if(i==arr.length-1){
				i=start++;
				sum=0;
			}
		}
		System.out.println(max);
		for(int i=first; i<=last; i++){
			System.out.println(arr[i]+" ");

		}
	}
}