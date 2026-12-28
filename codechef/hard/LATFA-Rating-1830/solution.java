import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int[] d = new int[n];

        for (int i = 0; i < n; i++) {
            d[i] = sc.nextInt();
        }

        int[] time = new int[n];
        int[] side = new int[n];

        for (int i = 0; i < n; i++) {
            if (d[i] == -1) {
                time[i] = i + 1;
                side[i] = -1;
            } else {
                time[i] = n - i;
                side[i] = 1;
            }
        }

        int[] result = new int[n];

        int left = 1;
        int right = n;
        int count = 0;

        // Process ants in order of falling time
        while (count < n) {
            int minTime = Integer.MAX_VALUE;

            for (int i = 0; i < n; i++) {
                if (time[i] > 0 && time[i] < minTime) {
                    minTime = time[i];
                }
            }

            // Process all falls at the same time
            for (int i = 0; i < n; i++) {
                if (time[i] == minTime && side[i] == -1) {
                    result[i] = left++;
                    count++;
                    time[i] = 0;
                }
            }

            for (int i = 0; i < n; i++) {
                if (time[i] == minTime && side[i] == 1) {
                    result[i] = right--;
                    count++;
                    time[i] = 0;
                }
            }
        }

        int maxTime = 0;
        int answer = n + 1;

        for (int i = 0; i < n; i++) {
            int fallTime = (d[i] == -1) ? i + 1 : n - i;

            if (fallTime > maxTime) {
                maxTime = fallTime;
                answer = result[i];
            } else if (fallTime == maxTime) {
                answer = Math.min(answer, result[i]);
            }
        }

        System.out.println(answer);
    }
}