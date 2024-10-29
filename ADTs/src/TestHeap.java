/*
    Ryan Beaulieu
    Mr. Berniker
    10/23/2024
    TestHeap

    On my honor as an Oakwood student, I have neither given nor received
    aid on this assignment except as permitted by my instructor.
*/
public class TestHeap {
    public static void main(String[] args) {
        AdvCSHeap<String> heap = new AdvCSHeap<>();

        heap.add(50, "fifty");
        heap.add(30, "thirty");
        heap.add(80, "eighty");
        heap.add(100, "one hundo");
        heap.add(70, "seventy");
        heap.add(60, "sixty");
        System.out.println(heap);

        for (int i = 0; i < 6; i++) {
            heap.remove();
            System.out.println(heap);
        }
    }
}