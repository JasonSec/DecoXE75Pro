package androidx.camera.extensions.internal;

import androidx.annotation.GuardedBy;
import androidx.annotation.RequiresApi;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

@RequiresApi(21)
final class h {

    /* renamed from: d  reason: collision with root package name */
    private static final int f5036d = -1;
    @GuardedBy("mLock")

    /* renamed from: a  reason: collision with root package name */
    private AtomicInteger f5037a = new AtomicInteger(0);

    /* renamed from: b  reason: collision with root package name */
    private final Lock f5038b;

    /* renamed from: c  reason: collision with root package name */
    private final Condition f5039c;

    h() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f5038b = reentrantLock;
        this.f5039c = reentrantLock.newCondition();
    }

    /* access modifiers changed from: package-private */
    public void a() {
        this.f5038b.lock();
        try {
            int andDecrement = this.f5037a.getAndDecrement();
            if (andDecrement == -1) {
                throw new IllegalStateException("Unable to decrement. Counter already destroyed");
            } else if (andDecrement != 0) {
                this.f5039c.signal();
            } else {
                throw new IllegalStateException("Unable to decrement. No corresponding counter increment");
            }
        } finally {
            this.f5038b.unlock();
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:1:0x0005 */
    /* JADX WARNING: Removed duplicated region for block: B:4:0x000f A[SYNTHETIC, Splitter:B:4:0x000f] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b() {
        /*
            r3 = this;
            java.util.concurrent.locks.Lock r0 = r3.f5038b
            r0.lock()
        L_0x0005:
            java.util.concurrent.atomic.AtomicInteger r0 = r3.f5037a     // Catch:{ all -> 0x001b }
            r1 = 0
            r2 = -1
            boolean r0 = r0.compareAndSet(r1, r2)     // Catch:{ all -> 0x001b }
            if (r0 != 0) goto L_0x0015
            java.util.concurrent.locks.Condition r0 = r3.f5039c     // Catch:{ InterruptedException -> 0x0005 }
            r0.await()     // Catch:{ InterruptedException -> 0x0005 }
            goto L_0x0005
        L_0x0015:
            java.util.concurrent.locks.Lock r0 = r3.f5038b
            r0.unlock()
            return
        L_0x001b:
            r0 = move-exception
            java.util.concurrent.locks.Lock r1 = r3.f5038b
            r1.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.extensions.internal.h.b():void");
    }

    /* JADX INFO: finally extract failed */
    /* access modifiers changed from: package-private */
    public boolean c() {
        this.f5038b.lock();
        try {
            if (this.f5037a.get() == -1) {
                this.f5038b.unlock();
                return false;
            }
            this.f5037a.getAndIncrement();
            this.f5038b.unlock();
            return true;
        } catch (Throwable th2) {
            this.f5038b.unlock();
            throw th2;
        }
    }
}
