
public class ServiceCheck {
	
	String showTitle() {
		return "=====飲酒提供確認プログラム=====";
	}
	
	
	int ageCalc(int bornYear) {
		int age = 2025 - bornYear;
		return age;
	}
	
	
	boolean lastCheck(int countAge, String driver) {
		if(countAge >= 21 && driver.equals("N")){
			return true;
		}else {
			return false;
		}
		
		
	}
	
	
}
