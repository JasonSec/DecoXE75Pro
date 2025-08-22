package com.bumptech.glide.util;

import android.annotation.TargetApi;
import android.os.SystemClock;

public final class i {

    /* renamed from: a  reason: collision with root package name */
    private static final double f19834a = (1.0d / Math.pow(10.0d, 6.0d));

    private i() {
    }

    public static double a(long j10) {
        return ((double) (b() - j10)) * f19834a;
    }

    @TargetApi(17)
    public static long b() {
        return SystemClock.elapsedRealtimeNanos();
    }
}
