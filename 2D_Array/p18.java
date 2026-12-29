class Demo{
	public static void main(String[]args){
		int matrix[][]={
			{1,2,3},
			{4,5,6},
			{7,8,9}
		};
		int posCount=0;
		int negCount=0;
		int zeroCount=0;
		for(int i=0; i<matrix.length; i++){
			for(int j=0; j<matrix[i].length; j++){
				if(matrix[i][j]==0){
					zeroCount++;
				}else if(matrix[i][j]>0){
					posCount++;
				}else{
					negCount++;
				}
			}
		}
		System.out.println("Positive : "+posCount);
		System.out.println("Negative : "+negCount);
		System.out.println("Zero : "+zeroCount);
	}
}