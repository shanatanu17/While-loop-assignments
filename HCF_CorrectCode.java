

public class HCF_CorrectCode
{

public static void main(String s[])
{

  int n1=100;
  int n2=50;

  int greaterno=0;
  int smallerno=0;


  // 1.find out greater no from both
 
  if(n1 > n2)
   {
      greaterno = n1;
      smallerno=n2;
      
   }
  else
    {
      greaterno = n2;
      smallerno=n1;
    }


 // 2.find out factors of small number

  int i=2;

  int cpsmallerno = smallerno;
  int cpgreaterno= greaterno;

  int maxfactor1=1;

  while(i < cpsmallerno)
   {

      if(cpsmallerno % i == 0)
       {
          maxfactor1=i;
       }
      i++;
   }


 //3. Find out factor of greater no

  
  int j=1;

  
  
 while(j < cpgreaterno)
   {
          if(cpgreaterno % j == 0) 
             { 
                if(j == maxfactor1)
                  { 
                     System.out.println("HCF of 2 no's is " + maxfactor1);
                  }

             }

          j++;
}
 

  



}



}