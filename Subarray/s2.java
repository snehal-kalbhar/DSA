class Demo{
	public static void main(String[]args){
		int arr[]={2,-3,1};
		int count=0;
		for(int start=0; start<arr.length; start++){
			for(int end=start; end<arr.length; end++){
				count++;
			}
		}
		System.out.println(count);
	}
}