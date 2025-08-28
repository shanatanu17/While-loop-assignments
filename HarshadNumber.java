import java.util.*;


public class HarshadNumber
{
public static void main(String s[])
{
  Scanner sc=new Scanner(System.in);

  System.out.println("Enter the value of n");



  int n = sc.nextInt();

  int orno=n;
  
  

int temp=1;

 while(temp <= orno)
 
 {

 int sum=0;
 int cptemp = temp;

 
  while(cptemp > 0)
   {
 
      int ld = cptemp % 10;
      sum = sum + ld;
    cptemp = cptemp / 10;
   }


   

   if(temp % sum == 0)
   {
       System.out.println(temp);
   }


  temp = temp+1;


}







  
}

}