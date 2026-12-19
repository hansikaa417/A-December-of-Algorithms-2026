import java.util.*;
public class hansikaa417_Project_TRI_FLOW_DetecttheThreePhaseTrafficPattern{
  public static boolean solution (int n, int[] a){
    //1 4 3 2 5 4
    int i=0;
    int c=i;
    for(i=0;i<n-1;i++){
      if (a[i+1]>a[i]){
        continue;
      }
      else{
        break;
      }
    }
    if (c==i){
      return false;
    }
    c=i;
    for(;i<n-1;i++){
      if (a[i+1]<a[i]){
        continue;
      }
      else{
        break;
      }
    }
    if (c==i){
      return false;
    }
    c=i;
    for(;i<n-1;i++){
      if (a[i+1]>a[i]){
        continue;
      }
      else{
        break;
      }
    }
    if (c==i){
      return false;
    }
    return i==n-1;
  }
  public static void main (String[] args){
    Scanner sc= new Scanner(System.in);
    int n=sc.nextInt();
    int[] a=new int[n];
    for(int i=0;i<n;i++){
      a[i]=sc.nextInt();
    }
    boolean r= solution(n,a);
    System.out.println(r);
  }
}