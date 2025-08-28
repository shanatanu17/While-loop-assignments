public class Twin_Primes
{
public static void main(String s[])
{
  int i = 5
  int j=7;

  
  
  int l=2;
  int m=2;


 int flag1=0;
 int flag2=0;


 
 while( l <= i || m <= j)
  {
    
     if(i % l == 0)
      { 
        flag = 1;
      }
 
    if(j % m == 0)
      {
        flag = 1;
      }

    l++;
    m++;
 } 


  
 if(flag1 == 0 && flag2 == 0)
  {
     System.out.println("Twin Primes");
  } 
 else
  { 
     System.out.println("NOt Twin Primes");
  }

 

  
  

}

}