class Test1 
{
	public static void main(String[] args) 
	{
		int a = 5;
		int b = (a++ + ++a);
		int c = (++b + a) + (b++ + ++a);
		
		System.out.println("A value : "+ a);
		System.out.println("B value : "+ b);
		System.out.println("C value : " +c);
	}
}