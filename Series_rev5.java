public class Series_rev5
{
	public static void main(String ss[])
	{
		int no1 = 1;
		int no2 = 2;
		
		int i = 1;
		
		
		
		while(i <= 6)
		{
			System.out.print(no1 + " ");
			System.out.print(no2 + " ");
			
			no2 = no2 + 2;
			
			no1 = no1 + 1;
			
			i++;
		}
	}
}