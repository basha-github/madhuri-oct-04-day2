import java.util.Scanner;

public class MallNotesV2 {

	public static void main(String[] args) {
	
		// Write a program to count total number of notes in given amount
		
		boolean notes_500 = false;
		boolean notes_200 = false;
		boolean notes_100 = false;
		boolean notes_50 = false;
		boolean notes_20 = false;
		boolean notes_10 = false;
		boolean coin_5 = false;
		boolean coin_2 = false;
		boolean coin_1 = false;
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("configure your currency Box");
		// to enable press true or press false
		System.out.println("do u have 500 notes?");
		notes_500 = sc.nextBoolean();
		System.out.println("do u have 200 notes?");
		notes_200 = sc.nextBoolean();
		
		System.out.println("do u have 100 notes?");
		notes_100 = sc.nextBoolean();
		
		System.out.println("do u have 50 notes?");
		notes_50 = sc.nextBoolean();
		
		System.out.println("do u have 20 notes?");
		notes_20 = sc.nextBoolean();
		
		System.out.println("do u have 10 notes?");
		notes_10 = sc.nextBoolean();
		
		System.out.println("do u have 5 coin?");
		coin_5 = sc.nextBoolean();
		
		System.out.println("do u have 2 coin?");
		coin_2 = sc.nextBoolean();
		
		System.out.println("do u have 1 coin?");
		coin_1 = sc.nextBoolean();
		
		
		
		System.out.println("enter bill amount...");
		int bill = sc.nextInt();
		// 673
		System.out.println("enter Customer amount...");
		int cAmt = sc.nextInt();
		// 1000
		
		
		
		int r = cAmt - bill;
		String res = "";
		// 500
		if(notes_500 == true && r >= 500) {// 9
			res = "500 Note--->"+(r / 500);
			 r = r % 500;
		}
		if(notes_200 == true && r >= 200) {// 9
			res = res + "\n 200 Note--->"+(r / 200);
			 r = r % 200;
		}
		if(notes_100 == true && r >= 100) {// 9
			res = res + "\n 100 Note--->"+(r / 100);
			 r = r % 100;
		}
		if(notes_50 == true && r >= 50) {// 9
			res = res+"\n 50 Note--->"+(r / 50);
			 r = r % 50;
		}
		if(notes_20 == true && r >= 20) {// 9
			res = res + "\n 20 Note--->"+(r / 20);
			 r = r % 20;
		}
		if(notes_10 == true && r >= 10) {// 9
			res = res+ "\n 10 Note--->"+(r / 10);
			 r = r % 10;
		}
		if(coin_5 == true && r >= 5) {// 9
			res = res + "\n 5 coins--->"+(r / 5);
			 r = r % 5;
		}
		if(coin_5 == true && r >= 2) {// 9
			res = res + "\n 2 coins--->"+(r / 2);
			 r = r % 2;
		}
		if(coin_5 == true && r == 1) {// 9
			res = res + "\n 1 coin--->1";
		}
		
		System.out.println(res);
	}

}
