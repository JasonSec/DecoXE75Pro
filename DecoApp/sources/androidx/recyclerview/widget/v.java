package androidx.recyclerview.widget;

import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.recyclerview.widget.h0;
import androidx.recyclerview.widget.i0;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

class v<T> implements h0<T> {

    class a implements h0.b<T> {

        /* renamed from: f  reason: collision with root package name */
        static final int f13719f = 1;

        /* renamed from: g  reason: collision with root package name */
        static final int f13720g = 2;

        /* renamed from: h  reason: collision with root package name */
        static final int f13721h = 3;

        /* renamed from: a  reason: collision with root package name */
        final c f13722a = new c();

        /* renamed from: b  reason: collision with root package name */
        private final Handler f13723b = new Handler(Looper.getMainLooper());

        /* renamed from: c  reason: collision with root package name */
        private Runnable f13724c = new C0130a();

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ h0.b f13725d;

        /* renamed from: androidx.recyclerview.widget.v$a$a  reason: collision with other inner class name */
        class C0130a implements Runnable {
            C0130a() {
            }

            public void run() {
                while (true) {
                    d a10 = a.this.f13722a.a();
                    if (a10 != null) {
                        int i10 = a10.f13743b;
                        if (i10 == 1) {
                            a.this.f13725d.c(a10.f13744c, a10.f13745d);
                        } else if (i10 == 2) {
                            a.this.f13725d.b(a10.f13744c, (i0.a) a10.f13749h);
                        } else if (i10 != 3) {
                            Log.e("ThreadUtil", "Unsupported message, what=" + a10.f13743b);
                        } else {
                            a.this.f13725d.a(a10.f13744c, a10.f13745d);
                        }
                    } else {
                        return;
                    }
                }
            }
        }

        a(h0.b bVar) {
            this.f13725d = bVar;
        }

        private void d(d dVar) {
            this.f13722a.c(dVar);
            this.f13723b.post(this.f13724c);
        }

        public void a(int i10, int i11) {
            d(d.a(3, i10, i11));
        }

        public void b(int i10, i0.a<T> aVar) {
            d(d.c(2, i10, aVar));
        }

        public void c(int i10, int i11) {
            d(d.a(1, i10, i11));
        }
    }

    class b implements h0.a<T> {

        /* renamed from: g  reason: collision with root package name */
        static final int f13728g = 1;

        /* renamed from: h  reason: collision with root package name */
        static final int f13729h = 2;

        /* renamed from: i  reason: collision with root package name */
        static final int f13730i = 3;

        /* renamed from: j  reason: collision with root package name */
        static final int f13731j = 4;

        /* renamed from: a  reason: collision with root package name */
        final c f13732a = new c();

        /* renamed from: b  reason: collision with root package name */
        private final Executor f13733b = AsyncTask.THREAD_POOL_EXECUTOR;

        /* renamed from: c  reason: collision with root package name */
        AtomicBoolean f13734c = new AtomicBoolean(false);

        /* renamed from: d  reason: collision with root package name */
        private Runnable f13735d = new a();

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ h0.a f13736e;

        class a implements Runnable {
            a() {
            }

            public void run() {
                while (true) {
                    d a10 = b.this.f13732a.a();
                    if (a10 == null) {
                        b.this.f13734c.set(false);
                        return;
                    }
                    int i10 = a10.f13743b;
                    if (i10 == 1) {
                        b.this.f13732a.b(1);
                        b.this.f13736e.c(a10.f13744c);
                    } else if (i10 == 2) {
                        b.this.f13732a.b(2);
                        b.this.f13732a.b(3);
                        b.this.f13736e.a(a10.f13744c, a10.f13745d, a10.f13746e, a10.f13747f, a10.f13748g);
                    } else if (i10 == 3) {
                        b.this.f13736e.b(a10.f13744c, a10.f13745d);
                    } else if (i10 != 4) {
                        Log.e("ThreadUtil", "Unsupported message, what=" + a10.f13743b);
                    } else {
                        b.this.f13736e.d((i0.a) a10.f13749h);
                    }
                }
            }
        }

        b(h0.a aVar) {
            this.f13736e = aVar;
        }

        private void e() {
            if (this.f13734c.compareAndSet(false, true)) {
                this.f13733b.execute(this.f13735d);
            }
        }

        private void f(d dVar) {
            this.f13732a.c(dVar);
            e();
        }

        private void g(d dVar) {
            this.f13732a.d(dVar);
            e();
        }

        public void a(int i10, int i11, int i12, int i13, int i14) {
            g(d.b(2, i10, i11, i12, i13, i14, (Object) null));
        }

        public void b(int i10, int i11) {
            f(d.a(3, i10, i11));
        }

        public void c(int i10) {
            g(d.c(1, i10, (Object) null));
        }

        public void d(i0.a<T> aVar) {
            f(d.c(4, 0, aVar));
        }
    }

    static class c {

        /* renamed from: a  reason: collision with root package name */
        private d f13739a;

        c() {
        }

        /* access modifiers changed from: package-private */
        public synchronized d a() {
            d dVar = this.f13739a;
            if (dVar == null) {
                return null;
            }
            this.f13739a = dVar.f13742a;
            return dVar;
        }

        /* access modifiers changed from: package-private */
        /* JADX WARNING: Removed duplicated region for block: B:8:0x0013  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public synchronized void b(int r5) {
            /*
                r4 = this;
                monitor-enter(r4)
            L_0x0001:
                androidx.recyclerview.widget.v$d r0 = r4.f13739a     // Catch:{ all -> 0x0028 }
                if (r0 == 0) goto L_0x0011
                int r1 = r0.f13743b     // Catch:{ all -> 0x0028 }
                if (r1 != r5) goto L_0x0011
                androidx.recyclerview.widget.v$d r1 = r0.f13742a     // Catch:{ all -> 0x0028 }
                r4.f13739a = r1     // Catch:{ all -> 0x0028 }
                r0.d()     // Catch:{ all -> 0x0028 }
                goto L_0x0001
            L_0x0011:
                if (r0 == 0) goto L_0x0026
                androidx.recyclerview.widget.v$d r1 = r0.f13742a     // Catch:{ all -> 0x0028 }
            L_0x0015:
                if (r1 == 0) goto L_0x0026
                androidx.recyclerview.widget.v$d r2 = r1.f13742a     // Catch:{ all -> 0x0028 }
                int r3 = r1.f13743b     // Catch:{ all -> 0x0028 }
                if (r3 != r5) goto L_0x0023
                r0.f13742a = r2     // Catch:{ all -> 0x0028 }
                r1.d()     // Catch:{ all -> 0x0028 }
                goto L_0x0024
            L_0x0023:
                r0 = r1
            L_0x0024:
                r1 = r2
                goto L_0x0015
            L_0x0026:
                monitor-exit(r4)
                return
            L_0x0028:
                r5 = move-exception
                monitor-exit(r4)
                throw r5
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.v.c.b(int):void");
        }

        /* access modifiers changed from: package-private */
        public synchronized void c(d dVar) {
            d dVar2 = this.f13739a;
            if (dVar2 == null) {
                this.f13739a = dVar;
                return;
            }
            while (true) {
                d dVar3 = dVar2.f13742a;
                if (dVar3 != null) {
                    dVar2 = dVar3;
                } else {
                    dVar2.f13742a = dVar;
                    return;
                }
            }
        }

        /* access modifiers changed from: package-private */
        public synchronized void d(d dVar) {
            dVar.f13742a = this.f13739a;
            this.f13739a = dVar;
        }
    }

    static class d {

        /* renamed from: i  reason: collision with root package name */
        private static d f13740i;

        /* renamed from: j  reason: collision with root package name */
        private static final Object f13741j = new Object();

        /* renamed from: a  reason: collision with root package name */
        d f13742a;

        /* renamed from: b  reason: collision with root package name */
        public int f13743b;

        /* renamed from: c  reason: collision with root package name */
        public int f13744c;

        /* renamed from: d  reason: collision with root package name */
        public int f13745d;

        /* renamed from: e  reason: collision with root package name */
        public int f13746e;

        /* renamed from: f  reason: collision with root package name */
        public int f13747f;

        /* renamed from: g  reason: collision with root package name */
        public int f13748g;

        /* renamed from: h  reason: collision with root package name */
        public Object f13749h;

        d() {
        }

        static d a(int i10, int i11, int i12) {
            return b(i10, i11, i12, 0, 0, 0, (Object) null);
        }

        static d b(int i10, int i11, int i12, int i13, int i14, int i15, Object obj) {
            d dVar;
            synchronized (f13741j) {
                dVar = f13740i;
                if (dVar == null) {
                    dVar = new d();
                } else {
                    f13740i = dVar.f13742a;
                    dVar.f13742a = null;
                }
                dVar.f13743b = i10;
                dVar.f13744c = i11;
                dVar.f13745d = i12;
                dVar.f13746e = i13;
                dVar.f13747f = i14;
                dVar.f13748g = i15;
                dVar.f13749h = obj;
            }
            return dVar;
        }

        static d c(int i10, int i11, Object obj) {
            return b(i10, i11, 0, 0, 0, 0, obj);
        }

        /* access modifiers changed from: package-private */
        public void d() {
            this.f13742a = null;
            this.f13748g = 0;
            this.f13747f = 0;
            this.f13746e = 0;
            this.f13745d = 0;
            this.f13744c = 0;
            this.f13743b = 0;
            this.f13749h = null;
            synchronized (f13741j) {
                d dVar = f13740i;
                if (dVar != null) {
                    this.f13742a = dVar;
                }
                f13740i = this;
            }
        }
    }

    v() {
    }

    public h0.a<T> a(h0.a<T> aVar) {
        return new b(aVar);
    }

    public h0.b<T> b(h0.b<T> bVar) {
        return new a(bVar);
    }
}
