/*
class HallowTriangle
{
	public static void main(String[] args)
	{
		int n=5;
		for(int i=1; i<=n; i++)
		{
			for(int j=1; j<=n; j++)
			{
				if(i==j || j==1 || i==n )
					System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println();
		}
	}
}
*/

/* OUTPUT:
*      
* *    
*   *  
*     * 
* * * * *
*/    

///////////////////////////////////////////////////////////////////////////////////////////////

/*
class HallowTriangle
{
	public static void main(String[] args)
	{
		int n=5;
		for(int i=1; i<=n; i++)
		{
			for(int j=1; j<=n; j++)
			{
				if( i==j || i==1 || j==n )
					System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println();
		}
	}
}
*/

/*  OUTPUT:

* * * * *
  *     *
    *   *
      * *
        *

*/

///////////////////////////////////////////////////////////////////////////////////////////////////

/*
class HallowTriangle
{
	public static void main(String[] args)
	{
		int n=5;
		for(int i=1; i<=n; i++)
		{
			for(int j=1; j<=n; j++)
			{
				if( i+j==n+1 || i==n || j==n )
					System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println();
		}
	}
}
*/
/*  OUTPUT:

 	*
      * *
    *   *
  *     *
* * * * *

*/

////////////////////////////////////////////////////////////////////////////////////////////////////////////

class HallowTriangle
{
	public static void main(String[] args)
	{
		int n=5;
		for(int i=1; i<=n; i++)
		{
			for(int j=1; j<=n; j++)
			{
				if(i==1 || i+j==n+1 ||j==1 )
					System.out.print("* ");
				else
					System.out.print("  ");
			}
			System.out.println();
		}
	}
}
/* OUTPUT:
* * * * *
*     *
*   *
* *
*

*/
