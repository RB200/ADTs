/*
    Ryan Beaulieu
    Mr. Berniker
    11/11/2024
    Graph

    On my honor as an Oakwood student, I have neither given nor received
    aid on this assignment except as permitted by my instructor.
*/
public class Graph {
    protected final int MAX_VERTS = 20;
    protected Vertex vertexList[];
    protected int adjMat[][];
    protected int nVerts;

    public Graph(){
        vertexList = new Vertex[MAX_VERTS];
        adjMat = new int[MAX_VERTS][MAX_VERTS];
        nVerts = 0;
    }
    public void addVertex(char label){
        vertexList[nVerts++] = new Vertex(label);
    }
    public void addEdge(int start, int end){
        adjMat[start][end] = 1;
        adjMat[end][start] = 1;
    }
    public void displayVertex(int v){
        System.out.println(vertexList[v]);
    }

}

