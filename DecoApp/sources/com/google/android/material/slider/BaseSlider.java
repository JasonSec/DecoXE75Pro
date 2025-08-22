package com.google.android.material.slider;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import android.widget.SeekBar;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.f0;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.google.android.material.internal.b0;
import com.google.android.material.internal.i0;
import com.google.android.material.internal.j0;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.n;
import com.google.android.material.slider.BaseSlider;
import com.google.android.material.slider.a;
import com.google.android.material.slider.b;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import v2.a;

abstract class BaseSlider<S extends BaseSlider<S, L, T>, L extends a<S>, T extends b<S>> extends View {
    private static final String E4 = "Slider value(%s) must be greater or equal to valueFrom(%s), and lower or equal to valueTo(%s)";
    private static final String G5 = "valueTo(%s) must be greater than valueFrom(%s)";
    private static final String G6 = "minSeparation(%s) must be greater or equal to 0";
    private static final String M3 = "BaseSlider";
    private static final String M4 = "Value(%s) must be equal to valueFrom(%s) plus a multiple of stepSize(%s) when using stepSize(%s)";
    private static final String M5 = "The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range";
    private static final String P7 = "minSeparation(%s) cannot be set as a dimension when using stepSize(%s)";
    private static final String P9 = "Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.";
    private static final String S4 = "valueFrom(%s) must be smaller than valueTo(%s)";
    private static final String S7 = "minSeparation(%s) must be greater or equal and a multiple of stepSize(%s) when using stepSize(%s)";

    /* renamed from: ad  reason: collision with root package name */
    static final int f24876ad = 1;

    /* renamed from: cc  reason: collision with root package name */
    private static final int f24877cc = 63;

    /* renamed from: dc  reason: collision with root package name */
    private static final double f24878dc = 1.0E-4d;

    /* renamed from: ed  reason: collision with root package name */
    static final int f24879ed = 0;

    /* renamed from: fd  reason: collision with root package name */
    private static final int f24880fd = 83;

    /* renamed from: gd  reason: collision with root package name */
    private static final int f24881gd = 117;

    /* renamed from: hd  reason: collision with root package name */
    private static final int f24882hd = a.c.motionDurationMedium4;

    /* renamed from: id  reason: collision with root package name */
    private static final int f24883id = a.c.motionDurationShort3;

    /* renamed from: jd  reason: collision with root package name */
    private static final int f24884jd = a.c.motionEasingEmphasizedInterpolator;

    /* renamed from: kd  reason: collision with root package name */
    private static final int f24885kd = a.c.motionEasingEmphasizedAccelerateInterpolator;
    @Dimension

    /* renamed from: ld  reason: collision with root package name */
    private static final int f24886ld = 48;

    /* renamed from: pc  reason: collision with root package name */
    static final int f24887pc = a.n.Widget_MaterialComponents_Slider;

    /* renamed from: sa  reason: collision with root package name */
    private static final int f24888sa = 200;
    private int A;
    private int B;
    private int C;
    private int D;
    private int E;
    private int E3;
    private float F;
    private MotionEvent G;
    private d H;
    private boolean I;
    private float J;
    private float K;
    private ArrayList<Float> L;
    private int M;
    @Nullable
    private Drawable O2;
    private int P;
    private float Q;
    private float[] S;
    private boolean V1;
    @NonNull
    private List<Drawable> V2;
    private boolean W;
    @NonNull

    /* renamed from: a  reason: collision with root package name */
    private final Paint f24889a;
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final Paint f24890b;

    /* renamed from: b1  reason: collision with root package name */
    private int f24891b1;
    @NonNull

    /* renamed from: b2  reason: collision with root package name */
    private ColorStateList f24892b2;
    @NonNull

    /* renamed from: c  reason: collision with root package name */
    private final Paint f24893c;
    @NonNull

    /* renamed from: d  reason: collision with root package name */
    private final Paint f24894d;
    @NonNull

    /* renamed from: e  reason: collision with root package name */
    private final Paint f24895e;
    @NonNull

    /* renamed from: f  reason: collision with root package name */
    private final Paint f24896f;
    /* access modifiers changed from: private */
    @NonNull

    /* renamed from: g  reason: collision with root package name */
    public final d f24897g;

    /* renamed from: h  reason: collision with root package name */
    private final AccessibilityManager f24898h;

    /* renamed from: i  reason: collision with root package name */
    private BaseSlider<S, L, T>.defpackage.c f24899i;

    /* renamed from: i1  reason: collision with root package name */
    private int f24900i1;
    @NonNull

    /* renamed from: i2  reason: collision with root package name */
    private ColorStateList f24901i2;

    /* renamed from: j  reason: collision with root package name */
    private int f24902j;
    /* access modifiers changed from: private */
    @NonNull

    /* renamed from: k  reason: collision with root package name */
    public final List<com.google.android.material.tooltip.a> f24903k;
    @NonNull

    /* renamed from: l  reason: collision with root package name */
    private final List<L> f24904l;
    @NonNull

    /* renamed from: m  reason: collision with root package name */
    private final List<T> f24905m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f24906n;

    /* renamed from: o  reason: collision with root package name */
    private ValueAnimator f24907o;

    /* renamed from: p  reason: collision with root package name */
    private ValueAnimator f24908p;

    /* renamed from: q  reason: collision with root package name */
    private final int f24909q;

    /* renamed from: r  reason: collision with root package name */
    private int f24910r;

    /* renamed from: s  reason: collision with root package name */
    private int f24911s;

    /* renamed from: t  reason: collision with root package name */
    private int f24912t;

    /* renamed from: u  reason: collision with root package name */
    private int f24913u;

    /* renamed from: v  reason: collision with root package name */
    private int f24914v;

    /* renamed from: v1  reason: collision with root package name */
    private int f24915v1;
    @NonNull

    /* renamed from: v2  reason: collision with root package name */
    private ColorStateList f24916v2;
    @Dimension(unit = 1)

    /* renamed from: w  reason: collision with root package name */
    private int f24917w;
    @NonNull

    /* renamed from: w2  reason: collision with root package name */
    private ColorStateList f24918w2;

    /* renamed from: w3  reason: collision with root package name */
    private float f24919w3;

    /* renamed from: x  reason: collision with root package name */
    private int f24920x;

    /* renamed from: x1  reason: collision with root package name */
    private boolean f24921x1;
    @NonNull

    /* renamed from: x2  reason: collision with root package name */
    private ColorStateList f24922x2;

    /* renamed from: y  reason: collision with root package name */
    private int f24923y;

    /* renamed from: y1  reason: collision with root package name */
    private boolean f24924y1;
    @NonNull

    /* renamed from: y2  reason: collision with root package name */
    private final MaterialShapeDrawable f24925y2;

    /* renamed from: z  reason: collision with root package name */
    private int f24926z;

    static class SliderState extends View.BaseSavedState {
        public static final Parcelable.Creator<SliderState> CREATOR = new a();

        /* renamed from: a  reason: collision with root package name */
        float f24927a;

        /* renamed from: b  reason: collision with root package name */
        float f24928b;

        /* renamed from: c  reason: collision with root package name */
        ArrayList<Float> f24929c;

        /* renamed from: d  reason: collision with root package name */
        float f24930d;

        /* renamed from: e  reason: collision with root package name */
        boolean f24931e;

        class a implements Parcelable.Creator<SliderState> {
            a() {
            }

            @NonNull
            /* renamed from: a */
            public SliderState createFromParcel(@NonNull Parcel parcel) {
                return new SliderState(parcel, (a) null);
            }

            @NonNull
            /* renamed from: b */
            public SliderState[] newArray(int i10) {
                return new SliderState[i10];
            }
        }

        private SliderState(@NonNull Parcel parcel) {
            super(parcel);
            this.f24927a = parcel.readFloat();
            this.f24928b = parcel.readFloat();
            ArrayList<Float> arrayList = new ArrayList<>();
            this.f24929c = arrayList;
            parcel.readList(arrayList, Float.class.getClassLoader());
            this.f24930d = parcel.readFloat();
            this.f24931e = parcel.createBooleanArray()[0];
        }

        /* synthetic */ SliderState(Parcel parcel, a aVar) {
            this(parcel);
        }

        SliderState(Parcelable parcelable) {
            super(parcelable);
        }

        public void writeToParcel(@NonNull Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeFloat(this.f24927a);
            parcel.writeFloat(this.f24928b);
            parcel.writeList(this.f24929c);
            parcel.writeFloat(this.f24930d);
            parcel.writeBooleanArray(new boolean[]{this.f24931e});
        }
    }

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            for (com.google.android.material.tooltip.a l12 : BaseSlider.this.f24903k) {
                l12.l1(floatValue);
            }
            ViewCompat.n1(BaseSlider.this);
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            i0 k10 = j0.k(BaseSlider.this);
            for (com.google.android.material.tooltip.a b10 : BaseSlider.this.f24903k) {
                k10.b(b10);
            }
        }
    }

    private class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        int f24934a;

        private c() {
            this.f24934a = -1;
        }

        /* synthetic */ c(BaseSlider baseSlider, a aVar) {
            this();
        }

        /* access modifiers changed from: package-private */
        public void a(int i10) {
            this.f24934a = i10;
        }

        public void run() {
            BaseSlider.this.f24897g.u0(this.f24934a, 4);
        }
    }

    private static class d extends androidx.customview.widget.a {

        /* renamed from: t  reason: collision with root package name */
        private final BaseSlider<?, ?, ?> f24936t;

        /* renamed from: u  reason: collision with root package name */
        final Rect f24937u = new Rect();

        d(BaseSlider<?, ?, ?> baseSlider) {
            super(baseSlider);
            this.f24936t = baseSlider;
        }

        @NonNull
        private String w0(int i10) {
            Context context;
            int i11;
            if (i10 == this.f24936t.getValues().size() - 1) {
                context = this.f24936t.getContext();
                i11 = a.m.material_slider_range_end;
            } else if (i10 != 0) {
                return "";
            } else {
                context = this.f24936t.getContext();
                i11 = a.m.material_slider_range_start;
            }
            return context.getString(i11);
        }

        /* access modifiers changed from: protected */
        public int Y(float f10, float f11) {
            for (int i10 = 0; i10 < this.f24936t.getValues().size(); i10++) {
                this.f24936t.q0(i10, this.f24937u);
                if (this.f24937u.contains((int) f10, (int) f11)) {
                    return i10;
                }
            }
            return -1;
        }

        /* access modifiers changed from: protected */
        public void Z(List<Integer> list) {
            for (int i10 = 0; i10 < this.f24936t.getValues().size(); i10++) {
                list.add(Integer.valueOf(i10));
            }
        }

        /* access modifiers changed from: protected */
        /* JADX WARNING: Code restructure failed: missing block: B:13:0x002e, code lost:
            if (com.google.android.material.slider.BaseSlider.d(r4.f24936t, r5, r7.getFloat(androidx.core.view.accessibility.f0.X)) != false) goto L_0x0030;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean j0(int r5, int r6, android.os.Bundle r7) {
            /*
                r4 = this;
                com.google.android.material.slider.BaseSlider<?, ?, ?> r0 = r4.f24936t
                boolean r0 = r0.isEnabled()
                r1 = 0
                if (r0 != 0) goto L_0x000a
                return r1
            L_0x000a:
                r0 = 4096(0x1000, float:5.74E-42)
                r2 = 1
                r3 = 8192(0x2000, float:1.14794E-41)
                if (r6 == r0) goto L_0x003f
                if (r6 == r3) goto L_0x003f
                r0 = 16908349(0x102003d, float:2.38774E-38)
                if (r6 == r0) goto L_0x0019
                return r1
            L_0x0019:
                if (r7 == 0) goto L_0x003e
                java.lang.String r6 = "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"
                boolean r0 = r7.containsKey(r6)
                if (r0 != 0) goto L_0x0024
                goto L_0x003e
            L_0x0024:
                float r6 = r7.getFloat(r6)
                com.google.android.material.slider.BaseSlider<?, ?, ?> r7 = r4.f24936t
                boolean r6 = r7.o0(r5, r6)
                if (r6 == 0) goto L_0x003e
            L_0x0030:
                com.google.android.material.slider.BaseSlider<?, ?, ?> r6 = r4.f24936t
                r6.r0()
                com.google.android.material.slider.BaseSlider<?, ?, ?> r6 = r4.f24936t
                r6.postInvalidate()
                r4.c0(r5)
                return r2
            L_0x003e:
                return r1
            L_0x003f:
                com.google.android.material.slider.BaseSlider<?, ?, ?> r7 = r4.f24936t
                r0 = 20
                float r7 = r7.m(r0)
                if (r6 != r3) goto L_0x004a
                float r7 = -r7
            L_0x004a:
                com.google.android.material.slider.BaseSlider<?, ?, ?> r6 = r4.f24936t
                boolean r6 = r6.P()
                if (r6 == 0) goto L_0x0053
                float r7 = -r7
            L_0x0053:
                com.google.android.material.slider.BaseSlider<?, ?, ?> r6 = r4.f24936t
                java.util.List r6 = r6.getValues()
                java.lang.Object r6 = r6.get(r5)
                java.lang.Float r6 = (java.lang.Float) r6
                float r6 = r6.floatValue()
                float r6 = r6 + r7
                com.google.android.material.slider.BaseSlider<?, ?, ?> r7 = r4.f24936t
                float r7 = r7.getValueFrom()
                com.google.android.material.slider.BaseSlider<?, ?, ?> r0 = r4.f24936t
                float r0 = r0.getValueTo()
                float r6 = x.a.d(r6, r7, r0)
                com.google.android.material.slider.BaseSlider<?, ?, ?> r7 = r4.f24936t
                boolean r6 = r7.o0(r5, r6)
                if (r6 == 0) goto L_0x007d
                goto L_0x0030
            L_0x007d:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.slider.BaseSlider.d.j0(int, int, android.os.Bundle):boolean");
        }

        /* access modifiers changed from: protected */
        public void n0(int i10, f0 f0Var) {
            f0Var.b(f0.a.M);
            List<Float> values = this.f24936t.getValues();
            float floatValue = values.get(i10).floatValue();
            float valueFrom = this.f24936t.getValueFrom();
            float valueTo = this.f24936t.getValueTo();
            if (this.f24936t.isEnabled()) {
                if (floatValue > valueFrom) {
                    f0Var.a(8192);
                }
                if (floatValue < valueTo) {
                    f0Var.a(4096);
                }
            }
            f0Var.F1(f0.e.e(1, valueFrom, valueTo, floatValue));
            f0Var.Z0(SeekBar.class.getName());
            StringBuilder sb2 = new StringBuilder();
            if (this.f24936t.getContentDescription() != null) {
                sb2.append(this.f24936t.getContentDescription());
                sb2.append(AppInfo.f17638o);
            }
            String c10 = this.f24936t.E(floatValue);
            String string = this.f24936t.getContext().getString(a.m.material_slider_value);
            if (values.size() > 1) {
                string = w0(i10);
            }
            sb2.append(String.format(Locale.US, "%s, %s", new Object[]{string, c10}));
            f0Var.d1(sb2.toString());
            this.f24936t.q0(i10, this.f24937u);
            f0Var.U0(this.f24937u);
        }
    }

    public BaseSlider(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public BaseSlider(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, a.c.sliderStyle);
    }

    public BaseSlider(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(d3.a.c(context, attributeSet, i10, f24887pc), attributeSet, i10);
        this.f24903k = new ArrayList();
        this.f24904l = new ArrayList();
        this.f24905m = new ArrayList();
        this.f24906n = false;
        this.I = false;
        this.L = new ArrayList<>();
        this.M = -1;
        this.P = -1;
        this.Q = 0.0f;
        this.W = true;
        this.f24924y1 = false;
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable();
        this.f24925y2 = materialShapeDrawable;
        this.V2 = Collections.emptyList();
        this.E3 = 0;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f24889a = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        Paint paint2 = new Paint();
        this.f24890b = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeCap(Paint.Cap.ROUND);
        Paint paint3 = new Paint(1);
        this.f24893c = paint3;
        paint3.setStyle(Paint.Style.FILL);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint4 = new Paint(1);
        this.f24894d = paint4;
        paint4.setStyle(Paint.Style.FILL);
        Paint paint5 = new Paint();
        this.f24895e = paint5;
        paint5.setStyle(Paint.Style.STROKE);
        paint5.setStrokeCap(Paint.Cap.ROUND);
        Paint paint6 = new Paint();
        this.f24896f = paint6;
        paint6.setStyle(Paint.Style.STROKE);
        paint6.setStrokeCap(Paint.Cap.ROUND);
        R(context2.getResources());
        f0(context2, attributeSet, i10);
        setFocusable(true);
        setClickable(true);
        materialShapeDrawable.x0(2);
        this.f24909q = ViewConfiguration.get(context2).getScaledTouchSlop();
        d dVar = new d(this);
        this.f24897g = dVar;
        ViewCompat.B1(this, dVar);
        this.f24898h = (AccessibilityManager) getContext().getSystemService("accessibility");
    }

    private void A() {
        if (this.f24926z != 2) {
            if (!this.f24906n) {
                this.f24906n = true;
                ValueAnimator q10 = q(true);
                this.f24907o = q10;
                this.f24908p = null;
                q10.start();
            }
            Iterator<com.google.android.material.tooltip.a> it2 = this.f24903k.iterator();
            for (int i10 = 0; i10 < this.L.size() && it2.hasNext(); i10++) {
                if (i10 != this.P) {
                    j0(it2.next(), this.L.get(i10).floatValue());
                }
            }
            if (it2.hasNext()) {
                j0(it2.next(), this.L.get(this.P).floatValue());
            } else {
                throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", new Object[]{Integer.valueOf(this.f24903k.size()), Integer.valueOf(this.L.size())}));
            }
        }
    }

    private boolean A0(float f10) {
        return N(f10 - this.J);
    }

    private void B() {
        if (this.f24906n) {
            this.f24906n = false;
            ValueAnimator q10 = q(false);
            this.f24908p = q10;
            this.f24907o = null;
            q10.addListener(new b());
            this.f24908p.start();
        }
    }

    private float B0(float f10) {
        return (Z(f10) * ((float) this.f24915v1)) + ((float) this.B);
    }

    private void C(int i10) {
        if (i10 == 1) {
            X(Integer.MAX_VALUE);
        } else if (i10 == 2) {
            X(Integer.MIN_VALUE);
        } else if (i10 == 17) {
            Y(Integer.MAX_VALUE);
        } else if (i10 == 66) {
            Y(Integer.MIN_VALUE);
        }
    }

    private void C0() {
        float f10 = this.Q;
        if (f10 != 0.0f) {
            if (((float) ((int) f10)) != f10) {
                Log.w(M3, String.format(P9, new Object[]{"stepSize", Float.valueOf(f10)}));
            }
            float f11 = this.J;
            if (((float) ((int) f11)) != f11) {
                Log.w(M3, String.format(P9, new Object[]{"valueFrom", Float.valueOf(f11)}));
            }
            float f12 = this.K;
            if (((float) ((int) f12)) != f12) {
                Log.w(M3, String.format(P9, new Object[]{"valueTo", Float.valueOf(f12)}));
            }
        }
    }

    /* access modifiers changed from: private */
    public String E(float f10) {
        if (I()) {
            return this.H.f0(f10);
        }
        return String.format(((float) ((int) f10)) == f10 ? "%.0f" : "%.2f", new Object[]{Float.valueOf(f10)});
    }

    private static float F(ValueAnimator valueAnimator, float f10) {
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return f10;
        }
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        valueAnimator.cancel();
        return floatValue;
    }

    private float G(int i10, float f10) {
        float minSeparation = getMinSeparation();
        if (this.E3 == 0) {
            minSeparation = t(minSeparation);
        }
        if (P()) {
            minSeparation = -minSeparation;
        }
        int i11 = i10 + 1;
        int i12 = i10 - 1;
        return x.a.d(f10, i12 < 0 ? this.J : this.L.get(i12).floatValue() + minSeparation, i11 >= this.L.size() ? this.K : this.L.get(i11).floatValue() - minSeparation);
    }

    @ColorInt
    private int H(@NonNull ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    private Drawable J(Drawable drawable) {
        Drawable newDrawable = drawable.mutate().getConstantState().newDrawable();
        i(newDrawable);
        return newDrawable;
    }

    private void K() {
        this.f24889a.setStrokeWidth((float) this.A);
        this.f24890b.setStrokeWidth((float) this.A);
    }

    private boolean L() {
        ViewParent parent = getParent();
        while (true) {
            boolean z10 = false;
            if (!(parent instanceof ViewGroup)) {
                return false;
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) {
                z10 = true;
            }
            if (z10 && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
            parent = parent.getParent();
        }
    }

    private static boolean M(MotionEvent motionEvent) {
        return motionEvent.getToolType(0) == 3;
    }

    private boolean N(float f10) {
        double doubleValue = new BigDecimal(Float.toString(f10)).divide(new BigDecimal(Float.toString(this.Q)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(doubleValue)) - doubleValue) < f24878dc;
    }

    private boolean O(MotionEvent motionEvent) {
        return !M(motionEvent) && L();
    }

    private void R(@NonNull Resources resources) {
        this.f24920x = resources.getDimensionPixelSize(a.f.mtrl_slider_widget_height);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(a.f.mtrl_slider_track_side_padding);
        this.f24910r = dimensionPixelOffset;
        this.B = dimensionPixelOffset;
        this.f24911s = resources.getDimensionPixelSize(a.f.mtrl_slider_thumb_radius);
        this.f24912t = resources.getDimensionPixelSize(a.f.mtrl_slider_track_height);
        int i10 = a.f.mtrl_slider_tick_radius;
        this.f24913u = resources.getDimensionPixelSize(i10);
        this.f24914v = resources.getDimensionPixelSize(i10);
        this.E = resources.getDimensionPixelSize(a.f.mtrl_slider_label_padding);
    }

    private void S() {
        if (this.Q > 0.0f) {
            u0();
            int min = Math.min((int) (((this.K - this.J) / this.Q) + 1.0f), (this.f24915v1 / (this.A * 2)) + 1);
            float[] fArr = this.S;
            if (fArr == null || fArr.length != min * 2) {
                this.S = new float[(min * 2)];
            }
            float f10 = ((float) this.f24915v1) / ((float) (min - 1));
            for (int i10 = 0; i10 < min * 2; i10 += 2) {
                float[] fArr2 = this.S;
                fArr2[i10] = ((float) this.B) + ((((float) i10) / 2.0f) * f10);
                fArr2[i10 + 1] = (float) n();
            }
        }
    }

    private void T(@NonNull Canvas canvas, int i10, int i11) {
        if (l0()) {
            int Z = (int) (((float) this.B) + (Z(this.L.get(this.P).floatValue()) * ((float) i10)));
            if (Build.VERSION.SDK_INT < 28) {
                int i12 = this.D;
                canvas.clipRect((float) (Z - i12), (float) (i11 - i12), (float) (Z + i12), (float) (i12 + i11), Region.Op.UNION);
            }
            canvas.drawCircle((float) Z, (float) i11, (float) this.D, this.f24894d);
        }
    }

    private void U(@NonNull Canvas canvas) {
        if (this.W && this.Q > 0.0f) {
            float[] activeRange = getActiveRange();
            int e02 = e0(this.S, activeRange[0]);
            int e03 = e0(this.S, activeRange[1]);
            int i10 = e02 * 2;
            canvas.drawPoints(this.S, 0, i10, this.f24895e);
            int i11 = e03 * 2;
            canvas.drawPoints(this.S, i10, i11 - i10, this.f24896f);
            float[] fArr = this.S;
            canvas.drawPoints(fArr, i11, fArr.length - i11, this.f24895e);
        }
    }

    private boolean V() {
        int max = this.f24910r + Math.max(Math.max(Math.max(this.C - this.f24911s, 0), Math.max((this.A - this.f24912t) / 2, 0)), Math.max(Math.max(this.f24891b1 - this.f24913u, 0), Math.max(this.f24900i1 - this.f24914v, 0)));
        if (this.B == max) {
            return false;
        }
        this.B = max;
        if (!ViewCompat.U0(this)) {
            return true;
        }
        s0(getWidth());
        return true;
    }

    private boolean W() {
        int max = Math.max(this.f24920x, Math.max(this.A + getPaddingTop() + getPaddingBottom(), (this.C * 2) + getPaddingTop() + getPaddingBottom()));
        if (max == this.f24923y) {
            return false;
        }
        this.f24923y = max;
        return true;
    }

    private boolean X(int i10) {
        int i11 = this.P;
        int f10 = (int) x.a.f(((long) i11) + ((long) i10), 0, (long) (this.L.size() - 1));
        this.P = f10;
        if (f10 == i11) {
            return false;
        }
        if (this.M != -1) {
            this.M = f10;
        }
        r0();
        postInvalidate();
        return true;
    }

    private boolean Y(int i10) {
        if (P()) {
            i10 = i10 == Integer.MIN_VALUE ? Integer.MAX_VALUE : -i10;
        }
        return X(i10);
    }

    private float Z(float f10) {
        float f11 = this.J;
        float f12 = (f10 - f11) / (this.K - f11);
        return P() ? 1.0f - f12 : f12;
    }

    @Nullable
    private Boolean a0(int i10, @NonNull KeyEvent keyEvent) {
        if (i10 == 61) {
            return keyEvent.hasNoModifiers() ? Boolean.valueOf(X(1)) : keyEvent.isShiftPressed() ? Boolean.valueOf(X(-1)) : Boolean.FALSE;
        }
        if (i10 != 66) {
            if (i10 != 81) {
                if (i10 == 69) {
                    X(-1);
                    return Boolean.TRUE;
                } else if (i10 != 70) {
                    switch (i10) {
                        case 21:
                            Y(-1);
                            return Boolean.TRUE;
                        case 22:
                            Y(1);
                            return Boolean.TRUE;
                        case 23:
                            break;
                        default:
                            return null;
                    }
                }
            }
            X(1);
            return Boolean.TRUE;
        }
        this.M = this.P;
        postInvalidate();
        return Boolean.TRUE;
    }

    private void b0() {
        for (T b10 : this.f24905m) {
            b10.b(this);
        }
    }

    private void c0() {
        for (T c10 : this.f24905m) {
            c10.c(this);
        }
    }

    private static int e0(float[] fArr, float f10) {
        return Math.round(f10 * ((float) ((fArr.length / 2) - 1)));
    }

    private void f0(Context context, AttributeSet attributeSet, int i10) {
        TypedArray k10 = b0.k(context, attributeSet, a.o.Slider, i10, f24887pc, new int[0]);
        this.f24902j = k10.getResourceId(a.o.Slider_labelStyle, a.n.Widget_MaterialComponents_Tooltip);
        this.J = k10.getFloat(a.o.Slider_android_valueFrom, 0.0f);
        this.K = k10.getFloat(a.o.Slider_android_valueTo, 1.0f);
        setValues(Float.valueOf(this.J));
        this.Q = k10.getFloat(a.o.Slider_android_stepSize, 0.0f);
        this.f24917w = (int) Math.ceil((double) k10.getDimension(a.o.Slider_minTouchTargetSize, (float) Math.ceil((double) j0.g(getContext(), 48))));
        int i11 = a.o.Slider_trackColor;
        boolean hasValue = k10.hasValue(i11);
        int i12 = hasValue ? i11 : a.o.Slider_trackColorInactive;
        if (!hasValue) {
            i11 = a.o.Slider_trackColorActive;
        }
        ColorStateList a10 = com.google.android.material.resources.c.a(context, k10, i12);
        if (a10 == null) {
            a10 = e.a.a(context, a.e.material_slider_inactive_track_color);
        }
        setTrackInactiveTintList(a10);
        ColorStateList a11 = com.google.android.material.resources.c.a(context, k10, i11);
        if (a11 == null) {
            a11 = e.a.a(context, a.e.material_slider_active_track_color);
        }
        setTrackActiveTintList(a11);
        this.f24925y2.o0(com.google.android.material.resources.c.a(context, k10, a.o.Slider_thumbColor));
        int i13 = a.o.Slider_thumbStrokeColor;
        if (k10.hasValue(i13)) {
            setThumbStrokeColor(com.google.android.material.resources.c.a(context, k10, i13));
        }
        setThumbStrokeWidth(k10.getDimension(a.o.Slider_thumbStrokeWidth, 0.0f));
        ColorStateList a12 = com.google.android.material.resources.c.a(context, k10, a.o.Slider_haloColor);
        if (a12 == null) {
            a12 = e.a.a(context, a.e.material_slider_halo_color);
        }
        setHaloTintList(a12);
        this.W = k10.getBoolean(a.o.Slider_tickVisible, true);
        int i14 = a.o.Slider_tickColor;
        boolean hasValue2 = k10.hasValue(i14);
        int i15 = hasValue2 ? i14 : a.o.Slider_tickColorInactive;
        if (!hasValue2) {
            i14 = a.o.Slider_tickColorActive;
        }
        ColorStateList a13 = com.google.android.material.resources.c.a(context, k10, i15);
        if (a13 == null) {
            a13 = e.a.a(context, a.e.material_slider_inactive_tick_marks_color);
        }
        setTickInactiveTintList(a13);
        ColorStateList a14 = com.google.android.material.resources.c.a(context, k10, i14);
        if (a14 == null) {
            a14 = e.a.a(context, a.e.material_slider_active_tick_marks_color);
        }
        setTickActiveTintList(a14);
        setThumbRadius(k10.getDimensionPixelSize(a.o.Slider_thumbRadius, 0));
        setHaloRadius(k10.getDimensionPixelSize(a.o.Slider_haloRadius, 0));
        setThumbElevation(k10.getDimension(a.o.Slider_thumbElevation, 0.0f));
        setTrackHeight(k10.getDimensionPixelSize(a.o.Slider_trackHeight, 0));
        setTickActiveRadius(k10.getDimensionPixelSize(a.o.Slider_tickRadiusActive, 0));
        setTickInactiveRadius(k10.getDimensionPixelSize(a.o.Slider_tickRadiusInactive, 0));
        setLabelBehavior(k10.getInt(a.o.Slider_labelBehavior, 0));
        if (!k10.getBoolean(a.o.Slider_android_enabled, true)) {
            setEnabled(false);
        }
        k10.recycle();
    }

    private float[] getActiveRange() {
        float floatValue = ((Float) Collections.max(getValues())).floatValue();
        float floatValue2 = ((Float) Collections.min(getValues())).floatValue();
        if (this.L.size() == 1) {
            floatValue2 = this.J;
        }
        float Z = Z(floatValue2);
        float Z2 = Z(floatValue);
        if (P()) {
            return new float[]{Z2, Z};
        }
        return new float[]{Z, Z2};
    }

    private float getValueOfTouchPosition() {
        double n02 = n0(this.f24919w3);
        if (P()) {
            n02 = 1.0d - n02;
        }
        float f10 = this.K;
        float f11 = this.J;
        return (float) ((n02 * ((double) (f10 - f11))) + ((double) f11));
    }

    private float getValueOfTouchPositionAbsolute() {
        float f10 = this.f24919w3;
        if (P()) {
            f10 = 1.0f - f10;
        }
        float f11 = this.K;
        float f12 = this.J;
        return (f10 * (f11 - f12)) + f12;
    }

    private void i(Drawable drawable) {
        int i10 = this.C * 2;
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == -1 && intrinsicHeight == -1) {
            drawable.setBounds(0, 0, i10, i10);
            return;
        }
        float max = ((float) i10) / ((float) Math.max(intrinsicWidth, intrinsicHeight));
        drawable.setBounds(0, 0, (int) (((float) intrinsicWidth) * max), (int) (((float) intrinsicHeight) * max));
    }

    private void i0(int i10) {
        BaseSlider<S, L, T>.defpackage.c cVar = this.f24899i;
        if (cVar == null) {
            this.f24899i = new c(this, (a) null);
        } else {
            removeCallbacks(cVar);
        }
        this.f24899i.a(i10);
        postDelayed(this.f24899i, 200);
    }

    private void j(com.google.android.material.tooltip.a aVar) {
        aVar.k1(j0.j(this));
    }

    private void j0(com.google.android.material.tooltip.a aVar, float f10) {
        aVar.m1(E(f10));
        int Z = (this.B + ((int) (Z(f10) * ((float) this.f24915v1)))) - (aVar.getIntrinsicWidth() / 2);
        int n10 = n() - (this.E + this.C);
        aVar.setBounds(Z, n10 - aVar.getIntrinsicHeight(), aVar.getIntrinsicWidth() + Z, n10);
        Rect rect = new Rect(aVar.getBounds());
        com.google.android.material.internal.d.c(j0.j(this), this, rect);
        aVar.setBounds(rect);
        j0.k(this).a(aVar);
    }

    @Nullable
    private Float k(int i10) {
        float m10 = this.f24924y1 ? m(20) : l();
        if (i10 == 21) {
            if (!P()) {
                m10 = -m10;
            }
            return Float.valueOf(m10);
        } else if (i10 == 22) {
            if (P()) {
                m10 = -m10;
            }
            return Float.valueOf(m10);
        } else if (i10 == 69) {
            return Float.valueOf(-m10);
        } else {
            if (i10 == 70 || i10 == 81) {
                return Float.valueOf(m10);
            }
            return null;
        }
    }

    private boolean k0() {
        return this.f24926z == 3;
    }

    private float l() {
        float f10 = this.Q;
        if (f10 == 0.0f) {
            return 1.0f;
        }
        return f10;
    }

    private boolean l0() {
        return this.f24921x1 || !(getBackground() instanceof RippleDrawable);
    }

    /* access modifiers changed from: private */
    public float m(int i10) {
        float l10 = l();
        float f10 = (this.K - this.J) / l10;
        float f11 = (float) i10;
        return f10 <= f11 ? l10 : ((float) Math.round(f10 / f11)) * l10;
    }

    private boolean m0(float f10) {
        return o0(this.M, f10);
    }

    private int n() {
        int i10 = this.f24923y / 2;
        int i11 = 0;
        if (this.f24926z == 1 || k0()) {
            i11 = this.f24903k.get(0).getIntrinsicHeight();
        }
        return i10 + i11;
    }

    private double n0(float f10) {
        float f11 = this.Q;
        if (f11 <= 0.0f) {
            return (double) f10;
        }
        int i10 = (int) ((this.K - this.J) / f11);
        return ((double) Math.round(f10 * ((float) i10))) / ((double) i10);
    }

    /* access modifiers changed from: private */
    public boolean o0(int i10, float f10) {
        this.P = i10;
        if (((double) Math.abs(f10 - this.L.get(i10).floatValue())) < f24878dc) {
            return false;
        }
        this.L.set(i10, Float.valueOf(G(i10, f10)));
        u(i10);
        return true;
    }

    private boolean p0() {
        return m0(getValueOfTouchPosition());
    }

    private ValueAnimator q(boolean z10) {
        int i10;
        TimeInterpolator timeInterpolator;
        int i11;
        Context context;
        float f10 = 0.0f;
        float F2 = F(z10 ? this.f24908p : this.f24907o, z10 ? 0.0f : 1.0f);
        if (z10) {
            f10 = 1.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{F2, f10});
        if (z10) {
            i10 = c3.a.f(getContext(), f24882hd, 83);
            context = getContext();
            i11 = f24884jd;
            timeInterpolator = com.google.android.material.animation.b.f22515e;
        } else {
            i10 = c3.a.f(getContext(), f24883id, 117);
            context = getContext();
            i11 = f24885kd;
            timeInterpolator = com.google.android.material.animation.b.f22513c;
        }
        TimeInterpolator g10 = c3.a.g(context, i11, timeInterpolator);
        ofFloat.setDuration((long) i10);
        ofFloat.setInterpolator(g10);
        ofFloat.addUpdateListener(new a());
        return ofFloat;
    }

    private void r() {
        int i10;
        if (this.f24903k.size() > this.L.size()) {
            List<com.google.android.material.tooltip.a> subList = this.f24903k.subList(this.L.size(), this.f24903k.size());
            for (com.google.android.material.tooltip.a next : subList) {
                if (ViewCompat.O0(this)) {
                    s(next);
                }
            }
            subList.clear();
        }
        while (true) {
            i10 = 0;
            if (this.f24903k.size() >= this.L.size()) {
                break;
            }
            com.google.android.material.tooltip.a V0 = com.google.android.material.tooltip.a.V0(getContext(), (AttributeSet) null, 0, this.f24902j);
            this.f24903k.add(V0);
            if (ViewCompat.O0(this)) {
                j(V0);
            }
        }
        if (this.f24903k.size() != 1) {
            i10 = 1;
        }
        for (com.google.android.material.tooltip.a I0 : this.f24903k) {
            I0.I0((float) i10);
        }
    }

    /* access modifiers changed from: private */
    public void r0() {
        if (!l0() && getMeasuredWidth() > 0) {
            Drawable background = getBackground();
            if (background instanceof RippleDrawable) {
                int Z = (int) ((Z(this.L.get(this.P).floatValue()) * ((float) this.f24915v1)) + ((float) this.B));
                int n10 = n();
                int i10 = this.D;
                androidx.core.graphics.drawable.d.l(background, Z - i10, n10 - i10, Z + i10, n10 + i10);
            }
        }
    }

    private void s(com.google.android.material.tooltip.a aVar) {
        i0 k10 = j0.k(this);
        if (k10 != null) {
            k10.b(aVar);
            aVar.X0(j0.j(this));
        }
    }

    private void s0(int i10) {
        this.f24915v1 = Math.max(i10 - (this.B * 2), 0);
        S();
    }

    private void setValuesInternal(@NonNull ArrayList<Float> arrayList) {
        if (!arrayList.isEmpty()) {
            Collections.sort(arrayList);
            if (this.L.size() != arrayList.size() || !this.L.equals(arrayList)) {
                this.L = arrayList;
                this.V1 = true;
                this.P = 0;
                r0();
                r();
                v();
                postInvalidate();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("At least one value must be set");
    }

    private float t(float f10) {
        if (f10 == 0.0f) {
            return 0.0f;
        }
        float f11 = (f10 - ((float) this.B)) / ((float) this.f24915v1);
        float f12 = this.J;
        return (f11 * (f12 - this.K)) + f12;
    }

    private void t0() {
        boolean W2 = W();
        boolean V = V();
        if (W2) {
            requestLayout();
        } else if (V) {
            postInvalidate();
        }
    }

    private void u(int i10) {
        for (L a10 : this.f24904l) {
            a10.a(this, this.L.get(i10).floatValue(), true);
        }
        AccessibilityManager accessibilityManager = this.f24898h;
        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            i0(i10);
        }
    }

    private void u0() {
        if (this.V1) {
            x0();
            y0();
            w0();
            z0();
            v0();
            C0();
            this.V1 = false;
        }
    }

    private void v() {
        for (L l10 : this.f24904l) {
            Iterator<Float> it2 = this.L.iterator();
            while (it2.hasNext()) {
                l10.a(this, it2.next().floatValue(), false);
            }
        }
    }

    private void v0() {
        float minSeparation = getMinSeparation();
        if (minSeparation >= 0.0f) {
            float f10 = this.Q;
            if (f10 > 0.0f && minSeparation > 0.0f) {
                if (this.E3 != 1) {
                    throw new IllegalStateException(String.format(P7, new Object[]{Float.valueOf(minSeparation), Float.valueOf(this.Q)}));
                } else if (minSeparation < f10 || !N(minSeparation)) {
                    throw new IllegalStateException(String.format(S7, new Object[]{Float.valueOf(minSeparation), Float.valueOf(this.Q), Float.valueOf(this.Q)}));
                }
            }
        } else {
            throw new IllegalStateException(String.format(G6, new Object[]{Float.valueOf(minSeparation)}));
        }
    }

    private void w(@NonNull Canvas canvas, int i10, int i11) {
        float[] activeRange = getActiveRange();
        int i12 = this.B;
        float f10 = (float) i10;
        float f11 = (float) i11;
        Canvas canvas2 = canvas;
        canvas2.drawLine(((float) i12) + (activeRange[0] * f10), f11, ((float) i12) + (activeRange[1] * f10), f11, this.f24890b);
    }

    private void w0() {
        if (this.Q > 0.0f && !A0(this.K)) {
            throw new IllegalStateException(String.format(M5, new Object[]{Float.valueOf(this.Q), Float.valueOf(this.J), Float.valueOf(this.K)}));
        }
    }

    private void x(@NonNull Canvas canvas, int i10, int i11) {
        float[] activeRange = getActiveRange();
        int i12 = this.B;
        float f10 = (float) i10;
        float f11 = ((float) i12) + (activeRange[1] * f10);
        if (f11 < ((float) (i12 + i10))) {
            float f12 = (float) i11;
            canvas.drawLine(f11, f12, (float) (i12 + i10), f12, this.f24889a);
        }
        int i13 = this.B;
        float f13 = ((float) i13) + (activeRange[0] * f10);
        if (f13 > ((float) i13)) {
            float f14 = (float) i11;
            canvas.drawLine((float) i13, f14, f13, f14, this.f24889a);
        }
    }

    private void x0() {
        if (this.J >= this.K) {
            throw new IllegalStateException(String.format(S4, new Object[]{Float.valueOf(this.J), Float.valueOf(this.K)}));
        }
    }

    private void y(@NonNull Canvas canvas, int i10, int i11, float f10, @NonNull Drawable drawable) {
        canvas.save();
        canvas.translate(((float) (this.B + ((int) (Z(f10) * ((float) i10))))) - (((float) drawable.getBounds().width()) / 2.0f), ((float) i11) - (((float) drawable.getBounds().height()) / 2.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    private void y0() {
        if (this.K <= this.J) {
            throw new IllegalStateException(String.format(G5, new Object[]{Float.valueOf(this.K), Float.valueOf(this.J)}));
        }
    }

    private void z(@NonNull Canvas canvas, int i10, int i11) {
        for (int i12 = 0; i12 < this.L.size(); i12++) {
            float floatValue = this.L.get(i12).floatValue();
            Drawable drawable = this.O2;
            if (drawable == null) {
                if (i12 < this.V2.size()) {
                    drawable = this.V2.get(i12);
                } else {
                    if (!isEnabled()) {
                        canvas.drawCircle(((float) this.B) + (Z(floatValue) * ((float) i10)), (float) i11, (float) this.C, this.f24893c);
                    }
                    drawable = this.f24925y2;
                }
            }
            y(canvas, i10, i11, floatValue, drawable);
        }
    }

    private void z0() {
        Iterator<Float> it2 = this.L.iterator();
        while (it2.hasNext()) {
            Float next = it2.next();
            if (next.floatValue() < this.J || next.floatValue() > this.K) {
                throw new IllegalStateException(String.format(E4, new Object[]{next, Float.valueOf(this.J), Float.valueOf(this.K)}));
            } else if (this.Q > 0.0f && !A0(next.floatValue())) {
                throw new IllegalStateException(String.format(M4, new Object[]{next, Float.valueOf(this.J), Float.valueOf(this.Q), Float.valueOf(this.Q)}));
            }
        }
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public void D(boolean z10) {
        this.f24921x1 = z10;
    }

    public boolean I() {
        return this.H != null;
    }

    /* access modifiers changed from: package-private */
    public final boolean P() {
        return ViewCompat.Z(this) == 1;
    }

    public boolean Q() {
        return this.W;
    }

    /* access modifiers changed from: protected */
    public boolean d0() {
        if (this.M != -1) {
            return true;
        }
        float valueOfTouchPositionAbsolute = getValueOfTouchPositionAbsolute();
        float B0 = B0(valueOfTouchPositionAbsolute);
        this.M = 0;
        float abs = Math.abs(this.L.get(0).floatValue() - valueOfTouchPositionAbsolute);
        for (int i10 = 1; i10 < this.L.size(); i10++) {
            float abs2 = Math.abs(this.L.get(i10).floatValue() - valueOfTouchPositionAbsolute);
            float B02 = B0(this.L.get(i10).floatValue());
            if (Float.compare(abs2, abs) > 1) {
                break;
            }
            boolean z10 = !P() ? B02 - B0 < 0.0f : B02 - B0 > 0.0f;
            if (Float.compare(abs2, abs) >= 0) {
                if (Float.compare(abs2, abs) != 0) {
                    continue;
                } else if (Math.abs(B02 - B0) < ((float) this.f24909q)) {
                    this.M = -1;
                    return false;
                } else if (!z10) {
                }
            }
            this.M = i10;
            abs = abs2;
        }
        return this.M != -1;
    }

    public boolean dispatchHoverEvent(@NonNull MotionEvent motionEvent) {
        return this.f24897g.R(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    public boolean dispatchKeyEvent(@NonNull KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    /* access modifiers changed from: protected */
    public void drawableStateChanged() {
        super.drawableStateChanged();
        this.f24889a.setColor(H(this.f24922x2));
        this.f24890b.setColor(H(this.f24918w2));
        this.f24895e.setColor(H(this.f24916v2));
        this.f24896f.setColor(H(this.f24901i2));
        for (com.google.android.material.tooltip.a next : this.f24903k) {
            if (next.isStateful()) {
                next.setState(getDrawableState());
            }
        }
        if (this.f24925y2.isStateful()) {
            this.f24925y2.setState(getDrawableState());
        }
        this.f24894d.setColor(H(this.f24892b2));
        this.f24894d.setAlpha(63);
    }

    public void g(@NonNull L l10) {
        this.f24904l.add(l10);
    }

    public void g0(@NonNull L l10) {
        this.f24904l.remove(l10);
    }

    @NonNull
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    /* access modifiers changed from: package-private */
    @VisibleForTesting
    public final int getAccessibilityFocusedVirtualViewId() {
        return this.f24897g.T();
    }

    public int getActiveThumbIndex() {
        return this.M;
    }

    public int getFocusedThumbIndex() {
        return this.P;
    }

    @Dimension
    public int getHaloRadius() {
        return this.D;
    }

    @NonNull
    public ColorStateList getHaloTintList() {
        return this.f24892b2;
    }

    public int getLabelBehavior() {
        return this.f24926z;
    }

    /* access modifiers changed from: protected */
    public float getMinSeparation() {
        return 0.0f;
    }

    public float getStepSize() {
        return this.Q;
    }

    public float getThumbElevation() {
        return this.f24925y2.x();
    }

    @Dimension
    public int getThumbRadius() {
        return this.C;
    }

    public ColorStateList getThumbStrokeColor() {
        return this.f24925y2.N();
    }

    public float getThumbStrokeWidth() {
        return this.f24925y2.Q();
    }

    @NonNull
    public ColorStateList getThumbTintList() {
        return this.f24925y2.y();
    }

    @Dimension
    public int getTickActiveRadius() {
        return this.f24891b1;
    }

    @NonNull
    public ColorStateList getTickActiveTintList() {
        return this.f24901i2;
    }

    @Dimension
    public int getTickInactiveRadius() {
        return this.f24900i1;
    }

    @NonNull
    public ColorStateList getTickInactiveTintList() {
        return this.f24916v2;
    }

    @NonNull
    public ColorStateList getTickTintList() {
        if (this.f24916v2.equals(this.f24901i2)) {
            return this.f24901i2;
        }
        throw new IllegalStateException("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
    }

    @NonNull
    public ColorStateList getTrackActiveTintList() {
        return this.f24918w2;
    }

    @Dimension
    public int getTrackHeight() {
        return this.A;
    }

    @NonNull
    public ColorStateList getTrackInactiveTintList() {
        return this.f24922x2;
    }

    @Dimension
    public int getTrackSidePadding() {
        return this.B;
    }

    @NonNull
    public ColorStateList getTrackTintList() {
        if (this.f24922x2.equals(this.f24918w2)) {
            return this.f24918w2;
        }
        throw new IllegalStateException("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
    }

    @Dimension
    public int getTrackWidth() {
        return this.f24915v1;
    }

    public float getValueFrom() {
        return this.J;
    }

    public float getValueTo() {
        return this.K;
    }

    /* access modifiers changed from: package-private */
    @NonNull
    public List<Float> getValues() {
        return new ArrayList(this.L);
    }

    public void h(@NonNull T t10) {
        this.f24905m.add(t10);
    }

    public void h0(@NonNull T t10) {
        this.f24905m.remove(t10);
    }

    public void o() {
        this.f24904l.clear();
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (com.google.android.material.tooltip.a j10 : this.f24903k) {
            j(j10);
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        BaseSlider<S, L, T>.defpackage.c cVar = this.f24899i;
        if (cVar != null) {
            removeCallbacks(cVar);
        }
        this.f24906n = false;
        for (com.google.android.material.tooltip.a s10 : this.f24903k) {
            s(s10);
        }
        super.onDetachedFromWindow();
    }

    /* access modifiers changed from: protected */
    public void onDraw(@NonNull Canvas canvas) {
        if (this.V1) {
            u0();
            S();
        }
        super.onDraw(canvas);
        int n10 = n();
        x(canvas, this.f24915v1, n10);
        if (((Float) Collections.max(getValues())).floatValue() > this.J) {
            w(canvas, this.f24915v1, n10);
        }
        U(canvas);
        if ((this.I || isFocused()) && isEnabled()) {
            T(canvas, this.f24915v1, n10);
        }
        if ((this.M != -1 || k0()) && isEnabled()) {
            A();
        } else {
            B();
        }
        z(canvas, this.f24915v1, n10);
    }

    /* access modifiers changed from: protected */
    public void onFocusChanged(boolean z10, int i10, @Nullable Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (!z10) {
            this.M = -1;
            this.f24897g.K(this.P);
            return;
        }
        C(i10);
        this.f24897g.t0(this.P);
    }

    public boolean onKeyDown(int i10, @NonNull KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i10, keyEvent);
        }
        if (this.L.size() == 1) {
            this.M = 0;
        }
        if (this.M == -1) {
            Boolean a02 = a0(i10, keyEvent);
            return a02 != null ? a02.booleanValue() : super.onKeyDown(i10, keyEvent);
        }
        this.f24924y1 |= keyEvent.isLongPress();
        Float k10 = k(i10);
        if (k10 != null) {
            if (m0(this.L.get(this.M).floatValue() + k10.floatValue())) {
                r0();
                postInvalidate();
            }
            return true;
        }
        if (i10 != 23) {
            if (i10 != 61) {
                if (i10 != 66) {
                    return super.onKeyDown(i10, keyEvent);
                }
            } else if (keyEvent.hasNoModifiers()) {
                return X(1);
            } else {
                if (keyEvent.isShiftPressed()) {
                    return X(-1);
                }
                return false;
            }
        }
        this.M = -1;
        postInvalidate();
        return true;
    }

    public boolean onKeyUp(int i10, @NonNull KeyEvent keyEvent) {
        this.f24924y1 = false;
        return super.onKeyUp(i10, keyEvent);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        int i12 = this.f24923y;
        int i13 = 0;
        if (this.f24926z == 1 || k0()) {
            i13 = this.f24903k.get(0).getIntrinsicHeight();
        }
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(i12 + i13, 1073741824));
    }

    /* access modifiers changed from: protected */
    public void onRestoreInstanceState(Parcelable parcelable) {
        SliderState sliderState = (SliderState) parcelable;
        super.onRestoreInstanceState(sliderState.getSuperState());
        this.J = sliderState.f24927a;
        this.K = sliderState.f24928b;
        setValuesInternal(sliderState.f24929c);
        this.Q = sliderState.f24930d;
        if (sliderState.f24931e) {
            requestFocus();
        }
    }

    /* access modifiers changed from: protected */
    public Parcelable onSaveInstanceState() {
        SliderState sliderState = new SliderState(super.onSaveInstanceState());
        sliderState.f24927a = this.J;
        sliderState.f24928b = this.K;
        sliderState.f24929c = new ArrayList<>(this.L);
        sliderState.f24930d = this.Q;
        sliderState.f24931e = hasFocus();
        return sliderState;
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        s0(i10);
        r0();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0033, code lost:
        if (r2 != 3) goto L_0x00e8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(@androidx.annotation.NonNull android.view.MotionEvent r6) {
        /*
            r5 = this;
            boolean r0 = r5.isEnabled()
            r1 = 0
            if (r0 != 0) goto L_0x0008
            return r1
        L_0x0008:
            float r0 = r6.getX()
            int r2 = r5.B
            float r2 = (float) r2
            float r2 = r0 - r2
            int r3 = r5.f24915v1
            float r3 = (float) r3
            float r2 = r2 / r3
            r5.f24919w3 = r2
            r3 = 0
            float r2 = java.lang.Math.max(r3, r2)
            r5.f24919w3 = r2
            r3 = 1065353216(0x3f800000, float:1.0)
            float r2 = java.lang.Math.min(r3, r2)
            r5.f24919w3 = r2
            int r2 = r6.getActionMasked()
            r3 = 1
            if (r2 == 0) goto L_0x00c0
            if (r2 == r3) goto L_0x006b
            r4 = 2
            if (r2 == r4) goto L_0x0037
            r0 = 3
            if (r2 == r0) goto L_0x006b
            goto L_0x00e8
        L_0x0037:
            boolean r2 = r5.I
            if (r2 != 0) goto L_0x005a
            boolean r2 = r5.O(r6)
            if (r2 == 0) goto L_0x0050
            float r2 = r5.F
            float r0 = r0 - r2
            float r0 = java.lang.Math.abs(r0)
            int r2 = r5.f24909q
            float r2 = (float) r2
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L_0x0050
            return r1
        L_0x0050:
            android.view.ViewParent r0 = r5.getParent()
            r0.requestDisallowInterceptTouchEvent(r3)
            r5.b0()
        L_0x005a:
            boolean r0 = r5.d0()
            if (r0 != 0) goto L_0x0062
            goto L_0x00e8
        L_0x0062:
            r5.I = r3
            r5.p0()
            r5.r0()
            goto L_0x00bc
        L_0x006b:
            r5.I = r1
            android.view.MotionEvent r0 = r5.G
            if (r0 == 0) goto L_0x00ac
            int r0 = r0.getActionMasked()
            if (r0 != 0) goto L_0x00ac
            android.view.MotionEvent r0 = r5.G
            float r0 = r0.getX()
            float r1 = r6.getX()
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            int r1 = r5.f24909q
            float r1 = (float) r1
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L_0x00ac
            android.view.MotionEvent r0 = r5.G
            float r0 = r0.getY()
            float r1 = r6.getY()
            float r0 = r0 - r1
            float r0 = java.lang.Math.abs(r0)
            int r1 = r5.f24909q
            float r1 = (float) r1
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L_0x00ac
            boolean r0 = r5.d0()
            if (r0 == 0) goto L_0x00ac
            r5.b0()
        L_0x00ac:
            int r0 = r5.M
            r1 = -1
            if (r0 == r1) goto L_0x00bc
            r5.p0()
            r5.r0()
            r5.M = r1
            r5.c0()
        L_0x00bc:
            r5.invalidate()
            goto L_0x00e8
        L_0x00c0:
            r5.F = r0
            boolean r0 = r5.O(r6)
            if (r0 == 0) goto L_0x00c9
            goto L_0x00e8
        L_0x00c9:
            android.view.ViewParent r0 = r5.getParent()
            r0.requestDisallowInterceptTouchEvent(r3)
            boolean r0 = r5.d0()
            if (r0 != 0) goto L_0x00d7
            goto L_0x00e8
        L_0x00d7:
            r5.requestFocus()
            r5.I = r3
            r5.p0()
            r5.r0()
            r5.invalidate()
            r5.b0()
        L_0x00e8:
            boolean r0 = r5.I
            r5.setPressed(r0)
            android.view.MotionEvent r6 = android.view.MotionEvent.obtain(r6)
            r5.G = r6
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.slider.BaseSlider.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* access modifiers changed from: protected */
    public void onVisibilityChanged(@NonNull View view, int i10) {
        i0 k10;
        super.onVisibilityChanged(view, i10);
        if (i10 != 0 && (k10 = j0.k(this)) != null) {
            for (com.google.android.material.tooltip.a b10 : this.f24903k) {
                k10.b(b10);
            }
        }
    }

    public void p() {
        this.f24905m.clear();
    }

    /* access modifiers changed from: package-private */
    public void q0(int i10, Rect rect) {
        int Z = this.B + ((int) (Z(getValues().get(i10).floatValue()) * ((float) this.f24915v1)));
        int n10 = n();
        int i11 = this.C;
        int i12 = this.f24917w;
        if (i11 <= i12) {
            i11 = i12;
        }
        int i13 = i11 / 2;
        rect.set(Z - i13, n10 - i13, Z + i13, n10 + i13);
    }

    /* access modifiers changed from: protected */
    public void setActiveThumbIndex(int i10) {
        this.M = i10;
    }

    /* access modifiers changed from: package-private */
    public void setCustomThumbDrawable(@DrawableRes int i10) {
        setCustomThumbDrawable(getResources().getDrawable(i10));
    }

    /* access modifiers changed from: package-private */
    public void setCustomThumbDrawable(@NonNull Drawable drawable) {
        this.O2 = J(drawable);
        this.V2.clear();
        postInvalidate();
    }

    /* access modifiers changed from: package-private */
    public void setCustomThumbDrawablesForValues(@NonNull @DrawableRes int... iArr) {
        Drawable[] drawableArr = new Drawable[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            drawableArr[i10] = getResources().getDrawable(iArr[i10]);
        }
        setCustomThumbDrawablesForValues(drawableArr);
    }

    /* access modifiers changed from: package-private */
    public void setCustomThumbDrawablesForValues(@NonNull Drawable... drawableArr) {
        this.O2 = null;
        this.V2 = new ArrayList();
        for (Drawable J2 : drawableArr) {
            this.V2.add(J(J2));
        }
        postInvalidate();
    }

    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        setLayerType(z10 ? 0 : 2, (Paint) null);
    }

    public void setFocusedThumbIndex(int i10) {
        if (i10 < 0 || i10 >= this.L.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.P = i10;
        this.f24897g.t0(i10);
        postInvalidate();
    }

    public void setHaloRadius(@Dimension @IntRange(from = 0) int i10) {
        if (i10 != this.D) {
            this.D = i10;
            Drawable background = getBackground();
            if (l0() || !(background instanceof RippleDrawable)) {
                postInvalidate();
            } else {
                y2.a.i((RippleDrawable) background, this.D);
            }
        }
    }

    public void setHaloRadiusResource(@DimenRes int i10) {
        setHaloRadius(getResources().getDimensionPixelSize(i10));
    }

    public void setHaloTintList(@NonNull ColorStateList colorStateList) {
        if (!colorStateList.equals(this.f24892b2)) {
            this.f24892b2 = colorStateList;
            Drawable background = getBackground();
            if (l0() || !(background instanceof RippleDrawable)) {
                this.f24894d.setColor(H(colorStateList));
                this.f24894d.setAlpha(63);
                invalidate();
                return;
            }
            ((RippleDrawable) background).setColor(colorStateList);
        }
    }

    public void setLabelBehavior(int i10) {
        if (this.f24926z != i10) {
            this.f24926z = i10;
            requestLayout();
        }
    }

    public void setLabelFormatter(@Nullable d dVar) {
        this.H = dVar;
    }

    /* access modifiers changed from: protected */
    public void setSeparationUnit(int i10) {
        this.E3 = i10;
        this.V1 = true;
        postInvalidate();
    }

    public void setStepSize(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException(String.format(M5, new Object[]{Float.valueOf(f10), Float.valueOf(this.J), Float.valueOf(this.K)}));
        } else if (this.Q != f10) {
            this.Q = f10;
            this.V1 = true;
            postInvalidate();
        }
    }

    public void setThumbElevation(float f10) {
        this.f24925y2.n0(f10);
    }

    public void setThumbElevationResource(@DimenRes int i10) {
        setThumbElevation(getResources().getDimension(i10));
    }

    public void setThumbRadius(@Dimension @IntRange(from = 0) int i10) {
        if (i10 != this.C) {
            this.C = i10;
            this.f24925y2.setShapeAppearanceModel(n.a().q(0, (float) this.C).m());
            MaterialShapeDrawable materialShapeDrawable = this.f24925y2;
            int i11 = this.C;
            materialShapeDrawable.setBounds(0, 0, i11 * 2, i11 * 2);
            Drawable drawable = this.O2;
            if (drawable != null) {
                i(drawable);
            }
            for (Drawable i12 : this.V2) {
                i(i12);
            }
            t0();
        }
    }

    public void setThumbRadiusResource(@DimenRes int i10) {
        setThumbRadius(getResources().getDimensionPixelSize(i10));
    }

    public void setThumbStrokeColor(@Nullable ColorStateList colorStateList) {
        this.f24925y2.F0(colorStateList);
        postInvalidate();
    }

    public void setThumbStrokeColorResource(@ColorRes int i10) {
        if (i10 != 0) {
            setThumbStrokeColor(e.a.a(getContext(), i10));
        }
    }

    public void setThumbStrokeWidth(float f10) {
        this.f24925y2.I0(f10);
        postInvalidate();
    }

    public void setThumbStrokeWidthResource(@DimenRes int i10) {
        if (i10 != 0) {
            setThumbStrokeWidth(getResources().getDimension(i10));
        }
    }

    public void setThumbTintList(@NonNull ColorStateList colorStateList) {
        if (!colorStateList.equals(this.f24925y2.y())) {
            this.f24925y2.o0(colorStateList);
            invalidate();
        }
    }

    public void setTickActiveRadius(@Dimension @IntRange(from = 0) int i10) {
        if (this.f24891b1 != i10) {
            this.f24891b1 = i10;
            this.f24896f.setStrokeWidth((float) (i10 * 2));
            t0();
        }
    }

    public void setTickActiveTintList(@NonNull ColorStateList colorStateList) {
        if (!colorStateList.equals(this.f24901i2)) {
            this.f24901i2 = colorStateList;
            this.f24896f.setColor(H(colorStateList));
            invalidate();
        }
    }

    public void setTickInactiveRadius(@Dimension @IntRange(from = 0) int i10) {
        if (this.f24900i1 != i10) {
            this.f24900i1 = i10;
            this.f24895e.setStrokeWidth((float) (i10 * 2));
            t0();
        }
    }

    public void setTickInactiveTintList(@NonNull ColorStateList colorStateList) {
        if (!colorStateList.equals(this.f24916v2)) {
            this.f24916v2 = colorStateList;
            this.f24895e.setColor(H(colorStateList));
            invalidate();
        }
    }

    public void setTickTintList(@NonNull ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisible(boolean z10) {
        if (this.W != z10) {
            this.W = z10;
            postInvalidate();
        }
    }

    public void setTrackActiveTintList(@NonNull ColorStateList colorStateList) {
        if (!colorStateList.equals(this.f24918w2)) {
            this.f24918w2 = colorStateList;
            this.f24890b.setColor(H(colorStateList));
            invalidate();
        }
    }

    public void setTrackHeight(@Dimension @IntRange(from = 0) int i10) {
        if (this.A != i10) {
            this.A = i10;
            K();
            t0();
        }
    }

    public void setTrackInactiveTintList(@NonNull ColorStateList colorStateList) {
        if (!colorStateList.equals(this.f24922x2)) {
            this.f24922x2 = colorStateList;
            this.f24889a.setColor(H(colorStateList));
            invalidate();
        }
    }

    public void setTrackTintList(@NonNull ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValueFrom(float f10) {
        this.J = f10;
        this.V1 = true;
        postInvalidate();
    }

    public void setValueTo(float f10) {
        this.K = f10;
        this.V1 = true;
        postInvalidate();
    }

    /* access modifiers changed from: package-private */
    public void setValues(@NonNull List<Float> list) {
        setValuesInternal(new ArrayList(list));
    }

    /* access modifiers changed from: package-private */
    public void setValues(@NonNull Float... fArr) {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, fArr);
        setValuesInternal(arrayList);
    }
}
