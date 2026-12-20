import java.util.*;
public class hansikaa417_MergeTwoSortedLists {
  static LinkedList<Integer> solution (int n,int m,LinkedList<Integer> a,LinkedList<Integer> b){
    LinkedList<Integer> c=new LinkedList<>();
    int i=0;
    int j=0;
    int k=0;
    while(i<n && j<m){          // a= [-1,-2,-3,1,2]
      if (a.get(i)<0){          // b= [-4,-5,-1,3,4]
        i++;
      }
      if (b.get(j)<0){
        j++;
      }
      if(i>=n || j>=m){
        break;
      }
      if (a.get(i)>=0 && b.get(i)>=0){
        if(a.get(i)<b.get(j)){
          c.add(a.get(i));
          i++;
          k++;
        }
        else{
          c.add(b.get(j));
          j++;
          k++;
        }
      }
    }
    while(i<n){
      if (a.get(i)<0){          
        i++;
      }
      else{
        c.add(a.get(i));
        i++;
        k++;
      }
    }
    while(j<m){
      if (b.get(j)<0){          
        j++;
      }
      else{
        c.add(b.get(j));
        j++;
        k++;
      }
    }
    return c;
  }
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    int m=sc.nextInt();
    LinkedList<Integer> a=new LinkedList<>();
    LinkedList<Integer> b=new LinkedList<>();
    for(int i=0;i<n;i++){
      int x=sc.nextInt();
      a.add(x);
    }
    for(int i=0;i<m;i++){
      int x=sc.nextInt();
      b.add(x);
    }
    LinkedList<Integer> c=solution(n,m,a,b);
    if (c.isEmpty()){
      System.out.println("[]");
    }
    else{
      for(int i=0;i<c.size();i++){
        System.out.print(c.get(i)+" ");
      }
    }
  }
}