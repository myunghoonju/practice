package practice.others.thread.virtual;

import java.time.Duration;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantLock;

/**
 * 가상 스레드 100개가 각자 자기 락을 잡고 100ms 잠든다 (락 경합 없음, 고정만 본다).
 * 같은 파일을 JDK 21 과 JDK 25 로 돌려 걸린 시간을 비교한다.
 *
 * 실행: java src/main/java/practice/others/thread/virtual/PinningDemo.java sync|lock
 */
public class PinningDemo {

    static final int TASKS = 100;
    static final Duration SLEEP = Duration.ofMillis(100);

    public static void main(String[] args) throws Exception {
        String mode = args.length > 0 ? args[0] : "sync";
        long start = System.nanoTime();

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < TASKS; i++) {
                final int id = i;
                executor.submit(() -> {
                    if (mode.equals("sync")) {
                        Object lock = new Object();
                        if (id == 0) System.out.println("들어가기 전 holdsLock=" + Thread.holdsLock(lock));
                        synchronized (lock) {      // 여기서 모니터를 쥠
                            if (id == 0) System.out.println("잠들기 전 holdsLock=" + Thread.holdsLock(lock) + "  " + Thread.currentThread());
                            sleep();               // 모니터를 쥔 채로 블로킹
                            if (id == 0) System.out.println("깨어난 뒤 holdsLock=" + Thread.holdsLock(lock) + "  " + Thread.currentThread());
                        }                          // 여기서 모니터를 놓음
                        if (id == 0) System.out.println("나온 뒤   holdsLock=" + Thread.holdsLock(lock));
                    } else {
                        ReentrantLock lock = new ReentrantLock();
                        lock.lock();
                        try {
                            sleep();
                        } finally {
                            lock.unlock();
                        }
                    }
                });
            }
        }

        long ms = (System.nanoTime() - start) / 1_000_000;
        System.out.printf("java %s, mode=%s, cores=%d, tasks=%d x %dms -> %dms%n",
                Runtime.version().feature(), mode, Runtime.getRuntime().availableProcessors(),
                TASKS, SLEEP.toMillis(), ms);
    }

    static void sleep() {
        try {
            Thread.sleep(SLEEP);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
