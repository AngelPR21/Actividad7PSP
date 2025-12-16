import java.util.Random;

public class Main {

    public static int[] buffer = new int[4];
    public static int count = 0, in = 0, out = 0;

    static Random random = new Random();

    static class Productor extends Thread {
        public void run() {
            try {
                for (int i = 1; i <= 30; i++) {

                    Thread.sleep(random.nextInt(2000));

                    synchronized (buffer) {
                        while (count == buffer.length) {
                            System.out.println("Buffer lleno. Productor espera...");
                            buffer.wait();
                        }

                        buffer[in] = i;
                        in++;
                        if (in == buffer.length) {
                            in = 0;
                        }
                        count++;

                        System.out.println("Producido: " + i);
                        buffer.notify();
                    }
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    static class Consumidor extends Thread {
        public void run() {
            try {
                for (int i = 1; i <= 30; i++) {

                    synchronized (buffer) {
                        while (count == 0) {
                            System.out.println("Buffer vacío. Consumidor espera...");
                            buffer.wait();
                        }

                        int dato = buffer[out];
                        out++;
                        if (out == buffer.length) {
                            out = 0;
                        }

                        count--;

                        buffer.notify();

                        Thread.sleep(random.nextInt(2000));
                        System.out.println("Consumido: " + dato);
                    }
                }
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        new Productor().start();
        new Consumidor().start();
    }
}
