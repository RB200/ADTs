public class TestWGraph {
    public static void main(String[] args) {
        WGraph graph = new WGraph();

        graph.addVertex('a');
        graph.addVertex('b');
        graph.addVertex('c');
        graph.addVertex('d');
        graph.addVertex('e');

        graph.addEdge(0,1,50);
        graph.addEdge(0,3,80);
        graph.addEdge(1,2,60);
        graph.addEdge(1,3,90);
        graph.addEdge(1,4,50);
        graph.addEdge(2,4,30);
        graph.addEdge(2,3,20);
        graph.addEdge(3,4,70);

        graph.path(0,4);

    }
}
