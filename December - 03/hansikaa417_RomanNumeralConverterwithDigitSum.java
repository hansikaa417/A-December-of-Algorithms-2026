import java.util.*;

public class hansikaa417_RomanNumeralConverterwithDigitSum{
  public static int[] solution (String s){
    int[] a=new int[2];
    int value=0;
    for (int i=s.length()-1;i>=0;i--){
      char x=s.charAt(i);
      if(i!=s.length()-1 && x=='I' && (s.charAt(i+1)=='X' || s.charAt(i+1)=='V' ) ){
          value-=1;
      }
      else if(x=='I'){
        value+=1;
      }
      else if(x=='V'){
        value+=5;
      }
      else if(x=='X' && i!=s.length()-1 && (s.charAt(i+1)=='L' || s.charAt(i+1)=='C' )){
          value-=10;
      }
      else if(x=='X'){
        value+=10;
      }
      else if(x=='L'){
        value+=50;
      }
      else if(x=='C' && i!=s.length()-1 && (s.charAt(i+1)=='D' || s.charAt(i+1)=='M' )){
          value-=100;
      }
      else if(x=='C'){
        value+=100;
      }
      else if(x=='D'){
        value+=500;
      }
      else if(x=='M'){
        value+=1000;
      }
    }
    a[0]=value;
    a[1]=0;
    while(value>0){
      int r=value%10;
      a[1]+=r;
      value/=10;
    }
    return a;
  }
  public static void main(String[] args){
    Scanner sc = new Scanner (System.in);
    String s=sc.nextLine();
    int[] n= solution(s);
    for (int i=0;i<2;i++){
      System.out.print(n[i]+" ");
    }
  }
}