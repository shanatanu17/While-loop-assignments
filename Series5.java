import java.util.*;

public class Series5
{
public static void main(String s[])
{

 Scanner sc = new Scanner(System.in);
  
 int no=20;

 
 int orno=no;

 int n1=sc.nextInt();
 int n2=sc.nextInt();


 int i=1;


 while(orno  > 0)
 {
   int v1 = n1*i;
   int v2= n2*i;


   System.out.print(v1 + " ");
   System.out.print(v2 + " ");

   i++;

   orno = orno - 1;
 }





}
}