package chapter7;

class Animal {
	void eat() {
		System.out.println("animal is eating...");
	}
}

class Dog extends Animal {
	void eat() {
		System.out.println("dog is eating...");
	}
}

class BabyDog1 extends Dog {
	void eat() {
		System.out.println("BabyDog1 is eating...");
	}
}

class Cat extends Animal {
	void eat() {
		System.out.println("cat is eating...");
	}
}

public class Video47 {
	public static void main(String[] args) {
		System.out.println("Run video 47...");
		Animal a = new Cat();
		Animal b = new BabyDog1();

		a.eat();
	}
}
