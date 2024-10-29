/*
    Ryan Beaulieu
    Mr. Berniker
    10/21/2024
    AdvCSHeap

    On my honor as an Oakwood student, I have neither given nor received
    aid on this assignment except as permitted by my instructor.
*/
public class AdvCSHeap<T>{
    private final int MAX_SIZE = 20;
    private HeapNode<T>[] heap;
    private int N;
    public AdvCSHeap(){
        heap = new HeapNode[MAX_SIZE];
        N = 0;
    }
    private void trickleDown(){

        int curLoc = 0;

        if(N > 0){
            heap[0] = heap[N-1];
        }
        heap[N-1] = null;

        if((heap[(2*curLoc)+1] == null) && (heap[(2*curLoc)+2] == null)){ // if either child of the root is null
            return;
        }
        while(heap[curLoc].key < heap[(2 * curLoc) + 1].key || heap[curLoc].key < heap[(2*curLoc) + 2].key) {

            // if right child is null or left child is greater than right child
            if ((heap[(curLoc * 2) + 2] == null || heap[(2 * curLoc) + 1].key > heap[(2 * curLoc) + 2].key)){
                // swap the values
                HeapNode<T> temp = heap[(2 * curLoc) + 1];
                heap[(2 * curLoc) + 1] = heap[curLoc];
                heap[curLoc] = temp;
                curLoc = (curLoc * 2) + 1;
            } else { // if left child is null or right child is greater than/equal to left child

                //swap the values
                HeapNode<T> temp = heap[(2 * curLoc) + 2];
                heap[(2 * curLoc) + 2] = heap[curLoc];
                heap[curLoc] = temp;
                curLoc = (curLoc * 2) + 2;
            }
            // check if either of the children are null
            if((heap[(2*curLoc)+1] == null) || (heap[(2*curLoc)+2] == null)){
                return;
            }
        }
    }
    private void trickleUp(){
        int curLoc =  N;
        // while the inserted value's key is greater than that of its parent
        while(heap[curLoc].key > heap[(curLoc-1)/2].key){
            //swap the two
            HeapNode<T> temp = heap[(curLoc-1)/2];
            heap[(curLoc-1)/2] = heap[curLoc];
            heap[curLoc] = temp;

            curLoc = (curLoc - 1)/2;
        }
    }
    public void add(int key, T value){
        heap[N] = new HeapNode<>(key,value);
        trickleUp();
        N++;
    }
    public T remove(){
        T output = heap[0].value;
        trickleDown();
        N--;
        return output;
    }
    public String toString(){
        String output = "";
        for(HeapNode hn : heap){
            output += hn == null ? "" : (hn + "\n");
        }
        return output;
    }
    private static class HeapNode<T>{
        int key;
        T value;
        public HeapNode(int key, T value){
            this.key = key;
            this.value = value;
        }
        public String toString(){
            String output = "";
            output += "Priority " + key;
            output += ", " + value;
            return output;
        }
    }
}
