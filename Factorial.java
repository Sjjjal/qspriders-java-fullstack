class Factorial
{
	public static void main (String[]args){
		int num = 5;
		int fact = 1;
		for(int i=1; i<=num; i++){
			fact = fact * i;
			System.out.println("Factorial-Number :"+ fact);
		}

	}
}

/*
factorial example explain

num = 5;
fact = 1;

step-1:(i=1)
fact = fact * i
fact = 1 * 1;
ans = 1;


step-2:(i=2)
fact = 1*2
ans = 2;


step-3:(i=3)
fact = 2 * 3
ans = 6;


step-4:(i=4)
fact = 6 * 4;
ans = 24;

step-5:(i=5)
fact = 24 * 5;
ans = 120;

program output is = 120//

*/