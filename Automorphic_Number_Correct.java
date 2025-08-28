import java.util.*;




public class Automorphic_Number_Correct
{
public static void main(String s[])
{


   int n = 1000;
   int orno=n;
   int cpno=n;
   int cpno2=n;


int temp=1;


while(temp <= orno)
{

   int cptemp=temp;


   
   // 1 . count no of digits in Number.
     
   int cnt=0;

   
   while(cptemp >0)                               // find out count of a number.
   {
     cnt++;
     cptemp=cptemp/10;
   }

  



     
   
      int sq = temp * temp;                      // 2.find out square


      int cpsq = sq;




      int p = (int)Math.pow(10,cnt);              // 3 . Extract last digits from sqaure value to match with number.

      
      int extractno = sq % p;

      

      if(temp == extractno)
         {
            System.out.println(temp);
         }

      
      temp=temp+1;




}


}






}