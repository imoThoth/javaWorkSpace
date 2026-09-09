package org.example;

public class CustomThread extends Thread {
    @Override
    public void run() {
        for(int i = 0; i < 5; i++){
            System.out.println("1: " + Thread.currentThread().getName());
            try{
                Thread.sleep(500); //1 second delay
            }catch (InterruptedException e){
                e.printStackTrace();
            }
        }

    }
}
