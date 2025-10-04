import java.util.Scanner;

public class MallNotes {

	public static void main(String[] args) {
	
		// Write a program to count total number of notes in given amount
		Scanner sc = new Scanner(System.in);
		
		System.out.println("enter bill amount...");
		int bill = sc.nextInt();
		// 673
		System.out.println("enter Customer amount...");
		int cAmt = sc.nextInt();
		// 1000
		int r = cAmt - bill;
		String res = "";
		// 500
		if(r >= 500) {// 9
			res = "500 Note--->"+(r / 500);
			 r = r % 500;
		}
		if(r >= 200) {// 9
			res = res + "\n 200 Note--->"+(r / 200);
			 r = r % 200;
		}
		if(r >= 100) {// 9
			res = res + "\n 100 Note--->"+(r / 100);
			 r = r % 100;
		}
		if(r >= 50) {// 9
			res = res+"\n 50 Note--->"+(r / 50);
			 r = r % 50;
		}
		if(r >= 20) {// 9
			res = res + "\n 20 Note--->"+(r / 20);
			 r = r % 20;
		}
		if(r >= 10) {// 9
			res = res+ "\n 10 Note--->"+(r / 10);
			 r = r % 10;
		}
		if(r >= 5) {// 9
			res = res + "\n 5 coins--->"+(r / 5);
			 r = r % 5;
		}
		if(r >= 2) {// 9
			res = res + "\n 2 coins--->"+(r / 2);
			 r = r % 2;
		}
		if(r == 1) {// 9
			res = res + "\n 1 coin--->1";
		}
		
		System.out.println(res);
	}

}
