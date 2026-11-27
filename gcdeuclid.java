import java.util.*;
public class main{
  public static void main(String args[]){
    Sanner sc=new Scanner(System.in);
    int a=sc.nextInt();
    int b=sc.nextInt();
    while(b!=0){
      int temp=b;
      b=a%b;
      a=temp;
    }
    System.out.println(a);
  }
}
