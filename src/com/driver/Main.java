package com.driver;

import com.limiter.RateLimiter;

public class Main {
    public static void main(String[] args) {
        RateLimiter rateLimiter = new RateLimiter(3,5000);
        Thread[] threads = {
                new Thread(),
                new Thread(),
                new Thread(),
                new Thread(),
                new Thread(),
                new Thread(),
                new Thread(),
                new Thread(),
                new Thread(),
                new Thread(),
                new Thread()
        };
        for(Thread thread: threads){
            boolean isAllowed = rateLimiter.allowRequests();
            if(isAllowed){
                System.out.println(thread.getName()+" request is accepted");
            }
            else{
                System.out.println(thread.getName()+" request is rejected");
            }
        }
    }
}
