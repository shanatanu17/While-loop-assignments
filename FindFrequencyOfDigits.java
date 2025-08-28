

public class FindFrequencyOfDigits
{
public static void main(String s[])
{
  int n=1223344;


  // check from o to 9 for every digit.
  

   int digit=0;


  while(digit <= 9)
   {
 
      int cpno=n;
      int count=0;
      

  
     while(cpno  > 0)
     { 
        int ld=cpno % 10;

        if(ld == digit)
          {
             count++;
          }
      
       cpno = cpno / 10;

    } 

    
    System.out.println("Count for " + digit + " is "  + count);

    
    digit = digit+1;

 
  }
  

 
 

 


  

 
 
 


}

}