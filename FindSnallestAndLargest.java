public class FindSnallestAndLargest
{
public static void main(String s[])
{

 int n=49326;

 
 int cpno=n;

 int min=9;
 int max=0;
 
 while(cpno  > 0)
 {
  
    int ld = cpno % 10;
  
    if(ld  < min)
      {
         min = ld;
      } 
  
    if(ld > max)
      {
        max = ld;
      }

  
   cpno = cpno / 10;
} 

   
  
  System.out.println("Minimum digit " + min);
  System.out.println("Maximum digit " + max);
 
 


}
}