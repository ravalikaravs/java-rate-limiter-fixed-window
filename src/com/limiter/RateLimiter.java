package com.limiter;

public class RateLimiter {
    private int maxRequests;
    private long windowSize;
    private long windowStartTime;
    private int requestCount;

    public RateLimiter(int maxRequests, long windowSize){
        this.maxRequests = maxRequests;
        this.windowSize = windowSize;
        this.windowStartTime = System.currentTimeMillis();
        this.requestCount = 0;
    }

    public synchronized boolean allowRequests(){
        long currentTime = System.currentTimeMillis();
        if(currentTime-windowStartTime >=windowSize){
            windowStartTime = currentTime;
            requestCount = 0;
        }
        if(requestCount < maxRequests){
            requestCount++;
            return true;
        }
        else {
            return false;
        }
    }

}
