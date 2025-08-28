public class rev_neon_no
{
	public static void main(String ss[])
	{
		int n = 9;
		int cp = n;
		
		int sq = n*n;
		int cpsq = sq;
		
		int ld;
		int sum = 0;
		
		
		while(cpsq > 0)
		{
			ld = cpsq % 10;
			sum = sum + ld;
			cpsq = cpsq / 10;
		}
		
		if(sum == n){
			System.out.println("Neon no");
		}
		
		
		else
		{
			System.out.println("not neon no ");
		}
	}
}
