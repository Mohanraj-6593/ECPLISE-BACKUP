package Oopsconcept;


class Student {
	private int StudentId;
	private String name;
	public int getStudentId() {
		return StudentId;
	}
	public void setStudentId(int studentId) {
		StudentId = studentId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	
}

public class EncStudent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s=new Student();
		s.setStudentId(123);
		s.setName("mohan");
		System.out.println("studentId="+s.getStudentId());
		System.out.println("name="+s.getName());

	}

}
