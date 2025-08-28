public class prime_factors
{

public static void main(String s[])
{

 int n=100;


 int cpno=n;

 int i=2;

 while(cpno  > 1)
  {
     

     if(cpno % i == 0)
      {
         cpno=cpno/i;

         
         System.out.println(i);
         i=2;
      } 
     else{
          i++;
      }
  }



}

}