package org.example;

public class Main {
    public static void main(String[] args) {

        var currentThread = Thread.currentThread();
        System.out.println("Printing Thread Object: " + currentThread);
        System.out.println("Printing Thread Name: " + currentThread.getName());

        printThreadState(currentThread);

        currentThread.setName("ErraticMover");
        currentThread.setPriority(10);
        printThreadState(currentThread);

    }

    /**
     * Takes a thread as a parameter
     * and prints the state/globalVariables of thread
     *
     * @param thread
     */
    public static void printThreadState(Thread thread){
        System.out.println("--------------------------------");
        System.out.println("Thread ID: " + thread.getId());
        System.out.println("Thread Name: " + thread.getName());
        System.out.println("Thread Priority: " + thread.getPriority());
        System.out.println("Thread State: " + thread.getState());
        System.out.println("Thread Group: " + thread.getThreadGroup());
        System.out.println("Thread isAlive: " + thread.isAlive());
        System.out.println("--------------------------------");
    }
}