public class NumberToWord
{
public static void main(String s[])
{
  int n = 80801926;

  int cpno = n;


  // reverse the no

   
   
   int rev=0;

   
  while(cpno  > 0)
   {
      int ld = cpno % 10;
      rev=rev *10 +  ld;
      cpno=cpno/10;
   }
 
   
   int cprev=rev;


    
   while(cprev  > 0)
    { 
       int digit = cprev % 10;

        
       switch(digit)
         { 
             case 0:
               System.out.print("zero ");
               break;
             
             case 1:
               System.out.print("one ");
               break;

             case 2:
               System.out.print("two ");
               break;

             case 3:
               System.out.print("three ");
               break;

             case 4:
               System.out.print("four ");
               break;

             case 5:
               System.out.print("five ");
               break;

             case 6:
               System.out.print("six ");
               break;

             case 7:
               System.out.print("seven ");
               break;

             case 8:
               System.out.print("eight ");
               break;

             case 9:
               System.out.print("nine ");
               break;

         }
        

         cprev=cprev/10;


    }


 

   


 
  




}




}