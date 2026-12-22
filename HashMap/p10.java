import java.util.*;
class Demo{
	public static void main(String[]args){
		HashMap<Integer,Integer> hm=new HashMap();
		hm.put(1,10);
		hm.put(2,20);
		hm.put(3,30);
		for(HashMap.Entry<Integer,Integer> entry : hm.entrySet()){
			System.out.println(entry.getKey()+":"+entry.getValue());
		}
	}
}