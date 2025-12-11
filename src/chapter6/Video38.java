package chapter6;

import java.util.ArrayList;

public class Video38 {
	public static void main(String[] args) {
//		Scanner scanner = new Scanner(System.in);
//
//		String username;
//		String password;
//
//		while (true) {
//			System.out.print("Nhập vào username: ");
//			username = scanner.nextLine();
//
//			System.out.print("Nhập vào password: ");
//			password = scanner.nextLine();
//
//			if (username.equals("hoidanit") && password.length() > 6) {
//				System.out.println("Hợp lệ: username = " + username + ", password = " + password);
//				break; // Thoát khỏi vòng lặp
//			} else {
//				System.out.println("Không hợp lệ! Vui lòng nhập lại.\n");
//			}
//		}
//
//		scanner.close();

		Student st1 = new Student("Nguyễn Duy Bảo", "1");
		Student st2 = new Student("Phạm Văn Điệp ", "2");
		Student st3 = new Student("Hoàng Văn Cường", "3");
		Student st4 = new Student("Nguyễn Khắc Hoàn", "4");
		Student st5 = new Student("Nguyễn Trung Lực", "5");

		ArrayList<Student> arr = new ArrayList();
		arr.add(st5);
		arr.add(st4);
		arr.add(st3);
		arr.add(st2);
		arr.add(st1);

		for (int i = 0; i < arr.size(); i++) {
			if (arr.get(i).getName().startsWith("Nguyễn")) {
				System.out.println("Start with Nguyễn: " + arr.get(i));
			}
		}

		System.out.println(">>> check arr: " + arr);

	}
}
