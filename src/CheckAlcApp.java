import java.util.Scanner;

public class CheckAlcApp {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		ServiceCheck drinkCheck = new ServiceCheck();
		
		String title = drinkCheck.showTitle();
		System.out.println(title);
		
		System.out.println("生まれた西暦を入力してください");
		int year = scanner.nextInt();
		
		int age = drinkCheck.ageCalc(year);
		System.out.println("今年"+age+"歳になります");
		
		System.out.println("本日運転しているか回答してください");
		System.out.println("はい：Y　いいえ：N");
		scanner.nextLine();
		String driver = scanner.nextLine();
		
		boolean AlcService = drinkCheck.lastCheck(age,driver);
		//変数に戻り値入れた？
		
		if(AlcService) {
		System.out.println("アルコール提供ができます");	
		}else {
			System.out.println("ソフトドリンクのみ提供できます");
		}
		
		
		
		scanner.close();
	}

}
