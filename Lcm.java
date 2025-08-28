public class Lcm
{
public static void main(String s[])
{
 int n1=20;
 int n2=50;

 int cpn1=n1;
 int cpn2=n2;


 int i=1;
 int j=1;


// store var is used to store LCM of 2 Numbers


  int store = 0;


 while(true)
  {
    int v1=n1*i;
    int v2=n2*j;

    if(v1 == v2)
      {
        store = v1;
        break;
      }

   if(v1 < v2)
    {
       i++;
    }
  else
    {
       j++;
    }

}

 
   System.out.println(store);


 





}

}