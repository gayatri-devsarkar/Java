import java.util.Scanner;
class AutomorphicNumber
{
	public static void main(String[] args)
	{
		Scanner sc =new Scanner(System.in);
		System.out.print("Enter a Number : ");
		int num = sc.nextInt();
		int sqr = num * num;
		int temp=num;
		int divisor = 1;
			
		while(num!= 0)
		{
			divisor  = divisor * 10 ;
			num=num/10;												
		}
		
		if(sqr%divisor == temp)
			System.out.println(temp+" is an Automorphic Number");
		else
			System.out.println(temp+" is not an Automorphic Number");
						
	}
}