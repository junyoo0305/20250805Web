package dp.decorator;

public class Main2 {

	public static void main(String[] args) {
		ExeTimeCalcuroator cal1 = new ExeTimeCalcuroator(new ImpeCalculator());
		System.out.println(cal1.factorial(5));
		System.out.println("-------------------------------");
		ExeTimeCalcuroator cal2 = new ExeTimeCalcuroator(new RecCalcurator());
		System.out.println(cal2.factorial(12));
	}


}
