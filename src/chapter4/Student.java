package chapter4;

public class Student {

	// class attributes
	private String name;
	private int age; // default
	private String address;
//

	public Student() {

	}

	public Student(String name, int age) {
		this.name = name;
		this.age = age;
	}

	public String getName() { // getter
		return name;
	}

	public void setName(String name) { // setter
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	// class method
	public void learnJava() {
		System.out.println("Learn Java with Youtube Hỏi Dân IT");
	}

	// function overloading
//	public void learnJava(int a) {
//		System.out.println("Learn Java with Youtube Hỏi Dân IT");
//	}

}
