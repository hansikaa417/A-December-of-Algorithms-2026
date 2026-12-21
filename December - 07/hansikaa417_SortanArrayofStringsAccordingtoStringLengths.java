import java.util.*;
public class hansikaa417_SortanArrayofStringsAccordingtoStringLengths{
  static String[] solution (int n,String[] w){
    Arrays.sort(w, Comparator.comparingInt(String::length));
    return w;
  }
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    sc.nextLine();
    String[] s=new String[n];
    for(int i=0;i<n;i++){
      s[i]=sc.nextLine();
    }
    String[] a=solution(n,s);
    for(int i=0;i<n;i++){
      System.out.print(a[i]+" ");
    }
  }
}