/*
    Ryan Beaulieu
    Mr. Berniker
    12/6/24
    CoinChange
    
    On my honor as an Oakwood student, I have neither given nor received
    aid on this assignment except as permitted by my instructor.
 */
public class CoinChange {
    static final int[] coins = {0,25,10,5};
    static final int sum = 30;
    static int numCoins = 0;
    public static void main(String[] args) {
        int[][] arr = new int[coins.length+1][sum+1];
        for(int r = 0; r < arr.length; r++){
            for(int c = 0; c < arr[0].length; c++){
                arr[r][c] = -1;
                if(c == 0){
                    arr[r][c] = 0;
                }
            }
        }
        for(int i = 1; i < coins.length; i++){
            for(int c = 1; c < sum+1; c++){
                if(coins[i] >= sum){
                    arr[i][c] = arr[i-1][c]; // pass
                }


            }
        }
        for(int[] row : arr){
            for(int c : row){
                System.out.print(c + "\t");
            }
            System.out.println();
        }
    }
}
