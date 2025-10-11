package nptelassignments;

import java.util.Scanner;

public class w7_p1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // take input from user
        System.err.print("Enter a Sentence: ");
        String Sentence = sc.nextLine();

        // split the string into words
        String[] words = Sentence.split("\\s+");

        String longestword = "";
        int maxlength = 0;

        for(String word : words){
            if (word.length()> maxlength){
                maxlength = word.length();
                longestword = word;
            }
        }

    System.err.println("Lpngest word: "+longestword);
     System.out.println("Length: " + maxlength);

        sc.close();
    }
    
}
