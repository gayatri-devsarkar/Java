import java.util.Scanner;
class PerfectNumber
{
	public static void main(String[] args)
	{
		Scanner sc =new Scanner(System.in);
		System.out.print("Enter a Number: " );
		int num=sc.nextInt();
		int sum=0;
		int i=1;
				
		while(i<=num/2)
		{			
			if(num %i==0)		
			{
				 sum = sum + i;
			}
			i++;
			
		}		
		if (sum==num)
			System.out.println(num +" is Perfect Number");
		else
			System.out.println(num +" is not  Perfect Number");

	}
}
	
