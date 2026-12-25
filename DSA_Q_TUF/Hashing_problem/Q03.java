
/*
Given an integer n, for every positive integer i <= n, the task is to print,

"FizzBuzz" if i is divisible by 3 and 5,
"Fizz" if i is divisible by 3,
"Buzz" if i is divisible by 5
"i" as a string, if none of the conditions are true.

Input: n = 3
Output: ["1", "2", "Fizz"]

Input: n = 10
Output: ["1", "2", "Fizz", "4", "Buzz", "Fizz", "7", "8", "Fizz", "Buzz"]

Input: n = 20
Output: ["1", "2", "Fizz", "4", "Buzz", "Fizz", "7", "8", "Fizz", "Buzz", "11", "Fizz", "13", "14", "FizzBuzz", "16", "17", "Fizz", "19", "Buzz"]
*/
import java.util.*;

public class Q03 {

    public static ArrayList<String> fizzBuzz(int n) {

        HashMap<Integer, String> map = new HashMap<>();

        map.put(3, "Fizz");
        map.put(5, "Buzz");
        map.put(15, "FizzBuzz");

        ArrayList<String> result = new ArrayList<>();

        for (int i = 1; i <= n; i++) {

            if (i % 15 == 0) {
                result.add(map.get(15));
            }
            else if (i % 3 == 0) {
                result.add(map.get(3));
            }
            else if (i % 5 == 0) {
                result.add(map.get(5));
            }
            else {
                result.add(String.valueOf(i));
            }
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        System.out.println(fizzBuzz(n));
        System.out.println("[\"" + String.join("\", \"", fizzBuzz(n)) + "\"]");
    }
}