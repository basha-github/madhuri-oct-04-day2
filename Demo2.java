
public class Demo2 {

	public static void main(String[] args) {
	
		
		//  Write a program to check whether a character is alphabet or not
		
		char ch;
		ch = '#';
		// a b c ...z
		// A B C....Z
		
		if( ( 
				(ch >='A') && (ch <='Z')
			) || 
			(
			 (ch >='a') && (ch <='z')
			 )
		  ){
			System.out.println("It is Alphabet");
		  }
		else {
			System.out.println("not Alphabet");
		}
		
	}

}
