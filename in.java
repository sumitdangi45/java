import java.util.*;

public class in {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Number of processes: ");
        int n = sc.nextInt();
        int[] pid = new int[n];
        int[] at = new int[n];
        int[] bt = new int[n];
        for (int i = 0; i < n; i++) {
            pid[i] = i + 1;
            System.out.printf("Arrival time of P%d: ", pid[i]);
            at[i] = sc.nextInt();
            System.out.printf("Burst time of P%d: ", pid[i]);
            bt[i] = sc.nextInt();
        }

        int[] rem = Arrays.copyOf(bt, n);
        int[] ct = new int[n];
        boolean[] finished = new boolean[n];

        int completed = 0, time = 0;
        double totalWT = 0, totalTAT = 0;

        while (completed < n) {
            int idx = -1;
            int minRem = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                if (!finished[i] && at[i] <= time && rem[i] < minRem && rem[i] > 0) {
                    minRem = rem[i];
                    idx = i;
                }
            }
            if (idx == -1) {
                time++; // CPU idle
            } else {
                // execute for 1 unit
                rem[idx]--;
                time++;
                if (rem[idx] == 0) {
                    finished[idx] = true;
                    completed++;
                    ct[idx] = time;
                    int tat = ct[idx] - at[idx];
                    int wt = tat - bt[idx];
                    totalTAT += tat;
                    totalWT += wt;
                }
            }
        }

        System.out.println("\nPID\tAT\tBT\tCT\tTAT\tWT");
        for (int i = 0; i < n; i++) {
            int tat = ct[i] - at[i];
            int wt = tat - bt[i];
            System.out.printf("P%d\t%d\t%d\t%d\t%d\t%d\n", pid[i], at[i], bt[i], ct[i], tat, wt);
        }
        System.out.printf("\nAverage Turnaround Time = %.2f\n", totalTAT / n);
        System.out.printf("Average Waiting Time    = %.2f\n", totalWT / n);
        sc.close();
    }
}