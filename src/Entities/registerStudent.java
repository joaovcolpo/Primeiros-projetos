package Entities;

public class registerStudent {

	private int Id;
	private String Name;
	private int Age;
	private String Course;
	private String Email;

	public registerStudent() {
	}

	public registerStudent(int id, String name, int age, String course, String email) {
		Id = id;
		Name = name;
		Age = age;
		Course = course;
		Email = email;
	}

	public int getId() {
		return Id;
	}

	public void setId(int id) {
		Id = id;
	}

	public String getName() {
		return Name;
	}

	public void setName(String name) {
		Name = name;
	}

	public int getAge() {
		return Age;
	}

	public void setAge(int age) {
		Age = age;
	}

	public String getCourse() {
		return Course;
	}

	public void setCourse(String course) {
		Course = course;
	}

	public String getEmail() {
		return Email;
	}

	public void setEmail(String email) {
		Email = email;
	}

	@Override
	public String toString() {
		return "ID: " + Id + " | Name: " + Name + " | Email: " + Email + " | Age: " + Age + " | Course: " + Course;
	}
}
