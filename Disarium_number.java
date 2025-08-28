public class Disarium_number
{
public static void main(String s[])
{
  int n=200;
  int cpno=n;l
  int cpn =n;

  
  // 1.count no of digits

  


  
  // 2.Extract one by one

int tempcrr = 1;
 

 while(tempcrr <= cpn)
{

  int ortemp = tempcrr;

  int lcptemp = tempcrr;

  int cptemp=tempcrr;

  int looptemp = tempcrr;

  int cnt=0;

  while(looptemp > 0)
  { 
    cnt++;
    looptemp=looptemp/10;
  }

  


  

 
  int cpno1 = cpn; 
  int sum=0;

  
  while(cnt > 0)
  {
    int ld=cptemp%10;


    int val = 1;
    int cpcnt=cnt;

    while(cpcnt > 0)
     {
        val=val*ld;
        cpcnt--;
     }
    cnt--;
  
   
    sum=sum+val;
    
    cptemp=cptemp/10;

  }


   
   

  if(sum == lcptemp)
   {
     System.out.println(lcptemp);
   }


  tempcrr=tempcrr+1;



}
   


 
 
  


}


}