package hoidanit;

import java.util.Scanner;

public class Bai03 {
	public static void main(String[] args) {
//		System.out.println("Nhập vào cạnh hình lập phương");
//		Scanner scanner = new Scanner(System.in);
//		int canh = scanner.nextInt();
//		double theTich = Math.pow(canh, 3);
//		String hoidanit = "eric"; x <= y
//		System.out.println("Thể tích = " + theTich);
//		scanner.close();

//		int score = 6;
//		if (score > 5) {
//			System.out.println("Đủ điểm qua môn");
//		} else {
//			System.out.println("Tạch môn rồi");
//		}
//		System.out.println("run here " + (score > 5));
//		
//		- dưới 10M: không đóng thuế
//		- từ 10M tới 15M: thuế 10%
//		- từ 15 tới 30M : thuế 20%
//		- trên 30M: thuế 50%
//
//		Scanner scanner = new Scanner(System.in);
//		System.out.println("Nhập vào tax = ");
//		int tax = scanner.nextInt();
//		if (tax < 10) {
//			System.out.println("Không đóng thuế");
//		} else if (10 <= tax && tax <= 15) {
//			System.out.println("Thuế 10 %");
//		} else if (15 < tax && tax <= 30) {
//			System.out.println("Thuế 20 %");
//		} else {
//			System.out.println("Thuế 50 %");
//		}
//
//		scanner.close();

//		int day = 1;
//		switch (day) {
//		case 1:
//			System.out.println("Monday");
//			break;
//		case 2:
//			System.out.println("Tuesday");
//			break;
//		case 3:
//			System.out.println("Wednesday");
//			break;
//		case 4:
//			System.out.println("Thursday");
//			break;
//		case 5:
//			System.out.println("Friday");
//			break;
//		case 6:
//			System.out.println("Saturday");
//			break;
//		case 7:
//			System.out.println("Sunday");
//			break;
//		default:
//			System.out.println("Don't know");
//		}

		System.out.println(">> LỰA CHỌN TÍNH NĂNG <<");
		System.out.println("++ ------------------ ++");
		System.out.println("| 1. Cộng |");
		System.out.println("| 2. Trừ |");
		System.out.println("| 3. Kết thúc |");
		System.out.println("++ ------------------ ++");
		Scanner scanner = new Scanner(System.in);
		System.out.println("Lựa chọn của bạn là: ");
		int value = scanner.nextInt();

		switch (value) {
		case 1:
			System.out.println("Bạn đã lựa chọn phép cộng");
			break;
		case 2:
			System.out.println("Bạn đã lựa chọn phép trừ");
			break;
		default:
			System.out.println("Bạn đã lựa chọn thoát chương trình");
			System.exit(0);
		}
		scanner.close();
	}
}
