package lab3;

import java.util.Arrays;

public class array {
	public static void main(String[] args) {
//		String[] clubs = { "MU", "Mancity", "Liverpool" };
		int[] clubs = { 5, 10, 1, 16, 3 };
//		System.out.println(clubs);
//
//		Arrays.sort(clubs);
//
//		System.out.println(Arrays.toString(clubs));

		for (int i = 0; i < clubs.length - 1; i++) {
			for (int j = i + 1; j < clubs.length; j++) {
				if (clubs[i] > clubs[j]) {
					int temp = clubs[i];
					clubs[i] = clubs[j];
					clubs[j] = temp;
				}
			}
		}

		System.out.println(Arrays.toString(clubs));

//		clubs[0] = "Arsenal";
//
//		String[] a = new String[5];
//		a[0] = "1";
//
//		String[] cars = { "Volvo", "BMW", "Ford", "Mazda" };
//
//		for (int i = 0; i < cars.length; i++) {
//			System.out.println(cars[i]);
//		}

//		System.out.println("run here array with first element" + a[1]);

//		System.out.println("run here array with first element" + clubs[0]);
//
//		System.out.println("run here array with second element" + clubs[1]);
//
//		System.out.println("run here array with length" + clubs.length);
//
//		System.out.println("run here array" + Arrays.toString(clubs));

//		System.out.println(Arrays.toString(clubs));

	}
}
