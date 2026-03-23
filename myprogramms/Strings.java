package myprogramms;

public class Strings {
    public static void main(String[] args) {
        // concatenation
        // String firstName = "Soumili";
        // String lastName = "Mallick";
        // String fulName = firstName + " " + lastName;
        // System.out.println(fulName.length());

        // charAt
        // for (int i = 0; i < fulName.length(); i++) {
        // System.out.println(fulName.charAt(i));
        // }

        // compare
        // String name1 = "Tony";
        // String name2 = "Tony2";

        // 1 s1 > s2 : +ve value
        // 2 s1 == s2 :0
        // 3 s1 < s2 : -ve value

        // if(name1.compareTo(name2) == 0){
        // System.out.println("Strings are equal");
        // } else {
        // System.out.println("Strings are not equal");
        // }

        // if (name1 == name2) {
        // System.out.println("Strings are equal");
        // } else {
        // System.out.println("Strings are not equal");
        // }

        // if (new String("Tony") == new String("Tony")) {
        // System.out.println("Strings are equal");
        // } else {
        // System.out.println("Strings are not equal");
        // }
        String sentence = "My name is Soumili";

        String name = sentence.substring(11, sentence.length());
        System.out.println(name);

    }
}
