package com.google.android.material.tooltip;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.core.graphics.q1;
import com.google.android.material.animation.b;
import com.google.android.material.color.n;
import com.google.android.material.internal.b0;
import com.google.android.material.internal.y;
import com.google.android.material.resources.c;
import com.google.android.material.resources.d;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.g;
import com.google.android.material.shape.i;
import com.google.android.material.shape.k;
import org.apache.commons.net.ftp.l;
import v2.a;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class a extends MaterialShapeDrawable implements y.b {
    @StyleRes

    /* renamed from: i1  reason: collision with root package name */
    private static final int f25438i1 = a.n.Widget_MaterialComponents_Tooltip;
    @AttrRes

    /* renamed from: v1  reason: collision with root package name */
    private static final int f25439v1 = a.c.tooltipStyle;
    @Nullable
    private CharSequence E;
    @NonNull
    private final Context F;
    @Nullable
    private final Paint.FontMetrics G = new Paint.FontMetrics();
    @NonNull
    private final y H;
    @NonNull
    private final View.OnLayoutChangeListener I;
    @NonNull
    private final Rect J;
    private int K;
    private int L;
    private int M;
    private int P;
    private int Q;
    private int S;
    private float W;
    private float X;
    private final float Y;
    private float Z;

    /* renamed from: b1  reason: collision with root package name */
    private float f25440b1;

    /* renamed from: com.google.android.material.tooltip.a$a  reason: collision with other inner class name */
    class C0268a implements View.OnLayoutChangeListener {
        C0268a() {
        }

        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            a.this.r1(view);
        }
    }

    private a(@NonNull Context context, AttributeSet attributeSet, @AttrRes int i10, @StyleRes int i11) {
        super(context, attributeSet, i10, i11);
        y yVar = new y(this);
        this.H = yVar;
        this.I = new C0268a();
        this.J = new Rect();
        this.W = 1.0f;
        this.X = 1.0f;
        this.Y = 0.5f;
        this.Z = 0.5f;
        this.f25440b1 = 1.0f;
        this.F = context;
        yVar.e().density = context.getResources().getDisplayMetrics().density;
        yVar.e().setTextAlign(Paint.Align.CENTER);
    }

    private float Q0() {
        int i10;
        if (((this.J.right - getBounds().right) - this.S) - this.P < 0) {
            i10 = ((this.J.right - getBounds().right) - this.S) - this.P;
        } else if (((this.J.left - getBounds().left) - this.S) + this.P <= 0) {
            return 0.0f;
        } else {
            i10 = ((this.J.left - getBounds().left) - this.S) + this.P;
        }
        return (float) i10;
    }

    private float R0() {
        this.H.e().getFontMetrics(this.G);
        Paint.FontMetrics fontMetrics = this.G;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private float S0(@NonNull Rect rect) {
        return ((float) rect.centerY()) - R0();
    }

    @NonNull
    public static a T0(@NonNull Context context) {
        return V0(context, (AttributeSet) null, f25439v1, f25438i1);
    }

    @NonNull
    public static a U0(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        return V0(context, attributeSet, f25439v1, f25438i1);
    }

    @NonNull
    public static a V0(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i10, @StyleRes int i11) {
        a aVar = new a(context, attributeSet, i10, i11);
        aVar.g1(attributeSet, i10, i11);
        return aVar;
    }

    private g W0() {
        float width = ((float) (((double) getBounds().width()) - (((double) this.Q) * Math.sqrt(2.0d)))) / 2.0f;
        return new k(new i((float) this.Q), Math.min(Math.max(-Q0(), -width), width));
    }

    private void Y0(@NonNull Canvas canvas) {
        if (this.E != null) {
            Rect bounds = getBounds();
            int S0 = (int) S0(bounds);
            if (this.H.d() != null) {
                this.H.e().drawableState = getState();
                this.H.k(this.F);
                this.H.e().setAlpha((int) (this.f25440b1 * 255.0f));
            }
            CharSequence charSequence = this.E;
            canvas.drawText(charSequence, 0, charSequence.length(), (float) bounds.centerX(), (float) S0, this.H.e());
        }
    }

    private float f1() {
        CharSequence charSequence = this.E;
        if (charSequence == null) {
            return 0.0f;
        }
        return this.H.f(charSequence.toString());
    }

    private void g1(@Nullable AttributeSet attributeSet, @AttrRes int i10, @StyleRes int i11) {
        TypedArray k10 = b0.k(this.F, attributeSet, a.o.Tooltip, i10, i11, new int[0]);
        this.Q = this.F.getResources().getDimensionPixelSize(a.f.mtrl_tooltip_arrowSize);
        setShapeAppearanceModel(getShapeAppearanceModel().v().t(W0()).m());
        m1(k10.getText(a.o.Tooltip_android_text));
        d g10 = c.g(this.F, k10, a.o.Tooltip_android_textAppearance);
        if (g10 != null) {
            int i12 = a.o.Tooltip_android_textColor;
            if (k10.hasValue(i12)) {
                g10.k(c.a(this.F, k10, i12));
            }
        }
        n1(g10);
        Class<a> cls = a.class;
        o0(ColorStateList.valueOf(k10.getColor(a.o.Tooltip_backgroundTint, n.n(q1.B(n.c(this.F, 16842801, cls.getCanonicalName()), l.f94889q), q1.B(n.c(this.F, a.c.colorOnBackground, cls.getCanonicalName()), 153)))));
        F0(ColorStateList.valueOf(n.c(this.F, a.c.colorSurface, cls.getCanonicalName())));
        this.K = k10.getDimensionPixelSize(a.o.Tooltip_android_padding, 0);
        this.L = k10.getDimensionPixelSize(a.o.Tooltip_android_minWidth, 0);
        this.M = k10.getDimensionPixelSize(a.o.Tooltip_android_minHeight, 0);
        this.P = k10.getDimensionPixelSize(a.o.Tooltip_android_layout_margin, 0);
        k10.recycle();
    }

    /* access modifiers changed from: private */
    public void r1(@NonNull View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        this.S = iArr[0];
        view.getWindowVisibleDisplayFrame(this.J);
    }

    public void X0(@Nullable View view) {
        if (view != null) {
            view.removeOnLayoutChangeListener(this.I);
        }
    }

    public int Z0() {
        return this.P;
    }

    public void a() {
        invalidateSelf();
    }

    public int a1() {
        return this.M;
    }

    public int b1() {
        return this.L;
    }

    @Nullable
    public CharSequence c1() {
        return this.E;
    }

    @Nullable
    public d d1() {
        return this.H.d();
    }

    public void draw(@NonNull Canvas canvas) {
        canvas.save();
        canvas.scale(this.W, this.X, ((float) getBounds().left) + (((float) getBounds().width()) * 0.5f), ((float) getBounds().top) + (((float) getBounds().height()) * this.Z));
        canvas.translate(Q0(), (float) (-((((double) this.Q) * Math.sqrt(2.0d)) - ((double) this.Q))));
        super.draw(canvas);
        Y0(canvas);
        canvas.restore();
    }

    public int e1() {
        return this.K;
    }

    public int getIntrinsicHeight() {
        return (int) Math.max(this.H.e().getTextSize(), (float) this.M);
    }

    public int getIntrinsicWidth() {
        return (int) Math.max(((float) (this.K * 2)) + f1(), (float) this.L);
    }

    public void h1(@Px int i10) {
        this.P = i10;
        invalidateSelf();
    }

    public void i1(@Px int i10) {
        this.M = i10;
        invalidateSelf();
    }

    public void j1(@Px int i10) {
        this.L = i10;
        invalidateSelf();
    }

    public void k1(@Nullable View view) {
        if (view != null) {
            r1(view);
            view.addOnLayoutChangeListener(this.I);
        }
    }

    public void l1(@FloatRange(from = 0.0d, to = 1.0d) float f10) {
        this.Z = 1.2f;
        this.W = f10;
        this.X = f10;
        this.f25440b1 = b.b(0.0f, 1.0f, 0.19f, 1.0f, f10);
        invalidateSelf();
    }

    public void m1(@Nullable CharSequence charSequence) {
        if (!TextUtils.equals(this.E, charSequence)) {
            this.E = charSequence;
            this.H.j(true);
            invalidateSelf();
        }
    }

    public void n1(@Nullable d dVar) {
        this.H.i(dVar, this.F);
    }

    public void o1(@StyleRes int i10) {
        n1(new d(this.F, i10));
    }

    /* access modifiers changed from: protected */
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        setShapeAppearanceModel(getShapeAppearanceModel().v().t(W0()).m());
    }

    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    public void p1(@Px int i10) {
        this.K = i10;
        invalidateSelf();
    }

    public void q1(@StringRes int i10) {
        m1(this.F.getResources().getString(i10));
    }
}
