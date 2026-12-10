package practice.others.thread.virtual;

/**
 * JDK 25 에서도 남는 고정을 본다: 클래스 초기화 (static 블록) 안에서 블로킹.
 * 캐리어를 1개로 줄이고, 가상 스레드 A 가 500ms 잠든 동안 가상 스레드 B 가 시작할 수 있는지 본다.
 *   sync   : A 가 synchronized 안에서 잠듦
 *   clinit : A 가 처음 쓰는 클래스의 static 블록 안에서 잠듦
 *
 * 실행 (practice 폴더에서):
 *   java -Djdk.virtualThreadScheduler.parallelism=1 -XX:StartFlightRecording:filename=pinned.jfr \
 *        src/main/java/practice/others/thread/virtual/StillPinnedDemo.java sync|clinit
 *   jfr print --events jdk.VirtualThreadPinned pinned.jfr
 */
public class StillPinnedDemo {

    static final long START = System.nanoTime();

    static class SlowInit {
        static {
            log("A: static 블록, 잠들기 전   " + Thread.currentThread());
            sleep(500);
            log("A: static 블록, 깨어난 뒤   " + Thread.currentThread());
        }

        static void touch() {
        }
    }

    public static void main(String[] args) throws Exception {
        String mode = args.length > 0 ? args[0] : "sync";

        Thread a = Thread.ofVirtual().start(() -> {
            if (mode.equals("clinit")) {
                SlowInit.touch();                  // 여기서 SlowInit 의 static 블록이 돈다
            } else {
                Object lock = new Object();
                synchronized (lock) {
                    log("A: synchronized, 잠들기 전  " + Thread.currentThread());
                    sleep(500);
                    log("A: synchronized, 깨어난 뒤  " + Thread.currentThread());
                }
            }
        });

        Thread.sleep(50);                           // A 가 먼저 캐리어에 올라가 잠들게 둔다
        Thread b = Thread.ofVirtual().start(() -> log("B: 시작                  " + Thread.currentThread()));

        a.join();
        b.join();
        System.out.printf("java %s, mode=%s%n", Runtime.version().feature(), mode);
    }

    static void log(String msg) {
        System.out.printf("%4dms %s%n", (System.nanoTime() - START) / 1_000_000, msg);
    }

    static void sleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
