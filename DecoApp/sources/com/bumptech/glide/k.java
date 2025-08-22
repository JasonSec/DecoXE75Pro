package com.bumptech.glide;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import androidx.annotation.CheckResult;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import com.bumptech.glide.request.RequestCoordinator;
import com.bumptech.glide.request.SingleRequest;
import com.bumptech.glide.request.b;
import com.bumptech.glide.request.d;
import com.bumptech.glide.request.e;
import com.bumptech.glide.request.f;
import com.bumptech.glide.request.g;
import com.bumptech.glide.request.h;
import com.bumptech.glide.request.target.p;
import com.bumptech.glide.request.target.r;
import com.bumptech.glide.util.m;
import com.bumptech.glide.util.n;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

public class k<TranscodeType> extends com.bumptech.glide.request.a<k<TranscodeType>> implements Cloneable, h<k<TranscodeType>> {
    protected static final h E3 = ((h) ((h) ((h) new h().t(com.bumptech.glide.load.engine.h.f18949c)).D0(Priority.LOW)).M0(true));
    private boolean O2;
    private final e V1;
    private boolean V2;
    @NonNull

    /* renamed from: b2  reason: collision with root package name */
    private m<?, ? super TranscodeType> f18590b2;

    /* renamed from: i1  reason: collision with root package name */
    private final Context f18591i1;
    @Nullable

    /* renamed from: i2  reason: collision with root package name */
    private Object f18592i2;

    /* renamed from: v1  reason: collision with root package name */
    private final l f18593v1;
    @Nullable

    /* renamed from: v2  reason: collision with root package name */
    private List<g<TranscodeType>> f18594v2;
    @Nullable

    /* renamed from: w2  reason: collision with root package name */
    private k<TranscodeType> f18595w2;

    /* renamed from: w3  reason: collision with root package name */
    private boolean f18596w3;

    /* renamed from: x1  reason: collision with root package name */
    private final Class<TranscodeType> f18597x1;
    @Nullable

    /* renamed from: x2  reason: collision with root package name */
    private k<TranscodeType> f18598x2;

    /* renamed from: y1  reason: collision with root package name */
    private final c f18599y1;
    @Nullable

    /* renamed from: y2  reason: collision with root package name */
    private Float f18600y2;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f18601a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f18602b;

        /* JADX WARNING: Can't wrap try/catch for region: R(27:0|(2:1|2)|3|(2:5|6)|7|9|10|11|(2:13|14)|15|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|34) */
        /* JADX WARNING: Can't wrap try/catch for region: R(29:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|34) */
        /* JADX WARNING: Can't wrap try/catch for region: R(30:0|1|2|3|5|6|7|9|10|11|13|14|15|17|18|19|20|21|22|23|24|25|26|27|28|29|30|31|32|34) */
        /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0044 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x004e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:23:0x0058 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x0062 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x006d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x0078 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:31:0x0083 */
        static {
            /*
                com.bumptech.glide.Priority[] r0 = com.bumptech.glide.Priority.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f18602b = r0
                r1 = 1
                com.bumptech.glide.Priority r2 = com.bumptech.glide.Priority.LOW     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f18602b     // Catch:{ NoSuchFieldError -> 0x001d }
                com.bumptech.glide.Priority r3 = com.bumptech.glide.Priority.NORMAL     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = f18602b     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.bumptech.glide.Priority r4 = com.bumptech.glide.Priority.HIGH     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = f18602b     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.bumptech.glide.Priority r5 = com.bumptech.glide.Priority.IMMEDIATE     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                android.widget.ImageView$ScaleType[] r4 = android.widget.ImageView.ScaleType.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                f18601a = r4
                android.widget.ImageView$ScaleType r5 = android.widget.ImageView.ScaleType.CENTER_CROP     // Catch:{ NoSuchFieldError -> 0x0044 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0044 }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x0044 }
            L_0x0044:
                int[] r1 = f18601a     // Catch:{ NoSuchFieldError -> 0x004e }
                android.widget.ImageView$ScaleType r4 = android.widget.ImageView.ScaleType.CENTER_INSIDE     // Catch:{ NoSuchFieldError -> 0x004e }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r1[r4] = r0     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                int[] r0 = f18601a     // Catch:{ NoSuchFieldError -> 0x0058 }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_CENTER     // Catch:{ NoSuchFieldError -> 0x0058 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0058 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0058 }
            L_0x0058:
                int[] r0 = f18601a     // Catch:{ NoSuchFieldError -> 0x0062 }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_START     // Catch:{ NoSuchFieldError -> 0x0062 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0062 }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x0062 }
            L_0x0062:
                int[] r0 = f18601a     // Catch:{ NoSuchFieldError -> 0x006d }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_END     // Catch:{ NoSuchFieldError -> 0x006d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006d }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006d }
            L_0x006d:
                int[] r0 = f18601a     // Catch:{ NoSuchFieldError -> 0x0078 }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.FIT_XY     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                int[] r0 = f18601a     // Catch:{ NoSuchFieldError -> 0x0083 }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.CENTER     // Catch:{ NoSuchFieldError -> 0x0083 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0083 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0083 }
            L_0x0083:
                int[] r0 = f18601a     // Catch:{ NoSuchFieldError -> 0x008f }
                android.widget.ImageView$ScaleType r1 = android.widget.ImageView.ScaleType.MATRIX     // Catch:{ NoSuchFieldError -> 0x008f }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x008f }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x008f }
            L_0x008f:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.k.a.<clinit>():void");
        }
    }

    @SuppressLint({"CheckResult"})
    protected k(@NonNull c cVar, l lVar, Class<TranscodeType> cls, Context context) {
        this.O2 = true;
        this.f18599y1 = cVar;
        this.f18593v1 = lVar;
        this.f18597x1 = cls;
        this.f18591i1 = context;
        this.f18590b2 = lVar.E(cls);
        this.V1 = cVar.k();
        p1(lVar.C());
        a(lVar.D());
    }

    @SuppressLint({"CheckResult"})
    protected k(Class<TranscodeType> cls, k<?> kVar) {
        this(kVar.f18599y1, kVar.f18593v1, cls, kVar.f18591i1);
        this.f18592i2 = kVar.f18592i2;
        this.V2 = kVar.V2;
        a(kVar);
    }

    @NonNull
    private k<TranscodeType> H1(@Nullable Object obj) {
        if (Z()) {
            return n().H1(obj);
        }
        this.f18592i2 = obj;
        this.V2 = true;
        return (k) I0();
    }

    private k<TranscodeType> I1(@Nullable Uri uri, k<TranscodeType> kVar) {
        return (uri == null || !"android.resource".equals(uri.getScheme())) ? kVar : a1(kVar);
    }

    private e J1(Object obj, p<TranscodeType> pVar, g<TranscodeType> gVar, com.bumptech.glide.request.a<?> aVar, RequestCoordinator requestCoordinator, m<?, ? super TranscodeType> mVar, Priority priority, int i10, int i11, Executor executor) {
        Context context = this.f18591i1;
        e eVar = this.V1;
        return SingleRequest.y(context, eVar, obj, this.f18592i2, this.f18597x1, aVar, i10, i11, priority, pVar, gVar, this.f18594v2, requestCoordinator, eVar.f(), mVar.d(), executor);
    }

    private k<TranscodeType> a1(k<TranscodeType> kVar) {
        return (k) ((k) kVar.N0(this.f18591i1.getTheme())).K0(com.bumptech.glide.signature.a.c(this.f18591i1));
    }

    private e b1(p<TranscodeType> pVar, @Nullable g<TranscodeType> gVar, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        return c1(new Object(), pVar, gVar, (RequestCoordinator) null, this.f18590b2, aVar.R(), aVar.O(), aVar.N(), aVar, executor);
    }

    private e c1(Object obj, p<TranscodeType> pVar, @Nullable g<TranscodeType> gVar, @Nullable RequestCoordinator requestCoordinator, m<?, ? super TranscodeType> mVar, Priority priority, int i10, int i11, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        b bVar;
        b bVar2;
        if (this.f18598x2 != null) {
            bVar2 = new b(obj, requestCoordinator);
            bVar = bVar2;
        } else {
            Object obj2 = obj;
            bVar = null;
            bVar2 = requestCoordinator;
        }
        e d12 = d1(obj, pVar, gVar, bVar2, mVar, priority, i10, i11, aVar, executor);
        if (bVar == null) {
            return d12;
        }
        int O = this.f18598x2.O();
        int N = this.f18598x2.N();
        if (n.w(i10, i11) && !this.f18598x2.n0()) {
            O = aVar.O();
            N = aVar.N();
        }
        k<TranscodeType> kVar = this.f18598x2;
        b bVar3 = bVar;
        bVar3.o(d12, kVar.c1(obj, pVar, gVar, bVar3, kVar.f18590b2, kVar.R(), O, N, this.f18598x2, executor));
        return bVar3;
    }

    /* JADX WARNING: type inference failed for: r27v0, types: [com.bumptech.glide.request.a, com.bumptech.glide.request.a<?>] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.bumptech.glide.request.e d1(java.lang.Object r19, com.bumptech.glide.request.target.p<TranscodeType> r20, com.bumptech.glide.request.g<TranscodeType> r21, @androidx.annotation.Nullable com.bumptech.glide.request.RequestCoordinator r22, com.bumptech.glide.m<?, ? super TranscodeType> r23, com.bumptech.glide.Priority r24, int r25, int r26, com.bumptech.glide.request.a<?> r27, java.util.concurrent.Executor r28) {
        /*
            r18 = this;
            r11 = r18
            r12 = r19
            r5 = r22
            r13 = r24
            com.bumptech.glide.k<TranscodeType> r0 = r11.f18595w2
            if (r0 == 0) goto L_0x0094
            boolean r1 = r11.f18596w3
            if (r1 != 0) goto L_0x008c
            com.bumptech.glide.m<?, ? super TranscodeType> r1 = r0.f18590b2
            boolean r2 = r0.O2
            if (r2 == 0) goto L_0x0019
            r14 = r23
            goto L_0x001a
        L_0x0019:
            r14 = r1
        L_0x001a:
            boolean r0 = r0.f0()
            if (r0 == 0) goto L_0x0027
            com.bumptech.glide.k<TranscodeType> r0 = r11.f18595w2
            com.bumptech.glide.Priority r0 = r0.R()
            goto L_0x002b
        L_0x0027:
            com.bumptech.glide.Priority r0 = r11.o1(r13)
        L_0x002b:
            r15 = r0
            com.bumptech.glide.k<TranscodeType> r0 = r11.f18595w2
            int r0 = r0.O()
            com.bumptech.glide.k<TranscodeType> r1 = r11.f18595w2
            int r1 = r1.N()
            boolean r2 = com.bumptech.glide.util.n.w(r25, r26)
            if (r2 == 0) goto L_0x004e
            com.bumptech.glide.k<TranscodeType> r2 = r11.f18595w2
            boolean r2 = r2.n0()
            if (r2 != 0) goto L_0x004e
            int r0 = r27.O()
            int r1 = r27.N()
        L_0x004e:
            r16 = r0
            r17 = r1
            com.bumptech.glide.request.j r10 = new com.bumptech.glide.request.j
            r10.<init>(r12, r5)
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r27
            r5 = r10
            r6 = r23
            r7 = r24
            r8 = r25
            r9 = r26
            r13 = r10
            r10 = r28
            com.bumptech.glide.request.e r10 = r0.J1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r0 = 1
            r11.f18596w3 = r0
            com.bumptech.glide.k<TranscodeType> r9 = r11.f18595w2
            r0 = r9
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r8 = r17
            r12 = r10
            r10 = r28
            com.bumptech.glide.request.e r0 = r0.c1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r1 = 0
            r11.f18596w3 = r1
            r13.n(r12, r0)
            return r13
        L_0x008c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "You cannot use a request as both the main request and a thumbnail, consider using clone() on the request(s) passed to thumbnail()"
            r0.<init>(r1)
            throw r0
        L_0x0094:
            java.lang.Float r0 = r11.f18600y2
            if (r0 == 0) goto L_0x00d4
            com.bumptech.glide.request.j r14 = new com.bumptech.glide.request.j
            r14.<init>(r12, r5)
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r27
            r5 = r14
            r6 = r23
            r7 = r24
            r8 = r25
            r9 = r26
            r10 = r28
            com.bumptech.glide.request.e r15 = r0.J1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            com.bumptech.glide.request.a r0 = r27.clone()
            java.lang.Float r1 = r11.f18600y2
            float r1 = r1.floatValue()
            com.bumptech.glide.request.a r4 = r0.L0(r1)
            com.bumptech.glide.Priority r7 = r11.o1(r13)
            r0 = r18
            r1 = r19
            com.bumptech.glide.request.e r0 = r0.J1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            r14.n(r15, r0)
            return r14
        L_0x00d4:
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r27
            r5 = r22
            r6 = r23
            r7 = r24
            r8 = r25
            r9 = r26
            r10 = r28
            com.bumptech.glide.request.e r0 = r0.J1(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bumptech.glide.k.d1(java.lang.Object, com.bumptech.glide.request.target.p, com.bumptech.glide.request.g, com.bumptech.glide.request.RequestCoordinator, com.bumptech.glide.m, com.bumptech.glide.Priority, int, int, com.bumptech.glide.request.a, java.util.concurrent.Executor):com.bumptech.glide.request.e");
    }

    private k<TranscodeType> f1() {
        return n().j1((k) null).Q1((k) null);
    }

    @NonNull
    private Priority o1(@NonNull Priority priority) {
        int i10 = a.f18602b[priority.ordinal()];
        if (i10 == 1) {
            return Priority.NORMAL;
        }
        if (i10 == 2) {
            return Priority.HIGH;
        }
        if (i10 == 3 || i10 == 4) {
            return Priority.IMMEDIATE;
        }
        throw new IllegalArgumentException("unknown priority: " + R());
    }

    @SuppressLint({"CheckResult"})
    private void p1(List<g<Object>> list) {
        for (g<Object> Y0 : list) {
            Y0(Y0);
        }
    }

    private <Y extends p<TranscodeType>> Y s1(@NonNull Y y10, @Nullable g<TranscodeType> gVar, com.bumptech.glide.request.a<?> aVar, Executor executor) {
        m.d(y10);
        if (this.V2) {
            e b12 = b1(y10, gVar, aVar, executor);
            e i10 = y10.i();
            if (!b12.i(i10) || w1(aVar, i10)) {
                this.f18593v1.z(y10);
                y10.m(b12);
                this.f18593v1.Y(y10, b12);
                return y10;
            }
            if (!((e) m.d(i10)).isRunning()) {
                i10.d();
            }
            return y10;
        }
        throw new IllegalArgumentException("You must call #load() before calling #into()");
    }

    private boolean w1(com.bumptech.glide.request.a<?> aVar, e eVar) {
        return !aVar.e0() && eVar.h();
    }

    @CheckResult
    @NonNull
    /* renamed from: A1 */
    public k<TranscodeType> d(@Nullable Uri uri) {
        return I1(uri, H1(uri));
    }

    @CheckResult
    @NonNull
    /* renamed from: B1 */
    public k<TranscodeType> f(@Nullable File file) {
        return H1(file);
    }

    @CheckResult
    @NonNull
    /* renamed from: C1 */
    public k<TranscodeType> p(@RawRes @DrawableRes @Nullable Integer num) {
        return a1(H1(num));
    }

    @CheckResult
    @NonNull
    /* renamed from: D1 */
    public k<TranscodeType> o(@Nullable Object obj) {
        return H1(obj);
    }

    @CheckResult
    @NonNull
    /* renamed from: E1 */
    public k<TranscodeType> r(@Nullable String str) {
        return H1(str);
    }

    @CheckResult
    @Deprecated
    /* renamed from: F1 */
    public k<TranscodeType> b(@Nullable URL url) {
        return H1(url);
    }

    @CheckResult
    @NonNull
    /* renamed from: G1 */
    public k<TranscodeType> e(@Nullable byte[] bArr) {
        k<TranscodeType> H1 = H1(bArr);
        if (!H1.a0()) {
            H1 = H1.a(h.d1(com.bumptech.glide.load.engine.h.f18948b));
        }
        return !H1.j0() ? H1.a(h.z1(true)) : H1;
    }

    @NonNull
    public p<TranscodeType> K1() {
        return M1(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @NonNull
    public p<TranscodeType> M1(int i10, int i11) {
        return r1(com.bumptech.glide.request.target.m.c(this.f18593v1, i10, i11));
    }

    @NonNull
    public d<TranscodeType> N1() {
        return O1(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @NonNull
    public d<TranscodeType> O1(int i10, int i11) {
        f fVar = new f(i10, i11);
        return (d) t1(fVar, fVar, com.bumptech.glide.util.f.a());
    }

    @CheckResult
    @NonNull
    @Deprecated
    public k<TranscodeType> P1(float f10) {
        if (Z()) {
            return n().P1(f10);
        }
        if (f10 < 0.0f || f10 > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f18600y2 = Float.valueOf(f10);
        return (k) I0();
    }

    @CheckResult
    @NonNull
    public k<TranscodeType> Q1(@Nullable k<TranscodeType> kVar) {
        if (Z()) {
            return n().Q1(kVar);
        }
        this.f18595w2 = kVar;
        return (k) I0();
    }

    @CheckResult
    @NonNull
    public k<TranscodeType> R1(@Nullable List<k<TranscodeType>> list) {
        k kVar = null;
        if (list == null || list.isEmpty()) {
            return Q1((k) null);
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            k kVar2 = list.get(size);
            if (kVar2 != null) {
                kVar = kVar == null ? kVar2 : kVar2.Q1(kVar);
            }
        }
        return Q1(kVar);
    }

    @CheckResult
    @NonNull
    public k<TranscodeType> S1(@Nullable k<TranscodeType>... kVarArr) {
        return (kVarArr == null || kVarArr.length == 0) ? Q1((k) null) : R1(Arrays.asList(kVarArr));
    }

    @CheckResult
    @NonNull
    public k<TranscodeType> T1(@NonNull m<?, ? super TranscodeType> mVar) {
        if (Z()) {
            return n().T1(mVar);
        }
        this.f18590b2 = (m) m.d(mVar);
        this.O2 = false;
        return (k) I0();
    }

    @CheckResult
    @NonNull
    public k<TranscodeType> Y0(@Nullable g<TranscodeType> gVar) {
        if (Z()) {
            return n().Y0(gVar);
        }
        if (gVar != null) {
            if (this.f18594v2 == null) {
                this.f18594v2 = new ArrayList();
            }
            this.f18594v2.add(gVar);
        }
        return (k) I0();
    }

    @CheckResult
    @NonNull
    /* renamed from: Z0 */
    public k<TranscodeType> a(@NonNull com.bumptech.glide.request.a<?> aVar) {
        m.d(aVar);
        return (k) super.a(aVar);
    }

    @CheckResult
    /* renamed from: e1 */
    public k<TranscodeType> n() {
        k<TranscodeType> kVar = (k) super.clone();
        kVar.f18590b2 = kVar.f18590b2.clone();
        if (kVar.f18594v2 != null) {
            kVar.f18594v2 = new ArrayList(kVar.f18594v2);
        }
        k<TranscodeType> kVar2 = kVar.f18595w2;
        if (kVar2 != null) {
            kVar.f18595w2 = kVar2.n();
        }
        k<TranscodeType> kVar3 = kVar.f18598x2;
        if (kVar3 != null) {
            kVar.f18598x2 = kVar3.n();
        }
        return kVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return super.equals(kVar) && Objects.equals(this.f18597x1, kVar.f18597x1) && this.f18590b2.equals(kVar.f18590b2) && Objects.equals(this.f18592i2, kVar.f18592i2) && Objects.equals(this.f18594v2, kVar.f18594v2) && Objects.equals(this.f18595w2, kVar.f18595w2) && Objects.equals(this.f18598x2, kVar.f18598x2) && Objects.equals(this.f18600y2, kVar.f18600y2) && this.O2 == kVar.O2 && this.V2 == kVar.V2;
    }

    @CheckResult
    @Deprecated
    public d<File> h1(int i10, int i11) {
        return m1().O1(i10, i11);
    }

    public int hashCode() {
        return n.s(this.V2, n.s(this.O2, n.q(this.f18600y2, n.q(this.f18598x2, n.q(this.f18595w2, n.q(this.f18594v2, n.q(this.f18592i2, n.q(this.f18590b2, n.q(this.f18597x1, super.hashCode())))))))));
    }

    @CheckResult
    @Deprecated
    public <Y extends p<File>> Y i1(@NonNull Y y10) {
        return m1().r1(y10);
    }

    @NonNull
    public k<TranscodeType> j1(@Nullable k<TranscodeType> kVar) {
        if (Z()) {
            return n().j1(kVar);
        }
        this.f18598x2 = kVar;
        return (k) I0();
    }

    @CheckResult
    @NonNull
    public k<TranscodeType> k1(Object obj) {
        return j1(obj == null ? null : f1().o(obj));
    }

    /* access modifiers changed from: protected */
    @CheckResult
    @NonNull
    public k<File> m1() {
        return new k(File.class, this).a(E3);
    }

    /* access modifiers changed from: package-private */
    public l n1() {
        return this.f18593v1;
    }

    @Deprecated
    public d<TranscodeType> q1(int i10, int i11) {
        return O1(i10, i11);
    }

    @NonNull
    public <Y extends p<TranscodeType>> Y r1(@NonNull Y y10) {
        return t1(y10, (g) null, com.bumptech.glide.util.f.b());
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public <Y extends p<TranscodeType>> Y t1(@NonNull Y y10, @Nullable g<TranscodeType> gVar, Executor executor) {
        return s1(y10, gVar, this, executor);
    }

    @NonNull
    public r<ImageView, TranscodeType> u1(@NonNull ImageView imageView) {
        com.bumptech.glide.request.a aVar;
        n.b();
        m.d(imageView);
        if (!m0() && k0() && imageView.getScaleType() != null) {
            switch (a.f18601a[imageView.getScaleType().ordinal()]) {
                case 1:
                    aVar = clone().q0();
                    break;
                case 2:
                case 6:
                    aVar = clone().r0();
                    break;
                case 3:
                case 4:
                case 5:
                    aVar = clone().t0();
                    break;
            }
        }
        aVar = this;
        return (r) s1(this.V1.a(imageView, this.f18597x1), (g) null, aVar, com.bumptech.glide.util.f.b());
    }

    @CheckResult
    @NonNull
    public k<TranscodeType> x1(@Nullable g<TranscodeType> gVar) {
        if (Z()) {
            return n().x1(gVar);
        }
        this.f18594v2 = null;
        return Y0(gVar);
    }

    @CheckResult
    @NonNull
    /* renamed from: y1 */
    public k<TranscodeType> l(@Nullable Bitmap bitmap) {
        return H1(bitmap).a(h.d1(com.bumptech.glide.load.engine.h.f18948b));
    }

    @CheckResult
    @NonNull
    /* renamed from: z1 */
    public k<TranscodeType> g(@Nullable Drawable drawable) {
        return H1(drawable).a(h.d1(com.bumptech.glide.load.engine.h.f18948b));
    }
}
