class Demo{
	public static void main(String[]args){
		int arr[][]={
			{1,2,3},
			{4,5,6},
			{7,8,9}
		};
		int k=5;
		int left=0;
		int right=0;
		int turn=1;
		do{
			System.out.print(arr[left][right]+" ");
			if(turn==1){
				right++;
			}else if(turn==2){
				left++;
			}else if(turn==3){
				right--;
			}else{
				left--;
			}
			if((left==0 && right==arr.length-1) || (left==arr.length-1 && right==0) || (left==arr.length-1 && right==arr.length-1)){
				turn++;
			}
		}while(left!=0 || right!=0);
	}
}