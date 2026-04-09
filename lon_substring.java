//-------------------- longest substring that starts with vowel-----------------------------------
import java.util.*;
public class temp {

    public static void main(String[] args) {
        //Your Code Here
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        String s2 = sc.nextLine();

        char[] a1 = s1.toCharArray();
        char[] a2 = s2.toCharArray();

        int[][] grid = new int[a1.length + 1][a2.length + 1];
        int max = 0;
        int lrow = -1;
        int lcol = -1;

        for (int row = 1; row <= a1.length; row++) {
            for (int col = 1; col <= a2.length; col++) {

                if (a1[row - 1] == a2[col - 1]) {
                    grid[row][col] = grid[row - 1][col - 1] + 1;

                    if (grid[row][col] > max) {
                        max = grid[row][col];
                        lrow = row;
                        lcol = col;
                    }
                }
            }
        }
       // System.out.println(s1.substring(lrow - max, lrow));

          if (lrow == -1 && lcol == -1) {
            System.out.println("0");
        } else {
            String ans = s1.substring(lrow - max, lrow);
            int st = -1;

            for (int i = 0; i < ans.length(); i++) {
                if (ans.charAt(i) == 'a' || ans.charAt(i) == 'e' || ans.charAt(i) == 'i'
                        || ans.charAt(i) == 'o' || ans.charAt(i) == 'u') {
                    st = i;
                    break;
                }
            }

            if (st == -1) {
                System.out.println("0");
            } else {
                System.out.println(ans.length() - st);
            }
        }
    }
}