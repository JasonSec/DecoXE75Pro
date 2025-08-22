package org.libpag;

import android.os.Handler;
import android.os.Looper;

class c extends Handler {

    private static final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final b f103633a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f103634b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f103635c = false;

        public a(b bVar) {
            this.f103633a = bVar;
        }

        /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
        /* JADX WARNING: Missing exception handler attribute for start block: B:18:0x002b */
        /* JADX WARNING: Removed duplicated region for block: B:18:0x002b A[LOOP:1: B:18:0x002b->B:32:0x002b, LOOP_START, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean a(android.os.Handler r7, long r8) {
            /*
                r6 = this;
                boolean r7 = r7.post(r6)
                r0 = 0
                if (r7 != 0) goto L_0x0008
                return r0
            L_0x0008:
                monitor-enter(r6)
                r1 = 0
                int r7 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
                r3 = 1
                if (r7 <= 0) goto L_0x002b
                long r4 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0035 }
                long r4 = r4 + r8
            L_0x0015:
                boolean r7 = r6.f103634b     // Catch:{ all -> 0x0035 }
                if (r7 != 0) goto L_0x0033
                long r7 = android.os.SystemClock.uptimeMillis()     // Catch:{ all -> 0x0035 }
                long r7 = r4 - r7
                int r9 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
                if (r9 > 0) goto L_0x0027
                r6.f103635c = r3     // Catch:{ all -> 0x0035 }
                monitor-exit(r6)     // Catch:{ all -> 0x0035 }
                return r0
            L_0x0027:
                r6.wait(r7)     // Catch:{ InterruptedException -> 0x0015 }
                goto L_0x0015
            L_0x002b:
                boolean r7 = r6.f103634b     // Catch:{ all -> 0x0035 }
                if (r7 != 0) goto L_0x0033
                r6.wait()     // Catch:{ InterruptedException -> 0x002b }
                goto L_0x002b
            L_0x0033:
                monitor-exit(r6)     // Catch:{ all -> 0x0035 }
                return r3
            L_0x0035:
                r7 = move-exception
                monitor-exit(r6)     // Catch:{ all -> 0x0035 }
                throw r7
            */
            throw new UnsupportedOperationException("Method not decompiled: org.libpag.c.a.a(android.os.Handler, long):boolean");
        }

        public void run() {
            try {
                this.f103633a.run();
                synchronized (this) {
                    this.f103634b = true;
                    notifyAll();
                    this.f103633a.a(this.f103635c);
                }
            } catch (Throwable th2) {
                synchronized (this) {
                    this.f103634b = true;
                    notifyAll();
                    this.f103633a.a(this.f103635c);
                    throw th2;
                }
            }
        }
    }

    interface b extends Runnable {
        void a(boolean z10);
    }

    public c(Looper looper) {
        super(looper);
    }

    public final boolean a(b bVar, long j10) {
        if (bVar == null) {
            throw new IllegalArgumentException("runnable must not be null");
        } else if (j10 < 0) {
            throw new IllegalArgumentException("timeout must be non-negative");
        } else if (Looper.myLooper() != getLooper()) {
            return new a(bVar).a(this, j10);
        } else {
            bVar.run();
            return true;
        }
    }
}
