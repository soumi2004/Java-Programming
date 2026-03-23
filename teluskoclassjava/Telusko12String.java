package teluskoclassjava;

public class Telusko12String {
    public static void main(String[] args) {
        // String name = "Soumili";
        // name = name + " Mallick";
        // System.out.println("Hello " + name);

        // String s1 = "Soumili";
        // String s2 = "Soumili";

        // System.out.println(s1 == s2);

        // StringBuffer - mutable
        StringBuffer sb = new StringBuffer("Soumili");
        sb.append(" Mallick ");
        // System.out.println(sb.capacity());
        // System.out.println(sb.length());
        sb.insert(0, "java");
        sb.deleteCharAt(3);

        System.out.println(sb);

        // String str = sb.toString();

    }
}
