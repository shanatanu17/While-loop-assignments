public class Pronic_numbers 
{
public static void main(String s[])
{
  int n=180;
  int orno=n;


int temp = 1;


while(temp <= orno)
{

  int cptemp=temp;
 
  int i=1;
  int j=2;

  int flag=0;
  int val=0;


 while(val <= cptemp)
 {
    val=i*j;

    if(val == cptemp)
     {
        flag=1;
        break;
     }
  
    i++;
    j++;
 }

 
 if(flag == 1)
  {
     System.out.println(temp);
  }
 


  temp=temp+1;

 

}
 



}


}