package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ImageWriter;
import androidx.annotation.GuardedBy;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.impl.f1;
import androidx.camera.core.impl.utils.u;
import androidx.camera.core.internal.compat.a;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.core.os.OperationCanceledException;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;

@RequiresApi(21)
abstract class p0 implements f1.a {

    /* renamed from: t  reason: collision with root package name */
    private static final String f4709t = "ImageAnalysisAnalyzer";
    @GuardedBy("mAnalyzerLock")

    /* renamed from: a  reason: collision with root package name */
    private ImageAnalysis.a f4710a;
    @IntRange(from = 0, to = 359)

    /* renamed from: b  reason: collision with root package name */
    private volatile int f4711b;
    @IntRange(from = 0, to = 359)

    /* renamed from: c  reason: collision with root package name */
    private volatile int f4712c;

    /* renamed from: d  reason: collision with root package name */
    private volatile int f4713d = 1;

    /* renamed from: e  reason: collision with root package name */
    private volatile boolean f4714e;

    /* renamed from: f  reason: collision with root package name */
    private volatile boolean f4715f;
    @GuardedBy("mAnalyzerLock")

    /* renamed from: g  reason: collision with root package name */
    private Executor f4716g;
    @GuardedBy("mAnalyzerLock")
    @Nullable

    /* renamed from: h  reason: collision with root package name */
    private x2 f4717h;
    @GuardedBy("mAnalyzerLock")
    @Nullable

    /* renamed from: i  reason: collision with root package name */
    private ImageWriter f4718i;
    @GuardedBy("mAnalyzerLock")

    /* renamed from: j  reason: collision with root package name */
    private Rect f4719j = new Rect();
    @GuardedBy("mAnalyzerLock")

    /* renamed from: k  reason: collision with root package name */
    private Rect f4720k = new Rect();
    @GuardedBy("mAnalyzerLock")

    /* renamed from: l  reason: collision with root package name */
    private Matrix f4721l = new Matrix();
    @GuardedBy("mAnalyzerLock")

    /* renamed from: m  reason: collision with root package name */
    private Matrix f4722m = new Matrix();
    @VisibleForTesting
    @GuardedBy("mAnalyzerLock")
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    ByteBuffer f4723n;
    @VisibleForTesting
    @GuardedBy("mAnalyzerLock")
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    ByteBuffer f4724o;
    @VisibleForTesting
    @GuardedBy("mAnalyzerLock")
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    ByteBuffer f4725p;
    @VisibleForTesting
    @GuardedBy("mAnalyzerLock")
    @Nullable

    /* renamed from: q  reason: collision with root package name */
    ByteBuffer f4726q;

    /* renamed from: r  reason: collision with root package name */
    private final Object f4727r = new Object();

    /* renamed from: s  reason: collision with root package name */
    protected boolean f4728s = true;

    p0() {
    }

    @GuardedBy("mAnalyzerLock")
    private void h(@NonNull q1 q1Var) {
        if (this.f4713d == 1) {
            if (this.f4724o == null) {
                this.f4724o = ByteBuffer.allocateDirect(q1Var.getWidth() * q1Var.getHeight());
            }
            this.f4724o.position(0);
            if (this.f4725p == null) {
                this.f4725p = ByteBuffer.allocateDirect((q1Var.getWidth() * q1Var.getHeight()) / 4);
            }
            this.f4725p.position(0);
            if (this.f4726q == null) {
                this.f4726q = ByteBuffer.allocateDirect((q1Var.getWidth() * q1Var.getHeight()) / 4);
            }
            this.f4726q.position(0);
        } else if (this.f4713d == 2 && this.f4723n == null) {
            this.f4723n = ByteBuffer.allocateDirect(q1Var.getWidth() * q1Var.getHeight() * 4);
        }
    }

    @NonNull
    private static x2 i(int i10, int i11, int i12, int i13, int i14) {
        boolean z10 = i12 == 90 || i12 == 270;
        int i15 = z10 ? i11 : i10;
        if (!z10) {
            i10 = i11;
        }
        return new x2(t1.a(i15, i10, i13, i14));
    }

    @VisibleForTesting
    @NonNull
    static Matrix k(int i10, int i11, int i12, int i13, @IntRange(from = 0, to = 359) int i14) {
        Matrix matrix = new Matrix();
        if (i14 > 0) {
            matrix.setRectToRect(new RectF(0.0f, 0.0f, (float) i10, (float) i11), u.f4536a, Matrix.ScaleToFit.FILL);
            matrix.postRotate((float) i14);
            matrix.postConcat(u.c(new RectF(0.0f, 0.0f, (float) i12, (float) i13)));
        }
        return matrix;
    }

    @NonNull
    static Rect l(@NonNull Rect rect, @NonNull Matrix matrix) {
        RectF rectF = new RectF(rect);
        matrix.mapRect(rectF);
        Rect rect2 = new Rect();
        rectF.round(rect2);
        return rect2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void m(q1 q1Var, Matrix matrix, q1 q1Var2, Rect rect, ImageAnalysis.a aVar, CallbackToFutureAdapter.a aVar2) {
        if (this.f4728s) {
            y2 y2Var = new y2(q1Var2, x1.f(q1Var.e3().b(), q1Var.e3().d(), this.f4714e ? 0 : this.f4711b, matrix));
            if (!rect.isEmpty()) {
                y2Var.V0(rect);
            }
            aVar.d(y2Var);
            aVar2.c(null);
            return;
        }
        aVar2.f(new OperationCanceledException("ImageAnalysis is detached"));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ Object n(Executor executor, q1 q1Var, Matrix matrix, q1 q1Var2, Rect rect, ImageAnalysis.a aVar, CallbackToFutureAdapter.a aVar2) throws Exception {
        Executor executor2 = executor;
        executor.execute(new o0(this, q1Var, matrix, q1Var2, rect, aVar, aVar2));
        return "analyzeImage";
    }

    @GuardedBy("mAnalyzerLock")
    private void p(int i10, int i11, int i12, int i13) {
        Matrix k10 = k(i10, i11, i12, i13, this.f4711b);
        this.f4720k = l(this.f4719j, k10);
        this.f4722m.setConcat(this.f4721l, k10);
    }

    @GuardedBy("mAnalyzerLock")
    private void q(@NonNull q1 q1Var, @IntRange(from = 0, to = 359) int i10) {
        x2 x2Var = this.f4717h;
        if (x2Var != null) {
            x2Var.m();
            this.f4717h = i(q1Var.getWidth(), q1Var.getHeight(), i10, this.f4717h.d(), this.f4717h.f());
            if (this.f4713d == 1) {
                ImageWriter imageWriter = this.f4718i;
                if (imageWriter != null) {
                    a.a(imageWriter);
                }
                this.f4718i = a.c(this.f4717h.c(), this.f4717h.f());
            }
        }
    }

    public void a(@NonNull f1 f1Var) {
        try {
            q1 d10 = d(f1Var);
            if (d10 != null) {
                o(d10);
            }
        } catch (IllegalStateException e10) {
            y1.d(f4709t, "Failed to acquire image.", e10);
        }
    }

    /* access modifiers changed from: package-private */
    @Nullable
    public abstract q1 d(@NonNull f1 f1Var);

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x0070  */
    e3.a<java.lang.Void> e(@androidx.annotation.NonNull androidx.camera.core.q1 r15) {
        /*
            r14 = this;
            boolean r0 = r14.f4714e
            r1 = 0
            if (r0 == 0) goto L_0x0008
            int r0 = r14.f4711b
            goto L_0x0009
        L_0x0008:
            r0 = r1
        L_0x0009:
            java.lang.Object r2 = r14.f4727r
            monitor-enter(r2)
            java.util.concurrent.Executor r9 = r14.f4716g     // Catch:{ all -> 0x00c0 }
            androidx.camera.core.ImageAnalysis$a r10 = r14.f4710a     // Catch:{ all -> 0x00c0 }
            boolean r3 = r14.f4714e     // Catch:{ all -> 0x00c0 }
            r11 = 1
            if (r3 == 0) goto L_0x001b
            int r3 = r14.f4712c     // Catch:{ all -> 0x00c0 }
            if (r0 == r3) goto L_0x001b
            r12 = r11
            goto L_0x001c
        L_0x001b:
            r12 = r1
        L_0x001c:
            if (r12 == 0) goto L_0x0021
            r14.q(r15, r0)     // Catch:{ all -> 0x00c0 }
        L_0x0021:
            boolean r3 = r14.f4714e     // Catch:{ all -> 0x00c0 }
            if (r3 == 0) goto L_0x0028
            r14.h(r15)     // Catch:{ all -> 0x00c0 }
        L_0x0028:
            androidx.camera.core.x2 r3 = r14.f4717h     // Catch:{ all -> 0x00c0 }
            android.media.ImageWriter r4 = r14.f4718i     // Catch:{ all -> 0x00c0 }
            java.nio.ByteBuffer r5 = r14.f4723n     // Catch:{ all -> 0x00c0 }
            java.nio.ByteBuffer r6 = r14.f4724o     // Catch:{ all -> 0x00c0 }
            java.nio.ByteBuffer r7 = r14.f4725p     // Catch:{ all -> 0x00c0 }
            java.nio.ByteBuffer r8 = r14.f4726q     // Catch:{ all -> 0x00c0 }
            monitor-exit(r2)     // Catch:{ all -> 0x00c0 }
            if (r10 == 0) goto L_0x00b4
            if (r9 == 0) goto L_0x00b4
            boolean r2 = r14.f4728s
            if (r2 == 0) goto L_0x00b4
            if (r3 == 0) goto L_0x0068
            int r2 = r14.f4713d
            r13 = 2
            if (r2 != r13) goto L_0x004b
            boolean r2 = r14.f4715f
            androidx.camera.core.q1 r2 = androidx.camera.core.ImageProcessingUtil.f(r15, r3, r5, r0, r2)
            goto L_0x0069
        L_0x004b:
            int r2 = r14.f4713d
            if (r2 != r11) goto L_0x0068
            boolean r2 = r14.f4715f
            if (r2 == 0) goto L_0x0056
            androidx.camera.core.ImageProcessingUtil.c(r15)
        L_0x0056:
            if (r4 == 0) goto L_0x0068
            if (r6 == 0) goto L_0x0068
            if (r7 == 0) goto L_0x0068
            if (r8 == 0) goto L_0x0068
            r2 = r15
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r0
            androidx.camera.core.q1 r2 = androidx.camera.core.ImageProcessingUtil.l(r2, r3, r4, r5, r6, r7, r8)
            goto L_0x0069
        L_0x0068:
            r2 = 0
        L_0x0069:
            if (r2 != 0) goto L_0x006c
            r1 = r11
        L_0x006c:
            if (r1 == 0) goto L_0x0070
            r8 = r15
            goto L_0x0071
        L_0x0070:
            r8 = r2
        L_0x0071:
            android.graphics.Rect r2 = new android.graphics.Rect
            r2.<init>()
            android.graphics.Matrix r7 = new android.graphics.Matrix
            r7.<init>()
            java.lang.Object r3 = r14.f4727r
            monitor-enter(r3)
            if (r12 == 0) goto L_0x0095
            if (r1 != 0) goto L_0x0095
            int r1 = r15.getWidth()     // Catch:{ all -> 0x00b1 }
            int r4 = r15.getHeight()     // Catch:{ all -> 0x00b1 }
            int r5 = r8.getWidth()     // Catch:{ all -> 0x00b1 }
            int r6 = r8.getHeight()     // Catch:{ all -> 0x00b1 }
            r14.p(r1, r4, r5, r6)     // Catch:{ all -> 0x00b1 }
        L_0x0095:
            r14.f4712c = r0     // Catch:{ all -> 0x00b1 }
            android.graphics.Rect r0 = r14.f4720k     // Catch:{ all -> 0x00b1 }
            r2.set(r0)     // Catch:{ all -> 0x00b1 }
            android.graphics.Matrix r0 = r14.f4722m     // Catch:{ all -> 0x00b1 }
            r7.set(r0)     // Catch:{ all -> 0x00b1 }
            monitor-exit(r3)     // Catch:{ all -> 0x00b1 }
            androidx.camera.core.n0 r0 = new androidx.camera.core.n0
            r3 = r0
            r4 = r14
            r5 = r9
            r6 = r15
            r9 = r2
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            e3.a r15 = androidx.concurrent.futures.CallbackToFutureAdapter.a(r0)
            goto L_0x00bf
        L_0x00b1:
            r15 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x00b1 }
            throw r15
        L_0x00b4:
            androidx.core.os.OperationCanceledException r15 = new androidx.core.os.OperationCanceledException
            java.lang.String r0 = "No analyzer or executor currently set."
            r15.<init>(r0)
            e3.a r15 = androidx.camera.core.impl.utils.futures.f.f(r15)
        L_0x00bf:
            return r15
        L_0x00c0:
            r15 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x00c0 }
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.p0.e(androidx.camera.core.q1):e3.a");
    }

    /* access modifiers changed from: package-private */
    public void f() {
        this.f4728s = true;
    }

    /* access modifiers changed from: package-private */
    public abstract void g();

    /* access modifiers changed from: package-private */
    public void j() {
        this.f4728s = false;
        g();
    }

    /* access modifiers changed from: package-private */
    public abstract void o(@NonNull q1 q1Var);

    /* access modifiers changed from: package-private */
    public void r(@Nullable Executor executor, @Nullable ImageAnalysis.a aVar) {
        if (aVar == null) {
            g();
        }
        synchronized (this.f4727r) {
            this.f4710a = aVar;
            this.f4716g = executor;
        }
    }

    /* access modifiers changed from: package-private */
    public void s(boolean z10) {
        this.f4715f = z10;
    }

    /* access modifiers changed from: package-private */
    public void t(int i10) {
        this.f4713d = i10;
    }

    /* access modifiers changed from: package-private */
    public void u(boolean z10) {
        this.f4714e = z10;
    }

    /* access modifiers changed from: package-private */
    public void v(@NonNull x2 x2Var) {
        synchronized (this.f4727r) {
            this.f4717h = x2Var;
        }
    }

    /* access modifiers changed from: package-private */
    public void w(int i10) {
        this.f4711b = i10;
    }

    /* access modifiers changed from: package-private */
    public void x(@NonNull Matrix matrix) {
        synchronized (this.f4727r) {
            this.f4721l = matrix;
            this.f4722m = new Matrix(this.f4721l);
        }
    }

    /* access modifiers changed from: package-private */
    public void y(@NonNull Rect rect) {
        synchronized (this.f4727r) {
            this.f4719j = rect;
            this.f4720k = new Rect(this.f4719j);
        }
    }
}
