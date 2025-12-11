package hoidanit;

import java.util.Scanner;

public class HelloWorld {
	public static void main(String[] args) {
//		int a = 6;
//		int b = 9;
//		int c = a + b;
//		System.out.println("Sum: " + c);
//		int test = 5 + 9 * 3 - 10 / 2; // 27
//		System.out.println("check test: " + test);
//		System.out.printf("Hello world 1");
//		System.out.printf("\n");
//		System.out.printf("Hello world 2");
//		System.out.print("Hỏi Dân IT");
//		System.out.println("với Eric");
//		System.out.printf("có %.3f người đăng ký", 40000.55);
//
//		int age = 26;
//		String name = "Hỏi dân IT";
//		System.out.println("My age is: " + age + ", name is: " + name);
//
//		int a = 6;
//		int b = 9;
//
//		int c = Math.max(6, 9);
//		System.out.println("Max = " + c);

		Scanner scanner = new Scanner(System.in);

//		System.out.println("Your name is: ");
//		String name = scanner.nextLine();
//		System.out.println("Your age is: ");
//		int age = scanner.nextInt();
//		System.out.println("My name is " + name + ", age = " + age);

		System.out.println("First number is: ");
		int firstNumber = scanner.nextInt();
		System.out.println("Second number is: ");
		int secondNumber = scanner.nextInt();
		System.out.println("Min is " + Math.min(firstNumber, secondNumber));

		scanner.close();
	}
}
