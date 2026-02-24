package in.emp.main.bean;

public class Employee {
	private int idNo;
	private String name;
	private int age;
	private int salary;
	
	public Employee(int idNo,String name,int age,int salary) {
		this.idNo = idNo;
		this.name = name;
		this.age = age;
		this.salary = salary;
	}
	
	public int getIdNo() {
		return idNo;
	}
	public void setIdNo(int idNo) {
		this.idNo = idNo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
	
	public void displayEmployeeDeatails() {
		System.out.println("Id = "+idNo);
		System.out.println("Name = "+name);
		System.out.println("Age = "+age);
		System.out.println("Salary = "+salary);
	}

	
}
