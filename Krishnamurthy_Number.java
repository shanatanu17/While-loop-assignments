import java.util.*;

public class Krishnamurthy_Number
{
public static void main(String s[])
{

 Scanner sc=new Scanner(System.in);

  int n=sc.nextInt();

  int cpno=n;

  int orno=n;


 int temp=1;


 while(temp  <= orno)
 {


  

  int sum=0;


  int cptemp=temp;

  
  while(cptemp > 0)
  { 
     int ld=cptemp %10;

     int fact=1;

     while(ld > 0)
      {
        fact=fact*ld;
        ld=ld-1;
      }
 
     sum=sum+fact;

     cptemp=cptemp/10;
  }


  if(sum == temp)
    {
       System.out.println(temp);
    }


  temp=temp+1;




}
 






}

} 