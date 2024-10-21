/*
    Ryan Beaulieu
    Mr. Berniker
    9/20/2024
    WordLadder
    
    On my honor as an Oakwood student, I have neither given nor received
    aid on this assignment except as permitted by my instructor.
*/
import java.util.Scanner;
import java.util.HashSet;
import java.io.File;

public class WordLadder {
    // create variables for all words, tried words, and the queue
    private static HashSet<String> dict;
    private static HashSet<String> tried;
    private static AdvCSQueue<Word> queue;

    private static Scanner fs;

    // load "dict" variable with all words of length "in.length" (better performance)
    private static void loadDict(String in) throws Exception{
        dict = new HashSet<>();
        Scanner dictScanner = new Scanner(new File("dictionary.txt"));
        while(dictScanner.hasNextLine()){
            String s = dictScanner.next();
            if(s.length() == in.length()){
                dict.add(s);
            }
        }
    }
    // given the current word, find all words that are one letter away
    // adds words to "queue" variable
    private static void filterValidWords(Word currentWord){
        int diffLetters;
        String cw = currentWord.getWord();
        for(String str: dict){
            diffLetters = 0;
            int len = str.length();
            if(!tried.contains(str)){ // if "str" has not been tried before
                for(int i = 0; i < len; i++){
                    // if characters at the same index of two different words are not the same
                    if(str.charAt(i) != cw.charAt(i)){
                        diffLetters++;
                    }
                    if(diffLetters > 1){
                        break;
                    }
                }
                // if there is only one difference between the two words
                if(diffLetters == 1){
                    queue.add(new Word(str,currentWord));
                    tried.add(str);
                }
            }

        }
    }

    // main processing method, checks if ladder is solved
    // returns the ladder if one exists, returns "" if no ladder exists
    private static String findLadder(String word1, String word2){
        tried = new HashSet<>();
        queue = new AdvCSQueue<>();
        boolean ladderSolved = false;
        boolean queueEmpty = false;
        Word currentWord = new Word(word1,null);

        queue.add(currentWord);
        // while the ladder isn't solved and the queue isn't empty
        while(!ladderSolved && !queueEmpty) {
            currentWord = queue.remove(); // current word is the most recent thing added to the queue
            filterValidWords(currentWord);

            if(currentWord.getWord().equals(word2)) ladderSolved = true; // if the currentWord variable is the end goal word
            if(queue.isEmpty()) queueEmpty=true;
        }

        // make output string
        String out = "";
        if(ladderSolved) {
            out += currentWord;
            while (currentWord.getParent() != null) {
                out = currentWord.getParent() + (currentWord.getParent() == null ? "" : " ") + out;
                currentWord = currentWord.getParent();
            }
        }
        return out;
    }


    public static void main(String[] args) throws Exception {
        fs = new Scanner(new File("ladderInput.txt"));
        String s;
        String[] input;

        while (fs.hasNextLine()) {

            s = fs.nextLine();
            input = s.split(" ");
            System.out.println(input[0] + ":" + input[1]);
            loadDict(input[0]);


            s = findLadder(input[0], input[1]);

            if (s.equals(""))
                System.out.println("No ladder from " + input[0] + " to " + input[1]);
            else
                System.out.println(s);
            System.out.println();
        }
    }
    // subclass Word
    static class Word {
        String word;
        Word parent;
        public Word(String word, Word parent){
            this.word = word;
            this.parent = parent;
        }
        public String getWord(){
            return this.word;
        }
        public Word getParent(){
            return this.parent;
        }
        public String toString(){
            return word;
        }
    }
}