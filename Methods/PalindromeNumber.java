class PalindromeNumber
{
	public static void palindromeNumber(int num)
	{
		int temp=num;
		int rev=0;
		while(num !=0)
		{
			int lastDigit=num%10;
			rev=rev *10 +lastDigit;
			num=num/10;

		}
		if(temp==rev)
			System.out.println(temp+" is a palindrome number");
		else
			System.out.println(temp+ " is not a palindrome number");
	}

	public static void main(String[] args)
	{
		palindromeNumber(121);
		palindromeNumber(234);
	}
}