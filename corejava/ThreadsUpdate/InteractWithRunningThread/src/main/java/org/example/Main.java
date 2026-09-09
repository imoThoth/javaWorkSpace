package org.example;

import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {

        System.out.println("Hello world!, Running on main thread");

        try{
            Thread.currentThread().setName("Runnable");
            String threadName =  Thread.currentThread().getName();
            Thread.sleep(1000);
            System.out.println(threadName + " woke up after 1 second");
        }catch (InterruptedException e){
            e.printStackTrace();
        }


        Thread thread = new Thread( () -> {
            String threadName = Thread.currentThread().getName();
            System.out.println( threadName + " will take 10 dots to complete");
            for(int i = 0; i < 10; i++){
                System.out.print(".");
                try {
                    TimeUnit.SECONDS.sleep(1);
                    System.out.println(threadName +  " in A. State = " + Thread.currentThread().getState());
                } catch (InterruptedException e) {
                    System.out.println(threadName + " in A1. State = " + Thread.currentThread().getState());
                    //When throwing, better to reassert, and let thread throw interrupt on itself to make sure
                    Thread.currentThread().interrupt();
                    return;
                }
            }
            System.out.println(threadName + ": Finished Task, Dissipating");
        });

        Thread metaThread = new Thread( () -> {
            String threadName = Thread.currentThread().getName();
            try{
                for(int i = 0; i < 3; i++){
                    Thread.sleep(250);
                    System.out.println(threadName + ", Installation Step " + (i + 1) + "is completed");
                }
            }catch (InterruptedException e){
                e.printStackTrace();
            }

        }, "MetaThread");

        Thread threadMonitor = new Thread(() -> {

            long now = System.currentTimeMillis();
            while (thread.isAlive()){

                try{
                    Thread.sleep(1000);
                    if(System.currentTimeMillis() - now > 2000){
                        thread.interrupt();
                    }
                }catch (InterruptedException e){
                    e.printStackTrace();
                }
            }
        });

        thread.start(); threadMonitor.start();
        System.out.println("\n" + thread.getName() + " is waiting to start");

        //main thread waits, until this thread completes
        thread.join();

        if(!thread.isInterrupted()){
            metaThread.start();
        }else{
            System.out.println("Previous Thread Failed. " + metaThread.getName() + " Cannot Start Execution");
        }

//        Runnable myRunnable = () -> {
//            Thread.currentThread().setName("Runnable");
//            String threadName =  Thread.currentThread().getName();
//            try{
//                System.out.println(threadName + ": Hello from Runnable lambda expression");
//                TimeUnit.SECONDS.sleep(1);
//                System.out.println("Woke up after Sleeping for 1 second");
//            }catch (InterruptedException e){
//                e.printStackTrace();
//            }
//            System.out.println(threadName + ": Finished Task, Dissipating");
//        };
        //        Thread threadStarter = new Thread(myRunnable); threadStarter.start();
    }
}