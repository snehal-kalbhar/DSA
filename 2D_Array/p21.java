class Demo{
	public static void main(String[]args){
		int matrix[][]={
			{10,20,30},
			{40,50,60},
			{70,80,90}
		};
		int element=50;
		boolean is_found=false;
		for(int i=0; i<matrix.length; i++){
			for(int j=0; j<matrix[i].length; j++){
				if(matrix[i][j]==element){
					is_found=true;
					break;
				}
			}
		}
		if(is_found){
			System.out.println("Element Found");
		}else{
			System.out.println("Element not found");
		}
	}
}