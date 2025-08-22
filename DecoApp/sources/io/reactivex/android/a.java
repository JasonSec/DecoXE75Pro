package io.reactivex.android;

import android.os.Looper;
import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class a implements b {

    /* renamed from: a  reason: collision with root package name */
    private final AtomicBoolean f87923a = new AtomicBoolean();

    /* renamed from: io.reactivex.android.a$a  reason: collision with other inner class name */
    class C0542a implements Runnable {
        C0542a() {
        }

        public void run() {
            a.this.a();
        }
    }

    public static void b() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("Expected to be called on the main thread but was " + Thread.currentThread().getName());
        }
    }

    /* access modifiers changed from: protected */
    public abstract void a();

    public final void dispose() {
        if (!this.f87923a.compareAndSet(false, true)) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            a();
        } else {
            io.reactivex.android.schedulers.a.c().scheduleDirect(new C0542a());
        }
    }

    public final boolean isDisposed() {
        return this.f87923a.get();
    }
}
