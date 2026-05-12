class User
{
	String name;
	int age;
	String department;
	String role;
	int salary;
	
	void display(){
		System.out.println("Name :"+name);
		System.out.println("Age :"+age);
		System.out.println("department :"+department);
		System.out.println("Role :"+role);
		System.out.println("Salary :"+salary);
		
	}
	
}
class Employee
{
	public static void main(String[]args){
		User u1 = new User();
		u1.name = "Hariharan";
		u1.age  = 21;
		u1.department = "Information-Technology";
		u1.role = "java fullstack Developer";
		u1.salary = 1000000;
		u1.display();
		System.out.println("User Name is:\"Hariharan\"");
		System.out.println("User Name is:\t\t\t	 Client");

	}
}