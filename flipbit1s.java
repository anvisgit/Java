import java.util.*;
public class main{
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    String s =Integer.toBinaryString(n);
    int m=0;
    for(int i=0;i<s.length();i++){
      int count=0;
      for(int j=0;j<s.length();j++){
        if(s.charAt(j)=='1'||j==i){
          count ++;
          m=Math.max(m, count);
        }
        else{
          count=0;
        }
      }
    
    System.out.println(m);
    }
    
  }
  
      
    
    
