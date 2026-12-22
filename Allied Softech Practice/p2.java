import java.util.*;

class Demo{
	public static void main(String[]args){
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter String :");
		String str=sc.nextLine();
		String longest="";
		int max=Integer.MIN_VALUE;
		for(int start=0; start<str.length(); start++){
			for(int end=start; end<str.length(); end++){
				String s="";
				for(int k=start; k<=end; k++){
					s+=str.charAt(k);	
				}
				int left=0;
				int right=s.length()-1;
				boolean is_palin=true;
				for(int k=start; k<=end; k++){
					if(s.charAt(left)!=s.charAt(right)){
						is_palin=false;
						break;
					}
					left++;
					right--;	
				}
				if(is_palin){
					if(s.length()>max){
						longest=s;
						max=s.length();
					}
				}
			}
		}
		System.out.println(longest);
	}
}