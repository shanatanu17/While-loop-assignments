public class Series1
{
public static void main(String s[])
{
   // var for how many no of times we have to print that sequence.
   int cno= 10;

  int n1=1;
  int n2=2;

  int cpn1=1;
  int cpn2=2;

  int cpcno=cno;


  while(cpcno  > 0)
  {
     System.out.print(cpn1+" ");    
     System.out.print(cpn2+" ");

     cpn1=cpn1+1;
     cpn2=cpn2+2;

     cpcno--;
     
  }

 
   




}

}