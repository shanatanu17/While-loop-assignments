public class sum_of_digits
{
	public static void main(String ss[])
	{
		int n = 967;
		
		int cpn = n;
		int ld;
		
		int prod=1;
		
		
		while(cpn > 0)
		{
			ld = cpn % 10;
			
			prod = prod * ld;

            cpn = cpn / 10;			
		}
		
		System.out.println(prod);
		
	}
}