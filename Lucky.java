import java.util.ArrayList;
import java.util.List;

public class Lucky {
    static class LuckyThread extends Thread {
        private final int from;
        private final int to;
        private final List<Integer> luckyNumbers = new ArrayList<>();

        LuckyThread(int from, int to) {
            this.from = from;
            this.to = to;
        }

        @Override
        public void run() {
            for (int number = from; number <= to; number++) {
                if (digitSum(number / 1000) == digitSum(number % 1000)) {
                    luckyNumbers.add(number);
                }
            }
        }

        private static int digitSum(int number) {
            return number / 100 + (number / 10) % 10 + number % 10;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        LuckyThread[] threads = {
            new LuckyThread(1, 333_333),
            new LuckyThread(333_334, 666_666),
            new LuckyThread(666_667, 999_999)
        };

        for (LuckyThread thread : threads) {
            thread.start();
        }

        for (LuckyThread thread : threads) {
            thread.join();
        }

        int count = 0;
        for (LuckyThread thread : threads) {
            for (int number : thread.luckyNumbers) {
                System.out.println(number);
            }
            count += thread.luckyNumbers.size();
        }

        System.out.println("Total: " + count);
    }
}
