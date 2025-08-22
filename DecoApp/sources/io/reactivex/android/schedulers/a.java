package io.reactivex.android.schedulers;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import io.reactivex.h0;
import java.util.concurrent.Callable;

public final class a {

    /* renamed from: a  reason: collision with root package name */
    private static final h0 f87927a = io.reactivex.android.plugins.a.f(new C0543a());

    /* renamed from: io.reactivex.android.schedulers.a$a  reason: collision with other inner class name */
    static class C0543a implements Callable<h0> {
        C0543a() {
        }

        /* renamed from: a */
        public h0 call() throws Exception {
            return b.f87928a;
        }
    }

    private static final class b {

        /* renamed from: a  reason: collision with root package name */
        static final h0 f87928a = new b(new Handler(Looper.getMainLooper()), false);

        private b() {
        }
    }

    private a() {
        throw new AssertionError("No instances.");
    }

    public static h0 a(Looper looper) {
        return b(looper, false);
    }

    @SuppressLint({"NewApi"})
    public static h0 b(Looper looper, boolean z10) {
        if (looper != null) {
            return new b(new Handler(looper), z10);
        }
        throw new NullPointerException("looper == null");
    }

    public static h0 c() {
        return io.reactivex.android.plugins.a.g(f87927a);
    }
}
