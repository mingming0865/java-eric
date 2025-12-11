package chapter6;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Video42 {

	public static void main(String[] args) {
//		Pattern pattern = Pattern.compile("\\d{6,}");
//		Matcher matcher = pattern.matcher("1234567");

//		Pattern pattern = Pattern.compile("\\d{12}");
//		Matcher matcher = pattern.matcher("123456789012");

		Pattern pattern = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$");
		Matcher matcher = pattern.matcher("eric@e.vn");
		System.out.println("Input String matches regex - " + matcher.matches());
	}

}
