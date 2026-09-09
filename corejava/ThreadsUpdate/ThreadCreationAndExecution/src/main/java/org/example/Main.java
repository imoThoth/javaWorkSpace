package org.example;

import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        //TODO: Find out if you can run both myThread and customThread whule know
        Thread myThread = new CustomThread();
        //when you call run, thred will run synchronously
        myThread.run();

        CustomThread customThread = new CustomThread();
        //when you call start, thread will run asynchronously
        customThread.start();

        Runnable myRunnable = () -> {
            for(int i = 0; i < 6; i++ ){
                System.out.println("2");
                try{
                    TimeUnit.SECONDS.sleep(1);
                }catch (InterruptedException e){
                    e.printStackTrace();
                }
            }
        };

        //How i did it
        myRunnable.run();

        //How they've done it
        Thread theirThread = new Thread(myRunnable);
        theirThread.setName("TheirThread");
        theirThread.start();

        for(int i = 1; i < 6; i++){
            System.out.println("0");
            try{
                TimeUnit.SECONDS.sleep(1);
            }catch (InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}