/*class SquarePattern
{
	public static void main(String[] args)
	{
		int n=5;
		for(int i=1; i<=n; i++)
		{
			for(int j=1; j<=n; j++)
			{
				System.out.print(j+" ");
			}
			System.out.println();
		}
	}
}
*/

////////////////////////////////////////////////////////////////////////
/*class SquarePattern
{
	public static void main(String[] args)
	{
		int n=5;
		for(int i=1; i<=n; i++)
		{
			for(int j=1; j<=n; j++)
			{
				System.out.print(i+" ");
			}
			System.out.println();
		}

	
	}
}*/
////////////////////////////////////////////////////////////////////////////////////////


/*
class SquarePattern
{
	public static void main(String[] args)
	{
		int n=5;
		for(int i=1; i<=n; i++)
		{
			for(int j=1; j<=n; j++)
			{
				if(i==1 || j==1 || i==n || j==n)
					System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println();
		}
	}	
}  */

////////////////////////////////////////////////////////////////////////////////////////////////////////////////

/*
class SquarePattern
{
	public static void main(String[] args)
	{
		int n=5;
		for(int i=1; i<=n; i++)
		{
			for(int j=1; j<=n; j++)
			{
				if(i==j)
					System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println();
		}
	}
}
*/
//////////////////////////////////////////////////////////////////////////////////////////////////////////////

class SquarePattern
{
	public static void main(String[] args)
	{
		int n=5;
		for(int i=1; i<=n; i++)
		{
			for(int j=1; j<=n; j++)
			{
				if(i+j==n+1)
					System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println();
		}
	}

	
}
