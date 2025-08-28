public class Kaprekar_number
{
public static void main(String s[])
{
  
   int n = 1000;

  int temp=1;


while(temp <= n)
{
   int crrtemp =  temp;
 
   int sq= crrtemp*crrtemp;

   int cpsq = sq;

  int cpsq1 = sq;

   


   // count the no of digits in sqaure

   int cnt=0; 

 
   while(cpsq > 0)
    {
       cnt = cnt+1;
       cpsq=cpsq / 10;
    }  


   int p=0;
   
   int p2=0;

   // IF squared value contains total no of digits are even.
    
   if(cnt % 2 == 0)
   {
       p  = cnt / 2;
       p2 = cnt/2;
   }
   else 
    { 
      p = cnt/2;
      p2 = cnt/2+1;
    }
     
    
          
   
    int separator1 = (int)Math.pow(10,p);

    int separator2 = (int)Math.pow(10,p2);


   int no1 = cpsq1 / separator1;

   int no2 = cpsq1 % separator2;



  int finalval = no1+no2;


  if(finalval == temp)
   {
     System.out.println(temp);
   } 

     
   temp=temp+1;



}    
       
   

   

 

   





}


}