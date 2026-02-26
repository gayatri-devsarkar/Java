class HappyNumber
{
	public static int isHappy(int num)
	{
		int temp=num;
		int sum=0;
		int res=0;
		while(num!=0)
		{
			int lastDigit= num % 10;
			sum=sum +lastDigit * lastDigit;
			num =num/10;	
			while(res!=1)
			{
				int ld =sum % 10;
				res =res + ld * ld;
				sum =sum/10;
			}		
		}
		return sum;
	}
		
	public static void main(String[] args)
	{
		System.out.println(isHappy(49));
	}

}