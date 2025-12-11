package chapter4;

public class Video23 {

	int sum(int a, int b) {
		return a + b;
	}

	public static void main(String[] args) {
//		System.out.println("run video 23");
//
//		String name = "Hỏi Dân IT";
//
//		// khai báo 1 object và gán giá trị
		Student st1 = new Student(); // contructor
//		st1.name = "Eric";
//		st1.age = 25;
////
//		Student st2 = new Student();
//		st2.name = "Hỏi Dân IT";
//		st2.age = 96;
//
//		System.out.println("student with name = " + st1.name + " and age = " + st1.age);

		Video23 test = new Video23();
		int a = test.sum(6, 9);
		System.out.println("Check sum = " + a);
	}
}
