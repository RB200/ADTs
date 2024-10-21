/*
    Ryan Beaulieu
    Mr. Berniker
    9/27/2024
    RadixSort
    
    On my honor as an Oakwood student, I have neither given nor received
    aid on this assignment except as permitted by my instructor.
*/
import java.io.File;
import java.util.Scanner;

public class RadixSort {
    static Scanner scan;
    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws Exception{
        scan = new Scanner(new File("radixInput.txt"));
        while(scan.hasNextLine()){
            int len = scan.nextInt();
            int[] nums = new int[len];
            AdvCSLL<Integer>[] llArr = new AdvCSLL[10];

            for(int i = 0; i < len; i++){
                nums[i] = scan.nextInt();
            }
            for(int i = 0; i < 10; i++){
                llArr[i] = new AdvCSLL<>();
            }

            int numLen = (int) Math.floor(Math.log10(nums[0]));

            for(int i = 0; i <= numLen; i++) {
                for (int num : nums) {
                    llArr[(int)(num/Math.pow(10,i)) % 10].add(num);
                }
                int count = 0;
                for (int j = 0; j < llArr.length; j++) {
                    while (!llArr[j].isEmpty()) {
                        nums[count] = llArr[j].removeFirst();

                        count++;
                    }
                }
            }
            for(int num : nums){
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }
}
