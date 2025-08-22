package androidx.core.provider;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import androidx.annotation.GuardedBy;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

@Deprecated
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class i {

    /* renamed from: i  reason: collision with root package name */
    private static final int f9269i = 1;

    /* renamed from: j  reason: collision with root package name */
    private static final int f9270j = 0;

    /* renamed from: a  reason: collision with root package name */
    private final Object f9271a = new Object();
    @GuardedBy("mLock")

    /* renamed from: b  reason: collision with root package name */
    private HandlerThread f9272b;
    @GuardedBy("mLock")

    /* renamed from: c  reason: collision with root package name */
    private Handler f9273c;
    @GuardedBy("mLock")

    /* renamed from: d  reason: collision with root package name */
    private int f9274d;

    /* renamed from: e  reason: collision with root package name */
    private Handler.Callback f9275e = new a();

    /* renamed from: f  reason: collision with root package name */
    private final int f9276f;

    /* renamed from: g  reason: collision with root package name */
    private final int f9277g;

    /* renamed from: h  reason: collision with root package name */
    private final String f9278h;

    class a implements Handler.Callback {
        a() {
        }

        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                i.this.c();
                return true;
            } else if (i10 != 1) {
                return true;
            } else {
                i.this.d((Runnable) message.obj);
                return true;
            }
        }
    }

    class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Callable f9280a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Handler f9281b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ d f9282c;

        class a implements Runnable {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ Object f9284a;

            a(Object obj) {
                this.f9284a = obj;
            }

            public void run() {
                b.this.f9282c.a(this.f9284a);
            }
        }

        b(Callable callable, Handler handler, d dVar) {
            this.f9280a = callable;
            this.f9281b = handler;
            this.f9282c = dVar;
        }

        public void run() {
            Object obj;
            try {
                obj = this.f9280a.call();
            } catch (Exception unused) {
                obj = null;
            }
            this.f9281b.post(new a(obj));
        }
    }

    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ AtomicReference f9286a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Callable f9287b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ ReentrantLock f9288c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ AtomicBoolean f9289d;

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ Condition f9290e;

        c(AtomicReference atomicReference, Callable callable, ReentrantLock reentrantLock, AtomicBoolean atomicBoolean, Condition condition) {
            this.f9286a = atomicReference;
            this.f9287b = callable;
            this.f9288c = reentrantLock;
            this.f9289d = atomicBoolean;
            this.f9290e = condition;
        }

        public void run() {
            try {
                this.f9286a.set(this.f9287b.call());
            } catch (Exception unused) {
            }
            this.f9288c.lock();
            try {
                this.f9289d.set(false);
                this.f9290e.signal();
            } finally {
                this.f9288c.unlock();
            }
        }
    }

    public interface d<T> {
        void a(T t10);
    }

    public i(String str, int i10, int i11) {
        this.f9278h = str;
        this.f9277g = i10;
        this.f9276f = i11;
        this.f9274d = 0;
    }

    private void e(Runnable runnable) {
        synchronized (this.f9271a) {
            if (this.f9272b == null) {
                HandlerThread handlerThread = new HandlerThread(this.f9278h, this.f9277g);
                this.f9272b = handlerThread;
                handlerThread.start();
                this.f9273c = new Handler(this.f9272b.getLooper(), this.f9275e);
                this.f9274d++;
            }
            this.f9273c.removeMessages(0);
            Handler handler = this.f9273c;
            handler.sendMessage(handler.obtainMessage(1, runnable));
        }
    }

    @VisibleForTesting
    public int a() {
        int i10;
        synchronized (this.f9271a) {
            i10 = this.f9274d;
        }
        return i10;
    }

    @VisibleForTesting
    public boolean b() {
        boolean z10;
        synchronized (this.f9271a) {
            z10 = this.f9272b != null;
        }
        return z10;
    }

    /* access modifiers changed from: package-private */
    public void c() {
        synchronized (this.f9271a) {
            if (!this.f9273c.hasMessages(1)) {
                this.f9272b.quit();
                this.f9272b = null;
                this.f9273c = null;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void d(Runnable runnable) {
        runnable.run();
        synchronized (this.f9271a) {
            this.f9273c.removeMessages(0);
            Handler handler = this.f9273c;
            handler.sendMessageDelayed(handler.obtainMessage(0), (long) this.f9276f);
        }
    }

    public <T> void f(Callable<T> callable, d<T> dVar) {
        e(new b(callable, b.a(), dVar));
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:9|10|11|12|(4:25|14|15|16)(1:17)) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003f */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0045 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <T> T g(java.util.concurrent.Callable<T> r13, int r14) throws java.lang.InterruptedException {
        /*
            r12 = this;
            java.util.concurrent.locks.ReentrantLock r7 = new java.util.concurrent.locks.ReentrantLock
            r7.<init>()
            java.util.concurrent.locks.Condition r8 = r7.newCondition()
            java.util.concurrent.atomic.AtomicReference r9 = new java.util.concurrent.atomic.AtomicReference
            r9.<init>()
            java.util.concurrent.atomic.AtomicBoolean r10 = new java.util.concurrent.atomic.AtomicBoolean
            r0 = 1
            r10.<init>(r0)
            androidx.core.provider.i$c r11 = new androidx.core.provider.i$c
            r0 = r11
            r1 = r12
            r2 = r9
            r3 = r13
            r4 = r7
            r5 = r10
            r6 = r8
            r0.<init>(r2, r3, r4, r5, r6)
            r12.e(r11)
            r7.lock()
            boolean r13 = r10.get()     // Catch:{ all -> 0x005c }
            if (r13 != 0) goto L_0x0034
            java.lang.Object r13 = r9.get()     // Catch:{ all -> 0x005c }
            r7.unlock()
            return r13
        L_0x0034:
            java.util.concurrent.TimeUnit r13 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ all -> 0x005c }
            long r0 = (long) r14     // Catch:{ all -> 0x005c }
            long r13 = r13.toNanos(r0)     // Catch:{ all -> 0x005c }
        L_0x003b:
            long r13 = r8.awaitNanos(r13)     // Catch:{ InterruptedException -> 0x003f }
        L_0x003f:
            boolean r0 = r10.get()     // Catch:{ all -> 0x005c }
            if (r0 != 0) goto L_0x004d
            java.lang.Object r13 = r9.get()     // Catch:{ all -> 0x005c }
            r7.unlock()
            return r13
        L_0x004d:
            r0 = 0
            int r0 = (r13 > r0 ? 1 : (r13 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x0054
            goto L_0x003b
        L_0x0054:
            java.lang.InterruptedException r13 = new java.lang.InterruptedException     // Catch:{ all -> 0x005c }
            java.lang.String r14 = "timeout"
            r13.<init>(r14)     // Catch:{ all -> 0x005c }
            throw r13     // Catch:{ all -> 0x005c }
        L_0x005c:
            r13 = move-exception
            r7.unlock()
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.provider.i.g(java.util.concurrent.Callable, int):java.lang.Object");
    }
}
