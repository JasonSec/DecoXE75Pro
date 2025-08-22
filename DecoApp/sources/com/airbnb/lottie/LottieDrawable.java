package com.airbnb.lottie;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class LottieDrawable extends Drawable implements Drawable.Callback, Animatable {
    public static final int A = -1;

    /* renamed from: x  reason: collision with root package name */
    private static final String f16520x = "LottieDrawable";

    /* renamed from: y  reason: collision with root package name */
    public static final int f16521y = 1;

    /* renamed from: z  reason: collision with root package name */
    public static final int f16522z = 2;

    /* renamed from: a  reason: collision with root package name */
    private final Matrix f16523a = new Matrix();

    /* renamed from: b  reason: collision with root package name */
    private f f16524b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final com.airbnb.lottie.utils.g f16525c;

    /* renamed from: d  reason: collision with root package name */
    private float f16526d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f16527e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f16528f;

    /* renamed from: g  reason: collision with root package name */
    private final Set<r> f16529g;

    /* renamed from: h  reason: collision with root package name */
    private final ArrayList<s> f16530h;

    /* renamed from: i  reason: collision with root package name */
    private final ValueAnimator.AnimatorUpdateListener f16531i;
    @Nullable

    /* renamed from: j  reason: collision with root package name */
    private ImageView.ScaleType f16532j;
    @Nullable

    /* renamed from: k  reason: collision with root package name */
    private com.airbnb.lottie.manager.b f16533k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private String f16534l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private d f16535m;
    @Nullable

    /* renamed from: n  reason: collision with root package name */
    private com.airbnb.lottie.manager.a f16536n;
    @Nullable

    /* renamed from: o  reason: collision with root package name */
    c f16537o;
    @Nullable

    /* renamed from: p  reason: collision with root package name */
    s f16538p;

    /* renamed from: q  reason: collision with root package name */
    private boolean f16539q;
    /* access modifiers changed from: private */
    @Nullable

    /* renamed from: r  reason: collision with root package name */
    public com.airbnb.lottie.model.layer.b f16540r;

    /* renamed from: s  reason: collision with root package name */
    private int f16541s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f16542t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f16543u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f16544v;

    /* renamed from: w  reason: collision with root package name */
    private boolean f16545w;

    @Retention(RetentionPolicy.SOURCE)
    public @interface RepeatMode {
    }

    class a implements s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f16546a;

        a(String str) {
            this.f16546a = str;
        }

        public void a(f fVar) {
            LottieDrawable.this.l0(this.f16546a);
        }
    }

    class b implements s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f16548a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f16549b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f16550c;

        b(String str, String str2, boolean z10) {
            this.f16548a = str;
            this.f16549b = str2;
            this.f16550c = z10;
        }

        public void a(f fVar) {
            LottieDrawable.this.m0(this.f16548a, this.f16549b, this.f16550c);
        }
    }

    class c implements s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f16552a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ int f16553b;

        c(int i10, int i11) {
            this.f16552a = i10;
            this.f16553b = i11;
        }

        public void a(f fVar) {
            LottieDrawable.this.k0(this.f16552a, this.f16553b);
        }
    }

    class d implements s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ float f16555a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ float f16556b;

        d(float f10, float f11) {
            this.f16555a = f10;
            this.f16556b = f11;
        }

        public void a(f fVar) {
            LottieDrawable.this.n0(this.f16555a, this.f16556b);
        }
    }

    class e implements s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f16558a;

        e(int i10) {
            this.f16558a = i10;
        }

        public void a(f fVar) {
            LottieDrawable.this.e0(this.f16558a);
        }
    }

    class f implements s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ float f16560a;

        f(float f10) {
            this.f16560a = f10;
        }

        public void a(f fVar) {
            LottieDrawable.this.s0(this.f16560a);
        }
    }

    class g implements s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.model.d f16562a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Object f16563b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.value.j f16564c;

        g(com.airbnb.lottie.model.d dVar, Object obj, com.airbnb.lottie.value.j jVar) {
            this.f16562a = dVar;
            this.f16563b = obj;
            this.f16564c = jVar;
        }

        public void a(f fVar) {
            LottieDrawable.this.h(this.f16562a, this.f16563b, this.f16564c);
        }
    }

    class h extends com.airbnb.lottie.value.j<T> {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ com.airbnb.lottie.value.l f16566d;

        h(com.airbnb.lottie.value.l lVar) {
            this.f16566d = lVar;
        }

        public T a(com.airbnb.lottie.value.b<T> bVar) {
            return this.f16566d.a(bVar);
        }
    }

    class i implements ValueAnimator.AnimatorUpdateListener {
        i() {
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            if (LottieDrawable.this.f16540r != null) {
                LottieDrawable.this.f16540r.G(LottieDrawable.this.f16525c.i());
            }
        }
    }

    class j implements s {
        j() {
        }

        public void a(f fVar) {
            LottieDrawable.this.T();
        }
    }

    class k implements s {
        k() {
        }

        public void a(f fVar) {
            LottieDrawable.this.Z();
        }
    }

    class l implements s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f16571a;

        l(int i10) {
            this.f16571a = i10;
        }

        public void a(f fVar) {
            LottieDrawable.this.o0(this.f16571a);
        }
    }

    class m implements s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ float f16573a;

        m(float f10) {
            this.f16573a = f10;
        }

        public void a(f fVar) {
            LottieDrawable.this.q0(this.f16573a);
        }
    }

    class n implements s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f16575a;

        n(int i10) {
            this.f16575a = i10;
        }

        public void a(f fVar) {
            LottieDrawable.this.h0(this.f16575a);
        }
    }

    class o implements s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ float f16577a;

        o(float f10) {
            this.f16577a = f10;
        }

        public void a(f fVar) {
            LottieDrawable.this.j0(this.f16577a);
        }
    }

    class p implements s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f16579a;

        p(String str) {
            this.f16579a = str;
        }

        public void a(f fVar) {
            LottieDrawable.this.p0(this.f16579a);
        }
    }

    class q implements s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f16581a;

        q(String str) {
            this.f16581a = str;
        }

        public void a(f fVar) {
            LottieDrawable.this.i0(this.f16581a);
        }
    }

    private static class r {

        /* renamed from: a  reason: collision with root package name */
        final String f16583a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        final String f16584b;
        @Nullable

        /* renamed from: c  reason: collision with root package name */
        final ColorFilter f16585c;

        r(@Nullable String str, @Nullable String str2, @Nullable ColorFilter colorFilter) {
            this.f16583a = str;
            this.f16584b = str2;
            this.f16585c = colorFilter;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof r)) {
                return false;
            }
            r rVar = (r) obj;
            return hashCode() == rVar.hashCode() && this.f16585c == rVar.f16585c;
        }

        public int hashCode() {
            String str = this.f16583a;
            int hashCode = str != null ? 527 * str.hashCode() : 17;
            String str2 = this.f16584b;
            return str2 != null ? hashCode * 31 * str2.hashCode() : hashCode;
        }
    }

    private interface s {
        void a(f fVar);
    }

    public LottieDrawable() {
        com.airbnb.lottie.utils.g gVar = new com.airbnb.lottie.utils.g();
        this.f16525c = gVar;
        this.f16526d = 1.0f;
        this.f16527e = true;
        this.f16528f = false;
        this.f16529g = new HashSet();
        this.f16530h = new ArrayList<>();
        i iVar = new i();
        this.f16531i = iVar;
        this.f16541s = 255;
        this.f16544v = true;
        this.f16545w = false;
        gVar.addUpdateListener(iVar);
    }

    private float B(@NonNull Canvas canvas) {
        return Math.min(((float) canvas.getWidth()) / ((float) this.f16524b.b().width()), ((float) canvas.getHeight()) / ((float) this.f16524b.b().height()));
    }

    private void C0() {
        if (this.f16524b != null) {
            float H = H();
            setBounds(0, 0, (int) (((float) this.f16524b.b().width()) * H), (int) (((float) this.f16524b.b().height()) * H));
        }
    }

    private void j() {
        this.f16540r = new com.airbnb.lottie.model.layer.b(this, com.airbnb.lottie.parser.s.a(this.f16524b), this.f16524b.j(), this.f16524b);
    }

    private void n(@NonNull Canvas canvas) {
        if (ImageView.ScaleType.FIT_XY == this.f16532j) {
            o(canvas);
        } else {
            p(canvas);
        }
    }

    private void o(Canvas canvas) {
        float f10;
        if (this.f16540r != null) {
            Rect bounds = getBounds();
            float width = ((float) bounds.width()) / ((float) this.f16524b.b().width());
            float height = ((float) bounds.height()) / ((float) this.f16524b.b().height());
            int i10 = -1;
            if (this.f16544v) {
                float min = Math.min(width, height);
                if (min < 1.0f) {
                    f10 = 1.0f / min;
                    width /= f10;
                    height /= f10;
                } else {
                    f10 = 1.0f;
                }
                if (f10 > 1.0f) {
                    i10 = canvas.save();
                    float width2 = ((float) bounds.width()) / 2.0f;
                    float height2 = ((float) bounds.height()) / 2.0f;
                    float f11 = width2 * min;
                    float f12 = min * height2;
                    canvas.translate(width2 - f11, height2 - f12);
                    canvas.scale(f10, f10, f11, f12);
                }
            }
            this.f16523a.reset();
            this.f16523a.preScale(width, height);
            this.f16540r.g(canvas, this.f16523a, this.f16541s);
            if (i10 > 0) {
                canvas.restoreToCount(i10);
            }
        }
    }

    private void p(Canvas canvas) {
        float f10;
        int i10;
        if (this.f16540r != null) {
            float f11 = this.f16526d;
            float B = B(canvas);
            if (f11 > B) {
                f10 = this.f16526d / B;
            } else {
                B = f11;
                f10 = 1.0f;
            }
            if (f10 > 1.0f) {
                i10 = canvas.save();
                float width = ((float) this.f16524b.b().width()) / 2.0f;
                float height = ((float) this.f16524b.b().height()) / 2.0f;
                float f12 = width * B;
                float f13 = height * B;
                canvas.translate((H() * width) - f12, (H() * height) - f13);
                canvas.scale(f10, f10, f12, f13);
            } else {
                i10 = -1;
            }
            this.f16523a.reset();
            this.f16523a.preScale(B, B);
            this.f16540r.g(canvas, this.f16523a, this.f16541s);
            if (i10 > 0) {
                canvas.restoreToCount(i10);
            }
        }
    }

    @Nullable
    private Context u() {
        Drawable.Callback callback = getCallback();
        if (callback != null && (callback instanceof View)) {
            return ((View) callback).getContext();
        }
        return null;
    }

    private com.airbnb.lottie.manager.a v() {
        if (getCallback() == null) {
            return null;
        }
        if (this.f16536n == null) {
            this.f16536n = new com.airbnb.lottie.manager.a(getCallback(), this.f16537o);
        }
        return this.f16536n;
    }

    private com.airbnb.lottie.manager.b y() {
        if (getCallback() == null) {
            return null;
        }
        com.airbnb.lottie.manager.b bVar = this.f16533k;
        if (bVar != null && !bVar.b(u())) {
            this.f16533k = null;
        }
        if (this.f16533k == null) {
            this.f16533k = new com.airbnb.lottie.manager.b(getCallback(), this.f16534l, this.f16535m, this.f16524b.i());
        }
        return this.f16533k;
    }

    public float A() {
        return this.f16525c.l();
    }

    public void A0(s sVar) {
        this.f16538p = sVar;
    }

    @Nullable
    public Bitmap B0(String str, @Nullable Bitmap bitmap) {
        com.airbnb.lottie.manager.b y10 = y();
        if (y10 == null) {
            com.airbnb.lottie.utils.f.e("Cannot update bitmap. Most likely the drawable is not added to a View which prevents Lottie from getting a Context.");
            return null;
        }
        Bitmap e10 = y10.e(str, bitmap);
        invalidateSelf();
        return e10;
    }

    public float C() {
        return this.f16525c.n();
    }

    @Nullable
    public p D() {
        f fVar = this.f16524b;
        if (fVar != null) {
            return fVar.n();
        }
        return null;
    }

    public boolean D0() {
        return this.f16538p == null && this.f16524b.c().z() > 0;
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    public float E() {
        return this.f16525c.i();
    }

    public int F() {
        return this.f16525c.getRepeatCount();
    }

    public int G() {
        return this.f16525c.getRepeatMode();
    }

    public float H() {
        return this.f16526d;
    }

    public float I() {
        return this.f16525c.o();
    }

    @Nullable
    public s J() {
        return this.f16538p;
    }

    @Nullable
    public Typeface K(String str, String str2) {
        com.airbnb.lottie.manager.a v10 = v();
        if (v10 != null) {
            return v10.b(str, str2);
        }
        return null;
    }

    public boolean L() {
        com.airbnb.lottie.model.layer.b bVar = this.f16540r;
        return bVar != null && bVar.J();
    }

    public boolean M() {
        com.airbnb.lottie.model.layer.b bVar = this.f16540r;
        return bVar != null && bVar.K();
    }

    public boolean N() {
        com.airbnb.lottie.utils.g gVar = this.f16525c;
        if (gVar == null) {
            return false;
        }
        return gVar.isRunning();
    }

    public boolean O() {
        return this.f16543u;
    }

    public boolean P() {
        return this.f16525c.getRepeatCount() == -1;
    }

    public boolean Q() {
        return this.f16539q;
    }

    @Deprecated
    public void R(boolean z10) {
        this.f16525c.setRepeatCount(z10 ? -1 : 0);
    }

    public void S() {
        this.f16530h.clear();
        this.f16525c.q();
    }

    @MainThread
    public void T() {
        if (this.f16540r == null) {
            this.f16530h.add(new j());
            return;
        }
        if (this.f16527e || F() == 0) {
            this.f16525c.r();
        }
        if (!this.f16527e) {
            e0((int) (I() < 0.0f ? C() : A()));
            this.f16525c.h();
        }
    }

    public void U() {
        this.f16525c.removeAllListeners();
    }

    public void V() {
        this.f16525c.removeAllUpdateListeners();
        this.f16525c.addUpdateListener(this.f16531i);
    }

    public void W(Animator.AnimatorListener animatorListener) {
        this.f16525c.removeListener(animatorListener);
    }

    public void X(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f16525c.removeUpdateListener(animatorUpdateListener);
    }

    public List<com.airbnb.lottie.model.d> Y(com.airbnb.lottie.model.d dVar) {
        if (this.f16540r == null) {
            com.airbnb.lottie.utils.f.e("Cannot resolve KeyPath. Composition is not set yet.");
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        this.f16540r.d(dVar, 0, arrayList, new com.airbnb.lottie.model.d(new String[0]));
        return arrayList;
    }

    @MainThread
    public void Z() {
        if (this.f16540r == null) {
            this.f16530h.add(new k());
            return;
        }
        if (this.f16527e || F() == 0) {
            this.f16525c.v();
        }
        if (!this.f16527e) {
            e0((int) (I() < 0.0f ? C() : A()));
            this.f16525c.h();
        }
    }

    public void a0() {
        this.f16525c.w();
    }

    public void b0(boolean z10) {
        this.f16543u = z10;
    }

    public boolean c0(f fVar) {
        if (this.f16524b == fVar) {
            return false;
        }
        this.f16545w = false;
        l();
        this.f16524b = fVar;
        j();
        this.f16525c.x(fVar);
        s0(this.f16525c.getAnimatedFraction());
        w0(this.f16526d);
        C0();
        Iterator it2 = new ArrayList(this.f16530h).iterator();
        while (it2.hasNext()) {
            ((s) it2.next()).a(fVar);
            it2.remove();
        }
        this.f16530h.clear();
        fVar.x(this.f16542t);
        Drawable.Callback callback = getCallback();
        if (!(callback instanceof ImageView)) {
            return true;
        }
        ImageView imageView = (ImageView) callback;
        imageView.setImageDrawable((Drawable) null);
        imageView.setImageDrawable(this);
        return true;
    }

    public void d0(c cVar) {
        this.f16537o = cVar;
        com.airbnb.lottie.manager.a aVar = this.f16536n;
        if (aVar != null) {
            aVar.d(cVar);
        }
    }

    public void draw(@NonNull Canvas canvas) {
        this.f16545w = false;
        e.a("Drawable#draw");
        if (this.f16528f) {
            try {
                n(canvas);
            } catch (Throwable th2) {
                com.airbnb.lottie.utils.f.c("Lottie crashed in draw!", th2);
            }
        } else {
            n(canvas);
        }
        e.b("Drawable#draw");
    }

    public void e0(int i10) {
        if (this.f16524b == null) {
            this.f16530h.add(new e(i10));
        } else {
            this.f16525c.y((float) i10);
        }
    }

    public void f(Animator.AnimatorListener animatorListener) {
        this.f16525c.addListener(animatorListener);
    }

    public void f0(d dVar) {
        this.f16535m = dVar;
        com.airbnb.lottie.manager.b bVar = this.f16533k;
        if (bVar != null) {
            bVar.d(dVar);
        }
    }

    public void g(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.f16525c.addUpdateListener(animatorUpdateListener);
    }

    public void g0(@Nullable String str) {
        this.f16534l = str;
    }

    public int getAlpha() {
        return this.f16541s;
    }

    public int getIntrinsicHeight() {
        f fVar = this.f16524b;
        if (fVar == null) {
            return -1;
        }
        return (int) (((float) fVar.b().height()) * H());
    }

    public int getIntrinsicWidth() {
        f fVar = this.f16524b;
        if (fVar == null) {
            return -1;
        }
        return (int) (((float) fVar.b().width()) * H());
    }

    public int getOpacity() {
        return -3;
    }

    public <T> void h(com.airbnb.lottie.model.d dVar, T t10, com.airbnb.lottie.value.j<T> jVar) {
        if (this.f16540r == null) {
            this.f16530h.add(new g(dVar, t10, jVar));
            return;
        }
        boolean z10 = true;
        if (dVar.d() != null) {
            dVar.d().c(t10, jVar);
        } else {
            List<com.airbnb.lottie.model.d> Y = Y(dVar);
            for (int i10 = 0; i10 < Y.size(); i10++) {
                Y.get(i10).d().c(t10, jVar);
            }
            z10 = true ^ Y.isEmpty();
        }
        if (z10) {
            invalidateSelf();
            if (t10 == l.A) {
                s0(E());
            }
        }
    }

    public void h0(int i10) {
        if (this.f16524b == null) {
            this.f16530h.add(new n(i10));
        } else {
            this.f16525c.z(((float) i10) + 0.99f);
        }
    }

    public <T> void i(com.airbnb.lottie.model.d dVar, T t10, com.airbnb.lottie.value.l<T> lVar) {
        h(dVar, t10, new h(lVar));
    }

    public void i0(String str) {
        f fVar = this.f16524b;
        if (fVar == null) {
            this.f16530h.add(new q(str));
            return;
        }
        com.airbnb.lottie.model.g k10 = fVar.k(str);
        if (k10 != null) {
            h0((int) (k10.f17012b + k10.f17013c));
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + com.alibaba.android.arouter.utils.b.f17338h);
    }

    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    public void invalidateSelf() {
        if (!this.f16545w) {
            this.f16545w = true;
            Drawable.Callback callback = getCallback();
            if (callback != null) {
                callback.invalidateDrawable(this);
            }
        }
    }

    public boolean isRunning() {
        return N();
    }

    public void j0(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        f fVar = this.f16524b;
        if (fVar == null) {
            this.f16530h.add(new o(f10));
        } else {
            h0((int) com.airbnb.lottie.utils.i.j(fVar.p(), this.f16524b.f(), f10));
        }
    }

    public void k() {
        this.f16530h.clear();
        this.f16525c.cancel();
    }

    public void k0(int i10, int i11) {
        if (this.f16524b == null) {
            this.f16530h.add(new c(i10, i11));
        } else {
            this.f16525c.A((float) i10, ((float) i11) + 0.99f);
        }
    }

    public void l() {
        if (this.f16525c.isRunning()) {
            this.f16525c.cancel();
        }
        this.f16524b = null;
        this.f16540r = null;
        this.f16533k = null;
        this.f16525c.g();
        invalidateSelf();
    }

    public void l0(String str) {
        f fVar = this.f16524b;
        if (fVar == null) {
            this.f16530h.add(new a(str));
            return;
        }
        com.airbnb.lottie.model.g k10 = fVar.k(str);
        if (k10 != null) {
            int i10 = (int) k10.f17012b;
            k0(i10, ((int) k10.f17013c) + i10);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + com.alibaba.android.arouter.utils.b.f17338h);
    }

    public void m() {
        this.f16544v = false;
    }

    public void m0(String str, String str2, boolean z10) {
        f fVar = this.f16524b;
        if (fVar == null) {
            this.f16530h.add(new b(str, str2, z10));
            return;
        }
        com.airbnb.lottie.model.g k10 = fVar.k(str);
        if (k10 != null) {
            int i10 = (int) k10.f17012b;
            com.airbnb.lottie.model.g k11 = this.f16524b.k(str2);
            if (str2 != null) {
                k0(i10, (int) (k11.f17012b + (z10 ? 1.0f : 0.0f)));
                return;
            }
            throw new IllegalArgumentException("Cannot find marker with name " + str2 + com.alibaba.android.arouter.utils.b.f17338h);
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + com.alibaba.android.arouter.utils.b.f17338h);
    }

    public void n0(@FloatRange(from = 0.0d, to = 1.0d) float f10, @FloatRange(from = 0.0d, to = 1.0d) float f11) {
        f fVar = this.f16524b;
        if (fVar == null) {
            this.f16530h.add(new d(f10, f11));
        } else {
            k0((int) com.airbnb.lottie.utils.i.j(fVar.p(), this.f16524b.f(), f10), (int) com.airbnb.lottie.utils.i.j(this.f16524b.p(), this.f16524b.f(), f11));
        }
    }

    public void o0(int i10) {
        if (this.f16524b == null) {
            this.f16530h.add(new l(i10));
        } else {
            this.f16525c.B(i10);
        }
    }

    public void p0(String str) {
        f fVar = this.f16524b;
        if (fVar == null) {
            this.f16530h.add(new p(str));
            return;
        }
        com.airbnb.lottie.model.g k10 = fVar.k(str);
        if (k10 != null) {
            o0((int) k10.f17012b);
            return;
        }
        throw new IllegalArgumentException("Cannot find marker with name " + str + com.alibaba.android.arouter.utils.b.f17338h);
    }

    public void q(boolean z10) {
        if (this.f16539q != z10) {
            this.f16539q = z10;
            if (this.f16524b != null) {
                j();
            }
        }
    }

    public void q0(float f10) {
        f fVar = this.f16524b;
        if (fVar == null) {
            this.f16530h.add(new m(f10));
        } else {
            o0((int) com.airbnb.lottie.utils.i.j(fVar.p(), this.f16524b.f(), f10));
        }
    }

    public boolean r() {
        return this.f16539q;
    }

    public void r0(boolean z10) {
        this.f16542t = z10;
        f fVar = this.f16524b;
        if (fVar != null) {
            fVar.x(z10);
        }
    }

    @MainThread
    public void s() {
        this.f16530h.clear();
        this.f16525c.h();
    }

    public void s0(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        if (this.f16524b == null) {
            this.f16530h.add(new f(f10));
            return;
        }
        e.a("Drawable#setProgress");
        this.f16525c.y(com.airbnb.lottie.utils.i.j(this.f16524b.p(), this.f16524b.f(), f10));
        e.b("Drawable#setProgress");
    }

    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j10);
        }
    }

    public void setAlpha(@IntRange(from = 0, to = 255) int i10) {
        this.f16541s = i10;
        invalidateSelf();
    }

    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        com.airbnb.lottie.utils.f.e("Use addColorFilter instead.");
    }

    @MainThread
    public void start() {
        T();
    }

    @MainThread
    public void stop() {
        s();
    }

    public f t() {
        return this.f16524b;
    }

    public void t0(int i10) {
        this.f16525c.setRepeatCount(i10);
    }

    public void u0(int i10) {
        this.f16525c.setRepeatMode(i10);
    }

    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public void v0(boolean z10) {
        this.f16528f = z10;
    }

    public int w() {
        return (int) this.f16525c.j();
    }

    public void w0(float f10) {
        this.f16526d = f10;
        C0();
    }

    @Nullable
    public Bitmap x(String str) {
        com.airbnb.lottie.manager.b y10 = y();
        if (y10 != null) {
            return y10.a(str);
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public void x0(ImageView.ScaleType scaleType) {
        this.f16532j = scaleType;
    }

    public void y0(float f10) {
        this.f16525c.C(f10);
    }

    @Nullable
    public String z() {
        return this.f16534l;
    }

    /* access modifiers changed from: package-private */
    public void z0(Boolean bool) {
        this.f16527e = bool.booleanValue();
    }
}
