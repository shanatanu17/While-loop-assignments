

public class Twin_Primes
{
public static void main(String s[])
{
  int no1=200;
  int no2=300;


  int i =3;
  int j=5;

 while(i <= no1 && j <= no2)
{



  
  int l=2;
  int m=2;


 int flag1=0;
 int flag2=0;


 
 while( l < i && m < j)
  {
    
     if(i % l == 0)
      { 
        flag1 = 1;
        break;
      }
 
    if(j % m == 0)
      {
        flag2 = 1;
        break;
      }

    l++;
    m++;
 } 


  
 if(flag1 == 0 && flag2 == 0)
  {
     System.out.println(i + " " + j);
  } 
 

i=i+2;
j=j+2;





}
  

}

}