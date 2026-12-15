package Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeIntervals {
    public int[][] merge(int[][] intervals) {
        int n = intervals.length;
        Arrays.sort(intervals,
                (a, b) -> {
                    int ans;
                    if (a[0] != b[0]) {
                        ans = Integer.compare(a[0], b[0]);
                    }
                    else
                        ans = Integer.compare(a[1], b[1]);
                    return ans;
                }
        );

        List<int[]> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (ans.isEmpty() || intervals[i][0] > ans.getLast()[1]) {
                ans.add(new int[]{intervals[i][0], intervals[i][1]});
            }

            else
                ans.getLast()[1] = Math.max(ans.getLast()[1], intervals[i][1]);
        }

        return ans.toArray(new int[ans.size()][]);
    }
}
