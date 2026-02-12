package Practice_Algo;

class kokoEatingBanana {
    static long totalHour(int[] arr, int speed) {
        long totalhr = 0;
        for (int i = 0; i < arr.length; i++) {
            totalhr += (arr[i] + speed - 1) / speed; // integer ceil
        }
        return totalhr;
    }

    public int minEatingSpeed(int[] piles, int h) {
        int low = 1;
        int high = 0;
        for (int pile : piles) {
            high = Math.max(high, pile);
        }

        int ans = high;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            long hour = totalHour(piles, mid);

            if (hour <= h) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        kokoEatingBanana s = new kokoEatingBanana();
        int[] piles = {805306368, 805306368, 805306368};
        int h = 1000000000;
        System.out.println(s.minEatingSpeed(piles, h)); // ✅ prints 3
    }
}
