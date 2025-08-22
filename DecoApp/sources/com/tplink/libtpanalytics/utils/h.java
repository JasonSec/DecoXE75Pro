package com.tplink.libtpanalytics.utils;

public class h {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f55323a = false;

    public static boolean a() {
        if (!f55323a) {
            return true;
        }
        Runtime runtime = Runtime.getRuntime();
        long maxMemory = runtime.maxMemory();
        long j10 = runtime.totalMemory();
        float f10 = ((float) j10) / ((float) maxMemory);
        k.a("maxMemory:" + maxMemory + " totalMemory:" + j10 + " usedMemory:" + (j10 - runtime.freeMemory()) + " proportion:" + f10);
        return ((double) f10) < 0.8d;
    }
}
