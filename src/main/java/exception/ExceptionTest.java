package exception;

import java.util.InputMismatchException;
import java.util.Scanner;

class MyExcetion extends Exception {
	public MyExcetion(String msg) {
		super(msg);
	}
}
public class ExceptionTest {
	public static int inputNumber() throws InputMismatchException, MyExcetion {
		Scanner sc = new Scanner(System.in);
		System.out.print("입력>");
		int num = sc.nextInt();
		if (num < 0) throw new MyExcetion("입력값은 0보다 커야하네 뗴잉");
		return num;
	}

	public static void main(String[] args) {
		try {
			int num = inputNumber();
			System.out.println(num);			
		} catch (MyExcetion e) {
			System.out.println(e.getMessage());
		} catch (InputMismatchException e) {
			System.out.println("입력 오류라네. 정수를 입력해보게나");
		}
	}

}
