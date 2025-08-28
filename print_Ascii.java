public class print_Ascii
{
	public static void main(String ss[])
	{
		int i = 1;
		
		
		while(i <= 126)
		{
			System.out.println(i + " " + (char)(i));
			i++;
		}
	}
}