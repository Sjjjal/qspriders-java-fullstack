
class Test2 
{
	public static void main (String[]args){
		
		int x=3;
		int y = (++x + ++x);
        int z = (y++ + x) + (++y + ++x);
		System.out.println(x);
		System.out.println(y);
        System.out.println(z);
	}
}
