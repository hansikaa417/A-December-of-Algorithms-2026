import java.util.*;
public class hansikaa417_ValidPalindrome{
  static boolean solution(String s){
    StringBuilder sb=new StringBuilder(s.toLowerCase());
    if (s.toLowerCase().equals(sb.reverse().toString()))
      return true;
    return false;
  }
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    String s=sc.nextLine();
    boolean p=solution(s);
    System.out.println(p);
  }
}