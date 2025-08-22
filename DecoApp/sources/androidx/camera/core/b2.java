package androidx.camera.core;

import android.media.ImageReader;
import android.util.LongSparseArray;
import android.view.Surface;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.camera.core.impl.f1;
import androidx.camera.core.impl.o;
import androidx.camera.core.impl.q;
import androidx.camera.core.internal.c;
import androidx.camera.core.j0;
import androidx.core.util.r;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

@RequiresApi(21)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class b2 implements f1, j0.a {

    /* renamed from: n  reason: collision with root package name */
    private static final String f3895n = "MetadataImageReader";

    /* renamed from: a  reason: collision with root package name */
    private final Object f3896a;

    /* renamed from: b  reason: collision with root package name */
    private o f3897b;
    @GuardedBy("mLock")

    /* renamed from: c  reason: collision with root package name */
    private int f3898c;

    /* renamed from: d  reason: collision with root package name */
    private f1.a f3899d;
    @GuardedBy("mLock")

    /* renamed from: e  reason: collision with root package name */
    private boolean f3900e;
    @GuardedBy("mLock")

    /* renamed from: f  reason: collision with root package name */
    private final f1 f3901f;
    @GuardedBy("mLock")
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    f1.a f3902g;
    @GuardedBy("mLock")
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private Executor f3903h;
    @GuardedBy("mLock")

    /* renamed from: i  reason: collision with root package name */
    private final LongSparseArray<m1> f3904i;
    @GuardedBy("mLock")

    /* renamed from: j  reason: collision with root package name */
    private final LongSparseArray<q1> f3905j;
    @GuardedBy("mLock")

    /* renamed from: k  reason: collision with root package name */
    private int f3906k;
    @GuardedBy("mLock")

    /* renamed from: l  reason: collision with root package name */
    private final List<q1> f3907l;
    @GuardedBy("mLock")

    /* renamed from: m  reason: collision with root package name */
    private final List<q1> f3908m;

    class a extends o {
        a() {
        }

        public void b(@NonNull q qVar) {
            super.b(qVar);
            b2.this.t(qVar);
        }
    }

    public b2(int i10, int i11, int i12, int i13) {
        this(k(i10, i11, i12, i13));
    }

    b2(@NonNull f1 f1Var) {
        this.f3896a = new Object();
        this.f3897b = new a();
        this.f3898c = 0;
        this.f3899d = new a2(this);
        this.f3900e = false;
        this.f3904i = new LongSparseArray<>();
        this.f3905j = new LongSparseArray<>();
        this.f3908m = new ArrayList();
        this.f3901f = f1Var;
        this.f3906k = 0;
        this.f3907l = new ArrayList(f());
    }

    private static f1 k(int i10, int i11, int i12, int i13) {
        return new d(ImageReader.newInstance(i10, i11, i12, i13));
    }

    private void l(q1 q1Var) {
        synchronized (this.f3896a) {
            int indexOf = this.f3907l.indexOf(q1Var);
            if (indexOf >= 0) {
                this.f3907l.remove(indexOf);
                int i10 = this.f3906k;
                if (indexOf <= i10) {
                    this.f3906k = i10 - 1;
                }
            }
            this.f3908m.remove(q1Var);
            if (this.f3898c > 0) {
                o(this.f3901f);
            }
        }
    }

    private void m(y2 y2Var) {
        f1.a aVar;
        Executor executor;
        synchronized (this.f3896a) {
            if (this.f3907l.size() < f()) {
                y2Var.a(this);
                this.f3907l.add(y2Var);
                aVar = this.f3902g;
                executor = this.f3903h;
            } else {
                y1.a("TAG", "Maximum image number reached.");
                y2Var.close();
                aVar = null;
                executor = null;
            }
        }
        if (aVar == null) {
            return;
        }
        if (executor != null) {
            executor.execute(new z1(this, aVar));
        } else {
            aVar.a(this);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void p(f1.a aVar) {
        aVar.a(this);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void q(f1 f1Var) {
        synchronized (this.f3896a) {
            this.f3898c++;
        }
        o(f1Var);
    }

    private void r() {
        synchronized (this.f3896a) {
            for (int size = this.f3904i.size() - 1; size >= 0; size--) {
                m1 valueAt = this.f3904i.valueAt(size);
                long d10 = valueAt.d();
                q1 q1Var = this.f3905j.get(d10);
                if (q1Var != null) {
                    this.f3905j.remove(d10);
                    this.f3904i.removeAt(size);
                    m(new y2(q1Var, valueAt));
                }
            }
            s();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:26:0x008b, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x008d, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void s() {
        /*
            r10 = this;
            java.lang.Object r0 = r10.f3896a
            monitor-enter(r0)
            android.util.LongSparseArray<androidx.camera.core.q1> r1 = r10.f3905j     // Catch:{ all -> 0x008e }
            int r1 = r1.size()     // Catch:{ all -> 0x008e }
            if (r1 == 0) goto L_0x008c
            android.util.LongSparseArray<androidx.camera.core.m1> r1 = r10.f3904i     // Catch:{ all -> 0x008e }
            int r1 = r1.size()     // Catch:{ all -> 0x008e }
            if (r1 != 0) goto L_0x0015
            goto L_0x008c
        L_0x0015:
            android.util.LongSparseArray<androidx.camera.core.q1> r1 = r10.f3905j     // Catch:{ all -> 0x008e }
            r2 = 0
            long r3 = r1.keyAt(r2)     // Catch:{ all -> 0x008e }
            java.lang.Long r1 = java.lang.Long.valueOf(r3)     // Catch:{ all -> 0x008e }
            android.util.LongSparseArray<androidx.camera.core.m1> r3 = r10.f3904i     // Catch:{ all -> 0x008e }
            long r3 = r3.keyAt(r2)     // Catch:{ all -> 0x008e }
            java.lang.Long r3 = java.lang.Long.valueOf(r3)     // Catch:{ all -> 0x008e }
            boolean r4 = r3.equals(r1)     // Catch:{ all -> 0x008e }
            r5 = 1
            if (r4 != 0) goto L_0x0032
            r2 = r5
        L_0x0032:
            androidx.core.util.r.a(r2)     // Catch:{ all -> 0x008e }
            long r6 = r3.longValue()     // Catch:{ all -> 0x008e }
            long r8 = r1.longValue()     // Catch:{ all -> 0x008e }
            int r2 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r2 <= 0) goto L_0x006b
            android.util.LongSparseArray<androidx.camera.core.q1> r1 = r10.f3905j     // Catch:{ all -> 0x008e }
            int r1 = r1.size()     // Catch:{ all -> 0x008e }
            int r1 = r1 - r5
        L_0x0048:
            if (r1 < 0) goto L_0x008a
            android.util.LongSparseArray<androidx.camera.core.q1> r2 = r10.f3905j     // Catch:{ all -> 0x008e }
            long r4 = r2.keyAt(r1)     // Catch:{ all -> 0x008e }
            long r6 = r3.longValue()     // Catch:{ all -> 0x008e }
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 >= 0) goto L_0x0068
            android.util.LongSparseArray<androidx.camera.core.q1> r2 = r10.f3905j     // Catch:{ all -> 0x008e }
            java.lang.Object r2 = r2.valueAt(r1)     // Catch:{ all -> 0x008e }
            androidx.camera.core.q1 r2 = (androidx.camera.core.q1) r2     // Catch:{ all -> 0x008e }
            r2.close()     // Catch:{ all -> 0x008e }
            android.util.LongSparseArray<androidx.camera.core.q1> r2 = r10.f3905j     // Catch:{ all -> 0x008e }
            r2.removeAt(r1)     // Catch:{ all -> 0x008e }
        L_0x0068:
            int r1 = r1 + -1
            goto L_0x0048
        L_0x006b:
            android.util.LongSparseArray<androidx.camera.core.m1> r2 = r10.f3904i     // Catch:{ all -> 0x008e }
            int r2 = r2.size()     // Catch:{ all -> 0x008e }
            int r2 = r2 - r5
        L_0x0072:
            if (r2 < 0) goto L_0x008a
            android.util.LongSparseArray<androidx.camera.core.m1> r3 = r10.f3904i     // Catch:{ all -> 0x008e }
            long r3 = r3.keyAt(r2)     // Catch:{ all -> 0x008e }
            long r5 = r1.longValue()     // Catch:{ all -> 0x008e }
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 >= 0) goto L_0x0087
            android.util.LongSparseArray<androidx.camera.core.m1> r3 = r10.f3904i     // Catch:{ all -> 0x008e }
            r3.removeAt(r2)     // Catch:{ all -> 0x008e }
        L_0x0087:
            int r2 = r2 + -1
            goto L_0x0072
        L_0x008a:
            monitor-exit(r0)     // Catch:{ all -> 0x008e }
            return
        L_0x008c:
            monitor-exit(r0)     // Catch:{ all -> 0x008e }
            return
        L_0x008e:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x008e }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.b2.s():void");
    }

    public void a(@NonNull q1 q1Var) {
        synchronized (this.f3896a) {
            l(q1Var);
        }
    }

    @Nullable
    public q1 b() {
        synchronized (this.f3896a) {
            if (this.f3907l.isEmpty()) {
                return null;
            }
            if (this.f3906k < this.f3907l.size()) {
                ArrayList<q1> arrayList = new ArrayList<>();
                for (int i10 = 0; i10 < this.f3907l.size() - 1; i10++) {
                    if (!this.f3908m.contains(this.f3907l.get(i10))) {
                        arrayList.add(this.f3907l.get(i10));
                    }
                }
                for (q1 close : arrayList) {
                    close.close();
                }
                int size = this.f3907l.size() - 1;
                List<q1> list = this.f3907l;
                this.f3906k = size + 1;
                q1 q1Var = list.get(size);
                this.f3908m.add(q1Var);
                return q1Var;
            }
            throw new IllegalStateException("Maximum image number reached.");
        }
    }

    @Nullable
    public Surface c() {
        Surface c10;
        synchronized (this.f3896a) {
            c10 = this.f3901f.c();
        }
        return c10;
    }

    public void close() {
        synchronized (this.f3896a) {
            if (!this.f3900e) {
                for (q1 close : new ArrayList(this.f3907l)) {
                    close.close();
                }
                this.f3907l.clear();
                this.f3901f.close();
                this.f3900e = true;
            }
        }
    }

    public int d() {
        int d10;
        synchronized (this.f3896a) {
            d10 = this.f3901f.d();
        }
        return d10;
    }

    public void e() {
        synchronized (this.f3896a) {
            this.f3901f.e();
            this.f3902g = null;
            this.f3903h = null;
            this.f3898c = 0;
        }
    }

    public int f() {
        int f10;
        synchronized (this.f3896a) {
            f10 = this.f3901f.f();
        }
        return f10;
    }

    public void g(@NonNull f1.a aVar, @NonNull Executor executor) {
        synchronized (this.f3896a) {
            this.f3902g = (f1.a) r.l(aVar);
            this.f3903h = (Executor) r.l(executor);
            this.f3901f.g(this.f3899d, executor);
        }
    }

    public int getHeight() {
        int height;
        synchronized (this.f3896a) {
            height = this.f3901f.getHeight();
        }
        return height;
    }

    public int getWidth() {
        int width;
        synchronized (this.f3896a) {
            width = this.f3901f.getWidth();
        }
        return width;
    }

    @Nullable
    public q1 h() {
        synchronized (this.f3896a) {
            if (this.f3907l.isEmpty()) {
                return null;
            }
            if (this.f3906k < this.f3907l.size()) {
                List<q1> list = this.f3907l;
                int i10 = this.f3906k;
                this.f3906k = i10 + 1;
                q1 q1Var = list.get(i10);
                this.f3908m.add(q1Var);
                return q1Var;
            }
            throw new IllegalStateException("Maximum image number reached.");
        }
    }

    @NonNull
    public o n() {
        return this.f3897b;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x005c, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void o(androidx.camera.core.impl.f1 r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.f3896a
            monitor-enter(r0)
            boolean r1 = r6.f3900e     // Catch:{ all -> 0x005e }
            if (r1 == 0) goto L_0x0009
            monitor-exit(r0)     // Catch:{ all -> 0x005e }
            return
        L_0x0009:
            android.util.LongSparseArray<androidx.camera.core.q1> r1 = r6.f3905j     // Catch:{ all -> 0x005e }
            int r1 = r1.size()     // Catch:{ all -> 0x005e }
            java.util.List<androidx.camera.core.q1> r2 = r6.f3907l     // Catch:{ all -> 0x005e }
            int r2 = r2.size()     // Catch:{ all -> 0x005e }
            int r1 = r1 + r2
            int r2 = r7.f()     // Catch:{ all -> 0x005e }
            if (r1 < r2) goto L_0x0025
            java.lang.String r7 = "MetadataImageReader"
            java.lang.String r1 = "Skip to acquire the next image because the acquired image count has reached the max images count."
            androidx.camera.core.y1.a(r7, r1)     // Catch:{ all -> 0x005e }
            monitor-exit(r0)     // Catch:{ all -> 0x005e }
            return
        L_0x0025:
            androidx.camera.core.q1 r2 = r7.h()     // Catch:{ IllegalStateException -> 0x0046 }
            if (r2 == 0) goto L_0x004f
            int r3 = r6.f3898c     // Catch:{ all -> 0x005e }
            int r3 = r3 + -1
            r6.f3898c = r3     // Catch:{ all -> 0x005e }
            int r1 = r1 + 1
            android.util.LongSparseArray<androidx.camera.core.q1> r3 = r6.f3905j     // Catch:{ all -> 0x005e }
            androidx.camera.core.m1 r4 = r2.e3()     // Catch:{ all -> 0x005e }
            long r4 = r4.d()     // Catch:{ all -> 0x005e }
            r3.put(r4, r2)     // Catch:{ all -> 0x005e }
            r6.r()     // Catch:{ all -> 0x005e }
            goto L_0x004f
        L_0x0044:
            r7 = move-exception
            goto L_0x005d
        L_0x0046:
            r2 = move-exception
            java.lang.String r3 = "MetadataImageReader"
            java.lang.String r4 = "Failed to acquire next image."
            androidx.camera.core.y1.b(r3, r4, r2)     // Catch:{ all -> 0x0044 }
            r2 = 0
        L_0x004f:
            if (r2 == 0) goto L_0x005b
            int r2 = r6.f3898c     // Catch:{ all -> 0x005e }
            if (r2 <= 0) goto L_0x005b
            int r2 = r7.f()     // Catch:{ all -> 0x005e }
            if (r1 < r2) goto L_0x0025
        L_0x005b:
            monitor-exit(r0)     // Catch:{ all -> 0x005e }
            return
        L_0x005d:
            throw r7     // Catch:{ all -> 0x005e }
        L_0x005e:
            r7 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x005e }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.b2.o(androidx.camera.core.impl.f1):void");
    }

    /* access modifiers changed from: package-private */
    public void t(q qVar) {
        synchronized (this.f3896a) {
            if (!this.f3900e) {
                this.f3904i.put(qVar.d(), new c(qVar));
                r();
            }
        }
    }
}
