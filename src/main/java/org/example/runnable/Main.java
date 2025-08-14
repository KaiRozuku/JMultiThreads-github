package org.example.runnable;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

//
//public class Main {
//    public static void main(String[] args){
//        new Thread(() -> {
//            for(int i = 0; i <= 20; i +=2)
//                    System.out.println("parne " + i);
//            }).start();
//
//        new Thread(()-> {
//            for (int i = 1; i <= 19; i += 2)
//                System.out.println("neparne " + i);
//        }).start();
//    }
//}
//public class Main {
//    public static AtomicInteger atomicInteger = new AtomicInteger(0);
//
//    public static void main(String[] args) {
//        for (int i = 0; i < 100; i++) {
//            new Thread(() -> System.out.println(atomicInteger.getAndIncrement())).start();
//        }
//    }
//}
//
//}public class Main {
//    public static int a = 0;
//    public static void main(String[] args) {
//        for (int i = 0; i < 100; i++) {
//            new Thread(Main::incr).start();
//        }
//    }
//    public static synchronized void incr(){
//        System.out.println(a++);
//    }
//}
//public class Main {
//    public static void main(String[] args){
//        new Thread(() -> {
//            while (true) {
//                try {
//                    System.out.println("Hello world");
//                    Thread.sleep(TimeUnit.SECONDS.toMillis(2));
//                } catch (InterruptedException e) {
//                    throw new RuntimeException(e);
//                }
//            }
//        }).start();
//    }
//}
//public class Main {
//    public static void main(String[] args) throws InterruptedException {
//        Thread thread1 = new Thread(Main::exec, "th1");
//        Thread thread2 = new Thread(Main::exec, "th2");
//        Thread thread3 = new Thread(Main::exec, "th3");
//
//        thread1.start();
//        thread2.start();
//        thread3.start();
//
//        thread1.join();
//        thread2.join();
//        thread3.join();
//    }
//    public static void exec() {
//        try {
//            System.out.print(Thread.currentThread().getName() + ": ");
//            for (int i = 0; i < 5; i++) {
//                System.out.print("#");
//                Thread.sleep(TimeUnit.MILLISECONDS.toMillis(400));
//            }
//            System.out.println();
//        }catch (InterruptedException e){
//            throw new RuntimeException(e);
//        }
//    }
//}

//public class Main {
//    private static int []arr = new int[1000];
//    public static Random random = new Random();
//
//    public static void main(String[] args) throws ExecutionException, InterruptedException {
//        arr = Arrays.stream(arr).map(_ -> random.nextInt(1, 100)).toArray();
//        ExecutorService executorService = Executors.newFixedThreadPool(4);
//        List<Future<Integer>> futures = new ArrayList<>();
//        int parts = arr.length / 4;
//        for (int i = 0; i < 4; i++){
//
//            final int start = i * parts;
//            final int end = (i == 3) ? arr.length : (i + 1) * parts;
//            Callable<Integer> callable = () -> {
//                AtomicInteger count = new AtomicInteger(0);
//                for(int j = start; j<end; j++){
//                    count.addAndGet(arr[j]);
//                }
//                return count.get();
//            };
//            futures.add(executorService.submit(callable));
//        }
//
//        int sum1 = futures.stream()
//                .mapToInt(future -> {
//                    try {
//                        return future.get();
//                    } catch (InterruptedException | ExecutionException e) {
//                        throw new RuntimeException(e);
//                    }
//                })
//                .sum();
//        System.out.println(sum1);
//        executorService.close();
//    }
//}
//public class Main {
//    public static void main(String[] args) throws InterruptedException {
//        Thread[] threads = IntStream.range(0, 5)
//                .mapToObj(_ -> new Thread(Main::doSmth))
//                .toArray(Thread[]::new);
//        Arrays.stream(threads).forEach(Thread::start);
//    }
//    public static void doSmth(){
//        try {
//            System.out.println("randint=" + ThreadLocalRandom.current().nextInt(1, 20));
//            Thread.sleep(TimeUnit.SECONDS.toMillis(ThreadLocalRandom.current().nextInt(2,5)));
//        }catch (InterruptedException e){
//            throw new RuntimeException(e);
//        }
//    }
//}
//public class Main {
//    public static void main(String[] args) {
//        new Thread(new OnlyOneRunnable()).start();
//        new Thread(new OnlyOneRunnable()).start();
//        new Thread(new OnlyOneRunnable()).start();
//    }
//}
//class OnlyOneRunnable implements Runnable {
//    private static AtomicBoolean wasStarted = new AtomicBoolean(false);
//
//    @Override
//    public void run() {
//        if (!wasStarted.compareAndSet(false, true)) {
//            throw new RuntimeException("Runnable вже був виконаний раніше");
//        }
//        System.out.println("start prog");
//        // Логіка, яка виконується один раз
//    }
//}
//public class Main {
//    @lombok.SneakyThrows
//    public static void main(String[] args) throws ExecutionException, InterruptedException {
////        FutureTask<Long> futureTask = new FutureTask<>(() -> factorial(5));
////
////        new Thread(futureTask).start();
////        System.out.println(futureTask.get());
//        List<Thread> threads = IntStream.rangeClosed(1, 3)
//                .mapToObj(i -> new Thread(Main::factorial, "th" + i))
//                .peek(Thread::start)
//                .toList();
//
//        threads.stream().forEach(Thread::join);
//    }
//    public static long factorial(int n) {
//        long res = 1;
//        for (int i = 2; i <= n; i++) {
//            res *= i;
//        }
//        return res;
//    }
//}
/*
Створіть Callable, який приймає масив чисел і множить кожен
елемент на заданий множник. Розбивайте масив на частини, кожну з
яких обробляє окремий потік, використовуючи Future, щоб зібрати
результати в один масив.
Діапазон [-100; 100] – цілі числа, множник задає користувач.
Використати CopyOnWriteArrayList.
 */

import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

//        int[] arr = IntStream.range(0, 1000)
//                .map((ignored) -> ThreadLocalRandom.current().nextInt(-100, 100))
//                .toArray();
//
//        List<Future<Integer>> futures = new CopyOnWriteArrayList<>();
//        int parts = 4; // Кількість потоків
//        ExecutorService executorService = Executors.newFixedThreadPool(parts);
//
//        int blockSize = arr.length / parts;
//
//        for (int i = 0; i < parts; i++) {
//            final int start = i * blockSize;
//            final int end = (i == parts - 1) ? arr.length : (i + 1) * blockSize;
//
//            futures.add(executorService.submit(() -> {
//                AtomicInteger sum = new AtomicInteger(0);
//                for (int j = start; j < end; j++)
//                    sum.addAndGet(arr[j] + 5);
//                return sum.get();
//            }));
//        }
//
//        int totalSum = futures.stream().mapToInt(f -> {
//            try {
//                return f.get();
//            } catch (Exception e) {
//                throw new RuntimeException(e);
//            }
//        }).sum();
//
//        System.out.println("Total sum: " + totalSum);
//        executorService.shutdown();
//    }

//public class Main {
//    public static void main(String[] args){
//        long start = System.currentTimeMillis();
//
//        CompletableFuture<Void> task1 = CompletableFuture.runAsync(() -> doWork("Task 1"));
//        CompletableFuture<Void> task2 = CompletableFuture.runAsync(() -> doWork("Task 2"));
//        CompletableFuture<Void> task3 = CompletableFuture.runAsync(() -> doWork("Task 3"));
//
//        // Очікуємо завершення всіх трьох задач
//        CompletableFuture.allOf(task1, task2, task3).join();
//
//        long end = System.currentTimeMillis();
//        System.out.println("Async total time: " + (end - start) + " ms");
//    }
//
//    static void doWork(String taskName) {
//        try {
//            System.out.println(taskName + " started (Thread: " + Thread.currentThread().getName() + ")");
//            Thread.sleep(2000); // імітація важкої задачі
//            System.out.println(taskName + " finished (Thread: " + Thread.currentThread().getName() + ")");
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        }
//    }
//}
//public class Main {
//    public static void main(String[] args) {
//        C c = new C();
//        C c2 = new C();
//        C c3 = new C();
//        C c4 = new C();
//        System.out.println(C.count);
//    }
//}
//class C{
//    public static int count = 0;
//    public C(){
//        count++;
//    }
//}
public class Main {
    public static void main(String[] args) {
        int [] arr = {32, 32, 5, 3};
        System.out.println(Arrays.toString(arr));
    }
}