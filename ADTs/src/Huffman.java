/*
    Ryan Beaulieu
    Mr. Berniker
    11/4/2024
    Huffman

    On my honor as an Oakwood student, I have neither given nor received
    aid on this assignment except as permitted by my instructor.
*/

import java.io.File;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Huffman {
    static int inputLength;
    static int[] freqs;
    static Scanner scan;
    static PriorityQueue<HuffNode> pq;
    static HuffNode tree;
    static String[] huffCodes;

    // Reads the input file, takes a File object as an input, and parses the file
    public static void readFile(File in) throws Exception{
        scan = new Scanner(in);
        while(scan.hasNextLine()){
            String line = scan.nextLine() + "\n";

            for(char c : line.toCharArray()){
                System.out.println(c);
                freqs[c]++;
                inputLength++;
            }
        }
    }
    // Builds Huffman tree, takes no parameters, returns nothing
    // adds all characters (in the form of nodes) to a priority queue and sorts them until there is only one node
    public static void buildTree(){
        pq = new PriorityQueue<>();
        for(int i = 0; i < freqs.length;i++){
            if(freqs[i] != 0){
                pq.add(new HuffNode((char)i,freqs[i],null,null));
            }
        }
        while(pq.size() > 1){
            HuffNode obj1 = pq.remove();
            HuffNode obj2 = pq.remove();

            HuffNode obj3 = new HuffNode((char)0,(obj1.freq + obj2.freq),obj1,obj2);
            pq.add(obj3);
            if(pq.size() == 1){
                tree = pq.remove();
            }
        }
    }
    // builds the Huffman Table, which contains the codes for each character
    // takes in a HuffNode which is to be parsed, and the input string, which is "" in all cases.
    public static void buildHuffTable(HuffNode tree, String in){
        huffCodes = new String[256];
        inOrder(tree,in);
    }
    // recursive traversal method for buildHuffTable
    private static void inOrder(HuffNode tree, String in){
        if(tree == null){
            return;
        }
        inOrder(tree.left,in + "0");
        huffCodes[tree.c] = in;
        inOrder(tree.right,in + "1");
    }
    // Encodes the message according to the codes produced in buildHuffTable
    // Takes in a file, and reads it (can't use readFile because it doesn't return anything)
    // returns a String which is the encoded message
    public static String encode(File file) throws Exception{
        String out = "";
        scan = new Scanner(file);
        while(scan.hasNextLine()){
            String line = scan.nextLine() + '\n';
            for(char c : line.toCharArray()){
                out += huffCodes[c];
            }
        }
        return out;
    }
    // Decodes the message using the Huffman Tree
    // Takes in an encoded message, returns nothing
    public static void decode(String in){
        HuffNode curLoc = tree;
        String out = "";
        for(char c : in.toCharArray()){
            if(curLoc.left == null && curLoc.right == null){
                System.out.print(curLoc.c);
                curLoc = tree;

            }
            if(c == '0'){
                curLoc = curLoc.left;
            }
            else if(c == '1'){
                curLoc = curLoc.right;
            }
        }
        System.out.print(curLoc.c);
    }
    public static void format(String code){
        // Formatting
        for(int i = 0; i < code.length(); i++){
            System.out.print(code.toCharArray()[i]);
            if(i % 80 == 0){
                System.out.println();
            }

        }
        System.out.println();

        System.out.println();
        System.out.println("Total characters: " + inputLength);
        System.out.println("ASCII bits required: " + inputLength*8);
        System.out.println("Huffman bits required: " + code.length());
        System.out.printf("Compression ratio: %.3f", (code.length()/(inputLength*8.0)));
        System.out.println();
        System.out.println();

    }
    // Main method
    public static void main(String[] args) throws Exception {
        freqs = new int[256]; // allocate frequency table
        readFile(new File("huff1.in"));
        for(int i = 0; i < freqs.length;i++){
            System.out.println((char)i + " " + freqs[i]);
        }
        buildTree();
        huffCodes = new String[256]; // allocate code table
        buildHuffTable(tree, "");
        for(String str : huffCodes){
            System.out.println(str);
        }

        String code = encode(new File("huff1.in"));
        format(code);

        decode(code);
    }

    public static class HuffNode implements Comparable<HuffNode> {
        char c;
        int freq;
        HuffNode left, right;
        public HuffNode(char c, int freq, HuffNode left, HuffNode right){
            this.c = c;
            this.freq = freq;
            this.left = left;
            this.right = right;
        }
        public String toString(){
            return "char: " + c + " freq: " + freq;
        }
        public int compareTo(HuffNode other){
            return this.freq - other.freq;
        }
    }
}
