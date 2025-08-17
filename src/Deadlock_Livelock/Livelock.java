package Deadlock_Livelock;

public class Livelock {
    static class Worker {
        private boolean active = true;

        public boolean isActive() {
            return active;
        }

        public void work(Worker other) {
            while (active) {
                if (other.isActive()) {
                    System.out.println(Thread.currentThread().getName() + " ждёт другого");
                    try { Thread.sleep(100); } catch (InterruptedException e) {}
                    continue;
                }
                System.out.println(Thread.currentThread().getName() + " работает");
                active = false;
            }
        }
    }

    public static void main(String[] args) {
        Worker w1 = new Worker();
        Worker w2 = new Worker();

        Thread t1 = new Thread(() -> w1.work(w2), "Поток 1");
        Thread t2 = new Thread(() -> w2.work(w1), "Поток 2");

        t1.start();
        t2.start();
    }
}
