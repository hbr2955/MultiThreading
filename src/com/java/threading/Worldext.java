package com.java.threading;

public class Worldext extends Thread{

    @Override
    public void run() {
        for(; ;){
            System.out.println("World");
        }

    }
}
