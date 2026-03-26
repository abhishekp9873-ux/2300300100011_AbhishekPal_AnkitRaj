import java.util.Arrays;
import java.util.PriorityQueue;

public class CyberHeist{
public static int calculateMaxLootOptimal(int n, int[][] vaults){
    Arrays.sort(vaults, (a,b) -> Integer.compare(a[0],b[0]));
    PriorityQueue<Integer> minHeap = new PriorityQueue<>();

for(int[] vault : vaults){
    int deadline = vault[0];
    int loot = vault[1];

    minHeap.offer(loot);
    
    if(minHeap.size()>deadline){
        minHeap.poll();
             }
        }
    int maxLoot =0;
    while(!minHeap.isEmpty()){
        maxLoot += minHeap.poll();
        }
    return maxLoot;
    }
    public static void main(String[] args){
    int n=4;
    int[][] vaults ={{4,20}, {1,10}, {2,40}, {2,30}};
    System.out.println(calculateMaxLootOptimal(n, vaults));
    }
}