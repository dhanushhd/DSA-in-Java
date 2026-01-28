package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.concurrent.*;

public class Multithread {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
//        myThread thread = new myThread();
//        //declaring the thread
//        Thread t1 = new Thread(thread);
//        t1.start();

        ExecutorService executer = Executors.newFixedThreadPool(2);
        Future<String> val = executer.submit(new myThread2());
        System.out.println(val.get());
    }
}

class myThread implements Runnable {
    @Override
    public void run() {
        System.out.println("Hello World! from Thread" + Thread.currentThread().getId());
    }
}

class myThread2 implements Callable<String> {

    @Override
    public String call() throws Exception {
        return "Hello World2! from Thread" + Thread.currentThread().getId();
    }
}
