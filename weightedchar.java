
import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        long w=sc.nextLong();
        long[] a=new long[26];
        a[0]=1;
        for(int i=1;i<26;i++) a[i]=a[i-1]*(i+2);
        StringBuilder s=new StringBuilder();
        for(int i=25;i>=0;i--){
            while(w>=a[i]){
                s.append((char)('A'+i));
                w-=a[i];
            }
        }
        char[] c=s.toString().toCharArray();
        Arrays.sort(c);
        System.out.println(new String(c));
    }
}
