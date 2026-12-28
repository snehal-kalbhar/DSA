class Demo{
	public static void main(String[]args){
		int matrix[][]={
			{1,2},
			{3,4},
			{5,6}
		};
		for(int i=matrix.length-1; i>=0; i--){
			for(int j=0; j<matrix[i].length; j++){
				System.out.print(matrix[i][j]+" ");
			}
			System.out.println();
		}
	}
}