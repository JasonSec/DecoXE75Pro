package androidx.loader.content;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.os.OperationCanceledException;
import androidx.core.util.h0;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

public abstract class a<D> extends c<D> {

    /* renamed from: p  reason: collision with root package name */
    static final String f12118p = "AsyncTaskLoader";

    /* renamed from: q  reason: collision with root package name */
    static final boolean f12119q = false;

    /* renamed from: j  reason: collision with root package name */
    private final Executor f12120j;

    /* renamed from: k  reason: collision with root package name */
    volatile a<D>.defpackage.a f12121k;

    /* renamed from: l  reason: collision with root package name */
    volatile a<D>.defpackage.a f12122l;

    /* renamed from: m  reason: collision with root package name */
    long f12123m;

    /* renamed from: n  reason: collision with root package name */
    long f12124n;

    /* renamed from: o  reason: collision with root package name */
    Handler f12125o;

    /* renamed from: androidx.loader.content.a$a  reason: collision with other inner class name */
    final class C0108a extends ModernAsyncTask<Void, Void, D> implements Runnable {

        /* renamed from: q  reason: collision with root package name */
        private final CountDownLatch f12126q = new CountDownLatch(1);

        /* renamed from: r  reason: collision with root package name */
        boolean f12127r;

        C0108a() {
        }

        /* access modifiers changed from: protected */
        public void n(D d10) {
            try {
                a.this.E(this, d10);
            } finally {
                this.f12126q.countDown();
            }
        }

        /* access modifiers changed from: protected */
        public void o(D d10) {
            try {
                a.this.F(this, d10);
            } finally {
                this.f12126q.countDown();
            }
        }

        public void run() {
            this.f12127r = false;
            a.this.G();
        }

        /* access modifiers changed from: protected */
        /* renamed from: v */
        public D c(Void... voidArr) {
            try {
                return a.this.K();
            } catch (OperationCanceledException e10) {
                if (l()) {
                    return null;
                }
                throw e10;
            }
        }

        public void w() {
            try {
                this.f12126q.await();
            } catch (InterruptedException unused) {
            }
        }
    }

    public a(@NonNull Context context) {
        this(context, ModernAsyncTask.f12101l);
    }

    private a(@NonNull Context context, @NonNull Executor executor) {
        super(context);
        this.f12124n = -10000;
        this.f12120j = executor;
    }

    public void D() {
    }

    /* access modifiers changed from: package-private */
    public void E(a<D>.defpackage.a aVar, D d10) {
        J(d10);
        if (this.f12122l == aVar) {
            x();
            this.f12124n = SystemClock.uptimeMillis();
            this.f12122l = null;
            e();
            G();
        }
    }

    /* access modifiers changed from: package-private */
    public void F(a<D>.defpackage.a aVar, D d10) {
        if (this.f12121k != aVar) {
            E(aVar, d10);
        } else if (k()) {
            J(d10);
        } else {
            c();
            this.f12124n = SystemClock.uptimeMillis();
            this.f12121k = null;
            f(d10);
        }
    }

    /* access modifiers changed from: package-private */
    public void G() {
        if (this.f12122l == null && this.f12121k != null) {
            if (this.f12121k.f12127r) {
                this.f12121k.f12127r = false;
                this.f12125o.removeCallbacks(this.f12121k);
            }
            if (this.f12123m <= 0 || SystemClock.uptimeMillis() >= this.f12124n + this.f12123m) {
                this.f12121k.f(this.f12120j, (Params[]) null);
                return;
            }
            this.f12121k.f12127r = true;
            this.f12125o.postAtTime(this.f12121k, this.f12124n + this.f12123m);
        }
    }

    public boolean H() {
        return this.f12122l != null;
    }

    @Nullable
    public abstract D I();

    public void J(@Nullable D d10) {
    }

    /* access modifiers changed from: protected */
    @Nullable
    public D K() {
        return I();
    }

    public void L(long j10) {
        this.f12123m = j10;
        if (j10 != 0) {
            this.f12125o = new Handler();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void M() {
        a<D>.defpackage.a aVar = this.f12121k;
        if (aVar != null) {
            aVar.w();
        }
    }

    @Deprecated
    public void g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.g(str, fileDescriptor, printWriter, strArr);
        if (this.f12121k != null) {
            printWriter.print(str);
            printWriter.print("mTask=");
            printWriter.print(this.f12121k);
            printWriter.print(" waiting=");
            printWriter.println(this.f12121k.f12127r);
        }
        if (this.f12122l != null) {
            printWriter.print(str);
            printWriter.print("mCancellingTask=");
            printWriter.print(this.f12122l);
            printWriter.print(" waiting=");
            printWriter.println(this.f12122l.f12127r);
        }
        if (this.f12123m != 0) {
            printWriter.print(str);
            printWriter.print("mUpdateThrottle=");
            h0.c(this.f12123m, printWriter);
            printWriter.print(" mLastLoadCompleteTime=");
            h0.b(this.f12124n, SystemClock.uptimeMillis(), printWriter);
            printWriter.println();
        }
    }

    /* access modifiers changed from: protected */
    public boolean o() {
        if (this.f12121k == null) {
            return false;
        }
        if (!this.f12141e) {
            this.f12144h = true;
        }
        if (this.f12122l != null) {
            if (this.f12121k.f12127r) {
                this.f12121k.f12127r = false;
                this.f12125o.removeCallbacks(this.f12121k);
            }
            this.f12121k = null;
            return false;
        } else if (this.f12121k.f12127r) {
            this.f12121k.f12127r = false;
            this.f12125o.removeCallbacks(this.f12121k);
            this.f12121k = null;
            return false;
        } else {
            boolean b10 = this.f12121k.b(false);
            if (b10) {
                this.f12122l = this.f12121k;
                D();
            }
            this.f12121k = null;
            return b10;
        }
    }

    /* access modifiers changed from: protected */
    public void q() {
        super.q();
        b();
        this.f12121k = new C0108a();
        G();
    }
}
