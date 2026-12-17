/*
15. Count Pass and Fail
- Store 10 student marks.
- Pass mark = 35.
- Count how many students passed and failed.
 */

package Array.ForLoop;

public class CountPassFail {

    static void main() {

        int[] marks = {45, 65, 43, 22, 45, 34, 78, 99, 31, 30};

        int passCount = 0;
        int failCount = 0;

        for (int i = 0; i < marks.length; i++) {
            if (marks[i] > 35) {
                passCount++;
            } else {
                failCount++;
            }
        }

        System.out.println(passCount);
        System.out.println(failCount);
    }
}