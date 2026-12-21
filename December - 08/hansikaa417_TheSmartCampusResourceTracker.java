import java.util.*;
public class hansikaa417_TheSmartCampusResourceTracker{
  static int[] solution (int[] a,int n){
    for (int i=1;i<n;i++){
      a[i]=a[i-1]+a[i];
    }
    return a;
  }
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int[] a=new int[n];
    for(int i=0;i<n;i++){
      a[i]=sc.nextInt();
    }
    int[] r=solution(a,n);
    for (int i=0;i<n;i++){
      System.out.print(r[i]+" ");
    }
  }
}