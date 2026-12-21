import java.util.*;
public class hansikaa417_SmallestSubarraywithSumGreaterThanaGivenValue{
  static int solution(int n,int t,int[] a){   
    int l=0;
    int m=Integer.MAX_VALUE;     // 20 20 45 6 0 19 52
    int sum=0;    
    for(int r=0;r<n;r++){
      sum+=a[r];
      while(sum>t){
        m=Math.min(m,r-l+1);
        sum-=a[l];
        l++;
      }
    }
    if (m==Integer.MAX_VALUE)
      return 0;
    return m;
  }
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();     // 6
    int t=sc.nextInt();     // 51
    int[] a=new int[n];     
    for(int i=0;i<n;i++){
      a[i]=sc.nextInt();
    }
    int r=solution(n,t,a);
    System.out.println(r);
  }
}