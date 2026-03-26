import java.util.Arrays;

public class FestivalRewards {
    public static int maximizePerformers(int N, int C, int[] coins){
        Arrays.sort(coins);
        int count =0;
        int currentTotal =0;
        for(int i=0; i<N;i++){
            if(currentTotal + coins[i] <= C){
                currentTotal += coins[i];
                count++;
            }else{
                break;
            }
        }
        return count;
    }
    public static void main(String[] args){
        int N=5;
        int C=10;
        int[] coins={2,3,5,7,1};
        int result = maximizePerformers(N,C, coins);
        System.out.println(result);
    }
}
