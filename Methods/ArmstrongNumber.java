import java.util.Scanner;
class ArmstrongNumber 
{
    	public static int countDigit(int num) 
	{
		int count = 0;
        	while (num != 0) 
        	{
            		count++;
           		 num = num / 10;
        	}
        	return count;
    	}

   	public static int power(int digit, int count) 
	{
		int power = 1;
        	for (int i = 1; i <= count; i++) 
        	{
            		power = power * digit;
        	}
        	return power;
    	}

   	public static int isArmstrong(int num) 
    	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number: ");
		num=sc.nextInt();
        	int temp = num;
        	int count = countDigit(num);
       		int sum = 0;

		while (num != 0) 
		{
            		int lastDigit = num % 10;
            		sum = sum + power(lastDigit, count);
            		num = num / 10;
		}

        	if (sum == temp)
            		System.out.println(temp + " is a Armstrong Number");
        	else
            		System.out.println(temp + " is NOT Armstrong Number");
		return sum ;
    }

    public static void main(String[] args) 
    {
               System.out.println(isArmstrong(153));
    }
}
