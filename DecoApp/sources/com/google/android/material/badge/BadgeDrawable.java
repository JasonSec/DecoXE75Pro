package com.google.android.material.badge;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.PluralsRes;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.annotation.XmlRes;
import androidx.core.view.ViewCompat;
import com.google.android.material.badge.BadgeState;
import com.google.android.material.internal.b0;
import com.google.android.material.internal.y;
import com.google.android.material.resources.d;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.n;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.Locale;
import v2.a;

public class BadgeDrawable extends Drawable implements y.b {

    /* renamed from: n  reason: collision with root package name */
    public static final int f22683n = 8388661;

    /* renamed from: o  reason: collision with root package name */
    public static final int f22684o = 8388659;

    /* renamed from: p  reason: collision with root package name */
    public static final int f22685p = 8388693;

    /* renamed from: q  reason: collision with root package name */
    public static final int f22686q = 8388691;

    /* renamed from: r  reason: collision with root package name */
    private static final int f22687r = 9;
    @StyleRes

    /* renamed from: s  reason: collision with root package name */
    private static final int f22688s = a.n.Widget_MaterialComponents_Badge;
    @AttrRes

    /* renamed from: t  reason: collision with root package name */
    private static final int f22689t = a.c.badgeStyle;

    /* renamed from: u  reason: collision with root package name */
    static final String f22690u = "+";

    /* renamed from: v  reason: collision with root package name */
    static final int f22691v = 0;

    /* renamed from: w  reason: collision with root package name */
    static final int f22692w = 1;

    /* renamed from: x  reason: collision with root package name */
    static final int f22693x = -1;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<Context> f22694a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final MaterialShapeDrawable f22695b;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final y f22696c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final Rect f22697d = new Rect();
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private final BadgeState f22698e;

    /* renamed from: f  reason: collision with root package name */
    private float f22699f;

    /* renamed from: g  reason: collision with root package name */
    private float f22700g;

    /* renamed from: h  reason: collision with root package name */
    private int f22701h;

    /* renamed from: i  reason: collision with root package name */
    private float f22702i;

    /* renamed from: j  reason: collision with root package name */
    private float f22703j;

    /* renamed from: k  reason: collision with root package name */
    private float f22704k;
    @Nullable

    /* renamed from: l  reason: collision with root package name */
    private WeakReference<View> f22705l;
    @Nullable

    /* renamed from: m  reason: collision with root package name */
    private WeakReference<FrameLayout> f22706m;

    @Retention(RetentionPolicy.SOURCE)
    public @interface BadgeGravity {
    }

    class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f22707a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ FrameLayout f22708b;

        a(View view, FrameLayout frameLayout) {
            this.f22707a = view;
            this.f22708b = frameLayout;
        }

        public void run() {
            BadgeDrawable.this.n0(this.f22707a, this.f22708b);
        }
    }

    private BadgeDrawable(@NonNull Context context, @XmlRes int i10, @AttrRes int i11, @StyleRes int i12, @Nullable BadgeState.State state) {
        this.f22694a = new WeakReference<>(context);
        b0.c(context);
        y yVar = new y(this);
        this.f22696c = yVar;
        yVar.e().setTextAlign(Paint.Align.CENTER);
        BadgeState badgeState = new BadgeState(context, i10, i11, i12, state);
        this.f22698e = badgeState;
        this.f22695b = new MaterialShapeDrawable(n.b(context, badgeState.y() ? badgeState.l() : badgeState.i(), badgeState.y() ? badgeState.k() : badgeState.h()).m());
        L();
    }

    private void C() {
        this.f22696c.e().setAlpha(getAlpha());
        invalidateSelf();
    }

    private void D() {
        ColorStateList valueOf = ColorStateList.valueOf(this.f22698e.f());
        if (this.f22695b.y() != valueOf) {
            this.f22695b.o0(valueOf);
            invalidateSelf();
        }
    }

    private void E() {
        WeakReference<View> weakReference = this.f22705l;
        if (weakReference != null && weakReference.get() != null) {
            View view = this.f22705l.get();
            WeakReference<FrameLayout> weakReference2 = this.f22706m;
            n0(view, weakReference2 != null ? weakReference2.get() : null);
        }
    }

    private void F() {
        Context context = this.f22694a.get();
        if (context != null) {
            this.f22695b.setShapeAppearanceModel(n.b(context, this.f22698e.y() ? this.f22698e.l() : this.f22698e.i(), this.f22698e.y() ? this.f22698e.k() : this.f22698e.h()).m());
            invalidateSelf();
        }
    }

    private void G() {
        d dVar;
        Context context = this.f22694a.get();
        if (context != null && this.f22696c.d() != (dVar = new d(context, this.f22698e.v()))) {
            this.f22696c.i(dVar, context);
            H();
            o0();
            invalidateSelf();
        }
    }

    private void H() {
        this.f22696c.e().setColor(this.f22698e.j());
        invalidateSelf();
    }

    private void I() {
        p0();
        this.f22696c.j(true);
        o0();
        invalidateSelf();
    }

    private void J() {
        this.f22696c.j(true);
        F();
        o0();
        invalidateSelf();
    }

    private void K() {
        boolean z10 = this.f22698e.z();
        setVisible(z10, false);
        if (a.f22749a && p() != null && !z10) {
            ((ViewGroup) p().getParent()).invalidate();
        }
    }

    private void L() {
        F();
        G();
        I();
        J();
        C();
        D();
        H();
        E();
        o0();
        K();
    }

    private void b(@NonNull Rect rect, @NonNull View view) {
        float f10 = !B() ? this.f22698e.f22714c : this.f22698e.f22715d;
        this.f22702i = f10;
        if (f10 != -1.0f) {
            this.f22704k = f10;
        } else {
            this.f22704k = (float) Math.round((!B() ? this.f22698e.f22717f : this.f22698e.f22719h) / 2.0f);
            f10 = (float) Math.round((!B() ? this.f22698e.f22716e : this.f22698e.f22718g) / 2.0f);
        }
        this.f22703j = f10;
        if (u() > 9) {
            this.f22703j = Math.max(this.f22703j, (this.f22696c.f(m()) / 2.0f) + this.f22698e.f22720i);
        }
        int x10 = x();
        int g10 = this.f22698e.g();
        this.f22700g = (float) ((g10 == 8388691 || g10 == 8388693) ? rect.bottom - x10 : rect.top + x10);
        int w10 = w();
        int g11 = this.f22698e.g();
        this.f22699f = (g11 == 8388659 || g11 == 8388691 ? ViewCompat.Z(view) != 0 : ViewCompat.Z(view) == 0) ? (((float) rect.right) + this.f22703j) - ((float) w10) : (((float) rect.left) - this.f22703j) + ((float) w10);
    }

    @NonNull
    public static BadgeDrawable d(@NonNull Context context) {
        return new BadgeDrawable(context, 0, f22689t, f22688s, (BadgeState.State) null);
    }

    @NonNull
    public static BadgeDrawable e(@NonNull Context context, @XmlRes int i10) {
        return new BadgeDrawable(context, i10, f22689t, f22688s, (BadgeState.State) null);
    }

    @NonNull
    static BadgeDrawable f(@NonNull Context context, @NonNull BadgeState.State state) {
        return new BadgeDrawable(context, 0, f22689t, f22688s, state);
    }

    private void g(Canvas canvas) {
        Rect rect = new Rect();
        String m10 = m();
        this.f22696c.e().getTextBounds(m10, 0, m10.length(), rect);
        canvas.drawText(m10, this.f22699f, this.f22700g + ((float) (rect.height() / 2)), this.f22696c.e());
    }

    private void j0(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup == null || viewGroup.getId() != a.h.mtrl_anchor_parent) {
            WeakReference<FrameLayout> weakReference = this.f22706m;
            if (weakReference == null || weakReference.get() != viewGroup) {
                k0(view);
                FrameLayout frameLayout = new FrameLayout(view.getContext());
                frameLayout.setId(a.h.mtrl_anchor_parent);
                frameLayout.setClipChildren(false);
                frameLayout.setClipToPadding(false);
                frameLayout.setLayoutParams(view.getLayoutParams());
                frameLayout.setMinimumWidth(view.getWidth());
                frameLayout.setMinimumHeight(view.getHeight());
                int indexOfChild = viewGroup.indexOfChild(view);
                viewGroup.removeViewAt(indexOfChild);
                view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                frameLayout.addView(view);
                viewGroup.addView(frameLayout, indexOfChild);
                this.f22706m = new WeakReference<>(frameLayout);
                frameLayout.post(new a(view, frameLayout));
            }
        }
    }

    private static void k0(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    @NonNull
    private String m() {
        if (u() <= this.f22701h) {
            return NumberFormat.getInstance(this.f22698e.t()).format((long) u());
        }
        Context context = this.f22694a.get();
        if (context == null) {
            return "";
        }
        return String.format(this.f22698e.t(), context.getString(a.m.mtrl_exceed_max_badge_number_suffix), new Object[]{Integer.valueOf(this.f22701h), "+"});
    }

    private void o0() {
        Context context = this.f22694a.get();
        WeakReference<View> weakReference = this.f22705l;
        ViewGroup viewGroup = null;
        View view = weakReference != null ? weakReference.get() : null;
        if (context != null && view != null) {
            Rect rect = new Rect();
            rect.set(this.f22697d);
            Rect rect2 = new Rect();
            view.getDrawingRect(rect2);
            WeakReference<FrameLayout> weakReference2 = this.f22706m;
            if (weakReference2 != null) {
                viewGroup = weakReference2.get();
            }
            if (viewGroup != null || a.f22749a) {
                if (viewGroup == null) {
                    viewGroup = (ViewGroup) view.getParent();
                }
                viewGroup.offsetDescendantRectToMyCoords(view, rect2);
            }
            b(rect2, view);
            a.o(this.f22697d, this.f22699f, this.f22700g, this.f22703j, this.f22704k);
            float f10 = this.f22702i;
            if (f10 != -1.0f) {
                this.f22695b.k0(f10);
            }
            if (!rect.equals(this.f22697d)) {
                this.f22695b.setBounds(this.f22697d);
            }
        }
    }

    private void p0() {
        this.f22701h = ((int) Math.pow(10.0d, ((double) t()) - 1.0d)) - 1;
    }

    private int w() {
        int p10 = B() ? this.f22698e.p() : this.f22698e.q();
        if (this.f22698e.f22723l == 1) {
            p10 += B() ? this.f22698e.f22722k : this.f22698e.f22721j;
        }
        return p10 + this.f22698e.c();
    }

    private int x() {
        int w10 = B() ? this.f22698e.w() : this.f22698e.x();
        if (this.f22698e.f22723l == 0) {
            w10 -= Math.round(this.f22704k);
        }
        return w10 + this.f22698e.d();
    }

    @Px
    public int A() {
        return this.f22698e.x();
    }

    public boolean B() {
        return this.f22698e.y();
    }

    /* access modifiers changed from: package-private */
    public void M(int i10) {
        this.f22698e.B(i10);
        o0();
    }

    /* access modifiers changed from: package-private */
    public void N(@Px int i10) {
        this.f22698e.C(i10);
        o0();
    }

    public void O(@ColorInt int i10) {
        this.f22698e.E(i10);
        D();
    }

    public void P(int i10) {
        if (this.f22698e.g() != i10) {
            this.f22698e.F(i10);
            E();
        }
    }

    public void Q(@NonNull Locale locale) {
        if (!locale.equals(this.f22698e.t())) {
            this.f22698e.S(locale);
            invalidateSelf();
        }
    }

    public void R(@ColorInt int i10) {
        if (this.f22696c.e().getColor() != i10) {
            this.f22698e.I(i10);
            H();
        }
    }

    public void S(@StyleRes int i10) {
        this.f22698e.K(i10);
        F();
    }

    public void T(@StyleRes int i10) {
        this.f22698e.J(i10);
        F();
    }

    public void U(@StyleRes int i10) {
        this.f22698e.H(i10);
        F();
    }

    public void V(@StyleRes int i10) {
        this.f22698e.G(i10);
        F();
    }

    public void W(@StringRes int i10) {
        this.f22698e.L(i10);
    }

    public void X(CharSequence charSequence) {
        this.f22698e.M(charSequence);
    }

    public void Y(@PluralsRes int i10) {
        this.f22698e.N(i10);
    }

    public void Z(int i10) {
        b0(i10);
        a0(i10);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void a() {
        invalidateSelf();
    }

    public void a0(@Px int i10) {
        this.f22698e.O(i10);
        o0();
    }

    public void b0(@Px int i10) {
        this.f22698e.P(i10);
        o0();
    }

    public void c() {
        if (B()) {
            this.f22698e.a();
            J();
        }
    }

    public void c0(int i10) {
        if (this.f22698e.r() != i10) {
            this.f22698e.Q(i10);
            I();
        }
    }

    public void d0(int i10) {
        int max = Math.max(0, i10);
        if (this.f22698e.s() != max) {
            this.f22698e.R(max);
            J();
        }
    }

    public void draw(@NonNull Canvas canvas) {
        if (!getBounds().isEmpty() && getAlpha() != 0 && isVisible()) {
            this.f22695b.draw(canvas);
            if (B()) {
                g(canvas);
            }
        }
    }

    public void e0(@StyleRes int i10) {
        this.f22698e.T(i10);
        G();
    }

    public void f0(int i10) {
        h0(i10);
        g0(i10);
    }

    public void g0(@Px int i10) {
        this.f22698e.U(i10);
        o0();
    }

    public int getAlpha() {
        return this.f22698e.e();
    }

    public int getIntrinsicHeight() {
        return this.f22697d.height();
    }

    public int getIntrinsicWidth() {
        return this.f22697d.width();
    }

    public int getOpacity() {
        return -3;
    }

    /* access modifiers changed from: package-private */
    public int h() {
        return this.f22698e.c();
    }

    public void h0(@Px int i10) {
        this.f22698e.V(i10);
        o0();
    }

    /* access modifiers changed from: package-private */
    @Px
    public int i() {
        return this.f22698e.d();
    }

    public void i0(boolean z10) {
        this.f22698e.W(z10);
        K();
    }

    public boolean isStateful() {
        return false;
    }

    @ColorInt
    public int j() {
        return this.f22695b.y().getDefaultColor();
    }

    public int k() {
        return this.f22698e.g();
    }

    @NonNull
    public Locale l() {
        return this.f22698e.t();
    }

    public void l0(@NonNull View view) {
        n0(view, (FrameLayout) null);
    }

    @Deprecated
    public void m0(@NonNull View view, @Nullable ViewGroup viewGroup) {
        if (viewGroup instanceof FrameLayout) {
            n0(view, (FrameLayout) viewGroup);
            return;
        }
        throw new IllegalArgumentException("customBadgeParent must be a FrameLayout");
    }

    @ColorInt
    public int n() {
        return this.f22696c.e().getColor();
    }

    public void n0(@NonNull View view, @Nullable FrameLayout frameLayout) {
        this.f22705l = new WeakReference<>(view);
        boolean z10 = a.f22749a;
        if (!z10 || frameLayout != null) {
            this.f22706m = new WeakReference<>(frameLayout);
        } else {
            j0(view);
        }
        if (!z10) {
            k0(view);
        }
        o0();
        invalidateSelf();
    }

    @Nullable
    public CharSequence o() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        if (!B()) {
            return this.f22698e.n();
        }
        if (this.f22698e.o() == 0 || (context = this.f22694a.get()) == null) {
            return null;
        }
        if (u() <= this.f22701h) {
            return context.getResources().getQuantityString(this.f22698e.o(), u(), new Object[]{Integer.valueOf(u())});
        }
        return context.getString(this.f22698e.m(), new Object[]{Integer.valueOf(this.f22701h)});
    }

    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Nullable
    public FrameLayout p() {
        WeakReference<FrameLayout> weakReference = this.f22706m;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public int q() {
        return this.f22698e.q();
    }

    @Px
    public int r() {
        return this.f22698e.p();
    }

    @Px
    public int s() {
        return this.f22698e.q();
    }

    public void setAlpha(int i10) {
        this.f22698e.D(i10);
        C();
    }

    public void setColorFilter(ColorFilter colorFilter) {
    }

    public int t() {
        return this.f22698e.r();
    }

    public int u() {
        if (B()) {
            return this.f22698e.s();
        }
        return 0;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public BadgeState.State v() {
        return this.f22698e.u();
    }

    public int y() {
        return this.f22698e.x();
    }

    @Px
    public int z() {
        return this.f22698e.w();
    }
}
