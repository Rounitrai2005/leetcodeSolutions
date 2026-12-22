class Solution {
    public int minSpeedOnTime(int[] dist, double hour) {

        if (hour <= dist.length - 1) {
            return -1;
        }
        int low = 1;
        int high = 10_000_000;
        int ans = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            double time = 0;
            for (int i = 0; i < dist.length; i++) {
                if (i == dist.length - 1) {
                    time += (double) dist[i] / mid;
                } else {
                    time += Math.ceil((double) dist[i] / mid);
                }
            }
            if (time <= hour) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid+1; 
            }
        }
        return ans;
    }
}