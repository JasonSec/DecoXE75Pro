package com.bumptech.glide.request;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.d;
import com.bumptech.glide.load.e;
import com.bumptech.glide.load.engine.h;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.i;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.load.resource.bitmap.VideoDecoder;
import com.bumptech.glide.load.resource.bitmap.o;
import com.bumptech.glide.load.resource.bitmap.u;
import com.bumptech.glide.load.resource.bitmap.y;
import com.bumptech.glide.load.resource.drawable.k;
import com.bumptech.glide.request.a;
import com.bumptech.glide.util.b;
import com.bumptech.glide.util.m;
import com.bumptech.glide.util.n;
import java.util.Map;

public abstract class a<T extends a<T>> implements Cloneable {
    private static final int A = -1;
    private static final int B = 2;
    private static final int C = 4;
    private static final int D = 8;
    private static final int E = 16;
    private static final int F = 32;
    private static final int G = 64;
    private static final int H = 128;
    private static final int I = 256;
    private static final int J = 512;
    private static final int K = 1024;
    private static final int L = 2048;
    private static final int M = 4096;
    private static final int P = 8192;
    private static final int Q = 16384;
    private static final int S = 32768;
    private static final int W = 65536;
    private static final int X = 131072;
    private static final int Y = 262144;
    private static final int Z = 524288;

    /* renamed from: b1  reason: collision with root package name */
    private static final int f19660b1 = 1048576;

    /* renamed from: a  reason: collision with root package name */
    private int f19661a;

    /* renamed from: b  reason: collision with root package name */
    private float f19662b = 1.0f;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private h f19663c = h.f18951e;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private Priority f19664d = Priority.NORMAL;
    @Nullable

    /* renamed from: e  reason: collision with root package name */
    private Drawable f19665e;

    /* renamed from: f  reason: collision with root package name */
    private int f19666f;
    @Nullable

    /* renamed from: g  reason: collision with root package name */
    private Drawable f19667g;

    /* renamed from: h  reason: collision with root package name */
    private int f19668h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f19669i = true;

    /* renamed from: j  reason: collision with root package name */
    private int f19670j = -1;

    /* renamed from: k  reason: collision with root package name */
    private int f19671k = -1;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    private c f19672l = com.bumptech.glide.signature.c.c();

    /* renamed from: m  reason: collision with root package name */
    private boolean f19673m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f19674n = true;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    private Drawable f19675o;

    /* renamed from: p  reason: collision with root package name */
    private int f19676p;
    @NonNull

    /* renamed from: q  reason: collision with root package name */
    private f f19677q = new f();
    @NonNull

    /* renamed from: r  reason: collision with root package name */
    private Map<Class<?>, i<?>> f19678r = new b();
    @NonNull

    /* renamed from: s  reason: collision with root package name */
    private Class<?> f19679s = Object.class;

    /* renamed from: t  reason: collision with root package name */
    private boolean f19680t;
    @Nullable

    /* renamed from: u  reason: collision with root package name */
    private Resources.Theme f19681u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f19682v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f19683w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f19684x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f19685y = true;

    /* renamed from: z  reason: collision with root package name */
    private boolean f19686z;

    /* JADX WARNING: type inference failed for: r3v0, types: [com.bumptech.glide.load.i<android.graphics.Bitmap>, com.bumptech.glide.load.i] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private T F0(@androidx.annotation.NonNull com.bumptech.glide.load.resource.bitmap.DownsampleStrategy r2, @androidx.annotation.NonNull com.bumptech.glide.load.i<android.graphics.Bitmap> r3) {
        /*
            r1 = this;
            r0 = 1
            com.bumptech.glide.request.a r2 = r1.G0(r2, r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.a.F0(com.bumptech.glide.load.resource.bitmap.DownsampleStrategy, com.bumptech.glide.load.i):com.bumptech.glide.request.a");
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [com.bumptech.glide.load.i<android.graphics.Bitmap>, com.bumptech.glide.load.i] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private T G0(@androidx.annotation.NonNull com.bumptech.glide.load.resource.bitmap.DownsampleStrategy r1, @androidx.annotation.NonNull com.bumptech.glide.load.i<android.graphics.Bitmap> r2, boolean r3) {
        /*
            r0 = this;
            if (r3 == 0) goto L_0x0007
            com.bumptech.glide.request.a r1 = r0.R0(r1, r2)
            goto L_0x000b
        L_0x0007:
            com.bumptech.glide.request.a r1 = r0.w0(r1, r2)
        L_0x000b:
            r2 = 1
            r1.f19685y = r2
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.a.G0(com.bumptech.glide.load.resource.bitmap.DownsampleStrategy, com.bumptech.glide.load.i, boolean):com.bumptech.glide.request.a");
    }

    private T H0() {
        return this;
    }

    private boolean h0(int i10) {
        return i0(this.f19661a, i10);
    }

    private static boolean i0(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [com.bumptech.glide.load.i<android.graphics.Bitmap>, com.bumptech.glide.load.i] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private T u0(@androidx.annotation.NonNull com.bumptech.glide.load.resource.bitmap.DownsampleStrategy r2, @androidx.annotation.NonNull com.bumptech.glide.load.i<android.graphics.Bitmap> r3) {
        /*
            r1 = this;
            r0 = 0
            com.bumptech.glide.request.a r2 = r1.G0(r2, r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.a.u0(com.bumptech.glide.load.resource.bitmap.DownsampleStrategy, com.bumptech.glide.load.i):com.bumptech.glide.request.a");
    }

    @CheckResult
    @NonNull
    public T A(@Nullable Drawable drawable) {
        if (this.f19682v) {
            return clone().A(drawable);
        }
        this.f19665e = drawable;
        this.f19666f = 0;
        this.f19661a = (this.f19661a | 16) & -33;
        return I0();
    }

    @CheckResult
    @NonNull
    public T A0(int i10, int i11) {
        if (this.f19682v) {
            return clone().A0(i10, i11);
        }
        this.f19671k = i10;
        this.f19670j = i11;
        this.f19661a |= 512;
        return I0();
    }

    @CheckResult
    @NonNull
    public T B(@DrawableRes int i10) {
        if (this.f19682v) {
            return clone().B(i10);
        }
        this.f19676p = i10;
        this.f19675o = null;
        this.f19661a = (this.f19661a | 16384) & -8193;
        return I0();
    }

    @CheckResult
    @NonNull
    public T B0(@DrawableRes int i10) {
        if (this.f19682v) {
            return clone().B0(i10);
        }
        this.f19668h = i10;
        this.f19667g = null;
        this.f19661a = (this.f19661a | 128) & -65;
        return I0();
    }

    @CheckResult
    @NonNull
    public T C(@Nullable Drawable drawable) {
        if (this.f19682v) {
            return clone().C(drawable);
        }
        this.f19675o = drawable;
        this.f19676p = 0;
        this.f19661a = (this.f19661a | 8192) & -16385;
        return I0();
    }

    @CheckResult
    @NonNull
    public T C0(@Nullable Drawable drawable) {
        if (this.f19682v) {
            return clone().C0(drawable);
        }
        this.f19667g = drawable;
        this.f19668h = 0;
        this.f19661a = (this.f19661a | 64) & -129;
        return I0();
    }

    @CheckResult
    @NonNull
    public T D() {
        return F0(DownsampleStrategy.f19282c, new y());
    }

    @CheckResult
    @NonNull
    public T D0(@NonNull Priority priority) {
        if (this.f19682v) {
            return clone().D0(priority);
        }
        this.f19664d = (Priority) m.d(priority);
        this.f19661a |= 8;
        return I0();
    }

    @CheckResult
    @NonNull
    public T E(@NonNull DecodeFormat decodeFormat) {
        m.d(decodeFormat);
        return J0(u.f19398g, decodeFormat).J0(com.bumptech.glide.load.resource.gif.i.f19504a, decodeFormat);
    }

    /* access modifiers changed from: package-private */
    public T E0(@NonNull e<?> eVar) {
        if (this.f19682v) {
            return clone().E0(eVar);
        }
        this.f19677q.e(eVar);
        return I0();
    }

    @CheckResult
    @NonNull
    public T F(@IntRange(from = 0) long j10) {
        return J0(VideoDecoder.f19298g, Long.valueOf(j10));
    }

    @NonNull
    public final h G() {
        return this.f19663c;
    }

    public final int H() {
        return this.f19666f;
    }

    @Nullable
    public final Drawable I() {
        return this.f19665e;
    }

    /* access modifiers changed from: protected */
    @NonNull
    public final T I0() {
        if (!this.f19680t) {
            return H0();
        }
        throw new IllegalStateException("You cannot modify locked T, consider clone()");
    }

    @Nullable
    public final Drawable J() {
        return this.f19675o;
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [com.bumptech.glide.load.e<Y>, com.bumptech.glide.load.e, java.lang.Object] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.CheckResult
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <Y> T J0(@androidx.annotation.NonNull com.bumptech.glide.load.e<Y> r2, @androidx.annotation.NonNull Y r3) {
        /*
            r1 = this;
            boolean r0 = r1.f19682v
            if (r0 == 0) goto L_0x000d
            com.bumptech.glide.request.a r0 = r1.clone()
            com.bumptech.glide.request.a r2 = r0.J0(r2, r3)
            return r2
        L_0x000d:
            com.bumptech.glide.util.m.d(r2)
            com.bumptech.glide.util.m.d(r3)
            com.bumptech.glide.load.f r0 = r1.f19677q
            r0.f(r2, r3)
            com.bumptech.glide.request.a r2 = r1.I0()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.a.J0(com.bumptech.glide.load.e, java.lang.Object):com.bumptech.glide.request.a");
    }

    public final int K() {
        return this.f19676p;
    }

    @CheckResult
    @NonNull
    public T K0(@NonNull c cVar) {
        if (this.f19682v) {
            return clone().K0(cVar);
        }
        this.f19672l = (c) m.d(cVar);
        this.f19661a |= 1024;
        return I0();
    }

    public final boolean L() {
        return this.f19684x;
    }

    @CheckResult
    @NonNull
    public T L0(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        if (this.f19682v) {
            return clone().L0(f10);
        }
        if (f10 < 0.0f || f10 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f19662b = f10;
        this.f19661a |= 2;
        return I0();
    }

    @NonNull
    public final f M() {
        return this.f19677q;
    }

    @CheckResult
    @NonNull
    public T M0(boolean z10) {
        if (this.f19682v) {
            return clone().M0(true);
        }
        this.f19669i = !z10;
        this.f19661a |= 256;
        return I0();
    }

    public final int N() {
        return this.f19670j;
    }

    @CheckResult
    @NonNull
    public T N0(@Nullable Resources.Theme theme) {
        if (this.f19682v) {
            return clone().N0(theme);
        }
        this.f19681u = theme;
        if (theme != null) {
            this.f19661a |= 32768;
            return J0(k.f19440b, theme);
        }
        this.f19661a &= -32769;
        return E0(k.f19440b);
    }

    public final int O() {
        return this.f19671k;
    }

    @CheckResult
    @NonNull
    public T O0(@IntRange(from = 0) int i10) {
        return J0(com.bumptech.glide.load.model.stream.b.f19201b, Integer.valueOf(i10));
    }

    @Nullable
    public final Drawable P() {
        return this.f19667g;
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [com.bumptech.glide.load.i<android.graphics.Bitmap>, com.bumptech.glide.load.i] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.CheckResult
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public T P0(@androidx.annotation.NonNull com.bumptech.glide.load.i<android.graphics.Bitmap> r2) {
        /*
            r1 = this;
            r0 = 1
            com.bumptech.glide.request.a r2 = r1.Q0(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.a.P0(com.bumptech.glide.load.i):com.bumptech.glide.request.a");
    }

    public final int Q() {
        return this.f19668h;
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [com.bumptech.glide.load.i<android.graphics.Bitmap>, com.bumptech.glide.load.i] */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public T Q0(@androidx.annotation.NonNull com.bumptech.glide.load.i<android.graphics.Bitmap> r3, boolean r4) {
        /*
            r2 = this;
            boolean r0 = r2.f19682v
            if (r0 == 0) goto L_0x000d
            com.bumptech.glide.request.a r0 = r2.clone()
            com.bumptech.glide.request.a r3 = r0.Q0(r3, r4)
            return r3
        L_0x000d:
            com.bumptech.glide.load.resource.bitmap.w r0 = new com.bumptech.glide.load.resource.bitmap.w
            r0.<init>(r3, r4)
            java.lang.Class<android.graphics.Bitmap> r1 = android.graphics.Bitmap.class
            r2.T0(r1, r3, r4)
            java.lang.Class<android.graphics.drawable.Drawable> r1 = android.graphics.drawable.Drawable.class
            r2.T0(r1, r0, r4)
            java.lang.Class<android.graphics.drawable.BitmapDrawable> r1 = android.graphics.drawable.BitmapDrawable.class
            com.bumptech.glide.load.i r0 = r0.c()
            r2.T0(r1, r0, r4)
            com.bumptech.glide.load.resource.gif.f r0 = new com.bumptech.glide.load.resource.gif.f
            r0.<init>(r3)
            java.lang.Class<com.bumptech.glide.load.resource.gif.c> r3 = com.bumptech.glide.load.resource.gif.c.class
            r2.T0(r3, r0, r4)
            com.bumptech.glide.request.a r3 = r2.I0()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.a.Q0(com.bumptech.glide.load.i, boolean):com.bumptech.glide.request.a");
    }

    @NonNull
    public final Priority R() {
        return this.f19664d;
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [com.bumptech.glide.load.i<android.graphics.Bitmap>, com.bumptech.glide.load.i] */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.CheckResult
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final T R0(@androidx.annotation.NonNull com.bumptech.glide.load.resource.bitmap.DownsampleStrategy r2, @androidx.annotation.NonNull com.bumptech.glide.load.i<android.graphics.Bitmap> r3) {
        /*
            r1 = this;
            boolean r0 = r1.f19682v
            if (r0 == 0) goto L_0x000d
            com.bumptech.glide.request.a r0 = r1.clone()
            com.bumptech.glide.request.a r2 = r0.R0(r2, r3)
            return r2
        L_0x000d:
            r1.w(r2)
            com.bumptech.glide.request.a r2 = r1.P0(r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.a.R0(com.bumptech.glide.load.resource.bitmap.DownsampleStrategy, com.bumptech.glide.load.i):com.bumptech.glide.request.a");
    }

    @NonNull
    public final Class<?> S() {
        return this.f19679s;
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [java.lang.Class<Y>, java.lang.Class] */
    /* JADX WARNING: type inference failed for: r3v0, types: [com.bumptech.glide.load.i<Y>, com.bumptech.glide.load.i] */
    /* JADX WARNING: Unknown variable types count: 2 */
    @androidx.annotation.CheckResult
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <Y> T S0(@androidx.annotation.NonNull java.lang.Class<Y> r2, @androidx.annotation.NonNull com.bumptech.glide.load.i<Y> r3) {
        /*
            r1 = this;
            r0 = 1
            com.bumptech.glide.request.a r2 = r1.T0(r2, r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.a.S0(java.lang.Class, com.bumptech.glide.load.i):com.bumptech.glide.request.a");
    }

    @NonNull
    public final c T() {
        return this.f19672l;
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [java.lang.Class<Y>, java.lang.Object, java.lang.Class] */
    /* JADX WARNING: type inference failed for: r3v0, types: [com.bumptech.glide.load.i<Y>, java.lang.Object, com.bumptech.glide.load.i] */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Unknown variable types count: 2 */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <Y> T T0(@androidx.annotation.NonNull java.lang.Class<Y> r2, @androidx.annotation.NonNull com.bumptech.glide.load.i<Y> r3, boolean r4) {
        /*
            r1 = this;
            boolean r0 = r1.f19682v
            if (r0 == 0) goto L_0x000d
            com.bumptech.glide.request.a r0 = r1.clone()
            com.bumptech.glide.request.a r2 = r0.T0(r2, r3, r4)
            return r2
        L_0x000d:
            com.bumptech.glide.util.m.d(r2)
            com.bumptech.glide.util.m.d(r3)
            java.util.Map<java.lang.Class<?>, com.bumptech.glide.load.i<?>> r0 = r1.f19678r
            r0.put(r2, r3)
            int r2 = r1.f19661a
            r2 = r2 | 2048(0x800, float:2.87E-42)
            r3 = 1
            r1.f19674n = r3
            r0 = 65536(0x10000, float:9.18355E-41)
            r2 = r2 | r0
            r1.f19661a = r2
            r0 = 0
            r1.f19685y = r0
            if (r4 == 0) goto L_0x0030
            r4 = 131072(0x20000, float:1.83671E-40)
            r2 = r2 | r4
            r1.f19661a = r2
            r1.f19673m = r3
        L_0x0030:
            com.bumptech.glide.request.a r2 = r1.I0()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.a.T0(java.lang.Class, com.bumptech.glide.load.i, boolean):com.bumptech.glide.request.a");
    }

    public final float U() {
        return this.f19662b;
    }

    @CheckResult
    @NonNull
    public T U0(@NonNull i<Bitmap>... iVarArr) {
        return iVarArr.length > 1 ? Q0(new d((i<T>[]) iVarArr), true) : iVarArr.length == 1 ? P0(iVarArr[0]) : I0();
    }

    @Nullable
    public final Resources.Theme V() {
        return this.f19681u;
    }

    @CheckResult
    @NonNull
    @Deprecated
    public T V0(@NonNull i<Bitmap>... iVarArr) {
        return Q0(new d((i<T>[]) iVarArr), true);
    }

    @NonNull
    public final Map<Class<?>, i<?>> W() {
        return this.f19678r;
    }

    @CheckResult
    @NonNull
    public T W0(boolean z10) {
        if (this.f19682v) {
            return clone().W0(z10);
        }
        this.f19686z = z10;
        this.f19661a |= 1048576;
        return I0();
    }

    public final boolean X() {
        return this.f19686z;
    }

    @CheckResult
    @NonNull
    public T X0(boolean z10) {
        if (this.f19682v) {
            return clone().X0(z10);
        }
        this.f19683w = z10;
        this.f19661a |= 262144;
        return I0();
    }

    public final boolean Y() {
        return this.f19683w;
    }

    /* access modifiers changed from: protected */
    public final boolean Z() {
        return this.f19682v;
    }

    @CheckResult
    @NonNull
    public T a(@NonNull a<?> aVar) {
        if (this.f19682v) {
            return clone().a(aVar);
        }
        if (i0(aVar.f19661a, 2)) {
            this.f19662b = aVar.f19662b;
        }
        if (i0(aVar.f19661a, 262144)) {
            this.f19683w = aVar.f19683w;
        }
        if (i0(aVar.f19661a, 1048576)) {
            this.f19686z = aVar.f19686z;
        }
        if (i0(aVar.f19661a, 4)) {
            this.f19663c = aVar.f19663c;
        }
        if (i0(aVar.f19661a, 8)) {
            this.f19664d = aVar.f19664d;
        }
        if (i0(aVar.f19661a, 16)) {
            this.f19665e = aVar.f19665e;
            this.f19666f = 0;
            this.f19661a &= -33;
        }
        if (i0(aVar.f19661a, 32)) {
            this.f19666f = aVar.f19666f;
            this.f19665e = null;
            this.f19661a &= -17;
        }
        if (i0(aVar.f19661a, 64)) {
            this.f19667g = aVar.f19667g;
            this.f19668h = 0;
            this.f19661a &= -129;
        }
        if (i0(aVar.f19661a, 128)) {
            this.f19668h = aVar.f19668h;
            this.f19667g = null;
            this.f19661a &= -65;
        }
        if (i0(aVar.f19661a, 256)) {
            this.f19669i = aVar.f19669i;
        }
        if (i0(aVar.f19661a, 512)) {
            this.f19671k = aVar.f19671k;
            this.f19670j = aVar.f19670j;
        }
        if (i0(aVar.f19661a, 1024)) {
            this.f19672l = aVar.f19672l;
        }
        if (i0(aVar.f19661a, 4096)) {
            this.f19679s = aVar.f19679s;
        }
        if (i0(aVar.f19661a, 8192)) {
            this.f19675o = aVar.f19675o;
            this.f19676p = 0;
            this.f19661a &= -16385;
        }
        if (i0(aVar.f19661a, 16384)) {
            this.f19676p = aVar.f19676p;
            this.f19675o = null;
            this.f19661a &= -8193;
        }
        if (i0(aVar.f19661a, 32768)) {
            this.f19681u = aVar.f19681u;
        }
        if (i0(aVar.f19661a, 65536)) {
            this.f19674n = aVar.f19674n;
        }
        if (i0(aVar.f19661a, 131072)) {
            this.f19673m = aVar.f19673m;
        }
        if (i0(aVar.f19661a, 2048)) {
            this.f19678r.putAll(aVar.f19678r);
            this.f19685y = aVar.f19685y;
        }
        if (i0(aVar.f19661a, 524288)) {
            this.f19684x = aVar.f19684x;
        }
        if (!this.f19674n) {
            this.f19678r.clear();
            this.f19673m = false;
            this.f19661a = this.f19661a & -2049 & -131073;
            this.f19685y = true;
        }
        this.f19661a |= aVar.f19661a;
        this.f19677q.d(aVar.f19677q);
        return I0();
    }

    public final boolean a0() {
        return h0(4);
    }

    public final boolean c0() {
        return this.f19680t;
    }

    public final boolean e0() {
        return this.f19669i;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(aVar.f19662b, this.f19662b) == 0 && this.f19666f == aVar.f19666f && n.d(this.f19665e, aVar.f19665e) && this.f19668h == aVar.f19668h && n.d(this.f19667g, aVar.f19667g) && this.f19676p == aVar.f19676p && n.d(this.f19675o, aVar.f19675o) && this.f19669i == aVar.f19669i && this.f19670j == aVar.f19670j && this.f19671k == aVar.f19671k && this.f19673m == aVar.f19673m && this.f19674n == aVar.f19674n && this.f19683w == aVar.f19683w && this.f19684x == aVar.f19684x && this.f19663c.equals(aVar.f19663c) && this.f19664d == aVar.f19664d && this.f19677q.equals(aVar.f19677q) && this.f19678r.equals(aVar.f19678r) && this.f19679s.equals(aVar.f19679s) && n.d(this.f19672l, aVar.f19672l) && n.d(this.f19681u, aVar.f19681u);
    }

    public final boolean f0() {
        return h0(8);
    }

    /* access modifiers changed from: package-private */
    public boolean g0() {
        return this.f19685y;
    }

    @NonNull
    public T h() {
        if (!this.f19680t || this.f19682v) {
            this.f19682v = true;
            return o0();
        }
        throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
    }

    public int hashCode() {
        return n.q(this.f19681u, n.q(this.f19672l, n.q(this.f19679s, n.q(this.f19678r, n.q(this.f19677q, n.q(this.f19664d, n.q(this.f19663c, n.s(this.f19684x, n.s(this.f19683w, n.s(this.f19674n, n.s(this.f19673m, n.p(this.f19671k, n.p(this.f19670j, n.s(this.f19669i, n.q(this.f19675o, n.p(this.f19676p, n.q(this.f19667g, n.p(this.f19668h, n.q(this.f19665e, n.p(this.f19666f, n.m(this.f19662b)))))))))))))))))))));
    }

    @CheckResult
    @NonNull
    public T i() {
        return R0(DownsampleStrategy.f19284e, new com.bumptech.glide.load.resource.bitmap.m());
    }

    @CheckResult
    @NonNull
    public T j() {
        return F0(DownsampleStrategy.f19283d, new com.bumptech.glide.load.resource.bitmap.n());
    }

    public final boolean j0() {
        return h0(256);
    }

    @CheckResult
    @NonNull
    public T k() {
        return R0(DownsampleStrategy.f19283d, new o());
    }

    public final boolean k0() {
        return this.f19674n;
    }

    public final boolean l0() {
        return this.f19673m;
    }

    public final boolean m0() {
        return h0(2048);
    }

    @CheckResult
    /* renamed from: n */
    public T clone() {
        try {
            T t10 = (a) super.clone();
            f fVar = new f();
            t10.f19677q = fVar;
            fVar.d(this.f19677q);
            b bVar = new b();
            t10.f19678r = bVar;
            bVar.putAll(this.f19678r);
            t10.f19680t = false;
            t10.f19682v = false;
            return t10;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public final boolean n0() {
        return n.w(this.f19671k, this.f19670j);
    }

    @NonNull
    public T o0() {
        this.f19680t = true;
        return H0();
    }

    @CheckResult
    @NonNull
    public T p0(boolean z10) {
        if (this.f19682v) {
            return clone().p0(z10);
        }
        this.f19684x = z10;
        this.f19661a |= 524288;
        return I0();
    }

    @CheckResult
    @NonNull
    public T q(@NonNull Class<?> cls) {
        if (this.f19682v) {
            return clone().q(cls);
        }
        this.f19679s = (Class) m.d(cls);
        this.f19661a |= 4096;
        return I0();
    }

    @CheckResult
    @NonNull
    public T q0() {
        return w0(DownsampleStrategy.f19284e, new com.bumptech.glide.load.resource.bitmap.m());
    }

    @CheckResult
    @NonNull
    public T r0() {
        return u0(DownsampleStrategy.f19283d, new com.bumptech.glide.load.resource.bitmap.n());
    }

    @CheckResult
    @NonNull
    public T s() {
        return J0(u.f19402k, Boolean.FALSE);
    }

    @CheckResult
    @NonNull
    public T s0() {
        return w0(DownsampleStrategy.f19284e, new o());
    }

    @CheckResult
    @NonNull
    public T t(@NonNull h hVar) {
        if (this.f19682v) {
            return clone().t(hVar);
        }
        this.f19663c = (h) m.d(hVar);
        this.f19661a |= 4;
        return I0();
    }

    @CheckResult
    @NonNull
    public T t0() {
        return u0(DownsampleStrategy.f19282c, new y());
    }

    @CheckResult
    @NonNull
    public T u() {
        return J0(com.bumptech.glide.load.resource.gif.i.f19505b, Boolean.TRUE);
    }

    @CheckResult
    @NonNull
    public T v() {
        if (this.f19682v) {
            return clone().v();
        }
        this.f19678r.clear();
        this.f19673m = false;
        this.f19674n = false;
        this.f19661a = (this.f19661a & -2049 & -131073) | 65536;
        this.f19685y = true;
        return I0();
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [com.bumptech.glide.load.i<android.graphics.Bitmap>, com.bumptech.glide.load.i] */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.CheckResult
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public T v0(@androidx.annotation.NonNull com.bumptech.glide.load.i<android.graphics.Bitmap> r2) {
        /*
            r1 = this;
            r0 = 0
            com.bumptech.glide.request.a r2 = r1.Q0(r2, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.a.v0(com.bumptech.glide.load.i):com.bumptech.glide.request.a");
    }

    @CheckResult
    @NonNull
    public T w(@NonNull DownsampleStrategy downsampleStrategy) {
        return J0(DownsampleStrategy.f19287h, m.d(downsampleStrategy));
    }

    /* JADX WARNING: type inference failed for: r3v0, types: [com.bumptech.glide.load.i<android.graphics.Bitmap>, com.bumptech.glide.load.i] */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Unknown variable types count: 1 */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final T w0(@androidx.annotation.NonNull com.bumptech.glide.load.resource.bitmap.DownsampleStrategy r2, @androidx.annotation.NonNull com.bumptech.glide.load.i<android.graphics.Bitmap> r3) {
        /*
            r1 = this;
            boolean r0 = r1.f19682v
            if (r0 == 0) goto L_0x000d
            com.bumptech.glide.request.a r0 = r1.clone()
            com.bumptech.glide.request.a r2 = r0.w0(r2, r3)
            return r2
        L_0x000d:
            r1.w(r2)
            r2 = 0
            com.bumptech.glide.request.a r2 = r1.Q0(r3, r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.a.w0(com.bumptech.glide.load.resource.bitmap.DownsampleStrategy, com.bumptech.glide.load.i):com.bumptech.glide.request.a");
    }

    @CheckResult
    @NonNull
    public T x(@NonNull Bitmap.CompressFormat compressFormat) {
        return J0(com.bumptech.glide.load.resource.bitmap.e.f19353c, m.d(compressFormat));
    }

    @CheckResult
    @NonNull
    public T y(@IntRange(from = 0, to = 100) int i10) {
        return J0(com.bumptech.glide.load.resource.bitmap.e.f19352b, Integer.valueOf(i10));
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [java.lang.Class<Y>, java.lang.Class] */
    /* JADX WARNING: type inference failed for: r3v0, types: [com.bumptech.glide.load.i<Y>, com.bumptech.glide.load.i] */
    /* JADX WARNING: Unknown variable types count: 2 */
    @androidx.annotation.CheckResult
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <Y> T y0(@androidx.annotation.NonNull java.lang.Class<Y> r2, @androidx.annotation.NonNull com.bumptech.glide.load.i<Y> r3) {
        /*
            r1 = this;
            r0 = 0
            com.bumptech.glide.request.a r2 = r1.T0(r2, r3, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.request.a.y0(java.lang.Class, com.bumptech.glide.load.i):com.bumptech.glide.request.a");
    }

    @CheckResult
    @NonNull
    public T z(@DrawableRes int i10) {
        if (this.f19682v) {
            return clone().z(i10);
        }
        this.f19666f = i10;
        this.f19665e = null;
        this.f19661a = (this.f19661a | 32) & -17;
        return I0();
    }

    @CheckResult
    @NonNull
    public T z0(int i10) {
        return A0(i10, i10);
    }
}
