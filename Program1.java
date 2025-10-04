
public class Program1 {

	public static void main(String[] args) {
	
		
		
		float a=200.0f,b=300.0f;
		
		
		
		
		System.out.println("Before Swapping ...");
		System.out.println("a--------->"+a);
		System.out.println("b--------->"+b);
		
		
		a = a/b;// 200/300
		b=  a * b; //200/ 300 * 300--- 200
		a= b/a;// b/a// 200 / 300 ...300/200 * 200
		
		
		System.out.println("After Swapping ...");
		System.out.println("a--------->"+a);
		System.out.println("b--------->"+b);
		
	}

}
