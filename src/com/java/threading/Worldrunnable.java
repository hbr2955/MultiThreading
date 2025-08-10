package com.java.threading;

public class Worldrunnable  implements Runnable{

    @Override
    public void run() {
        for (; ;){
            System.out.println("runnable");
        }
    }
}
