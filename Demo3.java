
public class Demo3 {

	public static void main(String[] args) {
	
		// convert character uppercase to lowercase
		
		char ch = 'A';// a
		
		// A--- 65 + 32-- 97
		// a--- 97
		 if(ch >= 'a' && ch <= 'z') {
			 ch = (char)(ch + 32);
		 }
		System.out.println(ch);
	}

}
