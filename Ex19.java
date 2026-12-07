// מגישים: בלייב מור וחיים אשרף
// כיתה : 50.5

import java.util.Scanner;
import unit4.collectionsLib.*;

public class Ex19 {


public static void main(String[] args) {

    Stack<Integer> result = createSortedStack();

    System.out.println("Sorted stack:");
    System.out.println(result);
}


    // IN: Integers entered by the user until -999.
    // OUT: Returns a sorted stack with the smallest number at the top.
    // סיבוכיות: O(n^2)
    public static Stack<Integer> createSortedStack() {

        Scanner input = new Scanner(System.in);
        Stack<Integer> s = new Stack<Integer>();

        System.out.println("Enter numbers (-999 to stop):");

        int num = input.nextInt();

        while (num != -999) {
            Ex18.insertSorted(s, num);
            num = input.nextInt();
        }

        return s;
    }
}