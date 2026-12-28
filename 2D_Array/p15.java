class Demo{
	public static void main(String[]args){
		int matrix[][]={
			{10,20,30},
			{40,50,60},
			{70,80,90}
		};
		int max=Integer.MIN_VALUE;
		for(int i=0; i<matrix.length; i++){
			for(int j=0; j<matrix[i].length; j++){
				if(matrix[i][j]>max){
					max=matrix[i][j];
				}
			}
		}
		System.out.println(max);
	}
}