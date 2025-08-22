package com.tplink.tpm5.component.analysis.bean;

import androidx.annotation.NonNull;
import rd.b;

public class UserRateBean {
    private static final int MAX_SHOW_RATE_COUNT = 3;
    private static final int MIN_TIME_INTERVAL = 1209600;
    private int count;
    private boolean hasRated;
    private long timeStamp;

    public int getCount() {
        return this.count;
    }

    public long getTimeStamp() {
        return this.timeStamp;
    }

    public boolean isHasRated() {
        return this.hasRated;
    }

    public void setCount(int i10) {
        this.count = i10;
    }

    public void setHasRated(boolean z10) {
        this.hasRated = z10;
    }

    public void setTimeStamp(long j10) {
        this.timeStamp = j10;
    }

    public boolean shouldShowUserRateDialog() {
        return this.count < 3 && (System.currentTimeMillis() - this.timeStamp) / 1000 > 1209600;
    }

    @NonNull
    public String toString() {
        return b.a().z(this);
    }
}
