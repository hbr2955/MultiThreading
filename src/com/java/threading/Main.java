package com.java.threading;

public class Main {
    public static void main(String[] args) {

        /*By extending Thread*/
//        com.java.threading.Worldext t1 = new com.java.threading.Worldext();
//        t1.start();


        /*By implementing Runnable Thread*/
        Worldrunnable wr =new Worldrunnable();
        Thread t2 =new Thread(wr);
        t2.start();
        for (; ;) {
            System.out.println("Hello");
            System.out.println(Thread.currentThread().getName());
        }

    }
}