package com.xuehai.message.utils;

public class RetryRule {
    private long maxTime;
    private long retryTime;

    public RetryRule(long j) {
        this(0L, j);
    }

    public RetryRule(long j, long j2) {
        j2 = j2 < 0 ? 0L : j2;
        this.retryTime = j < 0 ? 0L : j;
        this.maxTime = j2;
    }

    public long getRetryTime() {
        return this.retryTime;
    }

    public void reset() {
        this.retryTime = 0L;
    }

    public long retryDelay(long j) {
        long j2 = this.retryTime;
        long j3 = this.maxTime;
        if (j2 >= j3) {
            this.retryTime = j3;
        } else {
            this.retryTime = j2 + j;
        }
        return this.retryTime;
    }
}
