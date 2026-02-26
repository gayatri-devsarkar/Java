import java.util.Scanner;
class StrongNumber
{
	public static void main(String[] args)
	{
		Scanner sc= new Scanner(System.in);
		System.out.print("Enter a Number: ");
		int num=sc.nextInt();
		int temp=num;
		int sum=0;
		while(num!=0)
		{
			int lastDigit=num%10;
			int fact=1;
			int i=1;
			while(i<=lastDigit)
			{
				fact = fact * i;
				i++;
			}
			sum=sum+fact;
			num=num/10;
			
		}
		if(sum==temp)
			System.out.println(temp+" is Strong Number");
		else
			System.out.println(temp+" is not a Strong Number");
			
	}
}























































































	