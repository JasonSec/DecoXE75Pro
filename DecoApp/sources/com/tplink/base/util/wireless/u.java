package com.tplink.base.util.wireless;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;

public class u {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private static Handler f45881a;

    public static boolean a() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static void b(Runnable runnable) {
        synchronized (u.class) {
            if (f45881a == null) {
                f45881a = new Handler(Looper.getMainLooper());
            }
        }
        f45881a.post(runnable);
    }
}
