import java.util.*;




public class Test1
{
public static void main(String s[])
{
   
   
  
   int n = 25;
   int orno=n;
   int cpno1=n;




   
   // 1 . count no of digits in Number.
    
   int cnt=0;

   
   while(cpno1 > 0)
   {
     cnt++;
     cpno1 = cpno1 / 10;
   }

  

   
 
 

      int rev=0;
   
      int sq = orno * orno;


      int cpsq = sq;

      System.out.println(cpsq);






       while(cnt > 0)
        { 
              

                int ld = cpsq % 10;
                rev = rev * 10 + ld;

                
                
                cpsq = cpsq / 10; 
                cnt--;
       }


       System.out.println(rev);

       
      int newrev = 0;

       int cprev=rev;

       while(cprev  > 0)
         {
            int ld = cprev % 10; 
            newrev = newrev * 10 + ld;
            cprev = cprev / 10;
         }


      System.out.println(newrev);


     

       if(newrev == orno)
         {
            System.out.println("It is Auto ");
         }
       else 
         { 
            System.out.println("Not auto");
         }



      
      



  


}






}