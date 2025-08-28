public class rev_duck_no
{
public static void main(String ss[])
{
	int n = 1245;
	
	int cpn = n;
	int flag = 0;
	int ld;
	
	
	while(cpn > 0)
	{
		ld = cpn % 10;
		
		if(ld == 0)
		{
			flag = 1;
			break;
		}
		
		cpn = cpn / 10;
	}
	
	if(flag == 1)
	{
		System.out.println("Duck no");
	}
	else
	{
		System.out.println("Not duck no");
	}
}
}