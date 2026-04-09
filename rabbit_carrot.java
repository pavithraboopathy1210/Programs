/***👍 Rabbit can move only in 4 directions: up, down, left, right.**

You are given a grid:

* `3` = rabbit starting position
* `5` = carrot
* `1` = path where rabbit can move
* `0` = blocked cell

You must find the minimum number of moves needed for the rabbit to reach the carrot.

One move means moving from one cell to an adjacent cell.

For the sample:

```text
1 3 1 1 0
1 1 1 1 1
0 0 0 0 5
```

Rabbit starts at `(0,1)`.

Path:

```text
(0,1) → (1,1) → (1,2) → (1,3) → (1,4) → (2,4)
```

Total moves = `5`

If carrot cannot be reached, print `-1`.
*/
import java.util.*;

public class Hello {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int R = sc.nextInt();
        int C = sc.nextInt();

        int[][] grid = new int[R][C];
        Queue<int[]> q = new LinkedList<>();
        boolean[][] vis = new boolean[R][C];

        for (int row = 0; row < R; row++) {
            for (int col = 0; col < C; col++) {
                grid[row][col] = sc.nextInt();

                if (grid[row][col] == 3) {
                    q.offer(new int[]{row, col, 0});
                    vis[row][col] = true;
                }
            }
        }

        int steps = bfs(grid, vis, q);
        System.out.println(steps);
    }

    static int bfs(int[][] grid, boolean[][] vis, Queue<int[]> q) {

        int[] drs = {-1, 0, 1, 0};
        int[] dcs = {0, 1, 0, -1};

        while (!q.isEmpty()) {
            int[] arr = q.poll();

            int row = arr[0];
            int col = arr[1];
            int step = arr[2];

            if (grid[row][col] == 5) {
                return step;
            }

            for (int d = 0; d < 4; d++) {
                int adr = row + drs[d];
                int adc = col + dcs[d];

                if (adr >= 0 && adr < grid.length && adc >= 0 && adc < grid[0].length
                        && !vis[adr][adc]
                        && (grid[adr][adc] == 1 || grid[adr][adc] == 5)) {

                    vis[adr][adc] = true;
                    q.offer(new int[]{adr, adc, step + 1});
                }
            }
        }

        return -1;
    }
}