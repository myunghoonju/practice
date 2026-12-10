package practice.others.thread.virtual;

import java.time.Duration;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * 같은 작업을 플랫폼 스레드 풀과 가상 스레드로 돌려 걸린 시간과 실제로 쓴 OS 스레드 수를 본다.
 *
 * io  : 작업 1000개, 각자 100ms 잠듦 (외부 API·DB 응답을 기다리는 요청)
 * cpu : 작업 100개, 각자 같은 양의 계산 (기다림 없음)
 *
 * 실행 (JDK 25):
 *   java src/main/java/practice/others/thread/virtual/VirtualVsPlatformDemo.java io platform 10
 *   java src/main/java/practice/others/thread/virtual/VirtualVsPlatformDemo.java io platform 200
 *   java src/main/java/practice/others/thread/virtual/VirtualVsPlatformDemo.java io virtual
 *   java src/main/java/practice/others/thread/virtual/VirtualVsPlatformDemo.java cpu platform 10
 *   java src/main/java/practice/others/thread/virtual/VirtualVsPlatformDemo.java cpu virtual
 */
public class VirtualVsPlatformDemo {

    static final int IO_TASKS = 1000;
    static final Duration IO_WAIT = Duration.ofMillis(100);
    static final int CPU_TASKS = 100;
    static final long CPU_LOOPS = 50_000_000L;

    // 작업이 시작될 때 돌던 OS 스레드 이름을 모은다 (가상 스레드면 캐리어 이름)
    static final Set<String> osThreads = ConcurrentHashMap.newKeySet();

    public static void main(String[] args) throws Exception {
        String kind = args.length > 0 ? args[0] : "io";          // io | cpu
        String type = args.length > 1 ? args[1] : "virtual";     // platform | virtual
        int poolSize = args.length > 2 ? Integer.parseInt(args[2]) : 10;

        int tasks = kind.equals("io") ? IO_TASKS : CPU_TASKS;
        long start = System.nanoTime();

        try (ExecutorService executor = type.equals("platform")
                ? Executors.newFixedThreadPool(poolSize)          // OS 스레드 poolSize 개를 만들어 재사용
                : Executors.newVirtualThreadPerTaskExecutor()) {  // 작업마다 가상 스레드 하나
            for (int i = 0; i < tasks; i++) {
                executor.submit(() -> {
                    osThreads.add(osThreadName());
                    if (kind.equals("io")) waitIo();
                    else compute();
                });
            }
        }   // close() 가 모든 작업이 끝날 때까지 기다림

        long ms = (System.nanoTime() - start) / 1_000_000;
        System.out.printf("%s %s%s: tasks=%d, cores=%d -> %dms, 쓴 OS 스레드=%d%n",
                kind, type, type.equals("platform") ? "(" + poolSize + ")" : "",
                tasks, Runtime.getRuntime().availableProcessors(), ms, osThreads.size());
    }

    // 플랫폼 스레드: "pool-1-thread-3"
    // 가상 스레드: "VirtualThread[#25]/runnable@ForkJoinPool-1-worker-1" 에서 @ 뒤 캐리어 이름
    static String osThreadName() {
        Thread t = Thread.currentThread();
        if (!t.isVirtual()) return t.getName();
        String s = t.toString();
        return s.substring(s.indexOf('@') + 1);
    }

    static void waitIo() {
        try {
            Thread.sleep(IO_WAIT);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    static volatile double sink;   // 계산 결과를 써서 JIT 가 반복문을 지우지 못하게 함

    static void compute() {
        double x = 0;
        for (long i = 0; i < CPU_LOOPS; i++) {
            x += Math.sqrt(i);
        }
        sink = x;
    }
}
