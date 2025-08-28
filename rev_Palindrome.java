public class rev_Palindrome
{
	public static void main(String ss[])
	{
		int n = 123;
		
		int cpn = n;
		int ld;
		
		int rev = 0;
		
		
		//1 .  cal reverse 
		while(cpn  > 0)
		{
			ld = cpn % 10;
			rev = rev * 10 + ld;
			cpn = cpn / 10;
		}
		
		
		//2 . compare is original no and reverse are equal
		
		if(n == rev)
		{
			System.out.println(" Palindrome no ");
		}
		else
		{
			System.out.println("Not palindrome no ");
		}
		
		
		
	}
}