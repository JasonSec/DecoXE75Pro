package androidx.databinding;

import android.annotation.TargetApi;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import android.view.Choreographer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.databinding.c;
import androidx.databinding.k;
import androidx.databinding.m;
import androidx.databinding.n;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.g0;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import b0.b;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

public abstract class ViewDataBinding extends a implements t1.c {
    private static final d A = new d();
    private static final c.a<p, ViewDataBinding, Void> B = new e();
    private static final ReferenceQueue<ViewDataBinding> C = new ReferenceQueue<>();
    /* access modifiers changed from: private */
    public static final View.OnAttachStateChangeListener D = new f();

    /* renamed from: q  reason: collision with root package name */
    static int f10210q = Build.VERSION.SDK_INT;

    /* renamed from: r  reason: collision with root package name */
    private static final int f10211r = 1;

    /* renamed from: s  reason: collision with root package name */
    private static final int f10212s = 2;

    /* renamed from: t  reason: collision with root package name */
    private static final int f10213t = 3;

    /* renamed from: u  reason: collision with root package name */
    public static final String f10214u = "binding_";

    /* renamed from: v  reason: collision with root package name */
    private static final int f10215v = 8;

    /* renamed from: w  reason: collision with root package name */
    private static final boolean f10216w = true;

    /* renamed from: x  reason: collision with root package name */
    private static final d f10217x = new a();

    /* renamed from: y  reason: collision with root package name */
    private static final d f10218y = new b();

    /* renamed from: z  reason: collision with root package name */
    private static final d f10219z = new c();
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public final Runnable f10220a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public boolean f10221b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public boolean f10222c;

    /* renamed from: d  reason: collision with root package name */
    private t[] f10223d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public final View f10224e;

    /* renamed from: f  reason: collision with root package name */
    private c<p, ViewDataBinding, Void> f10225f;

    /* renamed from: g  reason: collision with root package name */
    private boolean f10226g;

    /* renamed from: h  reason: collision with root package name */
    private Choreographer f10227h;

    /* renamed from: i  reason: collision with root package name */
    private final Choreographer.FrameCallback f10228i;

    /* renamed from: j  reason: collision with root package name */
    private Handler f10229j;

    /* renamed from: k  reason: collision with root package name */
    protected final f f10230k;

    /* renamed from: l  reason: collision with root package name */
    private ViewDataBinding f10231l;

    /* renamed from: m  reason: collision with root package name */
    private x f10232m;

    /* renamed from: n  reason: collision with root package name */
    private OnStartListener f10233n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f10234o;
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})

    /* renamed from: p  reason: collision with root package name */
    protected boolean f10235p;

    static class OnStartListener implements w {

        /* renamed from: a  reason: collision with root package name */
        final WeakReference<ViewDataBinding> f10236a;

        private OnStartListener(ViewDataBinding viewDataBinding) {
            this.f10236a = new WeakReference<>(viewDataBinding);
        }

        /* synthetic */ OnStartListener(ViewDataBinding viewDataBinding, a aVar) {
            this(viewDataBinding);
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_START)
        public void onStart() {
            ViewDataBinding viewDataBinding = this.f10236a.get();
            if (viewDataBinding != null) {
                viewDataBinding.v();
            }
        }
    }

    class a implements d {
        a() {
        }

        public t a(ViewDataBinding viewDataBinding, int i10, ReferenceQueue<ViewDataBinding> referenceQueue) {
            return new n(viewDataBinding, i10, referenceQueue).c();
        }
    }

    class b implements d {
        b() {
        }

        public t a(ViewDataBinding viewDataBinding, int i10, ReferenceQueue<ViewDataBinding> referenceQueue) {
            return new l(viewDataBinding, i10, referenceQueue).c();
        }
    }

    class c implements d {
        c() {
        }

        public t a(ViewDataBinding viewDataBinding, int i10, ReferenceQueue<ViewDataBinding> referenceQueue) {
            return new m(viewDataBinding, i10, referenceQueue).c();
        }
    }

    class d implements d {
        d() {
        }

        public t a(ViewDataBinding viewDataBinding, int i10, ReferenceQueue<ViewDataBinding> referenceQueue) {
            return new j(viewDataBinding, i10, referenceQueue).c();
        }
    }

    class e extends c.a<p, ViewDataBinding, Void> {
        e() {
        }

        /* renamed from: b */
        public void a(p pVar, ViewDataBinding viewDataBinding, int i10, Void voidR) {
            if (i10 != 1) {
                if (i10 == 2) {
                    pVar.b(viewDataBinding);
                } else if (i10 == 3) {
                    pVar.a(viewDataBinding);
                }
            } else if (!pVar.c(viewDataBinding)) {
                boolean unused = viewDataBinding.f10222c = true;
            }
        }
    }

    class f implements View.OnAttachStateChangeListener {
        f() {
        }

        @TargetApi(19)
        public void onViewAttachedToWindow(View view) {
            ViewDataBinding.H(view).f10220a.run();
            view.removeOnAttachStateChangeListener(this);
        }

        public void onViewDetachedFromWindow(View view) {
        }
    }

    class g implements Runnable {
        g() {
        }

        public void run() {
            synchronized (this) {
                boolean unused = ViewDataBinding.this.f10221b = false;
            }
            ViewDataBinding.H0();
            if (!ViewDataBinding.this.f10224e.isAttachedToWindow()) {
                ViewDataBinding.this.f10224e.removeOnAttachStateChangeListener(ViewDataBinding.D);
                ViewDataBinding.this.f10224e.addOnAttachStateChangeListener(ViewDataBinding.D);
                return;
            }
            ViewDataBinding.this.v();
        }
    }

    class h implements Choreographer.FrameCallback {
        h() {
        }

        public void doFrame(long j10) {
            ViewDataBinding.this.f10220a.run();
        }
    }

    protected static class i {

        /* renamed from: a  reason: collision with root package name */
        public final String[][] f10239a;

        /* renamed from: b  reason: collision with root package name */
        public final int[][] f10240b;

        /* renamed from: c  reason: collision with root package name */
        public final int[][] f10241c;

        public i(int i10) {
            this.f10239a = new String[i10][];
            this.f10240b = new int[i10][];
            this.f10241c = new int[i10][];
        }

        public void a(int i10, String[] strArr, int[] iArr, int[] iArr2) {
            this.f10239a[i10] = strArr;
            this.f10240b[i10] = iArr;
            this.f10241c[i10] = iArr2;
        }
    }

    private static class j implements g0, o<LiveData<?>> {

        /* renamed from: a  reason: collision with root package name */
        final t<LiveData<?>> f10242a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        WeakReference<x> f10243b = null;

        public j(ViewDataBinding viewDataBinding, int i10, ReferenceQueue<ViewDataBinding> referenceQueue) {
            this.f10242a = new t<>(viewDataBinding, i10, this, referenceQueue);
        }

        @Nullable
        private x g() {
            WeakReference<x> weakReference = this.f10243b;
            if (weakReference == null) {
                return null;
            }
            return weakReference.get();
        }

        public void a(@Nullable Object obj) {
            ViewDataBinding a10 = this.f10242a.a();
            if (a10 != null) {
                t<LiveData<?>> tVar = this.f10242a;
                a10.n0(tVar.f10355b, tVar.b(), 0);
            }
        }

        public void b(@Nullable x xVar) {
            x g10 = g();
            LiveData b10 = this.f10242a.b();
            if (b10 != null) {
                if (g10 != null) {
                    b10.o(this);
                }
                if (xVar != null) {
                    b10.j(xVar, this);
                }
            }
            if (xVar != null) {
                this.f10243b = new WeakReference<>(xVar);
            }
        }

        public t<LiveData<?>> c() {
            return this.f10242a;
        }

        /* renamed from: f */
        public void e(LiveData<?> liveData) {
            x g10 = g();
            if (g10 != null) {
                liveData.j(g10, this);
            }
        }

        /* renamed from: h */
        public void d(LiveData<?> liveData) {
            liveData.o(this);
        }
    }

    protected static abstract class k extends k.a implements h {

        /* renamed from: a  reason: collision with root package name */
        final int f10244a;

        public k(int i10) {
            this.f10244a = i10;
        }

        public void f(k kVar, int i10) {
            if (i10 == this.f10244a || i10 == 0) {
                a();
            }
        }
    }

    private static class l extends m.a implements o<m> {

        /* renamed from: a  reason: collision with root package name */
        final t<m> f10245a;

        public l(ViewDataBinding viewDataBinding, int i10, ReferenceQueue<ViewDataBinding> referenceQueue) {
            this.f10245a = new t<>(viewDataBinding, i10, this, referenceQueue);
        }

        public void a(m mVar) {
            m b10;
            ViewDataBinding a10 = this.f10245a.a();
            if (a10 != null && (b10 = this.f10245a.b()) == mVar) {
                a10.n0(this.f10245a.f10355b, b10, 0);
            }
        }

        public void b(x xVar) {
        }

        public t<m> c() {
            return this.f10245a;
        }

        public void f(m mVar, int i10, int i11) {
            a(mVar);
        }

        public void g(m mVar, int i10, int i11) {
            a(mVar);
        }

        public void h(m mVar, int i10, int i11, int i12) {
            a(mVar);
        }

        public void i(m mVar, int i10, int i11) {
            a(mVar);
        }

        /* renamed from: j */
        public void e(m mVar) {
            mVar.addOnListChangedCallback(this);
        }

        /* renamed from: k */
        public void d(m mVar) {
            mVar.removeOnListChangedCallback(this);
        }
    }

    private static class m extends n.a implements o<n> {

        /* renamed from: a  reason: collision with root package name */
        final t<n> f10246a;

        public m(ViewDataBinding viewDataBinding, int i10, ReferenceQueue<ViewDataBinding> referenceQueue) {
            this.f10246a = new t<>(viewDataBinding, i10, this, referenceQueue);
        }

        public void a(n nVar, Object obj) {
            ViewDataBinding a10 = this.f10246a.a();
            if (a10 != null && nVar == this.f10246a.b()) {
                a10.n0(this.f10246a.f10355b, nVar, 0);
            }
        }

        public void b(x xVar) {
        }

        public t<n> c() {
            return this.f10246a;
        }

        /* renamed from: f */
        public void e(n nVar) {
            nVar.a(this);
        }

        /* renamed from: g */
        public void d(n nVar) {
            nVar.b(this);
        }
    }

    private static class n extends k.a implements o<k> {

        /* renamed from: a  reason: collision with root package name */
        final t<k> f10247a;

        public n(ViewDataBinding viewDataBinding, int i10, ReferenceQueue<ViewDataBinding> referenceQueue) {
            this.f10247a = new t<>(viewDataBinding, i10, this, referenceQueue);
        }

        public void b(x xVar) {
        }

        public t<k> c() {
            return this.f10247a;
        }

        public void f(k kVar, int i10) {
            ViewDataBinding a10 = this.f10247a.a();
            if (a10 != null && this.f10247a.b() == kVar) {
                a10.n0(this.f10247a.f10355b, kVar, i10);
            }
        }

        /* renamed from: g */
        public void e(k kVar) {
            kVar.addOnPropertyChangedCallback(this);
        }

        /* renamed from: h */
        public void d(k kVar) {
            kVar.removeOnPropertyChangedCallback(this);
        }
    }

    protected ViewDataBinding(f fVar, View view, int i10) {
        this.f10220a = new g();
        this.f10221b = false;
        this.f10222c = false;
        this.f10230k = fVar;
        this.f10223d = new t[i10];
        this.f10224e = view;
        if (Looper.myLooper() == null) {
            throw new IllegalStateException("DataBinding must be created in view's UI Thread");
        } else if (f10216w) {
            this.f10227h = Choreographer.getInstance();
            this.f10228i = new h();
        } else {
            this.f10228i = null;
            this.f10229j = new Handler(Looper.myLooper());
        }
    }

    protected ViewDataBinding(Object obj, View view, int i10) {
        this(o(obj), view, i10);
    }

    protected static int A0(String str, int i10) {
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return i10;
        }
    }

    protected static long B0(String str, long j10) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return j10;
        }
    }

    protected static short C0(String str, short s10) {
        try {
            return Short.parseShort(str);
        } catch (NumberFormatException unused) {
            return s10;
        }
    }

    private static int E(ViewGroup viewGroup, int i10) {
        String str = (String) viewGroup.getChildAt(i10).getTag();
        String substring = str.substring(0, str.length() - 1);
        int length = substring.length();
        int childCount = viewGroup.getChildCount();
        for (int i11 = i10 + 1; i11 < childCount; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            String str2 = childAt.getTag() instanceof String ? (String) childAt.getTag() : null;
            if (str2 != null && str2.startsWith(substring)) {
                if (str2.length() == str.length() && str2.charAt(str2.length() - 1) == '0') {
                    return i10;
                }
                if (r0(str2, length)) {
                    i10 = i11;
                }
            }
        }
        return i10;
    }

    protected static boolean F0(String str, boolean z10) {
        return str == null ? z10 : Boolean.parseBoolean(str);
    }

    private static int G0(String str, int i10) {
        int length = str.length();
        int i11 = 0;
        while (i10 < length) {
            i11 = (i11 * 10) + (str.charAt(i10) - '0');
            i10++;
        }
        return i11;
    }

    static ViewDataBinding H(View view) {
        if (view != null) {
            return (ViewDataBinding) view.getTag(b.e.dataBinding);
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static void H0() {
        while (true) {
            Reference<? extends ViewDataBinding> poll = C.poll();
            if (poll == null) {
                return;
            }
            if (poll instanceof t) {
                ((t) poll).e();
            }
        }
    }

    public static int J() {
        return f10210q;
    }

    protected static int K(View view, int i10) {
        return view.getContext().getColor(i10);
    }

    protected static ColorStateList L(View view, int i10) {
        return view.getContext().getColorStateList(i10);
    }

    protected static byte M0(Byte b10) {
        if (b10 == null) {
            return 0;
        }
        return b10.byteValue();
    }

    protected static char N0(Character ch2) {
        if (ch2 == null) {
            return 0;
        }
        return ch2.charValue();
    }

    protected static double O0(Double d10) {
        if (d10 == null) {
            return 0.0d;
        }
        return d10.doubleValue();
    }

    protected static float P0(Float f10) {
        if (f10 == null) {
            return 0.0f;
        }
        return f10.floatValue();
    }

    protected static Drawable Q(View view, int i10) {
        return view.getContext().getDrawable(i10);
    }

    protected static int Q0(Integer num) {
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    protected static long R0(Long l10) {
        if (l10 == null) {
            return 0;
        }
        return l10.longValue();
    }

    protected static <K, T> T S(Map<K, T> map, K k10) {
        if (map == null) {
            return null;
        }
        return map.get(k10);
    }

    protected static short S0(Short sh2) {
        if (sh2 == null) {
            return 0;
        }
        return sh2.shortValue();
    }

    protected static byte T(byte[] bArr, int i10) {
        if (bArr == null || i10 < 0 || i10 >= bArr.length) {
            return 0;
        }
        return bArr[i10];
    }

    protected static boolean T0(Boolean bool) {
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    protected static void U0(ViewDataBinding viewDataBinding, h hVar, k kVar) {
        if (hVar != kVar) {
            if (hVar != null) {
                viewDataBinding.removeOnPropertyChangedCallback((k) hVar);
            }
            if (kVar != null) {
                viewDataBinding.addOnPropertyChangedCallback(kVar);
            }
        }
    }

    protected static char V(char[] cArr, int i10) {
        if (cArr == null || i10 < 0 || i10 >= cArr.length) {
            return 0;
        }
        return cArr[i10];
    }

    protected static double W(double[] dArr, int i10) {
        if (dArr == null || i10 < 0 || i10 >= dArr.length) {
            return 0.0d;
        }
        return dArr[i10];
    }

    protected static float X(float[] fArr, int i10) {
        if (fArr == null || i10 < 0 || i10 >= fArr.length) {
            return 0.0f;
        }
        return fArr[i10];
    }

    protected static int Y(int[] iArr, int i10) {
        if (iArr == null || i10 < 0 || i10 >= iArr.length) {
            return 0;
        }
        return iArr[i10];
    }

    protected static long Z(long[] jArr, int i10) {
        if (jArr == null || i10 < 0 || i10 >= jArr.length) {
            return 0;
        }
        return jArr[i10];
    }

    @TargetApi(16)
    protected static <T> void Z0(LongSparseArray<T> longSparseArray, int i10, T t10) {
        if (longSparseArray != null && i10 >= 0 && i10 < longSparseArray.size()) {
            longSparseArray.put((long) i10, t10);
        }
    }

    protected static <T> T a0(T[] tArr, int i10) {
        if (tArr == null || i10 < 0 || i10 >= tArr.length) {
            return null;
        }
        return tArr[i10];
    }

    protected static short b0(short[] sArr, int i10) {
        if (sArr == null || i10 < 0 || i10 >= sArr.length) {
            return 0;
        }
        return sArr[i10];
    }

    protected static <T> void b1(SparseArray<T> sparseArray, int i10, T t10) {
        if (sparseArray != null && i10 >= 0 && i10 < sparseArray.size()) {
            sparseArray.put(i10, t10);
        }
    }

    protected static boolean c0(boolean[] zArr, int i10) {
        if (zArr == null || i10 < 0 || i10 >= zArr.length) {
            return false;
        }
        return zArr[i10];
    }

    protected static void c1(SparseBooleanArray sparseBooleanArray, int i10, boolean z10) {
        if (sparseBooleanArray != null && i10 >= 0 && i10 < sparseBooleanArray.size()) {
            sparseBooleanArray.put(i10, z10);
        }
    }

    protected static int d0(SparseIntArray sparseIntArray, int i10) {
        if (sparseIntArray == null || i10 < 0) {
            return 0;
        }
        return sparseIntArray.get(i10);
    }

    protected static void d1(SparseIntArray sparseIntArray, int i10, int i11) {
        if (sparseIntArray != null && i10 >= 0 && i10 < sparseIntArray.size()) {
            sparseIntArray.put(i10, i11);
        }
    }

    @TargetApi(18)
    protected static long e0(SparseLongArray sparseLongArray, int i10) {
        if (sparseLongArray == null || i10 < 0) {
            return 0;
        }
        return sparseLongArray.get(i10);
    }

    @TargetApi(18)
    protected static void e1(SparseLongArray sparseLongArray, int i10, long j10) {
        if (sparseLongArray != null && i10 >= 0 && i10 < sparseLongArray.size()) {
            sparseLongArray.put(i10, j10);
        }
    }

    @TargetApi(16)
    protected static <T> T f0(LongSparseArray<T> longSparseArray, int i10) {
        if (longSparseArray == null || i10 < 0) {
            return null;
        }
        return longSparseArray.get((long) i10);
    }

    protected static <T> void f1(androidx.collection.h<T> hVar, int i10, T t10) {
        if (hVar != null && i10 >= 0 && i10 < hVar.y()) {
            hVar.p((long) i10, t10);
        }
    }

    protected static <T> T g0(SparseArray<T> sparseArray, int i10) {
        if (sparseArray == null || i10 < 0) {
            return null;
        }
        return sparseArray.get(i10);
    }

    protected static <T> void g1(List<T> list, int i10, T t10) {
        if (list != null && i10 >= 0 && i10 < list.size()) {
            list.set(i10, t10);
        }
    }

    protected static <T> T h0(androidx.collection.h<T> hVar, int i10) {
        if (hVar == null || i10 < 0) {
            return null;
        }
        return hVar.i((long) i10);
    }

    protected static <K, T> void h1(Map<K, T> map, K k10, T t10) {
        if (map != null) {
            map.put(k10, t10);
        }
    }

    protected static <T> T i0(List<T> list, int i10) {
        if (list == null || i10 < 0 || i10 >= list.size()) {
            return null;
        }
        return list.get(i10);
    }

    protected static void i1(byte[] bArr, int i10, byte b10) {
        if (bArr != null && i10 >= 0 && i10 < bArr.length) {
            bArr[i10] = b10;
        }
    }

    protected static boolean j0(SparseBooleanArray sparseBooleanArray, int i10) {
        if (sparseBooleanArray == null || i10 < 0) {
            return false;
        }
        return sparseBooleanArray.get(i10);
    }

    protected static void j1(char[] cArr, int i10, char c10) {
        if (cArr != null && i10 >= 0 && i10 < cArr.length) {
            cArr[i10] = c10;
        }
    }

    protected static void k1(double[] dArr, int i10, double d10) {
        if (dArr != null && i10 >= 0 && i10 < dArr.length) {
            dArr[i10] = d10;
        }
    }

    protected static void l1(float[] fArr, int i10, float f10) {
        if (fArr != null && i10 >= 0 && i10 < fArr.length) {
            fArr[i10] = f10;
        }
    }

    protected static void m1(int[] iArr, int i10, int i11) {
        if (iArr != null && i10 >= 0 && i10 < iArr.length) {
            iArr[i10] = i11;
        }
    }

    protected static ViewDataBinding n(Object obj, View view, int i10) {
        return g.c(o(obj), view, i10);
    }

    protected static void n1(long[] jArr, int i10, long j10) {
        if (jArr != null && i10 >= 0 && i10 < jArr.length) {
            jArr[i10] = j10;
        }
    }

    private static f o(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof f) {
            return (f) obj;
        }
        throw new IllegalArgumentException("The provided bindingComponent parameter must be an instance of DataBindingComponent. See  https://issuetracker.google.com/issues/116541301 for details of why this parameter is not defined as DataBindingComponent");
    }

    protected static <T> void o1(T[] tArr, int i10, T t10) {
        if (tArr != null && i10 >= 0 && i10 < tArr.length) {
            tArr[i10] = t10;
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    protected static <T extends ViewDataBinding> T p0(@NonNull LayoutInflater layoutInflater, int i10, @Nullable ViewGroup viewGroup, boolean z10, @Nullable Object obj) {
        return g.k(layoutInflater, i10, viewGroup, z10, o(obj));
    }

    protected static void p1(short[] sArr, int i10, short s10) {
        if (sArr != null && i10 >= 0 && i10 < sArr.length) {
            sArr[i10] = s10;
        }
    }

    protected static void q1(boolean[] zArr, int i10, boolean z10) {
        if (zArr != null && i10 >= 0 && i10 < zArr.length) {
            zArr[i10] = z10;
        }
    }

    private static boolean r0(String str, int i10) {
        int length = str.length();
        if (length == i10) {
            return false;
        }
        while (i10 < length) {
            if (!Character.isDigit(str.charAt(i10))) {
                return false;
            }
            i10++;
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:68:0x0101  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x010e A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void s0(androidx.databinding.f r17, android.view.View r18, java.lang.Object[] r19, androidx.databinding.ViewDataBinding.i r20, android.util.SparseIntArray r21, boolean r22) {
        /*
            r6 = r17
            r0 = r18
            r7 = r20
            r8 = r21
            androidx.databinding.ViewDataBinding r1 = H(r18)
            if (r1 == 0) goto L_0x000f
            return
        L_0x000f:
            java.lang.Object r1 = r18.getTag()
            boolean r2 = r1 instanceof java.lang.String
            if (r2 == 0) goto L_0x001a
            java.lang.String r1 = (java.lang.String) r1
            goto L_0x001b
        L_0x001a:
            r1 = 0
        L_0x001b:
            java.lang.String r9 = "layout"
            r2 = -1
            r11 = 1
            if (r22 == 0) goto L_0x004b
            if (r1 == 0) goto L_0x004b
            boolean r3 = r1.startsWith(r9)
            if (r3 == 0) goto L_0x004b
            r3 = 95
            int r3 = r1.lastIndexOf(r3)
            if (r3 <= 0) goto L_0x0047
            int r3 = r3 + r11
            boolean r4 = r0(r1, r3)
            if (r4 == 0) goto L_0x0047
            int r1 = G0(r1, r3)
            r3 = r19[r1]
            if (r3 != 0) goto L_0x0042
            r19[r1] = r0
        L_0x0042:
            if (r7 != 0) goto L_0x0045
            r1 = r2
        L_0x0045:
            r3 = r11
            goto L_0x0049
        L_0x0047:
            r1 = r2
            r3 = 0
        L_0x0049:
            r12 = r1
            goto L_0x0069
        L_0x004b:
            if (r1 == 0) goto L_0x0067
            java.lang.String r3 = "binding_"
            boolean r3 = r1.startsWith(r3)
            if (r3 == 0) goto L_0x0067
            int r3 = f10215v
            int r1 = G0(r1, r3)
            r3 = r19[r1]
            if (r3 != 0) goto L_0x0061
            r19[r1] = r0
        L_0x0061:
            if (r7 != 0) goto L_0x0064
            r1 = r2
        L_0x0064:
            r12 = r1
            r3 = r11
            goto L_0x0069
        L_0x0067:
            r12 = r2
            r3 = 0
        L_0x0069:
            if (r3 != 0) goto L_0x007f
            int r1 = r18.getId()
            if (r1 <= 0) goto L_0x007f
            if (r8 == 0) goto L_0x007f
            int r1 = r8.get(r1, r2)
            if (r1 < 0) goto L_0x007f
            r2 = r19[r1]
            if (r2 != 0) goto L_0x007f
            r19[r1] = r0
        L_0x007f:
            boolean r1 = r0 instanceof android.view.ViewGroup
            if (r1 == 0) goto L_0x0119
            r13 = r0
            android.view.ViewGroup r13 = (android.view.ViewGroup) r13
            int r14 = r13.getChildCount()
            r0 = 0
            r1 = 0
        L_0x008c:
            if (r0 >= r14) goto L_0x0119
            android.view.View r2 = r13.getChildAt(r0)
            if (r12 < 0) goto L_0x00fc
            java.lang.Object r3 = r2.getTag()
            boolean r3 = r3 instanceof java.lang.String
            if (r3 == 0) goto L_0x00fc
            java.lang.Object r3 = r2.getTag()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r4 = "_0"
            boolean r4 = r3.endsWith(r4)
            if (r4 == 0) goto L_0x00fc
            boolean r4 = r3.startsWith(r9)
            if (r4 == 0) goto L_0x00fc
            r4 = 47
            int r4 = r3.indexOf(r4)
            if (r4 <= 0) goto L_0x00fc
            int r3 = w(r3, r1, r7, r12)
            if (r3 < 0) goto L_0x00fc
            int r1 = r3 + 1
            int[][] r4 = r7.f10240b
            r4 = r4[r12]
            r4 = r4[r3]
            int[][] r5 = r7.f10241c
            r5 = r5[r12]
            r3 = r5[r3]
            int r5 = E(r13, r0)
            if (r5 != r0) goto L_0x00dc
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.c(r6, r2, r3)
            r19[r4] = r3
            r10 = r0
            r0 = r11
            r11 = r1
            goto L_0x00ff
        L_0x00dc:
            int r5 = r5 - r0
            int r5 = r5 + r11
            android.view.View[] r15 = new android.view.View[r5]
            r10 = 0
        L_0x00e1:
            if (r10 >= r5) goto L_0x00ef
            int r11 = r0 + r10
            android.view.View r11 = r13.getChildAt(r11)
            r15[r10] = r11
            int r10 = r10 + 1
            r11 = 1
            goto L_0x00e1
        L_0x00ef:
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r6, r15, r3)
            r19[r4] = r3
            int r5 = r5 + -1
            int r0 = r0 + r5
            r10 = r0
            r11 = r1
            r0 = 1
            goto L_0x00ff
        L_0x00fc:
            r10 = r0
            r11 = r1
            r0 = 0
        L_0x00ff:
            if (r0 != 0) goto L_0x010e
            r5 = 0
            r0 = r17
            r1 = r2
            r2 = r19
            r3 = r20
            r4 = r21
            s0(r0, r1, r2, r3, r4, r5)
        L_0x010e:
            r0 = 1
            int r1 = r10 + 1
            r16 = r11
            r11 = r0
            r0 = r1
            r1 = r16
            goto L_0x008c
        L_0x0119:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.ViewDataBinding.s0(androidx.databinding.f, android.view.View, java.lang.Object[], androidx.databinding.ViewDataBinding$i, android.util.SparseIntArray, boolean):void");
    }

    private void t() {
        if (this.f10226g) {
            K0();
        } else if (o0()) {
            this.f10226g = true;
            this.f10222c = false;
            c<p, ViewDataBinding, Void> cVar = this.f10225f;
            if (cVar != null) {
                cVar.i(this, 1, null);
                if (this.f10222c) {
                    this.f10225f.i(this, 2, null);
                }
            }
            if (!this.f10222c) {
                s();
                c<p, ViewDataBinding, Void> cVar2 = this.f10225f;
                if (cVar2 != null) {
                    cVar2.i(this, 3, null);
                }
            }
            this.f10226g = false;
        }
    }

    protected static Object[] t0(f fVar, View view, int i10, i iVar, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i10];
        s0(fVar, view, objArr, iVar, sparseIntArray, true);
        return objArr;
    }

    protected static void u(ViewDataBinding viewDataBinding) {
        viewDataBinding.t();
    }

    protected static Object[] u0(f fVar, View[] viewArr, int i10, i iVar, SparseIntArray sparseIntArray) {
        Object[] objArr = new Object[i10];
        for (View s02 : viewArr) {
            s0(fVar, s02, objArr, iVar, sparseIntArray, true);
        }
        return objArr;
    }

    private static int w(String str, int i10, i iVar, int i11) {
        CharSequence subSequence = str.subSequence(str.indexOf(47) + 1, str.length() - 2);
        String[] strArr = iVar.f10239a[i11];
        int length = strArr.length;
        while (i10 < length) {
            if (TextUtils.equals(subSequence, strArr[i10])) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    protected static byte w0(String str, byte b10) {
        try {
            return Byte.parseByte(str);
        } catch (NumberFormatException unused) {
            return b10;
        }
    }

    protected static char x0(String str, char c10) {
        return (str == null || str.isEmpty()) ? c10 : str.charAt(0);
    }

    protected static double y0(String str, double d10) {
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException unused) {
            return d10;
        }
    }

    protected static float z0(String str, float f10) {
        try {
            return Float.parseFloat(str);
        } catch (NumberFormatException unused) {
            return f10;
        }
    }

    /* access modifiers changed from: package-private */
    public void G() {
        s();
    }

    /* access modifiers changed from: protected */
    public void I0(int i10, Object obj, d dVar) {
        if (obj != null) {
            t tVar = this.f10223d[i10];
            if (tVar == null) {
                tVar = dVar.a(this, i10, C);
                this.f10223d[i10] = tVar;
                x xVar = this.f10232m;
                if (xVar != null) {
                    tVar.c(xVar);
                }
            }
            tVar.d(obj);
        }
    }

    public void J0(@NonNull p pVar) {
        c<p, ViewDataBinding, Void> cVar = this.f10225f;
        if (cVar != null) {
            cVar.o(pVar);
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002a, code lost:
        if (f10216w == false) goto L_0x0034;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x002c, code lost:
        r2.f10227h.postFrameCallback(r2.f10228i);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0034, code lost:
        r2.f10229j.post(r2.f10220a);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void K0() {
        /*
            r2 = this;
            androidx.databinding.ViewDataBinding r0 = r2.f10231l
            if (r0 == 0) goto L_0x0008
            r0.K0()
            goto L_0x003b
        L_0x0008:
            androidx.lifecycle.x r0 = r2.f10232m
            if (r0 == 0) goto L_0x001d
            androidx.lifecycle.Lifecycle r0 = r0.getLifecycle()
            androidx.lifecycle.Lifecycle$State r0 = r0.b()
            androidx.lifecycle.Lifecycle$State r1 = androidx.lifecycle.Lifecycle.State.STARTED
            boolean r0 = r0.isAtLeast(r1)
            if (r0 != 0) goto L_0x001d
            return
        L_0x001d:
            monitor-enter(r2)
            boolean r0 = r2.f10221b     // Catch:{ all -> 0x003c }
            if (r0 == 0) goto L_0x0024
            monitor-exit(r2)     // Catch:{ all -> 0x003c }
            return
        L_0x0024:
            r0 = 1
            r2.f10221b = r0     // Catch:{ all -> 0x003c }
            monitor-exit(r2)     // Catch:{ all -> 0x003c }
            boolean r0 = f10216w
            if (r0 == 0) goto L_0x0034
            android.view.Choreographer r0 = r2.f10227h
            android.view.Choreographer$FrameCallback r1 = r2.f10228i
            r0.postFrameCallback(r1)
            goto L_0x003b
        L_0x0034:
            android.os.Handler r0 = r2.f10229j
            java.lang.Runnable r1 = r2.f10220a
            r0.post(r1)
        L_0x003b:
            return
        L_0x003c:
            r0 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x003c }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.databinding.ViewDataBinding.K0():void");
    }

    /* access modifiers changed from: protected */
    public void V0(ViewDataBinding viewDataBinding) {
        if (viewDataBinding != null) {
            viewDataBinding.f10231l = this;
        }
    }

    @MainThread
    public void W0(@Nullable x xVar) {
        if (xVar instanceof Fragment) {
            Log.w("DataBinding", "Setting the fragment as the LifecycleOwner might cause memory leaks because views lives shorter than the Fragment. Consider using Fragment's view lifecycle");
        }
        x xVar2 = this.f10232m;
        if (xVar2 != xVar) {
            if (xVar2 != null) {
                xVar2.getLifecycle().c(this.f10233n);
            }
            this.f10232m = xVar;
            if (xVar != null) {
                if (this.f10233n == null) {
                    this.f10233n = new OnStartListener(this, (a) null);
                }
                xVar.getLifecycle().a(this.f10233n);
            }
            for (t tVar : this.f10223d) {
                if (tVar != null) {
                    tVar.c(xVar);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void X0(View view) {
        view.setTag(b.e.dataBinding, this);
    }

    /* access modifiers changed from: protected */
    public void Y0(View[] viewArr) {
        for (View tag : viewArr) {
            tag.setTag(b.e.dataBinding, this);
        }
    }

    @NonNull
    public View getRoot() {
        return this.f10224e;
    }

    @Nullable
    public x k0() {
        return this.f10232m;
    }

    public void m(@NonNull p pVar) {
        if (this.f10225f == null) {
            this.f10225f = new c<>(B);
        }
        this.f10225f.a(pVar);
    }

    /* access modifiers changed from: protected */
    public Object m0(int i10) {
        t tVar = this.f10223d[i10];
        if (tVar == null) {
            return null;
        }
        return tVar.b();
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void n0(int i10, Object obj, int i11) {
        if (!this.f10234o && !this.f10235p && v0(i10, obj, i11)) {
            K0();
        }
    }

    public abstract boolean o0();

    /* access modifiers changed from: protected */
    public void p(Class<?> cls) {
        if (this.f10230k == null) {
            throw new IllegalStateException("Required DataBindingComponent is null in class " + getClass().getSimpleName() + ". A BindingAdapter in " + cls.getCanonicalName() + " is not static and requires an object to use, retrieved from the DataBindingComponent. If you don't use an inflation method taking a DataBindingComponent, use DataBindingUtil.setDefaultComponent or make all BindingAdapter methods static.");
        }
    }

    public abstract void q0();

    public abstract boolean r1(int i10, @Nullable Object obj);

    /* access modifiers changed from: protected */
    public abstract void s();

    public void s1() {
        for (t tVar : this.f10223d) {
            if (tVar != null) {
                tVar.e();
            }
        }
    }

    /* access modifiers changed from: protected */
    public boolean t1(int i10) {
        t tVar = this.f10223d[i10];
        if (tVar != null) {
            return tVar.e();
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public boolean u1(int i10, LiveData<?> liveData) {
        this.f10234o = true;
        try {
            return z1(i10, liveData, A);
        } finally {
            this.f10234o = false;
        }
    }

    public void v() {
        ViewDataBinding viewDataBinding = this.f10231l;
        if (viewDataBinding == null) {
            t();
        } else {
            viewDataBinding.v();
        }
    }

    /* access modifiers changed from: protected */
    public abstract boolean v0(int i10, Object obj, int i11);

    /* access modifiers changed from: protected */
    public boolean v1(int i10, k kVar) {
        return z1(i10, kVar, f10217x);
    }

    /* access modifiers changed from: protected */
    public boolean w1(int i10, m mVar) {
        return z1(i10, mVar, f10218y);
    }

    /* access modifiers changed from: protected */
    public boolean y1(int i10, n nVar) {
        return z1(i10, nVar, f10219z);
    }

    /* access modifiers changed from: protected */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public boolean z1(int i10, Object obj, d dVar) {
        if (obj == null) {
            return t1(i10);
        }
        t tVar = this.f10223d[i10];
        if (tVar == null) {
            I0(i10, obj, dVar);
            return true;
        } else if (tVar.b() == obj) {
            return false;
        } else {
            t1(i10);
            I0(i10, obj, dVar);
            return true;
        }
    }
}
