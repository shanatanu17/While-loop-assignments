import java.util.*;




public class Automorphic_Number
{
public static void main(String s[])
{

   
  
   int n = 5;
   int orno=n;
   int cpno=n;




   
   // 1 . count no of digits in Number.
     
   int cnt=0;

   
   while(cpno >0)
   {
     cnt++;
     cpno=cpno/10;
   }

  


  // 2. for 1 to n


  
   int temp = 1;
   
   
   while(temp <= orno)
    {
      
      int rev=0;
   
      int sq = temp * temp;


      int cpsq = sq;






       while(cnt > 0)
        { 
              

                int ld = cpsq % 10;
                rev = rev * 10 + ld;

                
                
                cpsq = cpsq / 10; 
                cnt--;
       }



       
      int newrev = 0;

       int cprev=rev;

       while(cprev  > 0)
         {
            int ld = cprev % 10; 
            newrev = newrev * 10 + ld;
            cprev = cprev / 10;
         }



     

       if(newrev == temp)
         {
            System.out.println(temp);
         }


          
      temp=temp+1;


   }






}






}