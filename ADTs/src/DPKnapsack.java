/*
    Ryan Beaulieu
    Mr. Berniker
    12/4/24
    DPKnapsack
    
    On my honor as an Oakwood student, I have neither given nor received
    aid on this assignment except as permitted by my instructor.
 */
public class DPKnapsack {
    static final int I = 3;
    static final int C = 4;
    static final int[] v = {0,10,20,15};
    static final int[] w = {0,1,4,3};
    public static void main(String[] args) {
        int[][] arr = new int[I+1][C+1];
        for(int i = 1; i < I+1; i++){
            for(int c = 1; c < C+1; c++){
                if(w[i] > c){ // if the weight of the i'th item exceeds the current capacity
                    arr[i][c] = arr[i-1][c]; // pass
                }
                else{
                    // if the weight of the current item is less than or equal to current capacity
                    arr[i][c] = Integer.max((arr[i-i][c]),(v[i] + (arr[i-1][c-w[i]])));// choose whether or not to take or pass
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
