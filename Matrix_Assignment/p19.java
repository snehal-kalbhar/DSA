class Demo{
	public static void main(String[]args){
		int arr[][]={
			{1,2,3},
			{4,5,6},
			{7,8,9}
		};
		int left=0;
		int right=0;
		int turn=1;
		while(left<arr.length && right<arr.length){
			System.out.print(arr[left][right]+" ");
			if(turn%2==1){
				right++;
			}else{
				right--;
			}
			if(right==0 || right==arr.length-1){
				System.out.print(arr[left][right]+" ");
				turn++;
				left++;
			}
		}
	}
}