class Demo{
	public static void main(String[]args){
		int matrix[][]={
			{10,20,30},
			{40,50,60},
			{70,80,90}
		};
		for(int i=0; i<matrix[matrix.length-1].length; i++){
			System.out.print(matrix[matrix.length-1][i]+" ");
		}
	}
}