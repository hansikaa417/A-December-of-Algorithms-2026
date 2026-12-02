import java.util.*;

public class hansikaa417_TwoSumwithMinimumIndexDistance {

    public static int[] solve(int[] A, int N, int T, int D) {
        HashMap<Integer,Integer> h=new HashMap<>();
        for (int i= 0;i<N;i++){
          int x=T-A[i];
          if(h.containsKey(x)){
            int ws = i-h.get(x);
            if(ws>=D){
              return new int[]{h.get(x),i};
            }
          }
          if (!h.containsKey(A[i])){
            h.put(A[i],i);}
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int T = sc.nextInt();
        int D = sc.nextInt();
        int[] A = new int[N];
        for (int i = 0; i < N; i++) {
            A[i] = sc.nextInt();
        }
        int[] result = solve(A, N, T, D);
        System.out.println(result[0] + " " + result[1]);
        sc.close();
    }

}