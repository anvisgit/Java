import java.util.*;
public class Main{
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int a=n/16;
    int b=n%16;
    System.out.println(b*16+a);
    
  }
