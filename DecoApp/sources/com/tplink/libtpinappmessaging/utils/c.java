package com.tplink.libtpinappmessaging.utils;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import io.reactivex.h0;
import io.reactivex.schedulers.b;
import java.util.concurrent.Executor;

public class c implements Executor {

    /* renamed from: c  reason: collision with root package name */
    private static c f55637c;

    /* renamed from: a  reason: collision with root package name */
    private final h0 f55638a = b.b(this);

    /* renamed from: b  reason: collision with root package name */
    private final Handler f55639b = new Handler(Looper.getMainLooper());

    private c() {
    }

    public static synchronized h0 a() {
        h0 h0Var;
        synchronized (c.class) {
            if (f55637c == null) {
                f55637c = new c();
            }
            h0Var = f55637c.f55638a;
        }
        return h0Var;
    }

    public void execute(@NonNull Runnable runnable) {
        this.f55639b.post(runnable);
    }
}
