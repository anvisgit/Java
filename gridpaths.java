import java.util.*;
class Main{
  public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int m=sc.nextInt();
    int n=sc.nextInt();
    int[][] pp=new int [n][m];
    for(int i=0;i<n;i++){
      pp[i][0]=1;
    }
    for(int j=0;j<m;j++){
      pp[0][j]=1;
    }
    for(int i=1;i<m;i++){
      for(int j=1;j<n;j++){
        pp[i][j]=pp[i-1][j]+pp[i][j-1];
      }
    }
  }
}
