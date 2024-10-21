/*
    Ryan Beaulieu
    Mr. Berniker
    10/16/2024
    TestTree
    
    On my honor as an Oakwood student, I have neither given nor received
    aid on this assignment except as permitted by my instructor.
*/
public class TestTree {
    public static void main(String[] args) {
        int[] testArr = {6, 6, 7, 4, 2, 8, 9, 1, 5, 3, 0};
        AdvCSBinTree<Integer> bst = new AdvCSBinTree<>();

        for (int i=0; i<testArr.length; i++) {
            bst.add(testArr[i], testArr[i]);
        }

        bst.displayTree();

        bst.traverse();
    }
}
