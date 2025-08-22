package com.tplink.apps.feature.parentalcontrols.athome.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.text.SpannableStringBuilder;
import android.text.format.DateFormat;
import android.text.style.AbsoluteSizeSpan;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.SeekBar;
import androidx.annotation.DrawableRes;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.design.c;
import com.tplink.apps.extensions.talkback.c;
import com.tplink.apps.extensions.talkback.e;
import com.tplink.apps.extensions.talkback.f;
import com.tplink.apps.feature.parentalcontrols.athome.c;
import com.tplink.design.util.accessibility.g;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import com.tplink.libtputility.platform.PlatformUtils;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import pb.b;

public class CirqueTimePickerClockView extends View {

    /* renamed from: w2  reason: collision with root package name */
    private static final int f37490w2 = 5;

    /* renamed from: x2  reason: collision with root package name */
    private static final int f37491x2 = 15;
    protected Bitmap A;
    protected Bitmap B;
    protected Bitmap C;
    protected Bitmap D;
    private int E;
    private int F;
    private String G;
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private a M;
    private boolean P;
    private boolean Q;
    private int S;
    private final List<f> V1;
    private int W;

    /* renamed from: a  reason: collision with root package name */
    private Context f37492a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f37493b;

    /* renamed from: b1  reason: collision with root package name */
    private int f37494b1;

    /* renamed from: b2  reason: collision with root package name */
    private int f37495b2;

    /* renamed from: c  reason: collision with root package name */
    private Paint f37496c;

    /* renamed from: d  reason: collision with root package name */
    private Paint f37497d;

    /* renamed from: e  reason: collision with root package name */
    private Paint f37498e;

    /* renamed from: f  reason: collision with root package name */
    private Paint f37499f;

    /* renamed from: g  reason: collision with root package name */
    private Paint f37500g;

    /* renamed from: h  reason: collision with root package name */
    private Paint f37501h;

    /* renamed from: i  reason: collision with root package name */
    private Paint f37502i;

    /* renamed from: i1  reason: collision with root package name */
    private int f37503i1;

    /* renamed from: i2  reason: collision with root package name */
    private int[] f37504i2;

    /* renamed from: j  reason: collision with root package name */
    private Paint f37505j;

    /* renamed from: k  reason: collision with root package name */
    private int f37506k;

    /* renamed from: l  reason: collision with root package name */
    private int f37507l;

    /* renamed from: m  reason: collision with root package name */
    private int f37508m;

    /* renamed from: n  reason: collision with root package name */
    private float f37509n;

    /* renamed from: o  reason: collision with root package name */
    private float f37510o;

    /* renamed from: p  reason: collision with root package name */
    private RectF f37511p;

    /* renamed from: q  reason: collision with root package name */
    private int f37512q;

    /* renamed from: r  reason: collision with root package name */
    private int f37513r;

    /* renamed from: s  reason: collision with root package name */
    private int f37514s;

    /* renamed from: t  reason: collision with root package name */
    private int f37515t;

    /* renamed from: u  reason: collision with root package name */
    private int f37516u;

    /* renamed from: v  reason: collision with root package name */
    private int f37517v;

    /* renamed from: v1  reason: collision with root package name */
    private int f37518v1;

    /* renamed from: v2  reason: collision with root package name */
    private int[] f37519v2;

    /* renamed from: w  reason: collision with root package name */
    private int f37520w;

    /* renamed from: x  reason: collision with root package name */
    private int f37521x;

    /* renamed from: x1  reason: collision with root package name */
    private int f37522x1;

    /* renamed from: y  reason: collision with root package name */
    private int f37523y;

    /* renamed from: y1  reason: collision with root package name */
    protected c f37524y1;

    /* renamed from: z  reason: collision with root package name */
    protected int f37525z;

    public interface a {
        void a(int i10, int i11);
    }

    public CirqueTimePickerClockView(Context context) {
        this(context, (AttributeSet) null);
    }

    public CirqueTimePickerClockView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CirqueTimePickerClockView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f37493b = true;
        this.f37509n = 0.0f;
        this.f37510o = 0.0f;
        this.E = 0;
        this.F = 0;
        this.H = true;
        this.I = true;
        this.P = true;
        this.Q = true;
        this.f37518v1 = 0;
        this.f37522x1 = 300;
        this.f37524y1 = null;
        this.V1 = new ArrayList();
        this.f37495b2 = 5;
        this.f37504i2 = new int[]{Color.parseColor("#34C6EB"), Color.parseColor("#4ACBD6")};
        this.f37519v2 = new int[]{Color.parseColor("#D4D4D4"), Color.parseColor("#E0E0E0")};
        setLayerType(1, (Paint) null);
        this.f37492a = context;
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, c.j.CirqueTimePickerClockView, i10, 0);
        this.J = obtainStyledAttributes.getBoolean(c.j.CirqueTimePickerClockView_isAnim, true);
        int i11 = c.j.CirqueTimePickerClockView_startPointDrawable;
        int i12 = c.g.ic_sunrise_circle_secondary;
        this.f37517v = obtainStyledAttributes.getResourceId(i11, i12);
        int i13 = c.j.CirqueTimePickerClockView_endPointDrawable;
        int i14 = c.g.ic_moon_circle_secondary;
        this.f37520w = obtainStyledAttributes.getResourceId(i13, i14);
        this.f37521x = obtainStyledAttributes.getResourceId(c.j.CirqueTimePickerClockView_startPointDrawableDisable, i12);
        this.f37523y = obtainStyledAttributes.getResourceId(c.j.CirqueTimePickerClockView_endPointDrawableDisable, i14);
        this.f37525z = obtainStyledAttributes.getDimensionPixelSize(c.j.CirqueTimePickerClockView_dragPointSize, m(30.0f));
        this.S = obtainStyledAttributes.getInt(c.j.CirqueTimePickerClockView_startTime, this.f37518v1);
        this.W = obtainStyledAttributes.getInt(c.j.CirqueTimePickerClockView_endTime, this.f37522x1);
        this.f37513r = obtainStyledAttributes.getColor(c.j.CirqueTimePickerClockView_android_textColor, -16777216);
        int[] iArr = this.f37504i2;
        int i15 = c.j.CirqueTimePickerClockView_arcStartColor;
        iArr[0] = obtainStyledAttributes.getColor(i15, ContextCompat.getColor(getContext(), c.b.family_care_bedtime_arc_start_color));
        this.f37504i2[1] = obtainStyledAttributes.getColor(i15, ContextCompat.getColor(getContext(), c.b.family_care_bedtime_arc_end_color));
        this.f37515t = obtainStyledAttributes.getColor(c.j.CirqueTimePickerClockView_degreeTextColor, ContextCompat.getColor(getContext(), b.e.tpds_color_text_color_primary));
        obtainStyledAttributes.recycle();
        E();
        D();
        setTime(this.S, this.W, PlatformUtils.h(this.f37492a));
    }

    private String A(String str) {
        Context context;
        int i10;
        StringBuilder sb2;
        if (str.equals(TerminalMeta.ANDROID)) {
            sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            context = getContext();
            i10 = c.k.speedtest_unit_hour;
        } else {
            sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            context = getContext();
            i10 = c.k.common_hours;
        }
        sb2.append(context.getString(i10));
        return sb2.toString();
    }

    private String B(String str) {
        Context context;
        int i10;
        StringBuilder sb2;
        if (str.equals(TerminalMeta.ANDROID)) {
            sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            context = getContext();
            i10 = c.k.common_minute;
        } else {
            sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            context = getContext();
            i10 = c.k.common_minutes;
        }
        sb2.append(context.getString(i10));
        return sb2.toString();
    }

    private void C() {
        this.S = ((int) (((double) h(this.f37509n - 90.0f)) / 1.25d)) * 5;
        int h10 = ((int) (((double) h(this.f37510o - 90.0f)) / 1.25d)) * 5;
        this.W = h10;
        a aVar = this.M;
        if (aVar != null) {
            aVar.a(this.S, h10);
        }
    }

    private void D() {
        setLayerType(1, (Paint) null);
        Paint paint = new Paint();
        this.f37505j = paint;
        paint.setColor(this.f37515t);
        this.f37505j.setTextSize((float) m(10.0f));
        this.f37505j.setTextAlign(Paint.Align.CENTER);
        Paint paint2 = new Paint();
        this.f37498e = paint2;
        paint2.setColor(this.f37516u);
        this.f37498e.setAntiAlias(true);
        Paint paint3 = new Paint();
        this.f37496c = paint3;
        paint3.setColor(0);
        this.f37496c.setAntiAlias(true);
        Paint paint4 = new Paint();
        this.f37497d = paint4;
        paint4.setColor(-7829368);
        Paint paint5 = new Paint();
        this.f37499f = paint5;
        paint5.setStrokeWidth((float) this.f37512q);
        this.f37499f.setStrokeCap(Paint.Cap.ROUND);
        this.f37499f.setColor(this.f37516u);
        this.f37499f.setStyle(Paint.Style.STROKE);
        this.f37499f.setAntiAlias(true);
        Paint paint6 = new Paint();
        this.f37500g = paint6;
        paint6.setStrokeWidth((float) this.f37512q);
        this.f37500g.setStrokeCap(Paint.Cap.ROUND);
        this.f37500g.setStyle(Paint.Style.STROKE);
        this.f37500g.setDither(true);
        this.f37500g.setAntiAlias(true);
        Paint paint7 = new Paint();
        this.f37501h = paint7;
        paint7.setColor(this.f37513r);
        this.f37501h.setAntiAlias(true);
        this.f37501h.setTextSize((float) m(30.0f));
        Paint paint8 = new Paint();
        this.f37502i = paint8;
        paint8.setDither(true);
        this.f37502i.setFilterBitmap(true);
        this.f37502i.setAntiAlias(true);
        setStartPointBitmap(this.f37517v);
        setEndPointBitmap(this.f37520w);
        setStartPointDisableBitmap(this.f37521x);
        setEndPointDisableBitmap(this.f37523y);
        this.E = this.A.getWidth();
        this.F = this.A.getHeight();
        this.f37511p = new RectF();
    }

    private void E() {
        this.f37512q = m(40.0f);
        this.f37514s = Color.parseColor("#D4D4D4");
        this.f37516u = Color.parseColor("#D8D8D8");
    }

    private boolean F(float f10) {
        return f10 >= 90.0f && f10 < 270.0f;
    }

    private boolean G(float f10, float f11) {
        if (F(f10)) {
            if (F(f11)) {
                return false;
            }
            float f12 = f11;
            f11 = f10;
            f10 = f12;
        } else if (!F(f11)) {
            return false;
        }
        if (f10 >= 270.0f) {
            f10 -= 360.0f;
        }
        return f11 - f10 <= 180.0f;
    }

    private boolean H(float f10, float f11) {
        double x10 = x(f10, f11);
        return x10 >= 0.0d && x10 <= 60.0d;
    }

    private boolean I(float f10, float f11) {
        double y10 = y(f10, f11);
        return y10 >= 0.0d && y10 <= 60.0d;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void J(int i10) {
        View rootView;
        int i11;
        if (i10 == 0) {
            this.W += this.f37495b2;
            if (g.q(this.f37492a)) {
                rootView = getRootView();
                i11 = this.W;
            }
            setTime(this.S, this.W, this.f37493b);
        } else if (i10 == 1) {
            this.S += this.f37495b2;
            if (g.q(this.f37492a)) {
                rootView = getRootView();
                i11 = this.S;
            }
            setTime(this.S, this.W, this.f37493b);
        } else {
            return;
        }
        rootView.announceForAccessibility(u(i11));
        setTime(this.S, this.W, this.f37493b);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void K(int i10) {
        View rootView;
        int i11;
        if (i10 == 0) {
            this.W -= this.f37495b2;
            if (g.q(this.f37492a)) {
                rootView = getRootView();
                i11 = this.W;
            }
            setTime(this.S, this.W, this.f37493b);
        } else if (i10 == 1) {
            this.S -= this.f37495b2;
            if (g.q(this.f37492a)) {
                rootView = getRootView();
                i11 = this.S;
            }
            setTime(this.S, this.W, this.f37493b);
        } else {
            return;
        }
        rootView.announceForAccessibility(u(i11));
        setTime(this.S, this.W, this.f37493b);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void L() {
        this.f37495b2 = 5;
        String t10 = g.t(new String[]{String.valueOf(5), this.f37492a.getString(c.k.common_minutes)}, Boolean.TRUE);
        getRootView().announceForAccessibility(this.f37492a.getString(c.h.mp_hs_parent_control_cirque_time_current_step, new Object[]{t10}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void M() {
        this.f37495b2 = 15;
        String t10 = g.t(new String[]{String.valueOf(15), this.f37492a.getString(c.k.common_minutes)}, Boolean.TRUE);
        getRootView().announceForAccessibility(this.f37492a.getString(c.h.mp_hs_parent_control_cirque_time_current_step, new Object[]{t10}));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void N(ValueAnimator valueAnimator) {
        this.f37509n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        postInvalidate();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void O(ValueAnimator valueAnimator) {
        this.f37510o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        postInvalidate();
    }

    private int P(int i10) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == 1073741824) {
            return size;
        }
        int m10 = m(200.0f);
        return mode == Integer.MIN_VALUE ? Math.min(m10, size) : m10;
    }

    private int Q(float f10) {
        return (int) ((f10 / this.f37492a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void R(float f10, float f11) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{0.0f, f10});
        ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat.setDuration(1000);
        ofFloat.addUpdateListener(new a(this));
        ofFloat.start();
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(new float[]{0.0f, f11});
        ofFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        ofFloat2.setDuration(1000);
        ofFloat2.addUpdateListener(new b(this));
        ofFloat2.start();
    }

    private void S(float f10, float f11, boolean z10) {
        float f12 = f10 - ((float) this.f37507l);
        float f13 = f11 - ((float) this.f37508m);
        int i10 = (f12 > 0.0f ? 1 : (f12 == 0.0f ? 0 : -1));
        float degrees = (i10 < 0 || f13 > 0.0f) ? 0.0f : ((float) ((int) Math.toDegrees(Math.atan((double) (f12 / (f13 * -1.0f)))))) + 90.0f;
        int i11 = (f12 > 0.0f ? 1 : (f12 == 0.0f ? 0 : -1));
        if (i11 < 0 && f13 <= 0.0f) {
            degrees = (float) ((int) Math.toDegrees(Math.atan((double) ((f13 * -1.0f) / (f12 * -1.0f)))));
        }
        if (i11 <= 0 && f13 >= 0.0f) {
            degrees = 270.0f + ((float) ((int) Math.toDegrees(Math.atan((double) ((-1.0f * f12) / f13)))));
        }
        if (i10 >= 0 && f13 >= 0.0f) {
            degrees = ((float) ((int) Math.toDegrees(Math.atan((double) (f13 / f12))))) + 180.0f;
        }
        boolean z11 = true;
        if (z10) {
            if (G(this.f37509n, degrees) == this.P) {
                z11 = false;
            }
            this.P = z11;
            this.f37509n = degrees;
            return;
        }
        if (G(this.f37510o, degrees) == this.Q) {
            z11 = false;
        }
        this.Q = z11;
        this.f37510o = degrees;
    }

    private void g(Rect rect, int i10, String str) {
        f fVar = new f(i10, rect, String.format("%s, %s", new Object[]{str, getContext().getString(c.h.talkback_double_tap_drag_tip)}));
        fVar.o(SeekBar.class.getName());
        fVar.a(4096, "Scroll Up", new c(this, i10));
        fVar.a(8192, "Scroll Down", new d(this, i10));
        int i11 = c.h.mp_hs_parent_control_cirque_time_step5;
        fVar.a(i11, this.f37492a.getString(i11), new e(this));
        int i12 = c.h.mp_hs_parent_control_cirque_time_step15;
        fVar.a(i12, this.f37492a.getString(i12), new f(this));
        if (!e.b(this.V1, fVar)) {
            Iterator<f> it2 = this.V1.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                f next = it2.next();
                if (next.i() == i10) {
                    this.V1.remove(next);
                    break;
                }
            }
            this.V1.add(fVar);
        }
    }

    private float h(float f10) {
        while (f10 < 0.0f) {
            f10 += 360.0f;
        }
        while (f10 >= 360.0f) {
            f10 -= 360.0f;
        }
        return f10;
    }

    private void i() {
        View rootView;
        int i10;
        if (this.f37524y1.T() == 0 && e.c(getContext())) {
            rootView = getRootView();
            i10 = this.W;
        } else if (this.f37524y1.T() == 1 && e.c(getContext())) {
            rootView = getRootView();
            i10 = this.S;
        } else {
            return;
        }
        rootView.announceForAccessibility(u(i10));
    }

    private PointF j(float f10, float f11, float f12, float f13) {
        double d10;
        double d11;
        float f14 = (float) ((((double) f13) * 3.141592653589793d) / 180.0d);
        if (f13 < 90.0f) {
            d11 = (double) f14;
            f10 += ((float) Math.cos(d11)) * f12;
        } else {
            int i10 = (f13 > 90.0f ? 1 : (f13 == 90.0f ? 0 : -1));
            if (i10 == 0) {
                f11 += f12;
            } else if (i10 <= 0 || f13 >= 180.0f) {
                int i11 = (f13 > 180.0f ? 1 : (f13 == 180.0f ? 0 : -1));
                if (i11 == 0) {
                    f10 -= f12;
                } else {
                    if (i11 > 0 && f13 < 270.0f) {
                        d10 = (double) ((float) ((((double) (f13 - 180.0f)) * 3.141592653589793d) / 180.0d));
                        r8 = f10 - (((float) Math.cos(d10)) * f12);
                    } else if (f13 == 270.0f) {
                        f11 -= f12;
                    } else {
                        d10 = (double) ((float) ((((double) (360.0f - f13)) * 3.141592653589793d) / 180.0d));
                        r8 = f10 + (((float) Math.cos(d10)) * f12);
                    }
                    f11 -= ((float) Math.sin(d10)) * f12;
                }
            } else {
                d11 = (double) ((float) ((((double) (180.0f - f13)) * 3.141592653589793d) / 180.0d));
                f10 -= ((float) Math.cos(d11)) * f12;
            }
            return new PointF(f10, f11);
        }
        f11 += ((float) Math.sin(d11)) * f12;
        return new PointF(f10, f11);
    }

    private PointF k(float f10, float f11, float f12, float f13, float f14) {
        return j(f10, f11, f12, (f14 + f13) % 360.0f);
    }

    private int m(float f10) {
        return (int) ((f10 * this.f37492a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void n(Canvas canvas) {
        canvas.drawCircle((float) this.f37507l, (float) (getHeight() / 2), (float) this.f37506k, this.f37496c);
    }

    private void o(Canvas canvas) {
        float h10 = h(this.f37509n + 180.0f);
        float h11 = h(this.f37510o - this.f37509n);
        SweepGradient sweepGradient = new SweepGradient((float) this.f37507l, (float) this.f37508m, (!this.H || !this.I) ? this.f37519v2 : this.f37504i2, new float[]{0.0f, (20.0f + h11) / 360.0f});
        Matrix matrix = new Matrix();
        matrix.setRotate(h(h10 - 10.0f), (float) this.f37507l, (float) this.f37508m);
        sweepGradient.setLocalMatrix(matrix);
        this.f37500g.setShader(sweepGradient);
        canvas.drawArc(this.f37511p, h10, h11, false, this.f37500g);
    }

    private void p(Canvas canvas) {
        canvas.drawArc(this.f37511p, 0.0f, 360.0f, false, this.f37499f);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0088, code lost:
        if (r1 != false) goto L_0x010a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x00bf, code lost:
        r3 = java.lang.Integer.toString(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00c6, code lost:
        r3 = java.lang.Integer.toString(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0105, code lost:
        if (r1 != false) goto L_0x010a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0108, code lost:
        r5 = r5 + (r0 / 2.0f);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x010a, code lost:
        r0 = r16;
        r1 = r17;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0111, code lost:
        r3 = java.lang.Integer.toString(r13);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0115, code lost:
        r0 = r16;
        r1 = r17;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x011c, code lost:
        r12 = java.lang.Integer.toString(r2);
        r0 = r16;
        r1 = r17;
        r2 = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0125, code lost:
        r3 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0126, code lost:
        r0.r(r1, r2, r3, r4, r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x014b, code lost:
        r0 = r6.f37507l;
        r17.drawLine((float) r0, r10, (float) r0, r11, r6.f37498e);
        r7.rotate(7.5f, (float) r6.f37507l, (float) r6.f37508m);
        r9 = r9 + 1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void q(android.graphics.Canvas r17) {
        /*
            r16 = this;
            r6 = r16
            r7 = r17
            r8 = 0
            r9 = r8
        L_0x0006:
            r0 = 48
            if (r9 >= r0) goto L_0x0167
            int r0 = r9 % 4
            if (r0 != 0) goto L_0x0018
            android.graphics.Paint r0 = r6.f37498e
            r1 = 1086324736(0x40c00000, float:6.0)
            r0.setStrokeWidth(r1)
            r0 = 1103626240(0x41c80000, float:25.0)
            goto L_0x0021
        L_0x0018:
            android.graphics.Paint r0 = r6.f37498e
            r1 = 1077936128(0x40400000, float:3.0)
            r0.setStrokeWidth(r1)
            r0 = 1097859072(0x41700000, float:15.0)
        L_0x0021:
            int r1 = r6.f37508m
            int r2 = r6.f37506k
            int r1 = r1 - r2
            float r1 = (float) r1
            int r2 = r6.f37512q
            float r2 = (float) r2
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            float r10 = r1 + r2
            float r11 = r10 + r0
            r0 = 1102577664(0x41b80000, float:23.0)
            float r4 = r11 + r0
            r0 = 1108082688(0x420c0000, float:35.0)
            float r5 = r11 + r0
            r0 = 10
            r1 = 8
            r2 = 2
            r12 = 12
            r13 = 4
            r14 = 6
            r15 = 1
            switch(r9) {
                case 0: goto L_0x012a;
                case 4: goto L_0x011a;
                case 8: goto L_0x010f;
                case 12: goto L_0x00cb;
                case 16: goto L_0x00c4;
                case 20: goto L_0x00bd;
                case 24: goto L_0x00a0;
                case 28: goto L_0x0096;
                case 32: goto L_0x008c;
                case 36: goto L_0x005c;
                case 40: goto L_0x0052;
                case 44: goto L_0x0048;
                default: goto L_0x0046;
            }
        L_0x0046:
            goto L_0x014b
        L_0x0048:
            r2 = 1106247680(0x41f00000, float:30.0)
            boolean r1 = r6.f37493b
            if (r1 == 0) goto L_0x00bf
            r0 = 22
            goto L_0x00bf
        L_0x0052:
            r2 = 1114636288(0x42700000, float:60.0)
            boolean r0 = r6.f37493b
            if (r0 == 0) goto L_0x00c6
            r1 = 20
            goto L_0x00c6
        L_0x005c:
            boolean r0 = r6.f37493b
            if (r0 == 0) goto L_0x0067
            r0 = 18
            java.lang.String r0 = java.lang.Integer.toString(r0)
            goto L_0x0077
        L_0x0067:
            android.content.Context r0 = r6.f37492a
            int r1 = com.tplink.apps.design.c.k.family_care_time_limit_pm
            java.lang.Object[] r2 = new java.lang.Object[r15]
            java.lang.String r12 = java.lang.Integer.toString(r14)
            r2[r8] = r12
            java.lang.String r0 = r0.getString(r1, r2)
        L_0x0077:
            r12 = r0
            android.graphics.Paint r0 = r6.f37505j
            float r0 = r0.measureText(r12)
            r2 = 1119092736(0x42b40000, float:90.0)
            boolean r1 = r6.f37493b
            if (r1 == 0) goto L_0x0085
            goto L_0x0088
        L_0x0085:
            float r13 = r0 / r3
            float r4 = r4 + r13
        L_0x0088:
            if (r1 == 0) goto L_0x0108
            goto L_0x010a
        L_0x008c:
            r2 = 1123024896(0x42f00000, float:120.0)
            boolean r0 = r6.f37493b
            if (r0 == 0) goto L_0x0111
            r13 = 16
            goto L_0x0111
        L_0x0096:
            r3 = 1125515264(0x43160000, float:150.0)
            boolean r0 = r6.f37493b
            if (r0 == 0) goto L_0x011c
            r2 = 14
            goto L_0x011c
        L_0x00a0:
            boolean r0 = r6.f37493b
            if (r0 == 0) goto L_0x00a9
            java.lang.String r0 = java.lang.Integer.toString(r12)
            goto L_0x00b9
        L_0x00a9:
            android.content.Context r0 = r6.f37492a
            int r1 = com.tplink.apps.design.c.k.family_care_time_limit_pm
            java.lang.Object[] r2 = new java.lang.Object[r15]
            java.lang.String r3 = java.lang.Integer.toString(r12)
            r2[r8] = r3
            java.lang.String r0 = r0.getString(r1, r2)
        L_0x00b9:
            r3 = r0
            r2 = -1020002304(0xffffffffc3340000, float:-180.0)
            goto L_0x0115
        L_0x00bd:
            r2 = -1021968384(0xffffffffc3160000, float:-150.0)
        L_0x00bf:
            java.lang.String r3 = java.lang.Integer.toString(r0)
            goto L_0x0115
        L_0x00c4:
            r2 = -1024458752(0xffffffffc2f00000, float:-120.0)
        L_0x00c6:
            java.lang.String r3 = java.lang.Integer.toString(r1)
            goto L_0x0115
        L_0x00cb:
            boolean r0 = r6.f37493b
            if (r0 == 0) goto L_0x00d4
            java.lang.String r0 = java.lang.Integer.toString(r14)
            goto L_0x00e4
        L_0x00d4:
            android.content.Context r0 = r6.f37492a
            int r1 = com.tplink.apps.design.c.k.family_care_time_limit_am
            java.lang.Object[] r2 = new java.lang.Object[r15]
            java.lang.String r12 = java.lang.Integer.toString(r14)
            r2[r8] = r12
            java.lang.String r0 = r0.getString(r1, r2)
        L_0x00e4:
            r12 = r0
            android.graphics.Paint r0 = r6.f37505j
            android.content.Context r1 = r6.f37492a
            int r2 = com.tplink.apps.design.c.k.family_care_time_limit_am
            java.lang.Object[] r13 = new java.lang.Object[r15]
            java.lang.String r14 = java.lang.Integer.toString(r14)
            r13[r8] = r14
            java.lang.String r1 = r1.getString(r2, r13)
            float r0 = r0.measureText(r1)
            r2 = -1028390912(0xffffffffc2b40000, float:-90.0)
            boolean r1 = r6.f37493b
            if (r1 == 0) goto L_0x0102
            goto L_0x0105
        L_0x0102:
            float r13 = r0 / r3
            float r4 = r4 + r13
        L_0x0105:
            if (r1 == 0) goto L_0x0108
            goto L_0x010a
        L_0x0108:
            float r0 = r0 / r3
            float r5 = r5 + r0
        L_0x010a:
            r0 = r16
            r1 = r17
            goto L_0x0125
        L_0x010f:
            r2 = -1032847360(0xffffffffc2700000, float:-60.0)
        L_0x0111:
            java.lang.String r3 = java.lang.Integer.toString(r13)
        L_0x0115:
            r0 = r16
            r1 = r17
            goto L_0x0126
        L_0x011a:
            r3 = -1041235968(0xffffffffc1f00000, float:-30.0)
        L_0x011c:
            java.lang.String r12 = java.lang.Integer.toString(r2)
            r0 = r16
            r1 = r17
            r2 = r3
        L_0x0125:
            r3 = r12
        L_0x0126:
            r0.r(r1, r2, r3, r4, r5)
            goto L_0x014b
        L_0x012a:
            boolean r0 = r6.f37493b
            if (r0 == 0) goto L_0x0133
            java.lang.String r0 = java.lang.Integer.toString(r8)
            goto L_0x0143
        L_0x0133:
            android.content.Context r0 = r6.f37492a
            int r1 = com.tplink.apps.design.c.k.family_care_time_limit_am
            java.lang.Object[] r2 = new java.lang.Object[r15]
            java.lang.String r3 = java.lang.Integer.toString(r12)
            r2[r8] = r3
            java.lang.String r0 = r0.getString(r1, r2)
        L_0x0143:
            int r1 = r6.f37507l
            float r1 = (float) r1
            android.graphics.Paint r2 = r6.f37505j
            r7.drawText(r0, r1, r5, r2)
        L_0x014b:
            int r0 = r6.f37507l
            float r1 = (float) r0
            float r3 = (float) r0
            android.graphics.Paint r5 = r6.f37498e
            r0 = r17
            r2 = r10
            r4 = r11
            r0.drawLine(r1, r2, r3, r4, r5)
            int r0 = r6.f37507l
            float r0 = (float) r0
            int r1 = r6.f37508m
            float r1 = (float) r1
            r2 = 1089470464(0x40f00000, float:7.5)
            r7.rotate(r2, r0, r1)
            int r9 = r9 + 1
            goto L_0x0006
        L_0x0167:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.widget.CirqueTimePickerClockView.q(android.graphics.Canvas):void");
    }

    private void r(Canvas canvas, float f10, String str, float f11, float f12) {
        canvas.rotate(f10, (float) this.f37507l, f11);
        canvas.drawText(str, (float) this.f37507l, f12, this.f37505j);
        canvas.rotate(-f10, (float) this.f37507l, f11);
    }

    private void s(Canvas canvas) {
        PointF k10 = k((float) this.f37507l, (float) this.f37508m, (float) this.f37506k, this.f37510o, 180.0f);
        int i10 = this.f37525z;
        int i11 = ((int) k10.x) - (i10 / 2);
        int i12 = ((int) k10.y) - (i10 / 2);
        Bitmap bitmap = this.H ? this.A : this.C;
        canvas.drawBitmap(bitmap, (float) i11, (float) i12, this.f37502i);
        PointF k11 = k((float) this.f37507l, (float) this.f37508m, (float) this.f37506k, this.f37509n, 180.0f);
        int i13 = this.f37525z;
        int i14 = ((int) k11.x) - (i13 / 2);
        int i15 = ((int) k11.y) - (i13 / 2);
        Bitmap bitmap2 = this.H ? this.B : this.D;
        canvas.drawBitmap(bitmap2, (float) i14, (float) i15, this.f37502i);
        this.V1.clear();
        Rect rect = new Rect(i11 - 20, i12 - 20, i11 + bitmap.getWidth() + 20, i12 + bitmap.getHeight() + 20);
        g(new Rect(i14 - 20, i15 - 20, i14 + bitmap2.getWidth() + 20, i15 + bitmap2.getHeight() + 20), 1, g.s(getContext().getString(c.h.family_care_go_to_bed), u(this.S).toString()));
        g(rect, 0, g.s(getContext().getString(c.h.family_care_get_up), u(this.W).toString()));
        this.f37524y1.A0(this.V1);
    }

    private void setEnableView(boolean z10) {
        this.I = z10;
        setEnabled(z10);
        this.f37501h.setColor(z10 ? this.f37513r : this.f37514s);
    }

    private void setEndPointBitmap(int i10) {
        if (i10 != 0) {
            this.B = w(i10);
        }
        Bitmap bitmap = this.B;
        int i11 = this.f37525z;
        this.B = l(bitmap, i11, i11);
    }

    private void setEndPointDisableBitmap(int i10) {
        if (i10 != 0) {
            this.D = w(i10);
        }
        Bitmap bitmap = this.D;
        int i11 = this.f37525z;
        this.D = l(bitmap, i11, i11);
    }

    private void setStartPointBitmap(int i10) {
        if (i10 != 0) {
            this.A = w(i10);
        }
        Bitmap bitmap = this.A;
        int i11 = this.f37525z;
        this.A = l(bitmap, i11, i11);
    }

    private void setStartPointDisableBitmap(int i10) {
        if (i10 != 0) {
            this.C = w(i10);
        }
        Bitmap bitmap = this.C;
        int i11 = this.f37525z;
        this.C = l(bitmap, i11, i11);
    }

    private void t(Canvas canvas) {
        String str;
        int i10 = this.W;
        int i11 = this.S;
        if (i10 <= i11) {
            i10 += 1440;
        }
        int i12 = i10 - i11;
        int i13 = i12 / 60;
        int i14 = i12 % 60;
        StringBuilder sb2 = new StringBuilder();
        String str2 = "";
        if (i13 > 0) {
            str = i13 + "h";
        } else {
            str = str2;
        }
        sb2.append(str);
        if (i14 > 0) {
            str2 = i14 + "m";
        }
        sb2.append(str2);
        this.G = sb2.toString();
        if (this.S == this.W) {
            this.G = "0m";
        }
        canvas.drawText(this.G, ((float) (getWidth() / 2)) - (this.f37501h.measureText(this.G) / 2.0f), (float) ((getHeight() / 2) + m(10.0f)), this.f37501h);
    }

    private SpannableStringBuilder u(int i10) {
        boolean h10 = PlatformUtils.h(getContext());
        String y10 = b7.b.y(i10);
        if (h10) {
            return new SpannableStringBuilder(b7.b.u(i10));
        }
        String v10 = v(i10);
        int indexOf = y10.indexOf(v10);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(y10);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(16, true), indexOf, v10.length() + indexOf, 33);
        return spannableStringBuilder;
    }

    private String v(int i10) {
        Calendar instance = Calendar.getInstance();
        instance.setTime(new Date());
        instance.set(11, i10 / 60);
        instance.set(12, i10 % 60);
        instance.set(13, 0);
        return new SimpleDateFormat(DateFormat.getBestDateTimePattern(Locale.getDefault(), "a"), Locale.getDefault()).format(instance.getTime());
    }

    private Bitmap w(@DrawableRes int i10) {
        return BitmapFactory.decodeResource(this.f37492a.getResources(), i10);
    }

    private double x(float f10, float f11) {
        return Math.hypot(((double) f10) - (((double) this.f37507l) - (((double) this.f37506k) * Math.cos(((double) (this.f37510o / 180.0f)) * 3.141592653589793d))), ((double) f11) - (((double) this.f37507l) - (((double) this.f37506k) * Math.sin(((double) (this.f37510o / 180.0f)) * 3.141592653589793d))));
    }

    private double y(float f10, float f11) {
        return Math.hypot(((double) f10) - (((double) this.f37507l) - (((double) this.f37506k) * Math.cos(((double) (this.f37509n / 180.0f)) * 3.141592653589793d))), ((double) f11) - (((double) this.f37507l) - (((double) this.f37506k) * Math.sin(((double) (this.f37509n / 180.0f)) * 3.141592653589793d))));
    }

    private String z(String str) {
        String[] split = str.split("[hm]");
        if (split.length == 2) {
            String trim = split[0].trim();
            String trim2 = split[1].trim();
            String A2 = A(trim);
            String B2 = B(trim2);
            return A2 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + B2;
        }
        String trim3 = split[0].trim();
        return str.contains("h") ? A(trim3) : B(trim3);
    }

    /* access modifiers changed from: protected */
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        com.tplink.apps.extensions.talkback.c cVar;
        if (!e.c(getContext()) || (cVar = this.f37524y1) == null || !cVar.R(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        return super.dispatchTouchEvent(motionEvent);
    }

    public boolean isAttachedToWindow() {
        return super.isAttachedToWindow();
    }

    /* access modifiers changed from: protected */
    public Bitmap l(Bitmap bitmap, int i10, int i11) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (this.E <= 0) {
            this.E = width;
        }
        if (this.F <= 0) {
            this.F = height;
        }
        Matrix matrix = new Matrix();
        matrix.postScale(((float) i10) / ((float) this.E), ((float) i11) / ((float) this.F));
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        q(canvas);
        n(canvas);
        p(canvas);
        o(canvas);
        t(canvas);
        s(canvas);
        setContentDescription(getContext().getString(c.h.mp_hs_parent_control_bedtime_duration_label) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + z(this.G));
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f37524y1 == null) {
            com.tplink.apps.extensions.talkback.c cVar = new com.tplink.apps.extensions.talkback.c(this);
            this.f37524y1 = cVar;
            ViewCompat.B1(this, cVar);
            ViewCompat.R1(this, 1);
        }
        setMeasuredDimension(P(i10), P(i11));
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f37507l = getMeasuredWidth() / 2;
        int measuredHeight = getMeasuredHeight() / 2;
        this.f37508m = measuredHeight;
        int min = Math.min(this.f37507l, measuredHeight) - Math.max((int) Math.ceil(((double) this.f37512q) / 2.0d), (int) Math.ceil(((double) this.f37525z) / 2.0d));
        this.f37506k = min;
        RectF rectF = this.f37511p;
        int i14 = this.f37507l;
        int i15 = this.f37508m;
        rectF.set((float) (i14 - min), (float) (i15 - min), (float) (i14 + min), (float) (i15 + min));
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0035  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            boolean r0 = r5.H
            r1 = 1
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            float r0 = r6.getX()
            float r2 = r6.getY()
            int r3 = r6.getAction()
            r4 = 0
            if (r3 == 0) goto L_0x009e
            if (r3 == r1) goto L_0x003b
            r6 = 2
            if (r3 == r6) goto L_0x001c
            goto L_0x00b6
        L_0x001c:
            boolean r6 = r5.K
            if (r6 == 0) goto L_0x0027
            r5.S(r0, r2, r1)
        L_0x0023:
            r5.C()
            goto L_0x002f
        L_0x0027:
            boolean r6 = r5.L
            if (r6 == 0) goto L_0x002f
            r5.S(r0, r2, r4)
            goto L_0x0023
        L_0x002f:
            int r6 = r5.S
            int r0 = r5.W
            if (r6 == r0) goto L_0x0036
            r4 = r1
        L_0x0036:
            r5.setEnableView(r4)
            goto L_0x00b6
        L_0x003b:
            com.tplink.apps.extensions.talkback.c r0 = r5.f37524y1
            float r2 = r6.getX()
            float r6 = r6.getY()
            com.tplink.apps.extensions.talkback.f r6 = r0.w0(r2, r6)
            if (r6 != 0) goto L_0x0057
            com.tplink.apps.extensions.talkback.c r6 = r5.f37524y1
            int r6 = r6.T()
            com.tplink.apps.extensions.talkback.c r0 = r5.f37524y1
            com.tplink.apps.extensions.talkback.f r6 = r0.x0(r6)
        L_0x0057:
            if (r6 == 0) goto L_0x006a
            com.tplink.apps.extensions.talkback.c r0 = r5.f37524y1
            r0.y0(r5, r6, r1)
            com.tplink.apps.extensions.talkback.c r0 = r5.f37524y1
            int r6 = r6.i()
            r0.c0(r6)
            r5.i()
        L_0x006a:
            r5.C()
            int r6 = r5.S
            int r0 = r5.W
            if (r6 != r0) goto L_0x0095
            boolean r2 = r5.K
            if (r2 == 0) goto L_0x0079
            int r6 = r5.f37494b1
        L_0x0079:
            boolean r2 = r5.L
            if (r2 == 0) goto L_0x007f
            int r0 = r5.f37503i1
        L_0x007f:
            android.content.Context r2 = r5.f37492a
            boolean r2 = com.tplink.libtputility.platform.PlatformUtils.h(r2)
            r5.setTime(r6, r0, r2)
            int r6 = r5.S
            int r0 = r5.W
            if (r6 == r0) goto L_0x0090
            r6 = r1
            goto L_0x0091
        L_0x0090:
            r6 = r4
        L_0x0091:
            r5.setEnableView(r6)
            goto L_0x0099
        L_0x0095:
            r5.f37494b1 = r6
            r5.f37503i1 = r0
        L_0x0099:
            r5.K = r4
            r5.L = r4
            goto L_0x00b6
        L_0x009e:
            boolean r6 = r5.I(r0, r2)
            if (r6 == 0) goto L_0x00aa
            r5.K = r1
            r5.S(r0, r2, r1)
            return r1
        L_0x00aa:
            boolean r6 = r5.H(r0, r2)
            if (r6 == 0) goto L_0x00b6
            r5.L = r1
            r5.S(r0, r2, r4)
            return r1
        L_0x00b6:
            r5.invalidate()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.apps.feature.parentalcontrols.athome.widget.CirqueTimePickerClockView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setArcEndColor(int i10) {
        this.f37504i2[1] = i10;
        postInvalidate();
    }

    public void setArcStartColor(int i10) {
        this.f37504i2[0] = i10;
        postInvalidate();
    }

    public void setDegreeTextColor(int i10) {
        this.f37515t = i10;
        postInvalidate();
    }

    public void setEnable(boolean z10) {
        this.H = z10;
        setEnabled(z10);
        this.f37501h.setColor(z10 ? this.f37513r : this.f37514s);
    }

    public void setIs24Format(boolean z10) {
        this.f37493b = z10;
        invalidate();
    }

    public void setIsAnim(boolean z10) {
        this.J = z10;
    }

    public void setOnTextFinishListener(a aVar) {
        this.M = aVar;
    }

    public void setOnTimeChangeListener(a aVar) {
        this.M = aVar;
    }

    public void setTextColor(int i10) {
        this.f37513r = i10;
        Paint paint = new Paint();
        this.f37501h = paint;
        paint.setColor(this.f37513r);
        this.f37501h.setAntiAlias(true);
        this.f37501h.setTextSize((float) m(30.0f));
        postInvalidate();
    }

    public void setTime(int i10, int i11, boolean z10) {
        if (i10 == i11 && (i11 = i11 + 5) > 1440) {
            i11 -= 1440;
        }
        this.f37494b1 = i10;
        this.f37503i1 = i11;
        this.f37493b = z10;
        boolean z11 = true;
        this.P = i10 < 720;
        this.f37509n = h((((float) i10) / 4.0f) + 90.0f);
        if (i11 >= 720) {
            z11 = false;
        }
        this.Q = z11;
        this.f37510o = h((((float) i11) / 4.0f) + 90.0f);
        C();
        invalidate();
    }
}
