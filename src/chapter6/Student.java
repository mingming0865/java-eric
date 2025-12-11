package chapter6;

public class Student {
	private String name;
	private String id;

	@Override
	public String toString() {
		return "Student [name=" + name + ", id=" + id + "]";
	}

	public Student() {

	}

	public Student(String name, String id) {
		this.name = name;
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void SetName(String name) {
		this.name = name;
	}

	public String getId() {
		return id;
	}

	public void SetId(String id) {
		this.id = id;
	}
}
