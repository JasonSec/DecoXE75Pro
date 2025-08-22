package io.reactivex.android.schedulers;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Message;
import io.reactivex.disposables.c;
import io.reactivex.h0;
import java.util.concurrent.TimeUnit;

final class b extends h0 {

    /* renamed from: a  reason: collision with root package name */
    private final Handler f87929a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f87930b;

    private static final class a extends h0.c {

        /* renamed from: a  reason: collision with root package name */
        private final Handler f87931a;

        /* renamed from: b  reason: collision with root package name */
        private final boolean f87932b;

        /* renamed from: c  reason: collision with root package name */
        private volatile boolean f87933c;

        a(Handler handler, boolean z10) {
            this.f87931a = handler;
            this.f87932b = z10;
        }

        public void dispose() {
            this.f87933c = true;
            this.f87931a.removeCallbacksAndMessages(this);
        }

        public boolean isDisposed() {
            return this.f87933c;
        }

        @SuppressLint({"NewApi"})
        public io.reactivex.disposables.b schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
            if (runnable == null) {
                throw new NullPointerException("run == null");
            } else if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            } else if (this.f87933c) {
                return c.a();
            } else {
                C0544b bVar = new C0544b(this.f87931a, io.reactivex.plugins.a.b0(runnable));
                Message obtain = Message.obtain(this.f87931a, bVar);
                obtain.obj = this;
                if (this.f87932b) {
                    obtain.setAsynchronous(true);
                }
                this.f87931a.sendMessageDelayed(obtain, timeUnit.toMillis(j10));
                if (!this.f87933c) {
                    return bVar;
                }
                this.f87931a.removeCallbacks(bVar);
                return c.a();
            }
        }
    }

    /* renamed from: io.reactivex.android.schedulers.b$b  reason: collision with other inner class name */
    private static final class C0544b implements Runnable, io.reactivex.disposables.b {

        /* renamed from: a  reason: collision with root package name */
        private final Handler f87934a;

        /* renamed from: b  reason: collision with root package name */
        private final Runnable f87935b;

        /* renamed from: c  reason: collision with root package name */
        private volatile boolean f87936c;

        C0544b(Handler handler, Runnable runnable) {
            this.f87934a = handler;
            this.f87935b = runnable;
        }

        public void dispose() {
            this.f87934a.removeCallbacks(this);
            this.f87936c = true;
        }

        public boolean isDisposed() {
            return this.f87936c;
        }

        public void run() {
            try {
                this.f87935b.run();
            } catch (Throwable th2) {
                io.reactivex.plugins.a.Y(th2);
            }
        }
    }

    b(Handler handler, boolean z10) {
        this.f87929a = handler;
        this.f87930b = z10;
    }

    public h0.c createWorker() {
        return new a(this.f87929a, this.f87930b);
    }

    @SuppressLint({"NewApi"})
    public io.reactivex.disposables.b scheduleDirect(Runnable runnable, long j10, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        } else if (timeUnit != null) {
            C0544b bVar = new C0544b(this.f87929a, io.reactivex.plugins.a.b0(runnable));
            Message obtain = Message.obtain(this.f87929a, bVar);
            if (this.f87930b) {
                obtain.setAsynchronous(true);
            }
            this.f87929a.sendMessageDelayed(obtain, timeUnit.toMillis(j10));
            return bVar;
        } else {
            throw new NullPointerException("unit == null");
        }
    }
}
