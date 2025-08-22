package com.amazon.identity.auth.device.thread;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    private static int f17935a;

    /* renamed from: b  reason: collision with root package name */
    public static final Executor f17936b = Executors.newCachedThreadPool(new a());

    static class a implements ThreadFactory {
        a() {
        }

        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "AmazonAuthorzationLibrary#" + d.a());
        }
    }

    private d() {
    }

    static /* synthetic */ int a() {
        int i10 = f17935a + 1;
        f17935a = i10;
        return i10;
    }

    public static boolean b() {
        return Looper.getMainLooper() != null && Looper.getMainLooper() == Looper.myLooper();
    }

    public static void c(Runnable runnable) {
        if (!b()) {
            runnable.run();
        } else {
            e(runnable);
        }
    }

    public static void d(Runnable runnable) {
        new Handler(Looper.getMainLooper()).post(runnable);
    }

    public static void e(Runnable runnable) {
        f17936b.execute(runnable);
    }
}
