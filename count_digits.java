import java.util.*;

public class count_digits
{
	public static void main(String ss[])
	{
		int cnt = 0; 
		int cpn;
		
		int n = -12334629;
		
		if(n < 0)
		{
			cpn = Math.abs(n);
		}
		else
		{
	     cpn = n;
		}
		
		 
		
		
		while(cpn > 0)
		{
			cpn= cpn / 10;
			cnt++;
		}
		
		System.out.println(cnt);
	}
}