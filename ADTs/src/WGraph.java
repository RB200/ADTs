/*
    Ryan Beaulieu
    Mr. Berniker
    11/13/2024
    WGraph

    On my honor as an Oakwood student, I have neither given nor received
    aid on this assignment except as permitted by my instructor.
*/
public class WGraph extends Graph{
    private DistPar[] sPath;

    public WGraph(){
        super(); // init graph
    }
    public void addEdge(int orig, int dest, int weight){
        adjMat[orig][dest] = weight;
        adjMat[dest][orig] = weight;

    }
    public void path(int orig, int dest){ // main method

        vertexList[orig].wasVisited = true; // set current vertex visited
        sPath = new DistPar[nVerts]; // init sPath
        int cur = orig;

        for(int i = 0; i < sPath.length; i++){ // first sPath initialization
            if(i != cur){
                if(adjMat[cur][i] != 0){ // if there is an edge between two vertices
                    sPath[i] = new DistPar(adjMat[cur][i],cur);
                }
                else{
                    sPath[i] = new DistPar(Integer.MAX_VALUE,-1);
                }
            }
            else{
                sPath[i] = new DistPar(0,-1);
            }
        }


        while(!allVisited()){ // maiun loop
            adjustPath(getMin());
        }
        System.out.println(printFinal(orig, dest));
    }
    public void adjustPath(int cur){

        vertexList[cur].wasVisited = true;
        for(int i = 0; i < sPath.length; i++){
            if(i != cur && !vertexList[i].wasVisited){ // if you haven't been to the vertex
                if(adjMat[cur][i] != 0){
                    if((sPath[cur].dist + adjMat[cur][i] < sPath[i].dist)){
                        sPath[i].dist = sPath[cur].dist + adjMat[cur][i];
                        sPath[i].parent = cur;
                    }
                }

            }
        }
    }
    public int getMin(){
        int min = Integer.MAX_VALUE;
        int idx = 5;
        for(int i = 0; i < nVerts;i++){
            if(sPath[i].dist < min && !vertexList[i].wasVisited){
                min = sPath[i].dist;
                idx = i;
            }
        }

        return idx;
    }
    public void printSPath(){
        for(DistPar dp : sPath){
            if(dp != null){
                System.out.print(dp+" ");
            }
            else{
                System.out.print(dp + " ");
            }
        }
        System.out.println();
    }
    public boolean allVisited(){
        for(int i = 0; i < nVerts; i++){
            if(!vertexList[i].wasVisited) return false;
        }
        return true;
    }
    public String printFinal(int orig, int dest){
        String out = vertexList[dest].label + "";
        int parent = sPath[dest].parent;
        while(sPath[parent].parent != -1){
            out = vertexList[parent].label + " -> " + out;
            parent = sPath[parent].parent;
        }
        out = vertexList[orig].label + " -> " + out;

        return out;
    }
    private static class DistPar{
        private int dist;
        private int parent;
        public DistPar(int dist, int parent){
            this.dist = dist;
            this.parent = parent;
        }
        public String toString(){
            return dist + "(" + this.parent + ")";
        }
    }

}
