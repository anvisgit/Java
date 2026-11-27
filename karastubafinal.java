import java.util.*;
public class Main{
  static long long kk(long x, long y){
    if(x<10||y<10){
      return x*y;
    }
    int n=Math.max(Long.toString(x).length(), Long.toString(y).length());
    int m=n/2;
    long p= (long) Math.pow(10,m);
    long a=x/p;
    long b=x%p;
    long c=y/p;
    long d=y%p;

    long ac=kk(a,c);
    long bd=kk(b,d);
    long bc=kk(a+b, c+d)-ac-bd;
    return ac*p*p+bd*p+bc;
  }
  public static void main(String args[]){
    Scanner sc new Scanner(System.in);
    long x = sc.nextLong();
    long y = sc.nextLong();
    System.out.println(kk(x,y));

  }
