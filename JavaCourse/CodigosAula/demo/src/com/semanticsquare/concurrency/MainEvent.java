package com.semanticsquare.concurrency;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import static java.lang.Thread.sleep;

public class MainEvent {
    public static class Event {
        private String name;
        private AtomicInteger counter = new AtomicInteger(1);

        public Event(String name) {
            this.name = name;
        }

        public void attending (int guestCount){
            if(guestCount ==1){
                counter.incrementAndGet();
            }
            else {
                counter.addAndGet(guestCount);
            }
        }

        public void cancelling (int guestCount){
            if(guestCount ==1){
                counter.decrementAndGet();
            }
            else {
                boolean updated = false;
                while(!updated){
                    int currentCount = counter.get();
                    int newCount = currentCount - guestCount;
                    updated = counter.compareAndSet(currentCount, newCount);
                }
            }
        }

        public int getCounter(){
            return counter.get();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Event me = new Event("Boliche dos ingucia");

        Thread user1 = new Thread(new Runnable() {
            @Override
            public void run() {
                me.attending(4);
                System.out.println(Thread.currentThread().getName() + ": " + me.getCounter());
            }
        });
        Thread user2 = new Thread(new Runnable() {

            @Override
            public void run() {
                me.attending(3);
                System.out.println(Thread.currentThread().getName() + ": " + me.getCounter());
                me.cancelling(3);
                System.out.println(Thread.currentThread().getName() + ": " + me.getCounter());
            }
        });

        Thread user3 = new Thread(new Runnable() {

            @Override
            public void run() {
                me.attending(1);
                System.out.println(Thread.currentThread().getName() + ": " + me.getCounter());
            }
        });

        user1.setName("user1");
        user2.setName("user2");
        user3.setName("user3");

        user1.start();
        sleep(1);
        user2.start();
        sleep(2);
        user3.start();
        Thread.sleep(3);
        System.out.println("Total attending: " + me.getCounter());

    }
    private static void sleep(int millis) {
        try {
            TimeUnit.SECONDS.sleep(millis);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

}
