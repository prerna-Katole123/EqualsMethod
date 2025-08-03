package javaproject.java;

public class EqualsmethodEx {
	public static void main(String[] args) {
		Employee e1=new Employee("ram","pune");
		Employee e2=new Employee("ram","pune");
		System.out.println(e1.equals(e2));
	}

}

class Employee
{
	private String name;
	private String address;
	
	public boolean equals(Object obj) {
		Employee e2=(Employee) obj;
		if(this.name==e2.getName())
		{
			if(this.address==e2.getAddress())
			{
			return true;
			}
		}
		return false;
	} 
	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Employee(String name,String address) {
		super();
		this.name = name;
		this.address=address;
	}
	
	
}
