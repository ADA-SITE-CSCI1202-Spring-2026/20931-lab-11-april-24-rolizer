public class DynamicScalingLab {
    private static final int TOTAL_WORK = 10_000_000;

    static class MathTask implements Runnable{
    private final int start;
    private final int end;

    public MathTask(int start, int end){
        this.start = start;
        this.end = end;
    }

    @Override
    public void run(){
        long sum = 0;
        for(int i = start; i<end; i++){
            for(int j = 0; j<10; j++){
                sum+=(long) i*i + i*j;
            }
        }
        System.out.println(Thread.currentThread().getName() + " done: " + sum);
    }

}


    public static void main(String[] args) throws InterruptedException{
        int coreCount = Runtime.getRuntime().availableProcessors();
        System.out.println("System Hardware Detected: " + coreCount + " logical processors.");
        System.out.println("\n--- Starting Single-Threaded (Slow) Baseline---");
        long singleStart = System.currentTimeMillis();
        runSingleThreaded(1);
        long singleEnd = System.currentTimeMillis();
        System.out.println("Single-threaded time: " + (singleEnd - singleStart)+ " ms");

        long start2 = System.currentTimeMillis();
        runSingleThreaded(coreCount);
        long end2 = System.currentTimeMillis();

        System.out.println(coreCount + " threads time: " + (end2 - start2));
       



    }

    public static void runSingleThreaded(int numThreads) throws InterruptedException {
        Thread[] threads = new Thread[numThreads];
        int chunk = TOTAL_WORK / numThreads;
        for (int i = 0; i < numThreads; i++) {
            int start = i * chunk;
            int end = (i == numThreads - 1) ? TOTAL_WORK : start + chunk;

            threads[i] = new Thread(new MathTask(start, end));
            threads[i].start();
        }
        for (Thread t : threads) {
            t.join();
        }
    }
}
