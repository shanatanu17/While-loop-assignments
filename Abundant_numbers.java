public class Abundant_numbers
{
public static void main(String s[])
{
  int n=200;
  int orno=n;

  int cpno=n;


 int temp=1;


 while(temp <= orno)
  {
   
  int cptemp=temp;

  
  int i=1;
  int sum=0;

 
  while(i < cptemp)
  { 
     if(cptemp % i == 0 )
       {
         sum=sum+i;
       } 
     i++;
  }

  
  if(sum > temp ) 
   {
      System.out.println(temp);
   }

  temp=temp+1;

}




}

}