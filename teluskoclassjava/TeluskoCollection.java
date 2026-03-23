package teluskoclassjava;

// import java.security.Key;
import java.util.HashMap;
import java.util.Map;
// import java.util.Collection;
// import java.util.Iterator;

// // import java.util.List;

// //import java.util.Set;
// // import java.util.HashSet;
// import java.util.TreeSet;

// public class TeluskoCollection {

//     public static void main(String[] args) {

//         // List<Integer> nums = new ArrayList<Integer>();
//         Collection<Integer> nums = new TreeSet<Integer>();
//         nums.add(62);
//         nums.add(54);
//         nums.add(82);
//         nums.add(21);

//         Iterator<Integer> values = nums.iterator();

//         while (values.hasNext()) {
//             System.out.println(values.next());
//         }

//         // System.out.println(nums.indexOf(5));

//         // System.out.println(nums.get(2));

//         // for (int n : nums) {
//         // System.out.println(n);
//         // }

//     }

// }

public class TeluskoCollection {
    public static void main(String[] args) {

        Map<String, Integer> students = new HashMap<>();

        students.put("Tina", 56);
        students.put("Mina", 83);
        students.put("Sushuma", 92);
        students.put("Yanshika", 67);

        System.out.println(students.keySet());

        for (String name : students.keySet()) {

            System.out.println(name + " : " + students.get(name));

        }

    }

}