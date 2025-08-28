public class FindFrequency
{
public static void main(String s[])
{
   int n=122345556;


  
 int cpno=n;

 int zerocnt=0;
 int onecnt=0;
 int twocnt=0;
 int threecnt=0;
 int fourcnt=0;
 int fivecnt=0;
 int sixcnt=0;
 int sevencnt=0;
 int eightcnt=0;
 int ninecnt=0;

 
  while(cpno > 0)
   {
       int ld=cpno % 10;

       if(ld==0)
        {
          zerocnt++;
        }

       else if(ld==1)
        {
          onecnt++;
        }

      else if(ld==2)
        {
          twocnt++;
        }

       else if(ld == 3)
        {
          threecnt++;
        }

       else if(ld==4)
        {
          fourcnt++;
        }

        else if(ld == 5)
        {
          fivecnt++;
        }

        else if(ld == 6)
        {
          sixcnt++;
        }
        
        else if(ld==7)
        {
          sevencnt++;
        }

        else if(ld == 8)
        {
          eightcnt++;
        }
       
        else 
        {
          ninecnt++;
        }
     
     cpno=cpno/10;
 
  }


   
   System.out.println("One " + onecnt);
   System.out.println("two " + twocnt);
   System.out.println("three " + threecnt);
   System.out.println("four " + fourcnt);
   System.out.println("five " + fivecnt);
   System.out.println("six " + sixcnt);
   System.out.println("seven " + sevencnt);
   System.out.println("eight " + eightcnt);
   System.out.println("nine " + ninecnt);

 









}



}