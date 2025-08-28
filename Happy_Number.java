public class Happy_Number
{
	public static void main(String ss[])
	{
		int n = 72;
		int cpn = n;
		
		int flag = 0;
		
		int i = 1;
		
		
	while(i <= 15)
	{		
       int sum = 0;
		    
		while(cpn > 0)
		{
			
			int ld = cpn % 10;
			int val = (ld*ld);
			sum = sum + val;
			cpn = cpn / 10;
		}
		
		if(sum == 1)
		{
			flag = 1;
			break;
		}
		
		cpn = sum;

        i++;		
	}
	
	
	if(flag == 1)
	{
		System.out.println("Happy NUmber");
	}
	else
	{
		System.out.println("Not happy no");
	}
	
	
	}
}