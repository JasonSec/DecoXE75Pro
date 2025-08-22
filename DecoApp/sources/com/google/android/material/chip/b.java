package com.google.android.material.chip;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.AnimatorRes;
import androidx.annotation.AttrRes;
import androidx.annotation.BoolRes;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.annotation.XmlRes;
import androidx.core.graphics.drawable.d;
import androidx.core.graphics.drawable.p;
import androidx.core.graphics.q1;
import com.google.android.material.animation.i;
import com.google.android.material.color.n;
import com.google.android.material.internal.j0;
import com.google.android.material.internal.y;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import v2.a;

public class b extends MaterialShapeDrawable implements p, Drawable.Callback, y.b {

    /* renamed from: td  reason: collision with root package name */
    private static final boolean f23217td = false;

    /* renamed from: ud  reason: collision with root package name */
    private static final int[] f23218ud = {16842910};

    /* renamed from: vd  reason: collision with root package name */
    private static final String f23219vd = "http://schemas.android.com/apk/res-auto";

    /* renamed from: wd  reason: collision with root package name */
    private static final int f23220wd = 24;

    /* renamed from: xd  reason: collision with root package name */
    private static final ShapeDrawable f23221xd = new ShapeDrawable(new OvalShape());
    @Nullable
    private ColorStateList E;
    private float E3;
    @NonNull
    private final Context E4;
    @Nullable
    private ColorStateList F;
    private float G;
    private final Paint.FontMetrics G5 = new Paint.FontMetrics();
    private final PointF G6 = new PointF();
    private float H = -1.0f;
    @Nullable
    private ColorStateList I;
    private float J;
    @Nullable
    private ColorStateList K;
    @Nullable
    private CharSequence L;
    private boolean M;
    private float M3;
    private final Paint M4 = new Paint(1);
    private final RectF M5 = new RectF();
    private float O2;
    @Nullable
    private Drawable P;
    private final Path P7 = new Path();
    @ColorInt
    private int P9;
    @Nullable
    private ColorStateList Q;
    private float S;
    @Nullable
    private final Paint S4;
    @NonNull
    private final y S7;
    @Nullable
    private Drawable V1;
    private float V2;
    private boolean W;
    private boolean X;
    @Nullable
    private Drawable Y;
    @Nullable
    private Drawable Z;
    @ColorInt

    /* renamed from: ad  reason: collision with root package name */
    private int f23222ad;
    @Nullable

    /* renamed from: b1  reason: collision with root package name */
    private ColorStateList f23223b1;
    @Nullable

    /* renamed from: b2  reason: collision with root package name */
    private ColorStateList f23224b2;
    @ColorInt

    /* renamed from: cc  reason: collision with root package name */
    private int f23225cc;
    @ColorInt

    /* renamed from: dc  reason: collision with root package name */
    private int f23226dc;

    /* renamed from: ed  reason: collision with root package name */
    private boolean f23227ed;
    @ColorInt

    /* renamed from: fd  reason: collision with root package name */
    private int f23228fd;

    /* renamed from: gd  reason: collision with root package name */
    private int f23229gd = 255;
    @Nullable

    /* renamed from: hd  reason: collision with root package name */
    private ColorFilter f23230hd;

    /* renamed from: i1  reason: collision with root package name */
    private float f23231i1;
    @Nullable

    /* renamed from: i2  reason: collision with root package name */
    private i f23232i2;
    @Nullable

    /* renamed from: id  reason: collision with root package name */
    private PorterDuffColorFilter f23233id;
    @Nullable

    /* renamed from: jd  reason: collision with root package name */
    private ColorStateList f23234jd;
    @Nullable

    /* renamed from: kd  reason: collision with root package name */
    private PorterDuff.Mode f23235kd = PorterDuff.Mode.SRC_IN;

    /* renamed from: ld  reason: collision with root package name */
    private int[] f23236ld;

    /* renamed from: md  reason: collision with root package name */
    private boolean f23237md;
    @Nullable

    /* renamed from: nd  reason: collision with root package name */
    private ColorStateList f23238nd;
    @NonNull

    /* renamed from: od  reason: collision with root package name */
    private WeakReference<a> f23239od = new WeakReference<>((Object) null);
    @ColorInt

    /* renamed from: pc  reason: collision with root package name */
    private int f23240pc;

    /* renamed from: pd  reason: collision with root package name */
    private TextUtils.TruncateAt f23241pd;

    /* renamed from: qd  reason: collision with root package name */
    private boolean f23242qd;

    /* renamed from: rd  reason: collision with root package name */
    private int f23243rd;
    @ColorInt

    /* renamed from: sa  reason: collision with root package name */
    private int f23244sa;

    /* renamed from: sd  reason: collision with root package name */
    private boolean f23245sd;
    @Nullable

    /* renamed from: v1  reason: collision with root package name */
    private CharSequence f23246v1;
    @Nullable

    /* renamed from: v2  reason: collision with root package name */
    private i f23247v2;

    /* renamed from: w2  reason: collision with root package name */
    private float f23248w2;

    /* renamed from: w3  reason: collision with root package name */
    private float f23249w3;

    /* renamed from: x1  reason: collision with root package name */
    private boolean f23250x1;

    /* renamed from: x2  reason: collision with root package name */
    private float f23251x2;

    /* renamed from: y1  reason: collision with root package name */
    private boolean f23252y1;

    /* renamed from: y2  reason: collision with root package name */
    private float f23253y2;

    public interface a {
        void a();
    }

    private b(@NonNull Context context, AttributeSet attributeSet, @AttrRes int i10, @StyleRes int i11) {
        super(context, attributeSet, i10, i11);
        Z(context);
        this.E4 = context;
        y yVar = new y(this);
        this.S7 = yVar;
        this.L = "";
        yVar.e().density = context.getResources().getDisplayMetrics().density;
        this.S4 = null;
        int[] iArr = f23218ud;
        setState(iArr);
        f3(iArr);
        this.f23242qd = true;
        if (com.google.android.material.ripple.b.f24487a) {
            f23221xd.setTint(-1);
        }
    }

    private float G1() {
        Drawable drawable = this.f23227ed ? this.V1 : this.P;
        float f10 = this.S;
        if (f10 <= 0.0f && drawable != null) {
            f10 = (float) Math.ceil((double) j0.g(this.E4, 24));
            if (((float) drawable.getIntrinsicHeight()) <= f10) {
                return (float) drawable.getIntrinsicHeight();
            }
        }
        return f10;
    }

    private float H1() {
        Drawable drawable = this.f23227ed ? this.V1 : this.P;
        float f10 = this.S;
        return (f10 > 0.0f || drawable == null) ? f10 : (float) drawable.getIntrinsicWidth();
    }

    private boolean L3() {
        return this.f23252y1 && this.V1 != null && this.f23227ed;
    }

    private boolean M3() {
        return this.M && this.P != null;
    }

    private boolean N3() {
        return this.X && this.Y != null;
    }

    private void O3(@Nullable Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback((Drawable.Callback) null);
        }
    }

    private void P0(@Nullable Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(this);
            d.m(drawable, d.f(this));
            drawable.setLevel(getLevel());
            drawable.setVisible(isVisible(), false);
            if (drawable == this.Y) {
                if (drawable.isStateful()) {
                    drawable.setState(D1());
                }
                d.o(drawable, this.f23223b1);
                return;
            }
            Drawable drawable2 = this.P;
            if (drawable == drawable2 && this.W) {
                d.o(drawable2, this.Q);
            }
            if (drawable.isStateful()) {
                drawable.setState(getState());
            }
        }
    }

    private void P3() {
        this.f23238nd = this.f23237md ? com.google.android.material.ripple.b.e(this.K) : null;
    }

    private void Q0(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (M3() || L3()) {
            float f10 = this.f23248w2 + this.f23251x2;
            float H1 = H1();
            if (d.f(this) == 0) {
                float f11 = ((float) rect.left) + f10;
                rectF.left = f11;
                rectF.right = f11 + H1;
            } else {
                float f12 = ((float) rect.right) - f10;
                rectF.right = f12;
                rectF.left = f12 - H1;
            }
            float G1 = G1();
            float exactCenterY = rect.exactCenterY() - (G1 / 2.0f);
            rectF.top = exactCenterY;
            rectF.bottom = exactCenterY + G1;
        }
    }

    @TargetApi(21)
    private void Q3() {
        this.Z = new RippleDrawable(com.google.android.material.ripple.b.e(N1()), this.Y, f23221xd);
    }

    private void S0(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.set(rect);
        if (N3()) {
            float f10 = this.M3 + this.E3 + this.f23231i1 + this.f23249w3 + this.V2;
            if (d.f(this) == 0) {
                rectF.right = ((float) rect.right) - f10;
            } else {
                rectF.left = ((float) rect.left) + f10;
            }
        }
    }

    private void T0(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (N3()) {
            float f10 = this.M3 + this.E3;
            if (d.f(this) == 0) {
                float f11 = ((float) rect.right) - f10;
                rectF.right = f11;
                rectF.left = f11 - this.f23231i1;
            } else {
                float f12 = ((float) rect.left) + f10;
                rectF.left = f12;
                rectF.right = f12 + this.f23231i1;
            }
            float exactCenterY = rect.exactCenterY();
            float f13 = this.f23231i1;
            float f14 = exactCenterY - (f13 / 2.0f);
            rectF.top = f14;
            rectF.bottom = f14 + f13;
        }
    }

    @Nullable
    private ColorFilter T1() {
        ColorFilter colorFilter = this.f23230hd;
        return colorFilter != null ? colorFilter : this.f23233id;
    }

    private void T2(@Nullable ColorStateList colorStateList) {
        if (this.E != colorStateList) {
            this.E = colorStateList;
            onStateChange(getState());
        }
    }

    private void U0(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (N3()) {
            float f10 = this.M3 + this.E3 + this.f23231i1 + this.f23249w3 + this.V2;
            if (d.f(this) == 0) {
                float f11 = (float) rect.right;
                rectF.right = f11;
                rectF.left = f11 - f10;
            } else {
                int i10 = rect.left;
                rectF.left = (float) i10;
                rectF.right = ((float) i10) + f10;
            }
            rectF.top = (float) rect.top;
            rectF.bottom = (float) rect.bottom;
        }
    }

    private static boolean V1(@Nullable int[] iArr, @AttrRes int i10) {
        if (iArr == null) {
            return false;
        }
        for (int i11 : iArr) {
            if (i11 == i10) {
                return true;
            }
        }
        return false;
    }

    private void W0(@NonNull Rect rect, @NonNull RectF rectF) {
        rectF.setEmpty();
        if (this.L != null) {
            float R0 = this.f23248w2 + R0() + this.O2;
            float V0 = this.M3 + V0() + this.V2;
            if (d.f(this) == 0) {
                rectF.left = ((float) rect.left) + R0;
                rectF.right = ((float) rect.right) - V0;
            } else {
                rectF.left = ((float) rect.left) + V0;
                rectF.right = ((float) rect.right) - R0;
            }
            rectF.top = (float) rect.top;
            rectF.bottom = (float) rect.bottom;
        }
    }

    private float X0() {
        this.S7.e().getFontMetrics(this.G5);
        Paint.FontMetrics fontMetrics = this.G5;
        return (fontMetrics.descent + fontMetrics.ascent) / 2.0f;
    }

    private boolean Z0() {
        return this.f23252y1 && this.V1 != null && this.f23250x1;
    }

    @NonNull
    public static b a1(@NonNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i10, @StyleRes int i11) {
        b bVar = new b(context, attributeSet, i10, i11);
        bVar.i2(attributeSet, i10, i11);
        return bVar;
    }

    @NonNull
    public static b b1(@NonNull Context context, @XmlRes int i10) {
        AttributeSet g10 = y2.a.g(context, i10, "chip");
        int styleAttribute = g10.getStyleAttribute();
        if (styleAttribute == 0) {
            styleAttribute = a.n.Widget_MaterialComponents_Chip_Entry;
        }
        return a1(context, g10, a.c.chipStandaloneStyle, styleAttribute);
    }

    private void c1(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (L3()) {
            Q0(rect, this.M5);
            RectF rectF = this.M5;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.V1.setBounds(0, 0, (int) this.M5.width(), (int) this.M5.height());
            this.V1.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    private void d1(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (!this.f23245sd) {
            this.M4.setColor(this.f23244sa);
            this.M4.setStyle(Paint.Style.FILL);
            this.M4.setColorFilter(T1());
            this.M5.set(rect);
            canvas.drawRoundRect(this.M5, o1(), o1(), this.M4);
        }
    }

    private void e1(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (M3()) {
            Q0(rect, this.M5);
            RectF rectF = this.M5;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.P.setBounds(0, 0, (int) this.M5.width(), (int) this.M5.height());
            this.P.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    private void f1(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (this.J > 0.0f && !this.f23245sd) {
            this.M4.setColor(this.f23226dc);
            this.M4.setStyle(Paint.Style.STROKE);
            if (!this.f23245sd) {
                this.M4.setColorFilter(T1());
            }
            RectF rectF = this.M5;
            float f10 = this.J;
            rectF.set(((float) rect.left) + (f10 / 2.0f), ((float) rect.top) + (f10 / 2.0f), ((float) rect.right) - (f10 / 2.0f), ((float) rect.bottom) - (f10 / 2.0f));
            float f11 = this.H - (this.J / 2.0f);
            canvas.drawRoundRect(this.M5, f11, f11, this.M4);
        }
    }

    private static boolean f2(@Nullable ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    private void g1(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (!this.f23245sd) {
            this.M4.setColor(this.P9);
            this.M4.setStyle(Paint.Style.FILL);
            this.M5.set(rect);
            canvas.drawRoundRect(this.M5, o1(), o1(), this.M4);
        }
    }

    private static boolean g2(@Nullable Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    private void h1(@NonNull Canvas canvas, @NonNull Rect rect) {
        Drawable drawable;
        if (N3()) {
            T0(rect, this.M5);
            RectF rectF = this.M5;
            float f10 = rectF.left;
            float f11 = rectF.top;
            canvas.translate(f10, f11);
            this.Y.setBounds(0, 0, (int) this.M5.width(), (int) this.M5.height());
            if (com.google.android.material.ripple.b.f24487a) {
                this.Z.setBounds(this.Y.getBounds());
                this.Z.jumpToCurrentState();
                drawable = this.Z;
            } else {
                drawable = this.Y;
            }
            drawable.draw(canvas);
            canvas.translate(-f10, -f11);
        }
    }

    private static boolean h2(@Nullable com.google.android.material.resources.d dVar) {
        return (dVar == null || dVar.i() == null || !dVar.i().isStateful()) ? false : true;
    }

    private void i1(@NonNull Canvas canvas, @NonNull Rect rect) {
        this.M4.setColor(this.f23240pc);
        this.M4.setStyle(Paint.Style.FILL);
        this.M5.set(rect);
        if (!this.f23245sd) {
            canvas.drawRoundRect(this.M5, o1(), o1(), this.M4);
            return;
        }
        h(new RectF(rect), this.P7);
        super.q(canvas, this.M4, this.P7, v());
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x00d9  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0170  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void i2(@androidx.annotation.Nullable android.util.AttributeSet r8, @androidx.annotation.AttrRes int r9, @androidx.annotation.StyleRes int r10) {
        /*
            r7 = this;
            android.content.Context r0 = r7.E4
            int[] r2 = v2.a.o.Chip
            r6 = 0
            int[] r5 = new int[r6]
            r1 = r8
            r3 = r9
            r4 = r10
            android.content.res.TypedArray r9 = com.google.android.material.internal.b0.k(r0, r1, r2, r3, r4, r5)
            int r10 = v2.a.o.Chip_shapeAppearance
            boolean r10 = r9.hasValue(r10)
            r7.f23245sd = r10
            android.content.Context r10 = r7.E4
            int r0 = v2.a.o.Chip_chipSurfaceColor
            android.content.res.ColorStateList r10 = com.google.android.material.resources.c.a(r10, r9, r0)
            r7.T2(r10)
            android.content.Context r10 = r7.E4
            int r0 = v2.a.o.Chip_chipBackgroundColor
            android.content.res.ColorStateList r10 = com.google.android.material.resources.c.a(r10, r9, r0)
            r7.v2(r10)
            int r10 = v2.a.o.Chip_chipMinHeight
            r0 = 0
            float r10 = r9.getDimension(r10, r0)
            r7.L2(r10)
            int r10 = v2.a.o.Chip_chipCornerRadius
            boolean r1 = r9.hasValue(r10)
            if (r1 == 0) goto L_0x0045
            float r10 = r9.getDimension(r10, r0)
            r7.x2(r10)
        L_0x0045:
            android.content.Context r10 = r7.E4
            int r1 = v2.a.o.Chip_chipStrokeColor
            android.content.res.ColorStateList r10 = com.google.android.material.resources.c.a(r10, r9, r1)
            r7.P2(r10)
            int r10 = v2.a.o.Chip_chipStrokeWidth
            float r10 = r9.getDimension(r10, r0)
            r7.R2(r10)
            android.content.Context r10 = r7.E4
            int r1 = v2.a.o.Chip_rippleColor
            android.content.res.ColorStateList r10 = com.google.android.material.resources.c.a(r10, r9, r1)
            r7.t3(r10)
            int r10 = v2.a.o.Chip_android_text
            java.lang.CharSequence r10 = r9.getText(r10)
            r7.y3(r10)
            android.content.Context r10 = r7.E4
            int r1 = v2.a.o.Chip_android_textAppearance
            com.google.android.material.resources.d r10 = com.google.android.material.resources.c.g(r10, r9, r1)
            int r1 = v2.a.o.Chip_android_textSize
            float r2 = r10.j()
            float r1 = r9.getDimension(r1, r2)
            r10.l(r1)
            r7.z3(r10)
            int r10 = v2.a.o.Chip_android_ellipsize
            int r10 = r9.getInt(r10, r6)
            r1 = 1
            if (r10 == r1) goto L_0x009b
            r1 = 2
            if (r10 == r1) goto L_0x0098
            r1 = 3
            if (r10 == r1) goto L_0x0095
            goto L_0x00a0
        L_0x0095:
            android.text.TextUtils$TruncateAt r10 = android.text.TextUtils.TruncateAt.END
            goto L_0x009d
        L_0x0098:
            android.text.TextUtils$TruncateAt r10 = android.text.TextUtils.TruncateAt.MIDDLE
            goto L_0x009d
        L_0x009b:
            android.text.TextUtils$TruncateAt r10 = android.text.TextUtils.TruncateAt.START
        L_0x009d:
            r7.l3(r10)
        L_0x00a0:
            int r10 = v2.a.o.Chip_chipIconVisible
            boolean r10 = r9.getBoolean(r10, r6)
            r7.K2(r10)
            java.lang.String r10 = "http://schemas.android.com/apk/res-auto"
            if (r8 == 0) goto L_0x00c6
            java.lang.String r1 = "chipIconEnabled"
            java.lang.String r1 = r8.getAttributeValue(r10, r1)
            if (r1 == 0) goto L_0x00c6
            java.lang.String r1 = "chipIconVisible"
            java.lang.String r1 = r8.getAttributeValue(r10, r1)
            if (r1 != 0) goto L_0x00c6
            int r1 = v2.a.o.Chip_chipIconEnabled
            boolean r1 = r9.getBoolean(r1, r6)
            r7.K2(r1)
        L_0x00c6:
            android.content.Context r1 = r7.E4
            int r2 = v2.a.o.Chip_chipIcon
            android.graphics.drawable.Drawable r1 = com.google.android.material.resources.c.e(r1, r9, r2)
            r7.B2(r1)
            int r1 = v2.a.o.Chip_chipIconTint
            boolean r2 = r9.hasValue(r1)
            if (r2 == 0) goto L_0x00e2
            android.content.Context r2 = r7.E4
            android.content.res.ColorStateList r1 = com.google.android.material.resources.c.a(r2, r9, r1)
            r7.H2(r1)
        L_0x00e2:
            int r1 = v2.a.o.Chip_chipIconSize
            r2 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r1 = r9.getDimension(r1, r2)
            r7.F2(r1)
            int r1 = v2.a.o.Chip_closeIconVisible
            boolean r1 = r9.getBoolean(r1, r6)
            r7.j3(r1)
            if (r8 == 0) goto L_0x0111
            java.lang.String r1 = "closeIconEnabled"
            java.lang.String r1 = r8.getAttributeValue(r10, r1)
            if (r1 == 0) goto L_0x0111
            java.lang.String r1 = "closeIconVisible"
            java.lang.String r1 = r8.getAttributeValue(r10, r1)
            if (r1 != 0) goto L_0x0111
            int r1 = v2.a.o.Chip_closeIconEnabled
            boolean r1 = r9.getBoolean(r1, r6)
            r7.j3(r1)
        L_0x0111:
            android.content.Context r1 = r7.E4
            int r2 = v2.a.o.Chip_closeIcon
            android.graphics.drawable.Drawable r1 = com.google.android.material.resources.c.e(r1, r9, r2)
            r7.U2(r1)
            android.content.Context r1 = r7.E4
            int r2 = v2.a.o.Chip_closeIconTint
            android.content.res.ColorStateList r1 = com.google.android.material.resources.c.a(r1, r9, r2)
            r7.g3(r1)
            int r1 = v2.a.o.Chip_closeIconSize
            float r1 = r9.getDimension(r1, r0)
            r7.b3(r1)
            int r1 = v2.a.o.Chip_android_checkable
            boolean r1 = r9.getBoolean(r1, r6)
            r7.l2(r1)
            int r1 = v2.a.o.Chip_checkedIconVisible
            boolean r1 = r9.getBoolean(r1, r6)
            r7.u2(r1)
            if (r8 == 0) goto L_0x015d
            java.lang.String r1 = "checkedIconEnabled"
            java.lang.String r1 = r8.getAttributeValue(r10, r1)
            if (r1 == 0) goto L_0x015d
            java.lang.String r1 = "checkedIconVisible"
            java.lang.String r8 = r8.getAttributeValue(r10, r1)
            if (r8 != 0) goto L_0x015d
            int r8 = v2.a.o.Chip_checkedIconEnabled
            boolean r8 = r9.getBoolean(r8, r6)
            r7.u2(r8)
        L_0x015d:
            android.content.Context r8 = r7.E4
            int r10 = v2.a.o.Chip_checkedIcon
            android.graphics.drawable.Drawable r8 = com.google.android.material.resources.c.e(r8, r9, r10)
            r7.n2(r8)
            int r8 = v2.a.o.Chip_checkedIconTint
            boolean r10 = r9.hasValue(r8)
            if (r10 == 0) goto L_0x0179
            android.content.Context r10 = r7.E4
            android.content.res.ColorStateList r8 = com.google.android.material.resources.c.a(r10, r9, r8)
            r7.r2(r8)
        L_0x0179:
            android.content.Context r8 = r7.E4
            int r10 = v2.a.o.Chip_showMotionSpec
            com.google.android.material.animation.i r8 = com.google.android.material.animation.i.c(r8, r9, r10)
            r7.w3(r8)
            android.content.Context r8 = r7.E4
            int r10 = v2.a.o.Chip_hideMotionSpec
            com.google.android.material.animation.i r8 = com.google.android.material.animation.i.c(r8, r9, r10)
            r7.m3(r8)
            int r8 = v2.a.o.Chip_chipStartPadding
            float r8 = r9.getDimension(r8, r0)
            r7.N2(r8)
            int r8 = v2.a.o.Chip_iconStartPadding
            float r8 = r9.getDimension(r8, r0)
            r7.q3(r8)
            int r8 = v2.a.o.Chip_iconEndPadding
            float r8 = r9.getDimension(r8, r0)
            r7.o3(r8)
            int r8 = v2.a.o.Chip_textStartPadding
            float r8 = r9.getDimension(r8, r0)
            r7.H3(r8)
            int r8 = v2.a.o.Chip_textEndPadding
            float r8 = r9.getDimension(r8, r0)
            r7.D3(r8)
            int r8 = v2.a.o.Chip_closeIconStartPadding
            float r8 = r9.getDimension(r8, r0)
            r7.d3(r8)
            int r8 = v2.a.o.Chip_closeIconEndPadding
            float r8 = r9.getDimension(r8, r0)
            r7.Y2(r8)
            int r8 = v2.a.o.Chip_chipEndPadding
            float r8 = r9.getDimension(r8, r0)
            r7.z2(r8)
            int r8 = v2.a.o.Chip_android_maxWidth
            r10 = 2147483647(0x7fffffff, float:NaN)
            int r8 = r9.getDimensionPixelSize(r8, r10)
            r7.s3(r8)
            r9.recycle()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.chip.b.i2(android.util.AttributeSet, int, int):void");
    }

    private void j1(@NonNull Canvas canvas, @NonNull Rect rect) {
        Paint paint = this.S4;
        if (paint != null) {
            paint.setColor(q1.B(-16777216, 127));
            canvas.drawRect(rect, this.S4);
            if (M3() || L3()) {
                Q0(rect, this.M5);
                canvas.drawRect(this.M5, this.S4);
            }
            if (this.L != null) {
                canvas.drawLine((float) rect.left, rect.exactCenterY(), (float) rect.right, rect.exactCenterY(), this.S4);
            }
            if (N3()) {
                T0(rect, this.M5);
                canvas.drawRect(this.M5, this.S4);
            }
            this.S4.setColor(q1.B(v.a.f16446c, 127));
            S0(rect, this.M5);
            canvas.drawRect(this.M5, this.S4);
            this.S4.setColor(q1.B(-16711936, 127));
            U0(rect, this.M5);
            canvas.drawRect(this.M5, this.S4);
        }
    }

    private void k1(@NonNull Canvas canvas, @NonNull Rect rect) {
        if (this.L != null) {
            Paint.Align Y0 = Y0(rect, this.G6);
            W0(rect, this.M5);
            if (this.S7.d() != null) {
                this.S7.e().drawableState = getState();
                this.S7.k(this.E4);
            }
            this.S7.e().setTextAlign(Y0);
            int i10 = 0;
            boolean z10 = Math.round(this.S7.f(P1().toString())) > Math.round(this.M5.width());
            if (z10) {
                i10 = canvas.save();
                canvas.clipRect(this.M5);
            }
            CharSequence charSequence = this.L;
            if (z10 && this.f23241pd != null) {
                charSequence = TextUtils.ellipsize(charSequence, this.S7.e(), this.M5.width(), this.f23241pd);
            }
            CharSequence charSequence2 = charSequence;
            int length = charSequence2.length();
            PointF pointF = this.G6;
            canvas.drawText(charSequence2, 0, length, pointF.x, pointF.y, this.S7.e());
            if (z10) {
                canvas.restoreToCount(i10);
            }
        }
    }

    private boolean k2(@NonNull int[] iArr, @NonNull int[] iArr2) {
        boolean z10;
        boolean onStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.E;
        int l10 = l(colorStateList != null ? colorStateList.getColorForState(iArr, this.P9) : 0);
        boolean z11 = true;
        if (this.P9 != l10) {
            this.P9 = l10;
            onStateChange = true;
        }
        ColorStateList colorStateList2 = this.F;
        int l11 = l(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f23244sa) : 0);
        if (this.f23244sa != l11) {
            this.f23244sa = l11;
            onStateChange = true;
        }
        int n10 = n.n(l10, l11);
        if ((this.f23225cc != n10) || (y() == null)) {
            this.f23225cc = n10;
            o0(ColorStateList.valueOf(n10));
            onStateChange = true;
        }
        ColorStateList colorStateList3 = this.I;
        int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f23226dc) : 0;
        if (this.f23226dc != colorForState) {
            this.f23226dc = colorForState;
            onStateChange = true;
        }
        int colorForState2 = (this.f23238nd == null || !com.google.android.material.ripple.b.f(iArr)) ? 0 : this.f23238nd.getColorForState(iArr, this.f23240pc);
        if (this.f23240pc != colorForState2) {
            this.f23240pc = colorForState2;
            if (this.f23237md) {
                onStateChange = true;
            }
        }
        int colorForState3 = (this.S7.d() == null || this.S7.d().i() == null) ? 0 : this.S7.d().i().getColorForState(iArr, this.f23222ad);
        if (this.f23222ad != colorForState3) {
            this.f23222ad = colorForState3;
            onStateChange = true;
        }
        boolean z12 = V1(getState(), 16842912) && this.f23250x1;
        if (this.f23227ed == z12 || this.V1 == null) {
            z10 = false;
        } else {
            float R0 = R0();
            this.f23227ed = z12;
            if (R0 != R0()) {
                onStateChange = true;
                z10 = true;
            } else {
                z10 = false;
                onStateChange = true;
            }
        }
        ColorStateList colorStateList4 = this.f23234jd;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f23228fd) : 0;
        if (this.f23228fd != colorForState4) {
            this.f23228fd = colorForState4;
            this.f23233id = y2.a.k(this, this.f23234jd, this.f23235kd);
        } else {
            z11 = onStateChange;
        }
        if (g2(this.P)) {
            z11 |= this.P.setState(iArr);
        }
        if (g2(this.V1)) {
            z11 |= this.V1.setState(iArr);
        }
        if (g2(this.Y)) {
            int[] iArr3 = new int[(iArr.length + iArr2.length)];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            z11 |= this.Y.setState(iArr3);
        }
        if (com.google.android.material.ripple.b.f24487a && g2(this.Z)) {
            z11 |= this.Z.setState(iArr2);
        }
        if (z11) {
            invalidateSelf();
        }
        if (z10) {
            j2();
        }
        return z11;
    }

    public float A1() {
        return this.E3;
    }

    public void A2(@DimenRes int i10) {
        z2(this.E4.getResources().getDimension(i10));
    }

    public void A3(@StyleRes int i10) {
        z3(new com.google.android.material.resources.d(this.E4, i10));
    }

    public float B1() {
        return this.f23231i1;
    }

    public void B2(@Nullable Drawable drawable) {
        Drawable q12 = q1();
        if (q12 != drawable) {
            float R0 = R0();
            this.P = drawable != null ? d.r(drawable).mutate() : null;
            float R02 = R0();
            O3(q12);
            if (M3()) {
                P0(this.P);
            }
            invalidateSelf();
            if (R0 != R02) {
                j2();
            }
        }
    }

    public void B3(@ColorInt int i10) {
        C3(ColorStateList.valueOf(i10));
    }

    public float C1() {
        return this.f23249w3;
    }

    @Deprecated
    public void C2(boolean z10) {
        K2(z10);
    }

    public void C3(@Nullable ColorStateList colorStateList) {
        com.google.android.material.resources.d Q1 = Q1();
        if (Q1 != null) {
            Q1.k(colorStateList);
            invalidateSelf();
        }
    }

    @NonNull
    public int[] D1() {
        return this.f23236ld;
    }

    @Deprecated
    public void D2(@BoolRes int i10) {
        J2(i10);
    }

    public void D3(float f10) {
        if (this.V2 != f10) {
            this.V2 = f10;
            invalidateSelf();
            j2();
        }
    }

    @Nullable
    public ColorStateList E1() {
        return this.f23223b1;
    }

    public void E2(@DrawableRes int i10) {
        B2(e.a.b(this.E4, i10));
    }

    public void E3(@DimenRes int i10) {
        D3(this.E4.getResources().getDimension(i10));
    }

    public void F1(@NonNull RectF rectF) {
        U0(getBounds(), rectF);
    }

    public void F2(float f10) {
        if (this.S != f10) {
            float R0 = R0();
            this.S = f10;
            float R02 = R0();
            invalidateSelf();
            if (R0 != R02) {
                j2();
            }
        }
    }

    public void F3(@StringRes int i10) {
        y3(this.E4.getResources().getString(i10));
    }

    public void G2(@DimenRes int i10) {
        F2(this.E4.getResources().getDimension(i10));
    }

    public void G3(@Dimension float f10) {
        com.google.android.material.resources.d Q1 = Q1();
        if (Q1 != null) {
            Q1.l(f10);
            this.S7.e().setTextSize(f10);
            a();
        }
    }

    public void H2(@Nullable ColorStateList colorStateList) {
        this.W = true;
        if (this.Q != colorStateList) {
            this.Q = colorStateList;
            if (M3()) {
                d.o(this.P, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void H3(float f10) {
        if (this.O2 != f10) {
            this.O2 = f10;
            invalidateSelf();
            j2();
        }
    }

    public TextUtils.TruncateAt I1() {
        return this.f23241pd;
    }

    public void I2(@ColorRes int i10) {
        H2(e.a.a(this.E4, i10));
    }

    public void I3(@DimenRes int i10) {
        H3(this.E4.getResources().getDimension(i10));
    }

    @Nullable
    public i J1() {
        return this.f23247v2;
    }

    public void J2(@BoolRes int i10) {
        K2(this.E4.getResources().getBoolean(i10));
    }

    public void J3(boolean z10) {
        if (this.f23237md != z10) {
            this.f23237md = z10;
            P3();
            onStateChange(getState());
        }
    }

    public float K1() {
        return this.f23253y2;
    }

    public void K2(boolean z10) {
        if (this.M != z10) {
            boolean M32 = M3();
            this.M = z10;
            boolean M33 = M3();
            if (M32 != M33) {
                if (M33) {
                    P0(this.P);
                } else {
                    O3(this.P);
                }
                invalidateSelf();
                j2();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public boolean K3() {
        return this.f23242qd;
    }

    public float L1() {
        return this.f23251x2;
    }

    public void L2(float f10) {
        if (this.G != f10) {
            this.G = f10;
            invalidateSelf();
            j2();
        }
    }

    @Px
    public int M1() {
        return this.f23243rd;
    }

    public void M2(@DimenRes int i10) {
        L2(this.E4.getResources().getDimension(i10));
    }

    @Nullable
    public ColorStateList N1() {
        return this.K;
    }

    public void N2(float f10) {
        if (this.f23248w2 != f10) {
            this.f23248w2 = f10;
            invalidateSelf();
            j2();
        }
    }

    @Nullable
    public i O1() {
        return this.f23232i2;
    }

    public void O2(@DimenRes int i10) {
        N2(this.E4.getResources().getDimension(i10));
    }

    @Nullable
    public CharSequence P1() {
        return this.L;
    }

    public void P2(@Nullable ColorStateList colorStateList) {
        if (this.I != colorStateList) {
            this.I = colorStateList;
            if (this.f23245sd) {
                F0(colorStateList);
            }
            onStateChange(getState());
        }
    }

    @Nullable
    public com.google.android.material.resources.d Q1() {
        return this.S7.d();
    }

    public void Q2(@ColorRes int i10) {
        P2(e.a.a(this.E4, i10));
    }

    /* access modifiers changed from: package-private */
    public float R0() {
        if (M3() || L3()) {
            return this.f23251x2 + H1() + this.f23253y2;
        }
        return 0.0f;
    }

    public float R1() {
        return this.V2;
    }

    public void R2(float f10) {
        if (this.J != f10) {
            this.J = f10;
            this.M4.setStrokeWidth(f10);
            if (this.f23245sd) {
                super.I0(f10);
            }
            invalidateSelf();
        }
    }

    public float S1() {
        return this.O2;
    }

    public void S2(@DimenRes int i10) {
        R2(this.E4.getResources().getDimension(i10));
    }

    public boolean U1() {
        return this.f23237md;
    }

    public void U2(@Nullable Drawable drawable) {
        Drawable y12 = y1();
        if (y12 != drawable) {
            float V0 = V0();
            this.Y = drawable != null ? d.r(drawable).mutate() : null;
            if (com.google.android.material.ripple.b.f24487a) {
                Q3();
            }
            float V02 = V0();
            O3(y12);
            if (N3()) {
                P0(this.Y);
            }
            invalidateSelf();
            if (V0 != V02) {
                j2();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public float V0() {
        if (N3()) {
            return this.f23249w3 + this.f23231i1 + this.E3;
        }
        return 0.0f;
    }

    public void V2(@Nullable CharSequence charSequence) {
        if (this.f23246v1 != charSequence) {
            this.f23246v1 = androidx.core.text.a.c().m(charSequence);
            invalidateSelf();
        }
    }

    public boolean W1() {
        return this.f23250x1;
    }

    @Deprecated
    public void W2(boolean z10) {
        j3(z10);
    }

    @Deprecated
    public boolean X1() {
        return Y1();
    }

    @Deprecated
    public void X2(@BoolRes int i10) {
        i3(i10);
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public Paint.Align Y0(@NonNull Rect rect, @NonNull PointF pointF) {
        pointF.set(0.0f, 0.0f);
        Paint.Align align = Paint.Align.LEFT;
        if (this.L != null) {
            float R0 = this.f23248w2 + R0() + this.O2;
            if (d.f(this) == 0) {
                pointF.x = ((float) rect.left) + R0;
                align = Paint.Align.LEFT;
            } else {
                pointF.x = ((float) rect.right) - R0;
                align = Paint.Align.RIGHT;
            }
            pointF.y = ((float) rect.centerY()) - X0();
        }
        return align;
    }

    public boolean Y1() {
        return this.f23252y1;
    }

    public void Y2(float f10) {
        if (this.E3 != f10) {
            this.E3 = f10;
            invalidateSelf();
            if (N3()) {
                j2();
            }
        }
    }

    @Deprecated
    public boolean Z1() {
        return a2();
    }

    public void Z2(@DimenRes int i10) {
        Y2(this.E4.getResources().getDimension(i10));
    }

    public void a() {
        j2();
        invalidateSelf();
    }

    public boolean a2() {
        return this.M;
    }

    public void a3(@DrawableRes int i10) {
        U2(e.a.b(this.E4, i10));
    }

    @Deprecated
    public boolean b2() {
        return d2();
    }

    public void b3(float f10) {
        if (this.f23231i1 != f10) {
            this.f23231i1 = f10;
            invalidateSelf();
            if (N3()) {
                j2();
            }
        }
    }

    public boolean c2() {
        return g2(this.Y);
    }

    public void c3(@DimenRes int i10) {
        b3(this.E4.getResources().getDimension(i10));
    }

    public boolean d2() {
        return this.X;
    }

    public void d3(float f10) {
        if (this.f23249w3 != f10) {
            this.f23249w3 = f10;
            invalidateSelf();
            if (N3()) {
                j2();
            }
        }
    }

    public void draw(@NonNull Canvas canvas) {
        int i10;
        Rect bounds = getBounds();
        if (!bounds.isEmpty() && getAlpha() != 0) {
            int i11 = this.f23229gd;
            if (i11 < 255) {
                i10 = w2.a.a(canvas, (float) bounds.left, (float) bounds.top, (float) bounds.right, (float) bounds.bottom, i11);
            } else {
                i10 = 0;
            }
            g1(canvas, bounds);
            d1(canvas, bounds);
            if (this.f23245sd) {
                super.draw(canvas);
            }
            f1(canvas, bounds);
            i1(canvas, bounds);
            e1(canvas, bounds);
            c1(canvas, bounds);
            if (this.f23242qd) {
                k1(canvas, bounds);
            }
            h1(canvas, bounds);
            j1(canvas, bounds);
            if (this.f23229gd < 255) {
                canvas.restoreToCount(i10);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public boolean e2() {
        return this.f23245sd;
    }

    public void e3(@DimenRes int i10) {
        d3(this.E4.getResources().getDimension(i10));
    }

    public boolean f3(@NonNull int[] iArr) {
        if (Arrays.equals(this.f23236ld, iArr)) {
            return false;
        }
        this.f23236ld = iArr;
        if (N3()) {
            return k2(getState(), iArr);
        }
        return false;
    }

    public void g3(@Nullable ColorStateList colorStateList) {
        if (this.f23223b1 != colorStateList) {
            this.f23223b1 = colorStateList;
            if (N3()) {
                d.o(this.Y, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public int getAlpha() {
        return this.f23229gd;
    }

    @Nullable
    public ColorFilter getColorFilter() {
        return this.f23230hd;
    }

    public int getIntrinsicHeight() {
        return (int) this.G;
    }

    public int getIntrinsicWidth() {
        return Math.min(Math.round(this.f23248w2 + R0() + this.O2 + this.S7.f(P1().toString()) + this.V2 + V0() + this.M3), this.f23243rd);
    }

    public int getOpacity() {
        return -3;
    }

    @TargetApi(21)
    public void getOutline(@NonNull Outline outline) {
        if (this.f23245sd) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (!bounds.isEmpty()) {
            outline.setRoundRect(bounds, this.H);
        } else {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.H);
        }
        outline.setAlpha(((float) getAlpha()) / 255.0f);
    }

    public void h3(@ColorRes int i10) {
        g3(e.a.a(this.E4, i10));
    }

    public void i3(@BoolRes int i10) {
        j3(this.E4.getResources().getBoolean(i10));
    }

    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    public boolean isStateful() {
        return f2(this.E) || f2(this.F) || f2(this.I) || (this.f23237md && f2(this.f23238nd)) || h2(this.S7.d()) || Z0() || g2(this.P) || g2(this.V1) || f2(this.f23234jd);
    }

    /* access modifiers changed from: protected */
    public void j2() {
        a aVar = this.f23239od.get();
        if (aVar != null) {
            aVar.a();
        }
    }

    public void j3(boolean z10) {
        if (this.X != z10) {
            boolean N3 = N3();
            this.X = z10;
            boolean N32 = N3();
            if (N3 != N32) {
                if (N32) {
                    P0(this.Y);
                } else {
                    O3(this.Y);
                }
                invalidateSelf();
                j2();
            }
        }
    }

    public void k3(@Nullable a aVar) {
        this.f23239od = new WeakReference<>(aVar);
    }

    @Nullable
    public Drawable l1() {
        return this.V1;
    }

    public void l2(boolean z10) {
        if (this.f23250x1 != z10) {
            this.f23250x1 = z10;
            float R0 = R0();
            if (!z10 && this.f23227ed) {
                this.f23227ed = false;
            }
            float R02 = R0();
            invalidateSelf();
            if (R0 != R02) {
                j2();
            }
        }
    }

    public void l3(@Nullable TextUtils.TruncateAt truncateAt) {
        this.f23241pd = truncateAt;
    }

    @Nullable
    public ColorStateList m1() {
        return this.f23224b2;
    }

    public void m2(@BoolRes int i10) {
        l2(this.E4.getResources().getBoolean(i10));
    }

    public void m3(@Nullable i iVar) {
        this.f23247v2 = iVar;
    }

    @Nullable
    public ColorStateList n1() {
        return this.F;
    }

    public void n2(@Nullable Drawable drawable) {
        if (this.V1 != drawable) {
            float R0 = R0();
            this.V1 = drawable;
            float R02 = R0();
            O3(this.V1);
            P0(this.V1);
            invalidateSelf();
            if (R0 != R02) {
                j2();
            }
        }
    }

    public void n3(@AnimatorRes int i10) {
        m3(i.d(this.E4, i10));
    }

    public float o1() {
        return this.f23245sd ? S() : this.H;
    }

    @Deprecated
    public void o2(boolean z10) {
        u2(z10);
    }

    public void o3(float f10) {
        if (this.f23253y2 != f10) {
            float R0 = R0();
            this.f23253y2 = f10;
            float R02 = R0();
            invalidateSelf();
            if (R0 != R02) {
                j2();
            }
        }
    }

    public boolean onLayoutDirectionChanged(int i10) {
        boolean onLayoutDirectionChanged = super.onLayoutDirectionChanged(i10);
        if (M3()) {
            onLayoutDirectionChanged |= d.m(this.P, i10);
        }
        if (L3()) {
            onLayoutDirectionChanged |= d.m(this.V1, i10);
        }
        if (N3()) {
            onLayoutDirectionChanged |= d.m(this.Y, i10);
        }
        if (!onLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    /* access modifiers changed from: protected */
    public boolean onLevelChange(int i10) {
        boolean onLevelChange = super.onLevelChange(i10);
        if (M3()) {
            onLevelChange |= this.P.setLevel(i10);
        }
        if (L3()) {
            onLevelChange |= this.V1.setLevel(i10);
        }
        if (N3()) {
            onLevelChange |= this.Y.setLevel(i10);
        }
        if (onLevelChange) {
            invalidateSelf();
        }
        return onLevelChange;
    }

    public boolean onStateChange(@NonNull int[] iArr) {
        if (this.f23245sd) {
            super.onStateChange(iArr);
        }
        return k2(iArr, D1());
    }

    public float p1() {
        return this.M3;
    }

    @Deprecated
    public void p2(@BoolRes int i10) {
        u2(this.E4.getResources().getBoolean(i10));
    }

    public void p3(@DimenRes int i10) {
        o3(this.E4.getResources().getDimension(i10));
    }

    @Nullable
    public Drawable q1() {
        Drawable drawable = this.P;
        if (drawable != null) {
            return d.q(drawable);
        }
        return null;
    }

    public void q2(@DrawableRes int i10) {
        n2(e.a.b(this.E4, i10));
    }

    public void q3(float f10) {
        if (this.f23251x2 != f10) {
            float R0 = R0();
            this.f23251x2 = f10;
            float R02 = R0();
            invalidateSelf();
            if (R0 != R02) {
                j2();
            }
        }
    }

    public float r1() {
        return this.S;
    }

    public void r2(@Nullable ColorStateList colorStateList) {
        if (this.f23224b2 != colorStateList) {
            this.f23224b2 = colorStateList;
            if (Z0()) {
                d.o(this.V1, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public void r3(@DimenRes int i10) {
        q3(this.E4.getResources().getDimension(i10));
    }

    @Nullable
    public ColorStateList s1() {
        return this.Q;
    }

    public void s2(@ColorRes int i10) {
        r2(e.a.a(this.E4, i10));
    }

    public void s3(@Px int i10) {
        this.f23243rd = i10;
    }

    public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j10) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j10);
        }
    }

    public void setAlpha(int i10) {
        if (this.f23229gd != i10) {
            this.f23229gd = i10;
            invalidateSelf();
        }
    }

    public void setColorFilter(@Nullable ColorFilter colorFilter) {
        if (this.f23230hd != colorFilter) {
            this.f23230hd = colorFilter;
            invalidateSelf();
        }
    }

    public void setTintList(@Nullable ColorStateList colorStateList) {
        if (this.f23234jd != colorStateList) {
            this.f23234jd = colorStateList;
            onStateChange(getState());
        }
    }

    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        if (this.f23235kd != mode) {
            this.f23235kd = mode;
            this.f23233id = y2.a.k(this, this.f23234jd, mode);
            invalidateSelf();
        }
    }

    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        if (M3()) {
            visible |= this.P.setVisible(z10, z11);
        }
        if (L3()) {
            visible |= this.V1.setVisible(z10, z11);
        }
        if (N3()) {
            visible |= this.Y.setVisible(z10, z11);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public float t1() {
        return this.G;
    }

    public void t2(@BoolRes int i10) {
        u2(this.E4.getResources().getBoolean(i10));
    }

    public void t3(@Nullable ColorStateList colorStateList) {
        if (this.K != colorStateList) {
            this.K = colorStateList;
            P3();
            onStateChange(getState());
        }
    }

    public float u1() {
        return this.f23248w2;
    }

    public void u2(boolean z10) {
        if (this.f23252y1 != z10) {
            boolean L3 = L3();
            this.f23252y1 = z10;
            boolean L32 = L3();
            if (L3 != L32) {
                if (L32) {
                    P0(this.V1);
                } else {
                    O3(this.V1);
                }
                invalidateSelf();
                j2();
            }
        }
    }

    public void u3(@ColorRes int i10) {
        t3(e.a.a(this.E4, i10));
    }

    public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    @Nullable
    public ColorStateList v1() {
        return this.I;
    }

    public void v2(@Nullable ColorStateList colorStateList) {
        if (this.F != colorStateList) {
            this.F = colorStateList;
            onStateChange(getState());
        }
    }

    /* access modifiers changed from: package-private */
    public void v3(boolean z10) {
        this.f23242qd = z10;
    }

    public float w1() {
        return this.J;
    }

    public void w2(@ColorRes int i10) {
        v2(e.a.a(this.E4, i10));
    }

    public void w3(@Nullable i iVar) {
        this.f23232i2 = iVar;
    }

    public void x1(@NonNull RectF rectF) {
        S0(getBounds(), rectF);
    }

    @Deprecated
    public void x2(float f10) {
        if (this.H != f10) {
            this.H = f10;
            setShapeAppearanceModel(getShapeAppearanceModel().w(f10));
        }
    }

    public void x3(@AnimatorRes int i10) {
        w3(i.d(this.E4, i10));
    }

    @Nullable
    public Drawable y1() {
        Drawable drawable = this.Y;
        if (drawable != null) {
            return d.q(drawable);
        }
        return null;
    }

    @Deprecated
    public void y2(@DimenRes int i10) {
        x2(this.E4.getResources().getDimension(i10));
    }

    public void y3(@Nullable CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (!TextUtils.equals(this.L, charSequence)) {
            this.L = charSequence;
            this.S7.j(true);
            invalidateSelf();
            j2();
        }
    }

    @Nullable
    public CharSequence z1() {
        return this.f23246v1;
    }

    public void z2(float f10) {
        if (this.M3 != f10) {
            this.M3 = f10;
            invalidateSelf();
            j2();
        }
    }

    public void z3(@Nullable com.google.android.material.resources.d dVar) {
        this.S7.i(dVar, this.E4);
    }
}
