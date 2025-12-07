import java.util.ArrayList;
public class test {
    public static void main(String[] args) {
        ArrayList<String> wordlist1 = new ArrayList<String>();
        ArrayList<String> wordlist2 = new ArrayList<String>();
        wordlist1.add("apples");
        wordlist1.add("bananas");
        wordlist1.add("bananas");
        wordlist1.add("oranges");
        wordlist2.add("strawberries");
        wordlist2.add("blackberries");
        wordlist2.add("blueberries");

        ArrayList<String> combinedList = combineAll(wordlist1, wordlist2);

        //Use a for each loop for Combined List
        for (int i = 0; i < combinedList.size(); i++) {
            System.out.print(combinedList.get(i));

            removeAll(combinedList, "bananas");

            // Without Bananas
            for (String word2 : combinedList)
                System.out.println(word2);

            ArrayList<Integer> intList = new ArrayList<Integer>();
            intList.add(4);
            intList.add(-6);
            intList.add(3);
            intList.add(-8);
            intList.add(0);
            intList.add(4);
            intList.add(3);

            //Call the appendPosSum method to remove the negative integers and print the resulting list using a for-each loop
            ArrayList<Integer> posList = appendPosSum(intList);
            for (Integer num : posList) {
                System.out.println(num);
            }
        }
    }
        public static ArrayList<String> combineAll(ArrayList<String> list1, ArrayList<String> list2) {
            ArrayList<String> newList = new ArrayList<String>();

            for(String word : list1) {
                newList.add(word);
            }

            for (String word : list2) {
                newList.add(word);
            }

            return newList;

        }



        public static void removeAll(ArrayList<String> myList, String targetWord) {
            for (int i = myList.size()-1; i > 0; i--) {
                if (myList.get(i).equals(targetWord))
                    myList.remove(myList.get(i));
            }
        }







        public static ArrayList<Integer> appendPosSum(ArrayList<Integer> intList) {
            ArrayList<Integer> posList = new ArrayList<Integer>();
            int sum = 0;
            for (int i = 0; i < intList.size(); i++) {
                if (intList.get(i) > 0) {
                    posList.add(intList.get(i));
                    sum += intList.get(i);
                }
            }

            posList.add(sum);
            return posList;

        }
    }
