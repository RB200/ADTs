/*
    Ryan Beaulieu
    Mr. Berniker
    11/11/2024
    Vertex

    On my honor as an Oakwood student, I have neither given nor received
    aid on this assignment except as permitted by my instructor.
*/
public class Vertex {
    public char label;
    public boolean wasVisited;

    public Vertex(char label){
        this.label = label;
        wasVisited = false;
    }
    public String toString(){
        return label + " " + wasVisited;
    }
}
