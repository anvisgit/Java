import java.util.*; 
public class main{
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int[] a=new int[n];
    for(int i=0;i<n;i++){
      a[i]=sc.nextInt();
    }
    int last=a[n-1]
    System.out.println(a[n-1]);
    for(int i=n-2;i>0;i--){
      if(a[i]>last){
        System.out.println(a[i]);
        last=a[j];
      }
    }
  }
}

        
