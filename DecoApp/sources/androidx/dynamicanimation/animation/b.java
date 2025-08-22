package androidx.dynamicanimation.animation;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import androidx.annotation.FloatRange;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import androidx.dynamicanimation.animation.a;
import androidx.dynamicanimation.animation.b;
import java.util.ArrayList;

public abstract class b<T extends b<T>> implements a.b {
    public static final float A = 1.0f;
    public static final float B = 0.1f;
    public static final float C = 0.00390625f;
    public static final float D = 0.002f;
    private static final float E = Float.MAX_VALUE;
    private static final float F = 0.75f;

    /* renamed from: m  reason: collision with root package name */
    public static final s f11075m = new g("translationX");

    /* renamed from: n  reason: collision with root package name */
    public static final s f11076n = new h("translationY");

    /* renamed from: o  reason: collision with root package name */
    public static final s f11077o = new i("translationZ");

    /* renamed from: p  reason: collision with root package name */
    public static final s f11078p = new j("scaleX");

    /* renamed from: q  reason: collision with root package name */
    public static final s f11079q = new k("scaleY");

    /* renamed from: r  reason: collision with root package name */
    public static final s f11080r = new l(androidx.constraintlayout.motion.widget.f.f7009i);

    /* renamed from: s  reason: collision with root package name */
    public static final s f11081s = new m("rotationX");

    /* renamed from: t  reason: collision with root package name */
    public static final s f11082t = new n("rotationY");

    /* renamed from: u  reason: collision with root package name */
    public static final s f11083u = new o("x");

    /* renamed from: v  reason: collision with root package name */
    public static final s f11084v = new a("y");

    /* renamed from: w  reason: collision with root package name */
    public static final s f11085w = new C0095b("z");

    /* renamed from: x  reason: collision with root package name */
    public static final s f11086x = new c("alpha");

    /* renamed from: y  reason: collision with root package name */
    public static final s f11087y = new d("scrollX");

    /* renamed from: z  reason: collision with root package name */
    public static final s f11088z = new e("scrollY");

    /* renamed from: a  reason: collision with root package name */
    float f11089a;

    /* renamed from: b  reason: collision with root package name */
    float f11090b;

    /* renamed from: c  reason: collision with root package name */
    boolean f11091c;

    /* renamed from: d  reason: collision with root package name */
    final Object f11092d;

    /* renamed from: e  reason: collision with root package name */
    final d f11093e;

    /* renamed from: f  reason: collision with root package name */
    boolean f11094f;

    /* renamed from: g  reason: collision with root package name */
    float f11095g;

    /* renamed from: h  reason: collision with root package name */
    float f11096h;

    /* renamed from: i  reason: collision with root package name */
    private long f11097i;

    /* renamed from: j  reason: collision with root package name */
    private float f11098j;

    /* renamed from: k  reason: collision with root package name */
    private final ArrayList<q> f11099k;

    /* renamed from: l  reason: collision with root package name */
    private final ArrayList<r> f11100l;

    static class a extends s {
        a(String str) {
            super(str, (g) null);
        }

        /* renamed from: d */
        public float b(View view) {
            return view.getY();
        }

        /* renamed from: e */
        public void c(View view, float f10) {
            view.setY(f10);
        }
    }

    /* renamed from: androidx.dynamicanimation.animation.b$b  reason: collision with other inner class name */
    static class C0095b extends s {
        C0095b(String str) {
            super(str, (g) null);
        }

        /* renamed from: d */
        public float b(View view) {
            return ViewCompat.F0(view);
        }

        /* renamed from: e */
        public void c(View view, float f10) {
            ViewCompat.B2(view, f10);
        }
    }

    static class c extends s {
        c(String str) {
            super(str, (g) null);
        }

        /* renamed from: d */
        public float b(View view) {
            return view.getAlpha();
        }

        /* renamed from: e */
        public void c(View view, float f10) {
            view.setAlpha(f10);
        }
    }

    static class d extends s {
        d(String str) {
            super(str, (g) null);
        }

        /* renamed from: d */
        public float b(View view) {
            return (float) view.getScrollX();
        }

        /* renamed from: e */
        public void c(View view, float f10) {
            view.setScrollX((int) f10);
        }
    }

    static class e extends s {
        e(String str) {
            super(str, (g) null);
        }

        /* renamed from: d */
        public float b(View view) {
            return (float) view.getScrollY();
        }

        /* renamed from: e */
        public void c(View view, float f10) {
            view.setScrollY((int) f10);
        }
    }

    class f extends d {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ e f11101b;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        f(String str, e eVar) {
            super(str);
            this.f11101b = eVar;
        }

        public float b(Object obj) {
            return this.f11101b.a();
        }

        public void c(Object obj, float f10) {
            this.f11101b.b(f10);
        }
    }

    static class g extends s {
        g(String str) {
            super(str, (g) null);
        }

        /* renamed from: d */
        public float b(View view) {
            return view.getTranslationX();
        }

        /* renamed from: e */
        public void c(View view, float f10) {
            view.setTranslationX(f10);
        }
    }

    static class h extends s {
        h(String str) {
            super(str, (g) null);
        }

        /* renamed from: d */
        public float b(View view) {
            return view.getTranslationY();
        }

        /* renamed from: e */
        public void c(View view, float f10) {
            view.setTranslationY(f10);
        }
    }

    static class i extends s {
        i(String str) {
            super(str, (g) null);
        }

        /* renamed from: d */
        public float b(View view) {
            return ViewCompat.A0(view);
        }

        /* renamed from: e */
        public void c(View view, float f10) {
            ViewCompat.w2(view, f10);
        }
    }

    static class j extends s {
        j(String str) {
            super(str, (g) null);
        }

        /* renamed from: d */
        public float b(View view) {
            return view.getScaleX();
        }

        /* renamed from: e */
        public void c(View view, float f10) {
            view.setScaleX(f10);
        }
    }

    static class k extends s {
        k(String str) {
            super(str, (g) null);
        }

        /* renamed from: d */
        public float b(View view) {
            return view.getScaleY();
        }

        /* renamed from: e */
        public void c(View view, float f10) {
            view.setScaleY(f10);
        }
    }

    static class l extends s {
        l(String str) {
            super(str, (g) null);
        }

        /* renamed from: d */
        public float b(View view) {
            return view.getRotation();
        }

        /* renamed from: e */
        public void c(View view, float f10) {
            view.setRotation(f10);
        }
    }

    static class m extends s {
        m(String str) {
            super(str, (g) null);
        }

        /* renamed from: d */
        public float b(View view) {
            return view.getRotationX();
        }

        /* renamed from: e */
        public void c(View view, float f10) {
            view.setRotationX(f10);
        }
    }

    static class n extends s {
        n(String str) {
            super(str, (g) null);
        }

        /* renamed from: d */
        public float b(View view) {
            return view.getRotationY();
        }

        /* renamed from: e */
        public void c(View view, float f10) {
            view.setRotationY(f10);
        }
    }

    static class o extends s {
        o(String str) {
            super(str, (g) null);
        }

        /* renamed from: d */
        public float b(View view) {
            return view.getX();
        }

        /* renamed from: e */
        public void c(View view, float f10) {
            view.setX(f10);
        }
    }

    static class p {

        /* renamed from: a  reason: collision with root package name */
        float f11103a;

        /* renamed from: b  reason: collision with root package name */
        float f11104b;

        p() {
        }
    }

    public interface q {
        void a(b bVar, boolean z10, float f10, float f11);
    }

    public interface r {
        void a(b bVar, float f10, float f11);
    }

    public static abstract class s extends d<View> {
        private s(String str) {
            super(str);
        }

        /* synthetic */ s(String str, g gVar) {
            this(str);
        }
    }

    b(e eVar) {
        this.f11089a = 0.0f;
        this.f11090b = Float.MAX_VALUE;
        this.f11091c = false;
        this.f11094f = false;
        this.f11095g = Float.MAX_VALUE;
        this.f11096h = -Float.MAX_VALUE;
        this.f11097i = 0;
        this.f11099k = new ArrayList<>();
        this.f11100l = new ArrayList<>();
        this.f11092d = null;
        this.f11093e = new f("FloatValueHolder", eVar);
        this.f11098j = 1.0f;
    }

    <K> b(K k10, d<K> dVar) {
        float f10;
        this.f11089a = 0.0f;
        this.f11090b = Float.MAX_VALUE;
        this.f11091c = false;
        this.f11094f = false;
        this.f11095g = Float.MAX_VALUE;
        this.f11096h = -Float.MAX_VALUE;
        this.f11097i = 0;
        this.f11099k = new ArrayList<>();
        this.f11100l = new ArrayList<>();
        this.f11092d = k10;
        this.f11093e = dVar;
        if (dVar == f11080r || dVar == f11081s || dVar == f11082t) {
            f10 = 0.1f;
        } else if (dVar == f11086x || dVar == f11078p || dVar == f11079q) {
            this.f11098j = 0.00390625f;
            return;
        } else {
            f10 = 1.0f;
        }
        this.f11098j = f10;
    }

    private void e(boolean z10) {
        this.f11094f = false;
        a.e().h(this);
        this.f11097i = 0;
        this.f11091c = false;
        for (int i10 = 0; i10 < this.f11099k.size(); i10++) {
            if (this.f11099k.get(i10) != null) {
                this.f11099k.get(i10).a(this, z10, this.f11090b, this.f11089a);
            }
        }
        n(this.f11099k);
    }

    private float h() {
        return this.f11093e.b(this.f11092d);
    }

    private static <T> void m(ArrayList<T> arrayList, T t10) {
        int indexOf = arrayList.indexOf(t10);
        if (indexOf >= 0) {
            arrayList.set(indexOf, (Object) null);
        }
    }

    private static <T> void n(ArrayList<T> arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    private void x() {
        if (!this.f11094f) {
            this.f11094f = true;
            if (!this.f11091c) {
                this.f11090b = h();
            }
            float f10 = this.f11090b;
            if (f10 > this.f11095g || f10 < this.f11096h) {
                throw new IllegalArgumentException("Starting value need to be in between min value and max value");
            }
            a.e().a(this, 0);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean a(long j10) {
        long j11 = this.f11097i;
        if (j11 == 0) {
            this.f11097i = j10;
            s(this.f11090b);
            return false;
        }
        this.f11097i = j10;
        boolean y10 = y(j10 - j11);
        float min = Math.min(this.f11090b, this.f11095g);
        this.f11090b = min;
        float max = Math.max(min, this.f11096h);
        this.f11090b = max;
        s(max);
        if (y10) {
            e(false);
        }
        return y10;
    }

    public T b(q qVar) {
        if (!this.f11099k.contains(qVar)) {
            this.f11099k.add(qVar);
        }
        return this;
    }

    public T c(r rVar) {
        if (!k()) {
            if (!this.f11100l.contains(rVar)) {
                this.f11100l.add(rVar);
            }
            return this;
        }
        throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
    }

    public void d() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
        } else if (this.f11094f) {
            e(true);
        }
    }

    /* access modifiers changed from: package-private */
    public abstract float f(float f10, float f11);

    public float g() {
        return this.f11098j;
    }

    /* access modifiers changed from: package-private */
    public float i() {
        return this.f11098j * 0.75f;
    }

    /* access modifiers changed from: package-private */
    public abstract boolean j(float f10, float f11);

    public boolean k() {
        return this.f11094f;
    }

    public void l(q qVar) {
        m(this.f11099k, qVar);
    }

    public void o(r rVar) {
        m(this.f11100l, rVar);
    }

    public T p(float f10) {
        this.f11095g = f10;
        return this;
    }

    public T q(float f10) {
        this.f11096h = f10;
        return this;
    }

    public T r(@FloatRange(from = 0.0d, fromInclusive = false) float f10) {
        if (f10 > 0.0f) {
            this.f11098j = f10;
            v(f10 * 0.75f);
            return this;
        }
        throw new IllegalArgumentException("Minimum visible change must be positive.");
    }

    /* access modifiers changed from: package-private */
    public void s(float f10) {
        this.f11093e.c(this.f11092d, f10);
        for (int i10 = 0; i10 < this.f11100l.size(); i10++) {
            if (this.f11100l.get(i10) != null) {
                this.f11100l.get(i10).a(this, this.f11090b, this.f11089a);
            }
        }
        n(this.f11100l);
    }

    public T t(float f10) {
        this.f11090b = f10;
        this.f11091c = true;
        return this;
    }

    public T u(float f10) {
        this.f11089a = f10;
        return this;
    }

    /* access modifiers changed from: package-private */
    public abstract void v(float f10);

    public void w() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        } else if (!this.f11094f) {
            x();
        }
    }

    /* access modifiers changed from: package-private */
    public abstract boolean y(long j10);
}
