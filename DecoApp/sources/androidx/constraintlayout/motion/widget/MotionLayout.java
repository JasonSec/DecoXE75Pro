package androidx.constraintlayout.motion.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.motion.widget.s;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import androidx.constraintlayout.widget.e;
import androidx.core.view.l1;
import androidx.exifinterface.media.ExifInterface;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.tpm5.component.analysis.bean.NotificationTestAnalysisBean;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

public class MotionLayout extends ConstraintLayout implements l1 {
    public static final int Rd = 0;
    public static final int Sd = 1;
    public static final int Td = 2;
    public static final int Ud = 3;
    public static final int Vd = 4;
    public static final int Wd = 5;
    public static final int Xd = 6;
    public static final int Yd = 7;
    static final String Zd = "MotionLayout";

    /* renamed from: ae  reason: collision with root package name */
    private static final boolean f6886ae = false;

    /* renamed from: be  reason: collision with root package name */
    public static boolean f6887be = false;

    /* renamed from: ce  reason: collision with root package name */
    public static final int f6888ce = 0;

    /* renamed from: de  reason: collision with root package name */
    public static final int f6889de = 1;

    /* renamed from: ee  reason: collision with root package name */
    public static final int f6890ee = 2;

    /* renamed from: fe  reason: collision with root package name */
    static final int f6891fe = 50;

    /* renamed from: ge  reason: collision with root package name */
    public static final int f6892ge = 0;

    /* renamed from: he  reason: collision with root package name */
    public static final int f6893he = 1;

    /* renamed from: ie  reason: collision with root package name */
    public static final int f6894ie = 2;

    /* renamed from: je  reason: collision with root package name */
    public static final int f6895je = 3;

    /* renamed from: ke  reason: collision with root package name */
    private static final float f6896ke = 1.0E-5f;
    private int[] Ad = null;
    int Bd = 0;
    /* access modifiers changed from: private */
    public boolean Cd = false;
    int Dd = 0;
    g E3;
    private androidx.constraintlayout.motion.utils.b E4 = new androidx.constraintlayout.motion.utils.b();
    HashMap<View, androidx.constraintlayout.motion.utils.e> Ed = new HashMap<>();
    /* access modifiers changed from: private */
    public int Fd;
    boolean G5 = true;
    int G6;
    /* access modifiers changed from: private */
    public int Gd;
    private int Hd;
    s I;
    Rect Id = new Rect();
    Interpolator J;
    private boolean Jd = false;
    Interpolator K = null;
    TransitionState Kd = TransitionState.UNDEFINED;
    float L = 0.0f;
    h Ld = new h();
    /* access modifiers changed from: private */
    public int M = -1;
    private boolean M3 = false;
    private f M4 = new f();
    int M5;
    private boolean Md = false;
    private RectF Nd = new RectF();
    private float O2;
    private View Od = null;
    int P = -1;
    int P7;
    boolean P9 = false;
    private Matrix Pd = null;
    /* access modifiers changed from: private */
    public int Q = -1;
    ArrayList<Integer> Qd = new ArrayList<>();
    /* access modifiers changed from: private */
    public int S = 0;
    private d S4;
    int S7;
    float V1 = 0.0f;
    private float V2;
    /* access modifiers changed from: private */
    public int W = 0;

    /* renamed from: ad  reason: collision with root package name */
    private boolean f6897ad = false;

    /* renamed from: b1  reason: collision with root package name */
    private boolean f6898b1 = true;

    /* renamed from: b2  reason: collision with root package name */
    private long f6899b2;

    /* renamed from: cc  reason: collision with root package name */
    float f6900cc;

    /* renamed from: dc  reason: collision with root package name */
    long f6901dc;

    /* renamed from: ed  reason: collision with root package name */
    private ArrayList<MotionHelper> f6902ed = null;

    /* renamed from: fd  reason: collision with root package name */
    private ArrayList<MotionHelper> f6903fd = null;

    /* renamed from: gd  reason: collision with root package name */
    private ArrayList<MotionHelper> f6904gd = null;

    /* renamed from: hd  reason: collision with root package name */
    private CopyOnWriteArrayList<l> f6905hd = null;

    /* renamed from: i1  reason: collision with root package name */
    HashMap<View, o> f6906i1 = new HashMap<>();

    /* renamed from: i2  reason: collision with root package name */
    float f6907i2 = 0.0f;

    /* renamed from: id  reason: collision with root package name */
    private int f6908id = 0;

    /* renamed from: jd  reason: collision with root package name */
    private long f6909jd = -1;

    /* renamed from: kd  reason: collision with root package name */
    private float f6910kd = 0.0f;

    /* renamed from: ld  reason: collision with root package name */
    private int f6911ld = 0;

    /* renamed from: md  reason: collision with root package name */
    private float f6912md = 0.0f;

    /* renamed from: nd  reason: collision with root package name */
    boolean f6913nd = false;

    /* renamed from: od  reason: collision with root package name */
    protected boolean f6914od = false;

    /* renamed from: pc  reason: collision with root package name */
    float f6915pc;

    /* renamed from: pd  reason: collision with root package name */
    int f6916pd;

    /* renamed from: qd  reason: collision with root package name */
    int f6917qd;

    /* renamed from: rd  reason: collision with root package name */
    int f6918rd;

    /* renamed from: sa  reason: collision with root package name */
    float f6919sa;

    /* renamed from: sd  reason: collision with root package name */
    int f6920sd;

    /* renamed from: td  reason: collision with root package name */
    int f6921td;

    /* renamed from: ud  reason: collision with root package name */
    int f6922ud;

    /* renamed from: v1  reason: collision with root package name */
    private long f6923v1 = 0;

    /* renamed from: v2  reason: collision with root package name */
    private boolean f6924v2;

    /* renamed from: vd  reason: collision with root package name */
    float f6925vd;

    /* renamed from: w2  reason: collision with root package name */
    boolean f6926w2 = false;

    /* renamed from: w3  reason: collision with root package name */
    int f6927w3 = 0;

    /* renamed from: wd  reason: collision with root package name */
    private androidx.constraintlayout.core.motion.utils.g f6928wd = new androidx.constraintlayout.core.motion.utils.g();

    /* renamed from: x1  reason: collision with root package name */
    private float f6929x1 = 1.0f;

    /* renamed from: x2  reason: collision with root package name */
    boolean f6930x2 = false;

    /* renamed from: xd  reason: collision with root package name */
    private boolean f6931xd = false;

    /* renamed from: y1  reason: collision with root package name */
    float f6932y1 = 0.0f;

    /* renamed from: y2  reason: collision with root package name */
    private l f6933y2;
    /* access modifiers changed from: private */

    /* renamed from: yd  reason: collision with root package name */
    public k f6934yd;

    /* renamed from: zd  reason: collision with root package name */
    private Runnable f6935zd = null;

    enum TransitionState {
        UNDEFINED,
        SETUP,
        MOVING,
        FINISHED
    }

    class a implements Runnable {
        a() {
        }

        public void run() {
            MotionLayout.this.f6934yd.a();
        }
    }

    class b implements Runnable {
        b() {
        }

        public void run() {
            boolean unused = MotionLayout.this.Cd = false;
        }
    }

    class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ View f6938a;

        c(MotionLayout motionLayout, View view) {
            this.f6938a = view;
        }

        public void run() {
            this.f6938a.setNestedScrollingEnabled(true);
        }
    }

    class d implements Runnable {
        d() {
        }

        public void run() {
            MotionLayout.this.f6934yd.a();
        }
    }

    static /* synthetic */ class e {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f6940a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                androidx.constraintlayout.motion.widget.MotionLayout$TransitionState[] r0 = androidx.constraintlayout.motion.widget.MotionLayout.TransitionState.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f6940a = r0
                androidx.constraintlayout.motion.widget.MotionLayout$TransitionState r1 = androidx.constraintlayout.motion.widget.MotionLayout.TransitionState.UNDEFINED     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f6940a     // Catch:{ NoSuchFieldError -> 0x001d }
                androidx.constraintlayout.motion.widget.MotionLayout$TransitionState r1 = androidx.constraintlayout.motion.widget.MotionLayout.TransitionState.SETUP     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f6940a     // Catch:{ NoSuchFieldError -> 0x0028 }
                androidx.constraintlayout.motion.widget.MotionLayout$TransitionState r1 = androidx.constraintlayout.motion.widget.MotionLayout.TransitionState.MOVING     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f6940a     // Catch:{ NoSuchFieldError -> 0x0033 }
                androidx.constraintlayout.motion.widget.MotionLayout$TransitionState r1 = androidx.constraintlayout.motion.widget.MotionLayout.TransitionState.FINISHED     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.e.<clinit>():void");
        }
    }

    class f extends q {

        /* renamed from: a  reason: collision with root package name */
        float f6941a = 0.0f;

        /* renamed from: b  reason: collision with root package name */
        float f6942b = 0.0f;

        /* renamed from: c  reason: collision with root package name */
        float f6943c;

        f() {
        }

        public float a() {
            return MotionLayout.this.L;
        }

        public void b(float f10, float f11, float f12) {
            this.f6941a = f10;
            this.f6942b = f11;
            this.f6943c = f12;
        }

        public float getInterpolation(float f10) {
            float f11;
            float f12 = this.f6941a;
            if (f12 > 0.0f) {
                float f13 = this.f6943c;
                if (f12 / f13 < f10) {
                    f10 = f12 / f13;
                }
                MotionLayout.this.L = f12 - (f13 * f10);
                f11 = (f12 * f10) - (((f13 * f10) * f10) / 2.0f);
            } else {
                float f14 = this.f6943c;
                if ((-f12) / f14 < f10) {
                    f10 = (-f12) / f14;
                }
                MotionLayout.this.L = (f14 * f10) + f12;
                f11 = (f12 * f10) + (((f14 * f10) * f10) / 2.0f);
            }
            return f11 + this.f6942b;
        }
    }

    private class g {

        /* renamed from: v  reason: collision with root package name */
        private static final int f6945v = 16;

        /* renamed from: a  reason: collision with root package name */
        float[] f6946a;

        /* renamed from: b  reason: collision with root package name */
        int[] f6947b;

        /* renamed from: c  reason: collision with root package name */
        float[] f6948c;

        /* renamed from: d  reason: collision with root package name */
        Path f6949d;

        /* renamed from: e  reason: collision with root package name */
        Paint f6950e;

        /* renamed from: f  reason: collision with root package name */
        Paint f6951f;

        /* renamed from: g  reason: collision with root package name */
        Paint f6952g;

        /* renamed from: h  reason: collision with root package name */
        Paint f6953h;

        /* renamed from: i  reason: collision with root package name */
        Paint f6954i;

        /* renamed from: j  reason: collision with root package name */
        private float[] f6955j;

        /* renamed from: k  reason: collision with root package name */
        final int f6956k = -21965;

        /* renamed from: l  reason: collision with root package name */
        final int f6957l = -2067046;

        /* renamed from: m  reason: collision with root package name */
        final int f6958m = -13391360;

        /* renamed from: n  reason: collision with root package name */
        final int f6959n = 1996488704;

        /* renamed from: o  reason: collision with root package name */
        final int f6960o = 10;

        /* renamed from: p  reason: collision with root package name */
        DashPathEffect f6961p;

        /* renamed from: q  reason: collision with root package name */
        int f6962q;

        /* renamed from: r  reason: collision with root package name */
        Rect f6963r = new Rect();

        /* renamed from: s  reason: collision with root package name */
        boolean f6964s = false;

        /* renamed from: t  reason: collision with root package name */
        int f6965t = 1;

        public g() {
            Paint paint = new Paint();
            this.f6950e = paint;
            paint.setAntiAlias(true);
            this.f6950e.setColor(-21965);
            this.f6950e.setStrokeWidth(2.0f);
            this.f6950e.setStyle(Paint.Style.STROKE);
            Paint paint2 = new Paint();
            this.f6951f = paint2;
            paint2.setAntiAlias(true);
            this.f6951f.setColor(-2067046);
            this.f6951f.setStrokeWidth(2.0f);
            this.f6951f.setStyle(Paint.Style.STROKE);
            Paint paint3 = new Paint();
            this.f6952g = paint3;
            paint3.setAntiAlias(true);
            this.f6952g.setColor(-13391360);
            this.f6952g.setStrokeWidth(2.0f);
            this.f6952g.setStyle(Paint.Style.STROKE);
            Paint paint4 = new Paint();
            this.f6953h = paint4;
            paint4.setAntiAlias(true);
            this.f6953h.setColor(-13391360);
            this.f6953h.setTextSize(MotionLayout.this.getContext().getResources().getDisplayMetrics().density * 12.0f);
            this.f6955j = new float[8];
            Paint paint5 = new Paint();
            this.f6954i = paint5;
            paint5.setAntiAlias(true);
            DashPathEffect dashPathEffect = new DashPathEffect(new float[]{4.0f, 8.0f}, 0.0f);
            this.f6961p = dashPathEffect;
            this.f6952g.setPathEffect(dashPathEffect);
            this.f6948c = new float[100];
            this.f6947b = new int[50];
            if (this.f6964s) {
                this.f6950e.setStrokeWidth(8.0f);
                this.f6954i.setStrokeWidth(8.0f);
                this.f6951f.setStrokeWidth(8.0f);
                this.f6965t = 4;
            }
        }

        private void c(Canvas canvas) {
            canvas.drawLines(this.f6946a, this.f6950e);
        }

        private void d(Canvas canvas) {
            boolean z10 = false;
            boolean z11 = false;
            for (int i10 = 0; i10 < this.f6962q; i10++) {
                int i11 = this.f6947b[i10];
                if (i11 == 1) {
                    z10 = true;
                }
                if (i11 == 0) {
                    z11 = true;
                }
            }
            if (z10) {
                g(canvas);
            }
            if (z11) {
                e(canvas);
            }
        }

        private void e(Canvas canvas) {
            float[] fArr = this.f6946a;
            float f10 = fArr[0];
            float f11 = fArr[1];
            float f12 = fArr[fArr.length - 2];
            float f13 = fArr[fArr.length - 1];
            canvas.drawLine(Math.min(f10, f12), Math.max(f11, f13), Math.max(f10, f12), Math.max(f11, f13), this.f6952g);
            canvas.drawLine(Math.min(f10, f12), Math.min(f11, f13), Math.min(f10, f12), Math.max(f11, f13), this.f6952g);
        }

        private void f(Canvas canvas, float f10, float f11) {
            Canvas canvas2 = canvas;
            float[] fArr = this.f6946a;
            float f12 = fArr[0];
            float f13 = fArr[1];
            float f14 = fArr[fArr.length - 2];
            float f15 = fArr[fArr.length - 1];
            float min = Math.min(f12, f14);
            float max = Math.max(f13, f15);
            float min2 = f10 - Math.min(f12, f14);
            float max2 = Math.max(f13, f15) - f11;
            String str = "" + (((float) ((int) (((double) ((min2 * 100.0f) / Math.abs(f14 - f12))) + 0.5d))) / 100.0f);
            m(str, this.f6953h);
            canvas2.drawText(str, ((min2 / 2.0f) - ((float) (this.f6963r.width() / 2))) + min, f11 - 20.0f, this.f6953h);
            canvas.drawLine(f10, f11, Math.min(f12, f14), f11, this.f6952g);
            String str2 = "" + (((float) ((int) (((double) ((max2 * 100.0f) / Math.abs(f15 - f13))) + 0.5d))) / 100.0f);
            m(str2, this.f6953h);
            canvas2.drawText(str2, f10 + 5.0f, max - ((max2 / 2.0f) - ((float) (this.f6963r.height() / 2))), this.f6953h);
            canvas.drawLine(f10, f11, f10, Math.max(f13, f15), this.f6952g);
        }

        private void g(Canvas canvas) {
            float[] fArr = this.f6946a;
            canvas.drawLine(fArr[0], fArr[1], fArr[fArr.length - 2], fArr[fArr.length - 1], this.f6952g);
        }

        private void h(Canvas canvas, float f10, float f11) {
            float[] fArr = this.f6946a;
            float f12 = fArr[0];
            float f13 = fArr[1];
            float f14 = fArr[fArr.length - 2];
            float f15 = fArr[fArr.length - 1];
            float hypot = (float) Math.hypot((double) (f12 - f14), (double) (f13 - f15));
            float f16 = f14 - f12;
            float f17 = f15 - f13;
            float f18 = (((f10 - f12) * f16) + ((f11 - f13) * f17)) / (hypot * hypot);
            float f19 = f12 + (f16 * f18);
            float f20 = f13 + (f18 * f17);
            Path path = new Path();
            path.moveTo(f10, f11);
            path.lineTo(f19, f20);
            float hypot2 = (float) Math.hypot((double) (f19 - f10), (double) (f20 - f11));
            String str = "" + (((float) ((int) ((hypot2 * 100.0f) / hypot))) / 100.0f);
            m(str, this.f6953h);
            canvas.drawTextOnPath(str, path, (hypot2 / 2.0f) - ((float) (this.f6963r.width() / 2)), -20.0f, this.f6953h);
            canvas.drawLine(f10, f11, f19, f20, this.f6952g);
        }

        private void i(Canvas canvas, float f10, float f11, int i10, int i11) {
            Canvas canvas2 = canvas;
            String str = "" + (((float) ((int) (((double) (((f10 - ((float) (i10 / 2))) * 100.0f) / ((float) (MotionLayout.this.getWidth() - i10)))) + 0.5d))) / 100.0f);
            m(str, this.f6953h);
            canvas2.drawText(str, ((f10 / 2.0f) - ((float) (this.f6963r.width() / 2))) + 0.0f, f11 - 20.0f, this.f6953h);
            canvas.drawLine(f10, f11, Math.min(0.0f, 1.0f), f11, this.f6952g);
            String str2 = "" + (((float) ((int) (((double) (((f11 - ((float) (i11 / 2))) * 100.0f) / ((float) (MotionLayout.this.getHeight() - i11)))) + 0.5d))) / 100.0f);
            m(str2, this.f6953h);
            canvas2.drawText(str2, f10 + 5.0f, 0.0f - ((f11 / 2.0f) - ((float) (this.f6963r.height() / 2))), this.f6953h);
            canvas.drawLine(f10, f11, f10, Math.max(0.0f, 1.0f), this.f6952g);
        }

        private void j(Canvas canvas, o oVar) {
            this.f6949d.reset();
            for (int i10 = 0; i10 <= 50; i10++) {
                oVar.g(((float) i10) / ((float) 50), this.f6955j, 0);
                Path path = this.f6949d;
                float[] fArr = this.f6955j;
                path.moveTo(fArr[0], fArr[1]);
                Path path2 = this.f6949d;
                float[] fArr2 = this.f6955j;
                path2.lineTo(fArr2[2], fArr2[3]);
                Path path3 = this.f6949d;
                float[] fArr3 = this.f6955j;
                path3.lineTo(fArr3[4], fArr3[5]);
                Path path4 = this.f6949d;
                float[] fArr4 = this.f6955j;
                path4.lineTo(fArr4[6], fArr4[7]);
                this.f6949d.close();
            }
            this.f6950e.setColor(1140850688);
            canvas.translate(2.0f, 2.0f);
            canvas.drawPath(this.f6949d, this.f6950e);
            canvas.translate(-2.0f, -2.0f);
            this.f6950e.setColor(v.a.f16446c);
            canvas.drawPath(this.f6949d, this.f6950e);
        }

        private void k(Canvas canvas, int i10, int i11, o oVar) {
            int i12;
            int i13;
            float f10;
            float f11;
            Canvas canvas2 = canvas;
            int i14 = i10;
            o oVar2 = oVar;
            View view = oVar2.f7203b;
            if (view != null) {
                i13 = view.getWidth();
                i12 = oVar2.f7203b.getHeight();
            } else {
                i13 = 0;
                i12 = 0;
            }
            for (int i15 = 1; i15 < i11 - 1; i15++) {
                if (i14 != 4 || this.f6947b[i15 - 1] != 0) {
                    float[] fArr = this.f6948c;
                    int i16 = i15 * 2;
                    float f12 = fArr[i16];
                    float f13 = fArr[i16 + 1];
                    this.f6949d.reset();
                    this.f6949d.moveTo(f12, f13 + 10.0f);
                    this.f6949d.lineTo(f12 + 10.0f, f13);
                    this.f6949d.lineTo(f12, f13 - 10.0f);
                    this.f6949d.lineTo(f12 - 10.0f, f13);
                    this.f6949d.close();
                    int i17 = i15 - 1;
                    oVar2.w(i17);
                    if (i14 == 4) {
                        int i18 = this.f6947b[i17];
                        if (i18 == 1) {
                            h(canvas2, f12 - 0.0f, f13 - 0.0f);
                        } else if (i18 == 0) {
                            f(canvas2, f12 - 0.0f, f13 - 0.0f);
                        } else if (i18 == 2) {
                            f11 = f13;
                            f10 = f12;
                            i(canvas, f12 - 0.0f, f13 - 0.0f, i13, i12);
                            canvas2.drawPath(this.f6949d, this.f6954i);
                        }
                        f11 = f13;
                        f10 = f12;
                        canvas2.drawPath(this.f6949d, this.f6954i);
                    } else {
                        f11 = f13;
                        f10 = f12;
                    }
                    if (i14 == 2) {
                        h(canvas2, f10 - 0.0f, f11 - 0.0f);
                    }
                    if (i14 == 3) {
                        f(canvas2, f10 - 0.0f, f11 - 0.0f);
                    }
                    if (i14 == 6) {
                        i(canvas, f10 - 0.0f, f11 - 0.0f, i13, i12);
                    }
                    canvas2.drawPath(this.f6949d, this.f6954i);
                }
            }
            float[] fArr2 = this.f6946a;
            if (fArr2.length > 1) {
                canvas2.drawCircle(fArr2[0], fArr2[1], 8.0f, this.f6951f);
                float[] fArr3 = this.f6946a;
                canvas2.drawCircle(fArr3[fArr3.length - 2], fArr3[fArr3.length - 1], 8.0f, this.f6951f);
            }
        }

        private void l(Canvas canvas, float f10, float f11, float f12, float f13) {
            canvas.drawRect(f10, f11, f12, f13, this.f6952g);
            canvas.drawLine(f10, f11, f12, f13, this.f6952g);
        }

        public void a(Canvas canvas, HashMap<View, o> hashMap, int i10, int i11) {
            if (hashMap != null && hashMap.size() != 0) {
                canvas.save();
                if (!MotionLayout.this.isInEditMode() && (i11 & 1) == 2) {
                    String str = MotionLayout.this.getContext().getResources().getResourceName(MotionLayout.this.Q) + ":" + MotionLayout.this.getProgress();
                    canvas.drawText(str, 10.0f, (float) (MotionLayout.this.getHeight() - 30), this.f6953h);
                    canvas.drawText(str, 11.0f, (float) (MotionLayout.this.getHeight() - 29), this.f6950e);
                }
                for (o next : hashMap.values()) {
                    int q10 = next.q();
                    if (i11 > 0 && q10 == 0) {
                        q10 = 1;
                    }
                    if (q10 != 0) {
                        this.f6962q = next.e(this.f6948c, this.f6947b);
                        if (q10 >= 1) {
                            int i12 = i10 / 16;
                            float[] fArr = this.f6946a;
                            if (fArr == null || fArr.length != i12 * 2) {
                                this.f6946a = new float[(i12 * 2)];
                                this.f6949d = new Path();
                            }
                            int i13 = this.f6965t;
                            canvas.translate((float) i13, (float) i13);
                            this.f6950e.setColor(1996488704);
                            this.f6954i.setColor(1996488704);
                            this.f6951f.setColor(1996488704);
                            this.f6952g.setColor(1996488704);
                            next.f(this.f6946a, i12);
                            b(canvas, q10, this.f6962q, next);
                            this.f6950e.setColor(-21965);
                            this.f6951f.setColor(-2067046);
                            this.f6954i.setColor(-2067046);
                            this.f6952g.setColor(-13391360);
                            int i14 = this.f6965t;
                            canvas.translate((float) (-i14), (float) (-i14));
                            b(canvas, q10, this.f6962q, next);
                            if (q10 == 5) {
                                j(canvas, next);
                            }
                        }
                    }
                }
                canvas.restore();
            }
        }

        public void b(Canvas canvas, int i10, int i11, o oVar) {
            if (i10 == 4) {
                d(canvas);
            }
            if (i10 == 2) {
                g(canvas);
            }
            if (i10 == 3) {
                e(canvas);
            }
            c(canvas);
            k(canvas, i10, i11, oVar);
        }

        /* access modifiers changed from: package-private */
        public void m(String str, Paint paint) {
            paint.getTextBounds(str, 0, str.length(), this.f6963r);
        }
    }

    class h {

        /* renamed from: a  reason: collision with root package name */
        androidx.constraintlayout.core.widgets.d f6967a = new androidx.constraintlayout.core.widgets.d();

        /* renamed from: b  reason: collision with root package name */
        androidx.constraintlayout.core.widgets.d f6968b = new androidx.constraintlayout.core.widgets.d();

        /* renamed from: c  reason: collision with root package name */
        androidx.constraintlayout.widget.c f6969c = null;

        /* renamed from: d  reason: collision with root package name */
        androidx.constraintlayout.widget.c f6970d = null;

        /* renamed from: e  reason: collision with root package name */
        int f6971e;

        /* renamed from: f  reason: collision with root package name */
        int f6972f;

        h() {
        }

        private void b(int i10, int i11) {
            int optimizationLevel = MotionLayout.this.getOptimizationLevel();
            MotionLayout motionLayout = MotionLayout.this;
            if (motionLayout.P == motionLayout.getStartState()) {
                MotionLayout motionLayout2 = MotionLayout.this;
                androidx.constraintlayout.core.widgets.d dVar = this.f6968b;
                androidx.constraintlayout.widget.c cVar = this.f6970d;
                motionLayout2.A(dVar, optimizationLevel, (cVar == null || cVar.f7802d == 0) ? i10 : i11, (cVar == null || cVar.f7802d == 0) ? i11 : i10);
                androidx.constraintlayout.widget.c cVar2 = this.f6969c;
                if (cVar2 != null) {
                    MotionLayout motionLayout3 = MotionLayout.this;
                    androidx.constraintlayout.core.widgets.d dVar2 = this.f6967a;
                    int i12 = cVar2.f7802d;
                    int i13 = i12 == 0 ? i10 : i11;
                    if (i12 == 0) {
                        i10 = i11;
                    }
                    motionLayout3.A(dVar2, optimizationLevel, i13, i10);
                    return;
                }
                return;
            }
            androidx.constraintlayout.widget.c cVar3 = this.f6969c;
            if (cVar3 != null) {
                MotionLayout motionLayout4 = MotionLayout.this;
                androidx.constraintlayout.core.widgets.d dVar3 = this.f6967a;
                int i14 = cVar3.f7802d;
                motionLayout4.A(dVar3, optimizationLevel, i14 == 0 ? i10 : i11, i14 == 0 ? i11 : i10);
            }
            MotionLayout motionLayout5 = MotionLayout.this;
            androidx.constraintlayout.core.widgets.d dVar4 = this.f6968b;
            androidx.constraintlayout.widget.c cVar4 = this.f6970d;
            int i15 = (cVar4 == null || cVar4.f7802d == 0) ? i10 : i11;
            if (cVar4 == null || cVar4.f7802d == 0) {
                i10 = i11;
            }
            motionLayout5.A(dVar4, optimizationLevel, i15, i10);
        }

        @SuppressLint({"LogConditional"})
        private void d(String str, androidx.constraintlayout.core.widgets.d dVar) {
            String str2 = str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + c.k((View) dVar.w());
            Log.v(MotionLayout.Zd, str2 + "  ========= " + dVar);
            int size = dVar.l2().size();
            for (int i10 = 0; i10 < size; i10++) {
                String str3 = str2 + "[" + i10 + "] ";
                ConstraintWidget constraintWidget = dVar.l2().get(i10);
                StringBuilder sb2 = new StringBuilder();
                sb2.append("");
                String str4 = "_";
                sb2.append(constraintWidget.R.f6494f != null ? ExifInterface.GPS_DIRECTION_TRUE : str4);
                String sb3 = sb2.toString();
                StringBuilder sb4 = new StringBuilder();
                sb4.append(sb3);
                sb4.append(constraintWidget.T.f6494f != null ? NotificationTestAnalysisBean.PLAN_B : str4);
                String sb5 = sb4.toString();
                StringBuilder sb6 = new StringBuilder();
                sb6.append(sb5);
                sb6.append(constraintWidget.Q.f6494f != null ? "L" : str4);
                String sb7 = sb6.toString();
                StringBuilder sb8 = new StringBuilder();
                sb8.append(sb7);
                if (constraintWidget.S.f6494f != null) {
                    str4 = "R";
                }
                sb8.append(str4);
                String sb9 = sb8.toString();
                View view = (View) constraintWidget.w();
                String k10 = c.k(view);
                if (view instanceof TextView) {
                    k10 = k10 + "(" + ((TextView) view).getText() + ")";
                }
                Log.v(MotionLayout.Zd, str3 + "  " + k10 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + constraintWidget + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + sb9);
            }
            Log.v(MotionLayout.Zd, str2 + " done. ");
        }

        @SuppressLint({"LogConditional"})
        private void e(String str, ConstraintLayout.b bVar) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            sb2.append(bVar.f7619t != -1 ? "SS" : "__");
            String sb3 = sb2.toString();
            StringBuilder sb4 = new StringBuilder();
            sb4.append(sb3);
            String str2 = "|__";
            sb4.append(bVar.f7617s != -1 ? "|SE" : str2);
            String sb5 = sb4.toString();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(sb5);
            sb6.append(bVar.f7621u != -1 ? "|ES" : str2);
            String sb7 = sb6.toString();
            StringBuilder sb8 = new StringBuilder();
            sb8.append(sb7);
            sb8.append(bVar.f7623v != -1 ? "|EE" : str2);
            String sb9 = sb8.toString();
            StringBuilder sb10 = new StringBuilder();
            sb10.append(sb9);
            sb10.append(bVar.f7589e != -1 ? "|LL" : str2);
            String sb11 = sb10.toString();
            StringBuilder sb12 = new StringBuilder();
            sb12.append(sb11);
            sb12.append(bVar.f7591f != -1 ? "|LR" : str2);
            String sb13 = sb12.toString();
            StringBuilder sb14 = new StringBuilder();
            sb14.append(sb13);
            sb14.append(bVar.f7593g != -1 ? "|RL" : str2);
            String sb15 = sb14.toString();
            StringBuilder sb16 = new StringBuilder();
            sb16.append(sb15);
            sb16.append(bVar.f7595h != -1 ? "|RR" : str2);
            String sb17 = sb16.toString();
            StringBuilder sb18 = new StringBuilder();
            sb18.append(sb17);
            sb18.append(bVar.f7597i != -1 ? "|TT" : str2);
            String sb19 = sb18.toString();
            StringBuilder sb20 = new StringBuilder();
            sb20.append(sb19);
            sb20.append(bVar.f7599j != -1 ? "|TB" : str2);
            String sb21 = sb20.toString();
            StringBuilder sb22 = new StringBuilder();
            sb22.append(sb21);
            sb22.append(bVar.f7601k != -1 ? "|BT" : str2);
            String sb23 = sb22.toString();
            StringBuilder sb24 = new StringBuilder();
            sb24.append(sb23);
            if (bVar.f7603l != -1) {
                str2 = "|BB";
            }
            sb24.append(str2);
            String sb25 = sb24.toString();
            Log.v(MotionLayout.Zd, str + sb25);
        }

        @SuppressLint({"LogConditional"})
        private void f(String str, ConstraintWidget constraintWidget) {
            String str2;
            String str3;
            String str4;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            ConstraintAnchor constraintAnchor = constraintWidget.R.f6494f;
            String str5 = NotificationTestAnalysisBean.PLAN_B;
            String str6 = "__";
            if (constraintAnchor != null) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(ExifInterface.GPS_DIRECTION_TRUE);
                sb3.append(constraintWidget.R.f6494f.f6493e == ConstraintAnchor.Type.TOP ? ExifInterface.GPS_DIRECTION_TRUE : str5);
                str2 = sb3.toString();
            } else {
                str2 = str6;
            }
            sb2.append(str2);
            String sb4 = sb2.toString();
            StringBuilder sb5 = new StringBuilder();
            sb5.append(sb4);
            if (constraintWidget.T.f6494f != null) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(str5);
                if (constraintWidget.T.f6494f.f6493e == ConstraintAnchor.Type.TOP) {
                    str5 = ExifInterface.GPS_DIRECTION_TRUE;
                }
                sb6.append(str5);
                str3 = sb6.toString();
            } else {
                str3 = str6;
            }
            sb5.append(str3);
            String sb7 = sb5.toString();
            StringBuilder sb8 = new StringBuilder();
            sb8.append(sb7);
            String str7 = "R";
            if (constraintWidget.Q.f6494f != null) {
                StringBuilder sb9 = new StringBuilder();
                sb9.append("L");
                sb9.append(constraintWidget.Q.f6494f.f6493e == ConstraintAnchor.Type.LEFT ? "L" : str7);
                str4 = sb9.toString();
            } else {
                str4 = str6;
            }
            sb8.append(str4);
            String sb10 = sb8.toString();
            StringBuilder sb11 = new StringBuilder();
            sb11.append(sb10);
            if (constraintWidget.S.f6494f != null) {
                StringBuilder sb12 = new StringBuilder();
                sb12.append(str7);
                if (constraintWidget.S.f6494f.f6493e == ConstraintAnchor.Type.LEFT) {
                    str7 = "L";
                }
                sb12.append(str7);
                str6 = sb12.toString();
            }
            sb11.append(str6);
            String sb13 = sb11.toString();
            Log.v(MotionLayout.Zd, str + sb13 + " ---  " + constraintWidget);
        }

        private void m(androidx.constraintlayout.core.widgets.d dVar, androidx.constraintlayout.widget.c cVar) {
            SparseArray sparseArray = new SparseArray();
            Constraints.a aVar = new Constraints.a(-2, -2);
            sparseArray.clear();
            sparseArray.put(0, dVar);
            sparseArray.put(MotionLayout.this.getId(), dVar);
            if (!(cVar == null || cVar.f7802d == 0)) {
                MotionLayout motionLayout = MotionLayout.this;
                motionLayout.A(this.f6968b, motionLayout.getOptimizationLevel(), View.MeasureSpec.makeMeasureSpec(MotionLayout.this.getHeight(), 1073741824), View.MeasureSpec.makeMeasureSpec(MotionLayout.this.getWidth(), 1073741824));
            }
            Iterator<ConstraintWidget> it2 = dVar.l2().iterator();
            while (it2.hasNext()) {
                ConstraintWidget next = it2.next();
                next.f1(true);
                sparseArray.put(((View) next.w()).getId(), next);
            }
            Iterator<ConstraintWidget> it3 = dVar.l2().iterator();
            while (it3.hasNext()) {
                ConstraintWidget next2 = it3.next();
                View view = (View) next2.w();
                cVar.u(view.getId(), aVar);
                next2.c2(cVar.u0(view.getId()));
                next2.y1(cVar.n0(view.getId()));
                if (view instanceof ConstraintHelper) {
                    cVar.s((ConstraintHelper) view, next2, aVar, sparseArray);
                    if (view instanceof Barrier) {
                        ((Barrier) view).I();
                    }
                }
                aVar.resolveLayoutDirection(MotionLayout.this.getLayoutDirection());
                MotionLayout.this.j(false, view, next2, aVar, sparseArray);
                next2.b2(cVar.t0(view.getId()) == 1 ? view.getVisibility() : cVar.s0(view.getId()));
            }
            Iterator<ConstraintWidget> it4 = dVar.l2().iterator();
            while (it4.hasNext()) {
                ConstraintWidget next3 = it4.next();
                if (next3 instanceof androidx.constraintlayout.core.widgets.l) {
                    androidx.constraintlayout.core.widgets.g gVar = (androidx.constraintlayout.core.widgets.g) next3;
                    ((ConstraintHelper) next3.w()).G(dVar, gVar, sparseArray);
                    ((androidx.constraintlayout.core.widgets.l) gVar).n2();
                }
            }
        }

        /* JADX WARNING: Removed duplicated region for block: B:22:0x00e9  */
        /* JADX WARNING: Removed duplicated region for block: B:40:0x013d A[SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void a() {
            /*
                r18 = this;
                r0 = r18
                androidx.constraintlayout.motion.widget.MotionLayout r1 = androidx.constraintlayout.motion.widget.MotionLayout.this
                int r1 = r1.getChildCount()
                androidx.constraintlayout.motion.widget.MotionLayout r2 = androidx.constraintlayout.motion.widget.MotionLayout.this
                java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.o> r2 = r2.f6906i1
                r2.clear()
                android.util.SparseArray r2 = new android.util.SparseArray
                r2.<init>()
                int[] r3 = new int[r1]
                r5 = 0
            L_0x0017:
                if (r5 >= r1) goto L_0x0037
                androidx.constraintlayout.motion.widget.MotionLayout r6 = androidx.constraintlayout.motion.widget.MotionLayout.this
                android.view.View r6 = r6.getChildAt(r5)
                androidx.constraintlayout.motion.widget.o r7 = new androidx.constraintlayout.motion.widget.o
                r7.<init>(r6)
                int r8 = r6.getId()
                r3[r5] = r8
                r2.put(r8, r7)
                androidx.constraintlayout.motion.widget.MotionLayout r8 = androidx.constraintlayout.motion.widget.MotionLayout.this
                java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.o> r8 = r8.f6906i1
                r8.put(r6, r7)
                int r5 = r5 + 1
                goto L_0x0017
            L_0x0037:
                r5 = 0
            L_0x0038:
                if (r5 >= r1) goto L_0x0143
                androidx.constraintlayout.motion.widget.MotionLayout r6 = androidx.constraintlayout.motion.widget.MotionLayout.this
                android.view.View r6 = r6.getChildAt(r5)
                androidx.constraintlayout.motion.widget.MotionLayout r7 = androidx.constraintlayout.motion.widget.MotionLayout.this
                java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.o> r7 = r7.f6906i1
                java.lang.Object r7 = r7.get(r6)
                r13 = r7
                androidx.constraintlayout.motion.widget.o r13 = (androidx.constraintlayout.motion.widget.o) r13
                if (r13 != 0) goto L_0x0051
                r16 = r2
                goto L_0x013d
            L_0x0051:
                androidx.constraintlayout.widget.c r7 = r0.f6969c
                java.lang.String r14 = ")"
                java.lang.String r15 = " ("
                java.lang.String r12 = "no widget for  "
                java.lang.String r11 = "MotionLayout"
                if (r7 == 0) goto L_0x00b2
                androidx.constraintlayout.core.widgets.d r7 = r0.f6967a
                androidx.constraintlayout.core.widgets.ConstraintWidget r7 = r0.g(r7, r6)
                if (r7 == 0) goto L_0x007d
                androidx.constraintlayout.motion.widget.MotionLayout r8 = androidx.constraintlayout.motion.widget.MotionLayout.this
                android.graphics.Rect r7 = r8.Y0(r7)
                androidx.constraintlayout.widget.c r8 = r0.f6969c
                androidx.constraintlayout.motion.widget.MotionLayout r9 = androidx.constraintlayout.motion.widget.MotionLayout.this
                int r9 = r9.getWidth()
                androidx.constraintlayout.motion.widget.MotionLayout r10 = androidx.constraintlayout.motion.widget.MotionLayout.this
                int r10 = r10.getHeight()
                r13.W(r7, r8, r9, r10)
                goto L_0x00e1
            L_0x007d:
                androidx.constraintlayout.motion.widget.MotionLayout r7 = androidx.constraintlayout.motion.widget.MotionLayout.this
                int r7 = r7.f6927w3
                if (r7 == 0) goto L_0x00e1
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                r7.<init>()
                java.lang.String r8 = androidx.constraintlayout.motion.widget.c.g()
                r7.append(r8)
                r7.append(r12)
                java.lang.String r8 = androidx.constraintlayout.motion.widget.c.k(r6)
                r7.append(r8)
                r7.append(r15)
                java.lang.Class r8 = r6.getClass()
                java.lang.String r8 = r8.getName()
                r7.append(r8)
                r7.append(r14)
                java.lang.String r7 = r7.toString()
                android.util.Log.e(r11, r7)
                goto L_0x00e1
            L_0x00b2:
                androidx.constraintlayout.motion.widget.MotionLayout r7 = androidx.constraintlayout.motion.widget.MotionLayout.this
                boolean r7 = r7.Cd
                if (r7 == 0) goto L_0x00e1
                androidx.constraintlayout.motion.widget.MotionLayout r7 = androidx.constraintlayout.motion.widget.MotionLayout.this
                java.util.HashMap<android.view.View, androidx.constraintlayout.motion.utils.e> r7 = r7.Ed
                java.lang.Object r7 = r7.get(r6)
                r8 = r7
                androidx.constraintlayout.motion.utils.e r8 = (androidx.constraintlayout.motion.utils.e) r8
                androidx.constraintlayout.motion.widget.MotionLayout r7 = androidx.constraintlayout.motion.widget.MotionLayout.this
                int r10 = r7.Dd
                int r16 = r7.Fd
                androidx.constraintlayout.motion.widget.MotionLayout r7 = androidx.constraintlayout.motion.widget.MotionLayout.this
                int r17 = r7.Gd
                r7 = r13
                r9 = r6
                r4 = r11
                r11 = r16
                r16 = r2
                r2 = r12
                r12 = r17
                r7.X(r8, r9, r10, r11, r12)
                goto L_0x00e5
            L_0x00e1:
                r16 = r2
                r4 = r11
                r2 = r12
            L_0x00e5:
                androidx.constraintlayout.widget.c r7 = r0.f6970d
                if (r7 == 0) goto L_0x013d
                androidx.constraintlayout.core.widgets.d r7 = r0.f6968b
                androidx.constraintlayout.core.widgets.ConstraintWidget r7 = r0.g(r7, r6)
                if (r7 == 0) goto L_0x0109
                androidx.constraintlayout.motion.widget.MotionLayout r2 = androidx.constraintlayout.motion.widget.MotionLayout.this
                android.graphics.Rect r2 = r2.Y0(r7)
                androidx.constraintlayout.widget.c r4 = r0.f6970d
                androidx.constraintlayout.motion.widget.MotionLayout r6 = androidx.constraintlayout.motion.widget.MotionLayout.this
                int r6 = r6.getWidth()
                androidx.constraintlayout.motion.widget.MotionLayout r7 = androidx.constraintlayout.motion.widget.MotionLayout.this
                int r7 = r7.getHeight()
                r13.T(r2, r4, r6, r7)
                goto L_0x013d
            L_0x0109:
                androidx.constraintlayout.motion.widget.MotionLayout r7 = androidx.constraintlayout.motion.widget.MotionLayout.this
                int r7 = r7.f6927w3
                if (r7 == 0) goto L_0x013d
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                r7.<init>()
                java.lang.String r8 = androidx.constraintlayout.motion.widget.c.g()
                r7.append(r8)
                r7.append(r2)
                java.lang.String r2 = androidx.constraintlayout.motion.widget.c.k(r6)
                r7.append(r2)
                r7.append(r15)
                java.lang.Class r2 = r6.getClass()
                java.lang.String r2 = r2.getName()
                r7.append(r2)
                r7.append(r14)
                java.lang.String r2 = r7.toString()
                android.util.Log.e(r4, r2)
            L_0x013d:
                int r5 = r5 + 1
                r2 = r16
                goto L_0x0038
            L_0x0143:
                r16 = r2
                r4 = 0
            L_0x0146:
                if (r4 >= r1) goto L_0x0167
                r2 = r3[r4]
                r5 = r16
                java.lang.Object r2 = r5.get(r2)
                androidx.constraintlayout.motion.widget.o r2 = (androidx.constraintlayout.motion.widget.o) r2
                int r6 = r2.k()
                r7 = -1
                if (r6 == r7) goto L_0x0162
                java.lang.Object r6 = r5.get(r6)
                androidx.constraintlayout.motion.widget.o r6 = (androidx.constraintlayout.motion.widget.o) r6
                r2.b0(r6)
            L_0x0162:
                int r4 = r4 + 1
                r16 = r5
                goto L_0x0146
            L_0x0167:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.h.a():void");
        }

        /* access modifiers changed from: package-private */
        public void c(androidx.constraintlayout.core.widgets.d dVar, androidx.constraintlayout.core.widgets.d dVar2) {
            ArrayList<ConstraintWidget> l22 = dVar.l2();
            HashMap hashMap = new HashMap();
            hashMap.put(dVar, dVar2);
            dVar2.l2().clear();
            dVar2.n(dVar, hashMap);
            Iterator<ConstraintWidget> it2 = l22.iterator();
            while (it2.hasNext()) {
                ConstraintWidget next = it2.next();
                ConstraintWidget aVar = next instanceof androidx.constraintlayout.core.widgets.a ? new androidx.constraintlayout.core.widgets.a() : next instanceof androidx.constraintlayout.core.widgets.f ? new androidx.constraintlayout.core.widgets.f() : next instanceof androidx.constraintlayout.core.widgets.e ? new androidx.constraintlayout.core.widgets.e() : next instanceof androidx.constraintlayout.core.widgets.j ? new androidx.constraintlayout.core.widgets.j() : next instanceof androidx.constraintlayout.core.widgets.g ? new androidx.constraintlayout.core.widgets.h() : new ConstraintWidget();
                dVar2.a(aVar);
                hashMap.put(next, aVar);
            }
            Iterator<ConstraintWidget> it3 = l22.iterator();
            while (it3.hasNext()) {
                ConstraintWidget next2 = it3.next();
                ((ConstraintWidget) hashMap.get(next2)).n(next2, hashMap);
            }
        }

        /* access modifiers changed from: package-private */
        public ConstraintWidget g(androidx.constraintlayout.core.widgets.d dVar, View view) {
            if (dVar.w() == view) {
                return dVar;
            }
            ArrayList<ConstraintWidget> l22 = dVar.l2();
            int size = l22.size();
            for (int i10 = 0; i10 < size; i10++) {
                ConstraintWidget constraintWidget = l22.get(i10);
                if (constraintWidget.w() == view) {
                    return constraintWidget;
                }
            }
            return null;
        }

        /* access modifiers changed from: package-private */
        public void h(androidx.constraintlayout.core.widgets.d dVar, androidx.constraintlayout.widget.c cVar, androidx.constraintlayout.widget.c cVar2) {
            this.f6969c = cVar;
            this.f6970d = cVar2;
            this.f6967a = new androidx.constraintlayout.core.widgets.d();
            this.f6968b = new androidx.constraintlayout.core.widgets.d();
            this.f6967a.U2(MotionLayout.this.f7554c.G2());
            this.f6968b.U2(MotionLayout.this.f7554c.G2());
            this.f6967a.p2();
            this.f6968b.p2();
            c(MotionLayout.this.f7554c, this.f6967a);
            c(MotionLayout.this.f7554c, this.f6968b);
            if (((double) MotionLayout.this.V1) > 0.5d) {
                if (cVar != null) {
                    m(this.f6967a, cVar);
                }
                m(this.f6968b, cVar2);
            } else {
                m(this.f6968b, cVar2);
                if (cVar != null) {
                    m(this.f6967a, cVar);
                }
            }
            this.f6967a.Y2(MotionLayout.this.v());
            this.f6967a.a3();
            this.f6968b.Y2(MotionLayout.this.v());
            this.f6968b.a3();
            ViewGroup.LayoutParams layoutParams = MotionLayout.this.getLayoutParams();
            if (layoutParams != null) {
                if (layoutParams.width == -2) {
                    androidx.constraintlayout.core.widgets.d dVar2 = this.f6967a;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    dVar2.D1(dimensionBehaviour);
                    this.f6968b.D1(dimensionBehaviour);
                }
                if (layoutParams.height == -2) {
                    androidx.constraintlayout.core.widgets.d dVar3 = this.f6967a;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    dVar3.Y1(dimensionBehaviour2);
                    this.f6968b.Y1(dimensionBehaviour2);
                }
            }
        }

        public boolean i(int i10, int i11) {
            return (i10 == this.f6971e && i11 == this.f6972f) ? false : true;
        }

        public void j(int i10, int i11) {
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            MotionLayout motionLayout = MotionLayout.this;
            motionLayout.f6921td = mode;
            motionLayout.f6922ud = mode2;
            motionLayout.getOptimizationLevel();
            b(i10, i11);
            if (((MotionLayout.this.getParent() instanceof MotionLayout) && mode == 1073741824 && mode2 == 1073741824) ? false : true) {
                b(i10, i11);
                MotionLayout.this.f6916pd = this.f6967a.m0();
                MotionLayout.this.f6917qd = this.f6967a.D();
                MotionLayout.this.f6918rd = this.f6968b.m0();
                MotionLayout.this.f6920sd = this.f6968b.D();
                MotionLayout motionLayout2 = MotionLayout.this;
                motionLayout2.f6914od = (motionLayout2.f6916pd == motionLayout2.f6918rd && motionLayout2.f6917qd == motionLayout2.f6920sd) ? false : true;
            }
            MotionLayout motionLayout3 = MotionLayout.this;
            int i12 = motionLayout3.f6916pd;
            int i13 = motionLayout3.f6917qd;
            int i14 = motionLayout3.f6921td;
            if (i14 == Integer.MIN_VALUE || i14 == 0) {
                i12 = (int) (((float) i12) + (motionLayout3.f6925vd * ((float) (motionLayout3.f6918rd - i12))));
            }
            int i15 = i12;
            int i16 = motionLayout3.f6922ud;
            if (i16 == Integer.MIN_VALUE || i16 == 0) {
                i13 = (int) (((float) i13) + (motionLayout3.f6925vd * ((float) (motionLayout3.f6920sd - i13))));
            }
            MotionLayout.this.z(i10, i11, i15, i13, this.f6967a.P2() || this.f6968b.P2(), this.f6967a.N2() || this.f6968b.N2());
        }

        public void k() {
            j(MotionLayout.this.S, MotionLayout.this.W);
            MotionLayout.this.X0();
        }

        public void l(int i10, int i11) {
            this.f6971e = i10;
            this.f6972f = i11;
        }
    }

    protected interface i {
        void c();

        void clear();

        float d(int i10);

        void e(MotionEvent motionEvent);

        float f();

        float g();

        void h(int i10, float f10);

        float i(int i10);

        void j(int i10);
    }

    private static class j implements i {

        /* renamed from: b  reason: collision with root package name */
        private static j f6974b = new j();

        /* renamed from: a  reason: collision with root package name */
        VelocityTracker f6975a;

        private j() {
        }

        public static j a() {
            f6974b.f6975a = VelocityTracker.obtain();
            return f6974b;
        }

        public void c() {
            VelocityTracker velocityTracker = this.f6975a;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f6975a = null;
            }
        }

        public void clear() {
            VelocityTracker velocityTracker = this.f6975a;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }

        public float d(int i10) {
            if (this.f6975a != null) {
                return d(i10);
            }
            return 0.0f;
        }

        public void e(MotionEvent motionEvent) {
            VelocityTracker velocityTracker = this.f6975a;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
        }

        public float f() {
            VelocityTracker velocityTracker = this.f6975a;
            if (velocityTracker != null) {
                return velocityTracker.getYVelocity();
            }
            return 0.0f;
        }

        public float g() {
            VelocityTracker velocityTracker = this.f6975a;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity();
            }
            return 0.0f;
        }

        public void h(int i10, float f10) {
            VelocityTracker velocityTracker = this.f6975a;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i10, f10);
            }
        }

        public float i(int i10) {
            VelocityTracker velocityTracker = this.f6975a;
            if (velocityTracker != null) {
                return velocityTracker.getXVelocity(i10);
            }
            return 0.0f;
        }

        public void j(int i10) {
            VelocityTracker velocityTracker = this.f6975a;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(i10);
            }
        }
    }

    class k {

        /* renamed from: a  reason: collision with root package name */
        float f6976a = Float.NaN;

        /* renamed from: b  reason: collision with root package name */
        float f6977b = Float.NaN;

        /* renamed from: c  reason: collision with root package name */
        int f6978c = -1;

        /* renamed from: d  reason: collision with root package name */
        int f6979d = -1;

        /* renamed from: e  reason: collision with root package name */
        final String f6980e = "motion.progress";

        /* renamed from: f  reason: collision with root package name */
        final String f6981f = "motion.velocity";

        /* renamed from: g  reason: collision with root package name */
        final String f6982g = "motion.StartState";

        /* renamed from: h  reason: collision with root package name */
        final String f6983h = "motion.EndState";

        k() {
        }

        /* access modifiers changed from: package-private */
        public void a() {
            int i10 = this.f6978c;
            if (!(i10 == -1 && this.f6979d == -1)) {
                if (i10 == -1) {
                    MotionLayout.this.e1(this.f6979d);
                } else {
                    int i11 = this.f6979d;
                    if (i11 == -1) {
                        MotionLayout.this.setState(i10, -1, -1);
                    } else {
                        MotionLayout.this.setTransition(i10, i11);
                    }
                }
                MotionLayout.this.setState(TransitionState.SETUP);
            }
            if (!Float.isNaN(this.f6977b)) {
                MotionLayout.this.setProgress(this.f6976a, this.f6977b);
                this.f6976a = Float.NaN;
                this.f6977b = Float.NaN;
                this.f6978c = -1;
                this.f6979d = -1;
            } else if (!Float.isNaN(this.f6976a)) {
                MotionLayout.this.setProgress(this.f6976a);
            }
        }

        public Bundle b() {
            Bundle bundle = new Bundle();
            bundle.putFloat("motion.progress", this.f6976a);
            bundle.putFloat("motion.velocity", this.f6977b);
            bundle.putInt("motion.StartState", this.f6978c);
            bundle.putInt("motion.EndState", this.f6979d);
            return bundle;
        }

        public void c() {
            this.f6979d = MotionLayout.this.Q;
            this.f6978c = MotionLayout.this.M;
            this.f6977b = MotionLayout.this.getVelocity();
            this.f6976a = MotionLayout.this.getProgress();
        }

        public void d(int i10) {
            this.f6979d = i10;
        }

        public void e(float f10) {
            this.f6976a = f10;
        }

        public void f(int i10) {
            this.f6978c = i10;
        }

        public void g(Bundle bundle) {
            this.f6976a = bundle.getFloat("motion.progress");
            this.f6977b = bundle.getFloat("motion.velocity");
            this.f6978c = bundle.getInt("motion.StartState");
            this.f6979d = bundle.getInt("motion.EndState");
        }

        public void h(float f10) {
            this.f6977b = f10;
        }
    }

    public interface l {
        void a(MotionLayout motionLayout, int i10, int i11, float f10);

        void f(MotionLayout motionLayout, int i10);

        void g(MotionLayout motionLayout, int i10, int i11);

        void h(MotionLayout motionLayout, int i10, boolean z10, float f10);
    }

    public MotionLayout(@NonNull Context context) {
        super(context);
        I0((AttributeSet) null);
    }

    public MotionLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        I0(attributeSet);
    }

    public MotionLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        I0(attributeSet);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0039  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean H0(float r8, float r9, android.view.View r10, android.view.MotionEvent r11) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof android.view.ViewGroup
            r1 = 1
            if (r0 == 0) goto L_0x0036
            r0 = r10
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            int r2 = r0.getChildCount()
            int r2 = r2 - r1
        L_0x000d:
            if (r2 < 0) goto L_0x0036
            android.view.View r3 = r0.getChildAt(r2)
            int r4 = r3.getLeft()
            float r4 = (float) r4
            float r4 = r4 + r8
            int r5 = r10.getScrollX()
            float r5 = (float) r5
            float r4 = r4 - r5
            int r5 = r3.getTop()
            float r5 = (float) r5
            float r5 = r5 + r9
            int r6 = r10.getScrollY()
            float r6 = (float) r6
            float r5 = r5 - r6
            boolean r3 = r7.H0(r4, r5, r3, r11)
            if (r3 == 0) goto L_0x0033
            r0 = r1
            goto L_0x0037
        L_0x0033:
            int r2 = r2 + -1
            goto L_0x000d
        L_0x0036:
            r0 = 0
        L_0x0037:
            if (r0 != 0) goto L_0x0075
            android.graphics.RectF r2 = r7.Nd
            int r3 = r10.getRight()
            float r3 = (float) r3
            float r3 = r3 + r8
            int r4 = r10.getLeft()
            float r4 = (float) r4
            float r3 = r3 - r4
            int r4 = r10.getBottom()
            float r4 = (float) r4
            float r4 = r4 + r9
            int r5 = r10.getTop()
            float r5 = (float) r5
            float r4 = r4 - r5
            r2.set(r8, r9, r3, r4)
            int r2 = r11.getAction()
            if (r2 != 0) goto L_0x006c
            android.graphics.RectF r2 = r7.Nd
            float r3 = r11.getX()
            float r4 = r11.getY()
            boolean r2 = r2.contains(r3, r4)
            if (r2 == 0) goto L_0x0075
        L_0x006c:
            float r8 = -r8
            float r9 = -r9
            boolean r8 = r7.g0(r10, r11, r8, r9)
            if (r8 == 0) goto L_0x0075
            goto L_0x0076
        L_0x0075:
            r1 = r0
        L_0x0076:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.H0(float, float, android.view.View, android.view.MotionEvent):boolean");
    }

    private void I0(AttributeSet attributeSet) {
        s sVar;
        int i10;
        f6887be = isInEditMode();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, e.m.MotionLayout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            boolean z10 = true;
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = obtainStyledAttributes.getIndex(i11);
                if (index == e.m.MotionLayout_layoutDescription) {
                    this.I = new s(getContext(), this, obtainStyledAttributes.getResourceId(index, -1));
                } else if (index == e.m.MotionLayout_currentState) {
                    this.P = obtainStyledAttributes.getResourceId(index, -1);
                } else if (index == e.m.MotionLayout_motionProgress) {
                    this.f6907i2 = obtainStyledAttributes.getFloat(index, 0.0f);
                    this.f6926w2 = true;
                } else if (index == e.m.MotionLayout_applyMotionScene) {
                    z10 = obtainStyledAttributes.getBoolean(index, z10);
                } else {
                    if (index == e.m.MotionLayout_showPaths) {
                        if (this.f6927w3 == 0) {
                            i10 = obtainStyledAttributes.getBoolean(index, false) ? 2 : 0;
                        }
                    } else if (index == e.m.MotionLayout_motionDebug) {
                        i10 = obtainStyledAttributes.getInt(index, 0);
                    }
                    this.f6927w3 = i10;
                }
            }
            obtainStyledAttributes.recycle();
            if (this.I == null) {
                Log.e(Zd, "WARNING NO app:layoutDescription tag");
            }
            if (!z10) {
                this.I = null;
            }
        }
        if (this.f6927w3 != 0) {
            h0();
        }
        if (this.P == -1 && (sVar = this.I) != null) {
            this.P = sVar.N();
            this.M = this.I.N();
            this.Q = this.I.u();
        }
    }

    private void R0() {
        CopyOnWriteArrayList<l> copyOnWriteArrayList;
        if (this.f6933y2 != null || ((copyOnWriteArrayList = this.f6905hd) != null && !copyOnWriteArrayList.isEmpty())) {
            this.f6913nd = false;
            Iterator<Integer> it2 = this.Qd.iterator();
            while (it2.hasNext()) {
                Integer next = it2.next();
                l lVar = this.f6933y2;
                if (lVar != null) {
                    lVar.f(this, next.intValue());
                }
                CopyOnWriteArrayList<l> copyOnWriteArrayList2 = this.f6905hd;
                if (copyOnWriteArrayList2 != null) {
                    Iterator<l> it3 = copyOnWriteArrayList2.iterator();
                    while (it3.hasNext()) {
                        it3.next().f(this, next.intValue());
                    }
                }
            }
            this.Qd.clear();
        }
    }

    /* access modifiers changed from: private */
    public void X0() {
        int childCount = getChildCount();
        this.Ld.a();
        boolean z10 = true;
        this.f6926w2 = true;
        SparseArray sparseArray = new SparseArray();
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            sparseArray.put(childAt.getId(), this.f6906i1.get(childAt));
        }
        int width = getWidth();
        int height = getHeight();
        int m10 = this.I.m();
        if (m10 != -1) {
            for (int i12 = 0; i12 < childCount; i12++) {
                o oVar = this.f6906i1.get(getChildAt(i12));
                if (oVar != null) {
                    oVar.U(m10);
                }
            }
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = new int[this.f6906i1.size()];
        int i13 = 0;
        for (int i14 = 0; i14 < childCount; i14++) {
            o oVar2 = this.f6906i1.get(getChildAt(i14));
            if (oVar2.k() != -1) {
                sparseBooleanArray.put(oVar2.k(), true);
                iArr[i13] = oVar2.k();
                i13++;
            }
        }
        if (this.f6904gd != null) {
            for (int i15 = 0; i15 < i13; i15++) {
                o oVar3 = this.f6906i1.get(findViewById(iArr[i15]));
                if (oVar3 != null) {
                    this.I.z(oVar3);
                }
            }
            Iterator<MotionHelper> it2 = this.f6904gd.iterator();
            while (it2.hasNext()) {
                it2.next().c(this, this.f6906i1);
            }
            for (int i16 = 0; i16 < i13; i16++) {
                o oVar4 = this.f6906i1.get(findViewById(iArr[i16]));
                if (oVar4 != null) {
                    oVar4.a0(width, height, this.f6929x1, getNanoTime());
                }
            }
        } else {
            for (int i17 = 0; i17 < i13; i17++) {
                o oVar5 = this.f6906i1.get(findViewById(iArr[i17]));
                if (oVar5 != null) {
                    this.I.z(oVar5);
                    oVar5.a0(width, height, this.f6929x1, getNanoTime());
                }
            }
        }
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt2 = getChildAt(i18);
            o oVar6 = this.f6906i1.get(childAt2);
            if (!sparseBooleanArray.get(childAt2.getId()) && oVar6 != null) {
                this.I.z(oVar6);
                oVar6.a0(width, height, this.f6929x1, getNanoTime());
            }
        }
        float M2 = this.I.M();
        if (M2 != 0.0f) {
            boolean z11 = ((double) M2) < 0.0d;
            float abs = Math.abs(M2);
            float f10 = -3.4028235E38f;
            float f11 = Float.MAX_VALUE;
            int i19 = 0;
            float f12 = -3.4028235E38f;
            float f13 = Float.MAX_VALUE;
            while (true) {
                if (i19 >= childCount) {
                    z10 = false;
                    break;
                }
                o oVar7 = this.f6906i1.get(getChildAt(i19));
                if (!Float.isNaN(oVar7.f7214m)) {
                    break;
                }
                float t10 = oVar7.t();
                float u10 = oVar7.u();
                float f14 = z11 ? u10 - t10 : u10 + t10;
                f13 = Math.min(f13, f14);
                f12 = Math.max(f12, f14);
                i19++;
            }
            if (z10) {
                for (int i20 = 0; i20 < childCount; i20++) {
                    o oVar8 = this.f6906i1.get(getChildAt(i20));
                    if (!Float.isNaN(oVar8.f7214m)) {
                        f11 = Math.min(f11, oVar8.f7214m);
                        f10 = Math.max(f10, oVar8.f7214m);
                    }
                }
                while (i10 < childCount) {
                    o oVar9 = this.f6906i1.get(getChildAt(i10));
                    if (!Float.isNaN(oVar9.f7214m)) {
                        oVar9.f7216o = 1.0f / (1.0f - abs);
                        float f15 = oVar9.f7214m;
                        oVar9.f7215n = abs - (z11 ? ((f10 - f15) / (f10 - f11)) * abs : ((f15 - f11) * abs) / (f10 - f11));
                    }
                    i10++;
                }
                return;
            }
            while (i10 < childCount) {
                o oVar10 = this.f6906i1.get(getChildAt(i10));
                float t11 = oVar10.t();
                float u11 = oVar10.u();
                float f16 = z11 ? u11 - t11 : u11 + t11;
                oVar10.f7216o = 1.0f / (1.0f - abs);
                oVar10.f7215n = abs - (((f16 - f13) * abs) / (f12 - f13));
                i10++;
            }
        }
    }

    /* access modifiers changed from: private */
    public Rect Y0(ConstraintWidget constraintWidget) {
        this.Id.top = constraintWidget.p0();
        this.Id.left = constraintWidget.o0();
        Rect rect = this.Id;
        int m02 = constraintWidget.m0();
        Rect rect2 = this.Id;
        rect.right = m02 + rect2.left;
        int D = constraintWidget.D();
        Rect rect3 = this.Id;
        rect2.bottom = D + rect3.top;
        return rect3;
    }

    private boolean g0(View view, MotionEvent motionEvent, float f10, float f11) {
        Matrix matrix = view.getMatrix();
        if (matrix.isIdentity()) {
            motionEvent.offsetLocation(f10, f11);
            boolean onTouchEvent = view.onTouchEvent(motionEvent);
            motionEvent.offsetLocation(-f10, -f11);
            return onTouchEvent;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(f10, f11);
        if (this.Pd == null) {
            this.Pd = new Matrix();
        }
        matrix.invert(this.Pd);
        obtain.transform(this.Pd);
        boolean onTouchEvent2 = view.onTouchEvent(obtain);
        obtain.recycle();
        return onTouchEvent2;
    }

    private void h0() {
        s sVar = this.I;
        if (sVar == null) {
            Log.e(Zd, "CHECK: motion scene not set! set \"app:layoutDescription=\"@xml/file\"");
            return;
        }
        int N = sVar.N();
        s sVar2 = this.I;
        i0(N, sVar2.o(sVar2.N()));
        SparseIntArray sparseIntArray = new SparseIntArray();
        SparseIntArray sparseIntArray2 = new SparseIntArray();
        Iterator<s.b> it2 = this.I.s().iterator();
        while (it2.hasNext()) {
            s.b next = it2.next();
            if (next == this.I.f7262c) {
                Log.v(Zd, "CHECK: CURRENT");
            }
            j0(next);
            int I2 = next.I();
            int B = next.B();
            String i10 = c.i(getContext(), I2);
            String i11 = c.i(getContext(), B);
            if (sparseIntArray.get(I2) == B) {
                Log.e(Zd, "CHECK: two transitions with the same start and end " + i10 + "->" + i11);
            }
            if (sparseIntArray2.get(B) == I2) {
                Log.e(Zd, "CHECK: you can't have reverse transitions" + i10 + "->" + i11);
            }
            sparseIntArray.put(I2, B);
            sparseIntArray2.put(B, I2);
            if (this.I.o(I2) == null) {
                Log.e(Zd, " no such constraintSetStart " + i10);
            }
            if (this.I.o(B) == null) {
                Log.e(Zd, " no such constraintSetEnd " + i10);
            }
        }
    }

    private void i0(int i10, androidx.constraintlayout.widget.c cVar) {
        String i11 = c.i(getContext(), i10);
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            int id2 = childAt.getId();
            if (id2 == -1) {
                Log.w(Zd, "CHECK: " + i11 + " ALL VIEWS SHOULD HAVE ID's " + childAt.getClass().getName() + " does not!");
            }
            if (cVar.k0(id2) == null) {
                Log.w(Zd, "CHECK: " + i11 + " NO CONSTRAINTS for " + c.k(childAt));
            }
        }
        int[] o02 = cVar.o0();
        for (int i13 = 0; i13 < o02.length; i13++) {
            int i14 = o02[i13];
            String i15 = c.i(getContext(), i14);
            if (findViewById(o02[i13]) == null) {
                Log.w(Zd, "CHECK: " + i11 + " NO View matches id " + i15);
            }
            if (cVar.n0(i14) == -1) {
                Log.w(Zd, "CHECK: " + i11 + "(" + i15 + ") no LAYOUT_HEIGHT");
            }
            if (cVar.u0(i14) == -1) {
                Log.w(Zd, "CHECK: " + i11 + "(" + i15 + ") no LAYOUT_HEIGHT");
            }
        }
    }

    private void j0(s.b bVar) {
        if (bVar.I() == bVar.B()) {
            Log.e(Zd, "CHECK: start and end constraint set should not be the same!");
        }
    }

    private void l0() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            o oVar = this.f6906i1.get(childAt);
            if (oVar != null) {
                oVar.V(childAt);
            }
        }
    }

    @SuppressLint({"LogConditional"})
    private void m0() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            Log.v(Zd, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + c.g() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + c.k(this) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + c.i(getContext(), this.P) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + c.k(childAt) + childAt.getLeft() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + childAt.getTop());
        }
    }

    private static boolean m1(float f10, float f11, float f12) {
        if (f10 > 0.0f) {
            float f13 = f10 / f12;
            return f11 + ((f10 * f13) - (((f12 * f13) * f13) / 2.0f)) > 1.0f;
        }
        float f14 = (-f10) / f12;
        return f11 + ((f10 * f14) + (((f12 * f14) * f14) / 2.0f)) < 0.0f;
    }

    private void v0() {
        boolean z10;
        float signum = Math.signum(this.f6907i2 - this.V1);
        long nanoTime = getNanoTime();
        Interpolator interpolator = this.J;
        float f10 = this.V1 + (!(interpolator instanceof androidx.constraintlayout.motion.utils.b) ? ((((float) (nanoTime - this.f6899b2)) * signum) * 1.0E-9f) / this.f6929x1 : 0.0f);
        if (this.f6924v2) {
            f10 = this.f6907i2;
        }
        int i10 = (signum > 0.0f ? 1 : (signum == 0.0f ? 0 : -1));
        if ((i10 <= 0 || f10 < this.f6907i2) && (signum > 0.0f || f10 > this.f6907i2)) {
            z10 = false;
        } else {
            f10 = this.f6907i2;
            z10 = true;
        }
        if (interpolator != null && !z10) {
            f10 = this.M3 ? interpolator.getInterpolation(((float) (nanoTime - this.f6923v1)) * 1.0E-9f) : interpolator.getInterpolation(f10);
        }
        if ((i10 > 0 && f10 >= this.f6907i2) || (signum <= 0.0f && f10 <= this.f6907i2)) {
            f10 = this.f6907i2;
        }
        this.f6925vd = f10;
        int childCount = getChildCount();
        long nanoTime2 = getNanoTime();
        Interpolator interpolator2 = this.K;
        if (interpolator2 != null) {
            f10 = interpolator2.getInterpolation(f10);
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            o oVar = this.f6906i1.get(childAt);
            if (oVar != null) {
                oVar.L(childAt, f10, nanoTime2, this.f6928wd);
            }
        }
        if (this.f6914od) {
            requestLayout();
        }
    }

    private void w0() {
        CopyOnWriteArrayList<l> copyOnWriteArrayList;
        if ((this.f6933y2 != null || ((copyOnWriteArrayList = this.f6905hd) != null && !copyOnWriteArrayList.isEmpty())) && this.f6912md != this.f6932y1) {
            if (this.f6911ld != -1) {
                l lVar = this.f6933y2;
                if (lVar != null) {
                    lVar.g(this, this.M, this.Q);
                }
                CopyOnWriteArrayList<l> copyOnWriteArrayList2 = this.f6905hd;
                if (copyOnWriteArrayList2 != null) {
                    Iterator<l> it2 = copyOnWriteArrayList2.iterator();
                    while (it2.hasNext()) {
                        it2.next().g(this, this.M, this.Q);
                    }
                }
                this.f6913nd = true;
            }
            this.f6911ld = -1;
            float f10 = this.f6932y1;
            this.f6912md = f10;
            l lVar2 = this.f6933y2;
            if (lVar2 != null) {
                lVar2.a(this, this.M, this.Q, f10);
            }
            CopyOnWriteArrayList<l> copyOnWriteArrayList3 = this.f6905hd;
            if (copyOnWriteArrayList3 != null) {
                Iterator<l> it3 = copyOnWriteArrayList3.iterator();
                while (it3.hasNext()) {
                    it3.next().a(this, this.M, this.Q, this.f6932y1);
                }
            }
            this.f6913nd = true;
        }
    }

    private void y0(MotionLayout motionLayout, int i10, int i11) {
        l lVar = this.f6933y2;
        if (lVar != null) {
            lVar.g(this, i10, i11);
        }
        CopyOnWriteArrayList<l> copyOnWriteArrayList = this.f6905hd;
        if (copyOnWriteArrayList != null) {
            Iterator<l> it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                it2.next().g(motionLayout, i10, i11);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void A0(int i10, float f10, float f11, float f12, float[] fArr) {
        String str;
        HashMap<View, o> hashMap = this.f6906i1;
        View p10 = p(i10);
        o oVar = hashMap.get(p10);
        if (oVar != null) {
            oVar.p(f10, f11, f12, fArr);
            float y10 = p10.getY();
            this.O2 = f10;
            this.V2 = y10;
            return;
        }
        if (p10 == null) {
            str = "" + i10;
        } else {
            str = p10.getContext().getResources().getResourceName(i10);
        }
        Log.w(Zd, "WARNING could not find view id " + str);
    }

    public androidx.constraintlayout.widget.c B0(int i10) {
        s sVar = this.I;
        if (sVar == null) {
            return null;
        }
        return sVar.o(i10);
    }

    /* access modifiers changed from: package-private */
    public String C0(int i10) {
        s sVar = this.I;
        if (sVar == null) {
            return null;
        }
        return sVar.X(i10);
    }

    public void D0(boolean z10) {
        this.f6927w3 = z10 ? 2 : 1;
        invalidate();
    }

    /* access modifiers changed from: package-private */
    public o E0(int i10) {
        return this.f6906i1.get(findViewById(i10));
    }

    public s.b F0(int i10) {
        return this.I.O(i10);
    }

    public void G0(View view, float f10, float f11, float[] fArr, int i10) {
        float f12;
        float f13 = this.L;
        float f14 = this.V1;
        if (this.J != null) {
            float signum = Math.signum(this.f6907i2 - f14);
            float interpolation = this.J.getInterpolation(this.V1 + f6896ke);
            f12 = this.J.getInterpolation(this.V1);
            f13 = (signum * ((interpolation - f12) / f6896ke)) / this.f6929x1;
        } else {
            f12 = f14;
        }
        Interpolator interpolator = this.J;
        if (interpolator instanceof q) {
            f13 = ((q) interpolator).a();
        }
        o oVar = this.f6906i1.get(view);
        if ((i10 & 1) == 0) {
            oVar.C(f12, view.getWidth(), view.getHeight(), f10, f11, fArr);
        } else {
            oVar.p(f12, f10, f11, fArr);
        }
        if (i10 < 2) {
            fArr[0] = fArr[0] * f13;
            fArr[1] = fArr[1] * f13;
        }
    }

    public boolean J0() {
        return this.Jd;
    }

    public boolean K0() {
        return this.Cd;
    }

    public boolean L0() {
        return this.f6898b1;
    }

    public boolean M0(int i10) {
        s sVar = this.I;
        if (sVar != null) {
            return sVar.U(i10);
        }
        return false;
    }

    public void N0(int i10) {
        float f10;
        if (!isAttachedToWindow()) {
            this.P = i10;
        }
        if (this.M == i10) {
            f10 = 0.0f;
        } else if (this.Q == i10) {
            f10 = 1.0f;
        } else {
            setTransition(i10, i10);
            return;
        }
        setProgress(f10);
    }

    /* access modifiers changed from: package-private */
    public int O0(String str) {
        s sVar = this.I;
        if (sVar == null) {
            return 0;
        }
        return sVar.W(str);
    }

    /* access modifiers changed from: protected */
    public i P0() {
        return j.a();
    }

    /* access modifiers changed from: package-private */
    public void Q0() {
        s sVar = this.I;
        if (sVar != null) {
            if (sVar.i(this, this.P)) {
                requestLayout();
                return;
            }
            int i10 = this.P;
            if (i10 != -1) {
                this.I.f(this, i10);
            }
            if (this.I.r0()) {
                this.I.p0();
            }
        }
    }

    @Deprecated
    public void S0() {
        Log.e(Zd, "This method is deprecated. Please call rebuildScene() instead.");
        T0();
    }

    public void T0() {
        this.Ld.k();
        invalidate();
    }

    public boolean U0(l lVar) {
        CopyOnWriteArrayList<l> copyOnWriteArrayList = this.f6905hd;
        if (copyOnWriteArrayList == null) {
            return false;
        }
        return copyOnWriteArrayList.remove(lVar);
    }

    @RequiresApi(api = 17)
    public void V0(int i10, int i11) {
        int i12 = 1;
        this.Cd = true;
        this.Fd = getWidth();
        this.Gd = getHeight();
        int rotation = getDisplay().getRotation();
        if ((rotation + 1) % 4 <= (this.Hd + 1) % 4) {
            i12 = 2;
        }
        this.Dd = i12;
        this.Hd = rotation;
        int childCount = getChildCount();
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            androidx.constraintlayout.motion.utils.e eVar = this.Ed.get(childAt);
            if (eVar == null) {
                eVar = new androidx.constraintlayout.motion.utils.e();
                this.Ed.put(childAt, eVar);
            }
            eVar.a(childAt);
        }
        this.M = -1;
        this.Q = i10;
        this.I.n0(-1, i10);
        this.Ld.h(this.f7554c, (androidx.constraintlayout.widget.c) null, this.I.o(this.Q));
        this.f6932y1 = 0.0f;
        this.V1 = 0.0f;
        invalidate();
        c1(new b());
        if (i11 > 0) {
            this.f6929x1 = ((float) i11) / 1000.0f;
        }
    }

    public void W0(int i10) {
        if (getCurrentState() == -1) {
            e1(i10);
            return;
        }
        int[] iArr = this.Ad;
        if (iArr == null) {
            this.Ad = new int[4];
        } else if (iArr.length <= this.Bd) {
            this.Ad = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.Ad;
        int i11 = this.Bd;
        this.Bd = i11 + 1;
        iArr2[i11] = i10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0037, code lost:
        if (r10 != 7) goto L_0x00cf;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Z0(int r10, float r11, float r12) {
        /*
            r9 = this;
            androidx.constraintlayout.motion.widget.s r0 = r9.I
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            float r0 = r9.V1
            int r0 = (r0 > r11 ? 1 : (r0 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x000c
            return
        L_0x000c:
            r0 = 1
            r9.M3 = r0
            long r1 = r9.getNanoTime()
            r9.f6923v1 = r1
            androidx.constraintlayout.motion.widget.s r1 = r9.I
            int r1 = r1.t()
            float r1 = (float) r1
            r2 = 1148846080(0x447a0000, float:1000.0)
            float r1 = r1 / r2
            r9.f6929x1 = r1
            r9.f6907i2 = r11
            r9.f6926w2 = r0
            r1 = 0
            r2 = 7
            r3 = 6
            r4 = 2
            if (r10 == 0) goto L_0x007e
            if (r10 == r0) goto L_0x007e
            if (r10 == r4) goto L_0x007e
            r5 = 4
            if (r10 == r5) goto L_0x006c
            r5 = 5
            if (r10 == r5) goto L_0x003b
            if (r10 == r3) goto L_0x007e
            if (r10 == r2) goto L_0x007e
            goto L_0x00cf
        L_0x003b:
            float r10 = r9.V1
            androidx.constraintlayout.motion.widget.s r0 = r9.I
            float r0 = r0.B()
            boolean r10 = m1(r12, r10, r0)
            if (r10 == 0) goto L_0x004a
            goto L_0x006c
        L_0x004a:
            androidx.constraintlayout.motion.utils.b r2 = r9.E4
            float r3 = r9.V1
            float r6 = r9.f6929x1
            androidx.constraintlayout.motion.widget.s r10 = r9.I
            float r7 = r10.B()
            androidx.constraintlayout.motion.widget.s r10 = r9.I
            float r8 = r10.C()
            r4 = r11
            r5 = r12
            r2.b(r3, r4, r5, r6, r7, r8)
            r9.L = r1
        L_0x0063:
            int r10 = r9.P
            r9.f6907i2 = r11
            r9.P = r10
            androidx.constraintlayout.motion.utils.b r10 = r9.E4
            goto L_0x007b
        L_0x006c:
            androidx.constraintlayout.motion.widget.MotionLayout$f r10 = r9.M4
            float r11 = r9.V1
            androidx.constraintlayout.motion.widget.s r0 = r9.I
            float r0 = r0.B()
            r10.b(r12, r11, r0)
            androidx.constraintlayout.motion.widget.MotionLayout$f r10 = r9.M4
        L_0x007b:
            r9.J = r10
            goto L_0x00cf
        L_0x007e:
            if (r10 == r0) goto L_0x008a
            if (r10 != r2) goto L_0x0083
            goto L_0x008a
        L_0x0083:
            if (r10 == r4) goto L_0x0087
            if (r10 != r3) goto L_0x008b
        L_0x0087:
            r11 = 1065353216(0x3f800000, float:1.0)
            goto L_0x008b
        L_0x008a:
            r11 = r1
        L_0x008b:
            androidx.constraintlayout.motion.widget.s r10 = r9.I
            int r10 = r10.n()
            androidx.constraintlayout.motion.utils.b r0 = r9.E4
            float r1 = r9.V1
            if (r10 != 0) goto L_0x00ab
            float r4 = r9.f6929x1
            androidx.constraintlayout.motion.widget.s r10 = r9.I
            float r5 = r10.B()
            androidx.constraintlayout.motion.widget.s r10 = r9.I
            float r6 = r10.C()
            r2 = r11
            r3 = r12
            r0.b(r1, r2, r3, r4, r5, r6)
            goto L_0x0063
        L_0x00ab:
            androidx.constraintlayout.motion.widget.s r10 = r9.I
            float r4 = r10.J()
            androidx.constraintlayout.motion.widget.s r10 = r9.I
            float r5 = r10.K()
            androidx.constraintlayout.motion.widget.s r10 = r9.I
            float r6 = r10.I()
            androidx.constraintlayout.motion.widget.s r10 = r9.I
            float r7 = r10.L()
            androidx.constraintlayout.motion.widget.s r10 = r9.I
            int r8 = r10.H()
            r2 = r11
            r3 = r12
            r0.f(r1, r2, r3, r4, r5, r6, r7, r8)
            goto L_0x0063
        L_0x00cf:
            r10 = 0
            r9.f6924v2 = r10
            long r10 = r9.getNanoTime()
            r9.f6923v1 = r10
            r9.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.Z0(int, float, float):void");
    }

    public void a1(float f10, float f11) {
        if (this.I != null && this.V1 != f10) {
            this.M3 = true;
            this.f6923v1 = getNanoTime();
            this.f6929x1 = ((float) this.I.t()) / 1000.0f;
            this.f6907i2 = f10;
            this.f6926w2 = true;
            this.E4.f(this.V1, f10, f11, this.I.J(), this.I.K(), this.I.I(), this.I.L(), this.I.H());
            int i10 = this.P;
            this.f6907i2 = f10;
            this.P = i10;
            this.J = this.E4;
            this.f6924v2 = false;
            this.f6923v1 = getNanoTime();
            invalidate();
        }
    }

    public void b1() {
        e0(1.0f);
        this.f6935zd = null;
    }

    public void c1(Runnable runnable) {
        e0(1.0f);
        this.f6935zd = runnable;
    }

    public void d0(l lVar) {
        if (this.f6905hd == null) {
            this.f6905hd = new CopyOnWriteArrayList<>();
        }
        this.f6905hd.add(lVar);
    }

    public void d1() {
        e0(0.0f);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00c4  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00c7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void dispatchDraw(android.graphics.Canvas r10) {
        /*
            r9 = this;
            java.util.ArrayList<androidx.constraintlayout.motion.widget.MotionHelper> r0 = r9.f6904gd
            if (r0 == 0) goto L_0x0018
            java.util.Iterator r0 = r0.iterator()
        L_0x0008:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0018
            java.lang.Object r1 = r0.next()
            androidx.constraintlayout.motion.widget.MotionHelper r1 = (androidx.constraintlayout.motion.widget.MotionHelper) r1
            r1.d(r10)
            goto L_0x0008
        L_0x0018:
            r0 = 0
            r9.u0(r0)
            androidx.constraintlayout.motion.widget.s r1 = r9.I
            if (r1 == 0) goto L_0x0027
            androidx.constraintlayout.motion.widget.a0 r1 = r1.f7278s
            if (r1 == 0) goto L_0x0027
            r1.d()
        L_0x0027:
            super.dispatchDraw(r10)
            androidx.constraintlayout.motion.widget.s r1 = r9.I
            if (r1 != 0) goto L_0x002f
            return
        L_0x002f:
            int r1 = r9.f6927w3
            r2 = 1
            r1 = r1 & r2
            if (r1 != r2) goto L_0x00f3
            boolean r1 = r9.isInEditMode()
            if (r1 != 0) goto L_0x00f3
            int r1 = r9.f6908id
            int r1 = r1 + r2
            r9.f6908id = r1
            long r3 = r9.getNanoTime()
            long r5 = r9.f6909jd
            r7 = -1
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 == 0) goto L_0x0068
            long r5 = r3 - r5
            r7 = 200000000(0xbebc200, double:9.8813129E-316)
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 <= 0) goto L_0x006a
            int r1 = r9.f6908id
            float r1 = (float) r1
            float r5 = (float) r5
            r6 = 814313567(0x3089705f, float:1.0E-9)
            float r5 = r5 * r6
            float r1 = r1 / r5
            r5 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 * r5
            int r1 = (int) r1
            float r1 = (float) r1
            float r1 = r1 / r5
            r9.f6910kd = r1
            r9.f6908id = r0
        L_0x0068:
            r9.f6909jd = r3
        L_0x006a:
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            r1 = 1109917696(0x42280000, float:42.0)
            r0.setTextSize(r1)
            float r1 = r9.getProgress()
            r3 = 1148846080(0x447a0000, float:1000.0)
            float r1 = r1 * r3
            int r1 = (int) r1
            float r1 = (float) r1
            r3 = 1092616192(0x41200000, float:10.0)
            float r1 = r1 / r3
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            float r5 = r9.f6910kd
            r4.append(r5)
            java.lang.String r5 = " fps "
            r4.append(r5)
            int r5 = r9.M
            java.lang.String r5 = androidx.constraintlayout.motion.widget.c.l(r9, r5)
            r4.append(r5)
            java.lang.String r5 = " -> "
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r4)
            int r4 = r9.Q
            java.lang.String r4 = androidx.constraintlayout.motion.widget.c.l(r9, r4)
            r5.append(r4)
            java.lang.String r4 = " (progress: "
            r5.append(r4)
            r5.append(r1)
            java.lang.String r1 = " ) state="
            r5.append(r1)
            int r1 = r9.P
            r4 = -1
            if (r1 != r4) goto L_0x00c7
            java.lang.String r1 = "undefined"
            goto L_0x00cb
        L_0x00c7:
            java.lang.String r1 = androidx.constraintlayout.motion.widget.c.l(r9, r1)
        L_0x00cb:
            r5.append(r1)
            java.lang.String r1 = r5.toString()
            r4 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r0.setColor(r4)
            int r4 = r9.getHeight()
            int r4 = r4 + -29
            float r4 = (float) r4
            r5 = 1093664768(0x41300000, float:11.0)
            r10.drawText(r1, r5, r4, r0)
            r4 = -7864184(0xffffffffff880088, float:NaN)
            r0.setColor(r4)
            int r4 = r9.getHeight()
            int r4 = r4 + -30
            float r4 = (float) r4
            r10.drawText(r1, r3, r4, r0)
        L_0x00f3:
            int r0 = r9.f6927w3
            if (r0 <= r2) goto L_0x0111
            androidx.constraintlayout.motion.widget.MotionLayout$g r0 = r9.E3
            if (r0 != 0) goto L_0x0102
            androidx.constraintlayout.motion.widget.MotionLayout$g r0 = new androidx.constraintlayout.motion.widget.MotionLayout$g
            r0.<init>()
            r9.E3 = r0
        L_0x0102:
            androidx.constraintlayout.motion.widget.MotionLayout$g r0 = r9.E3
            java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.o> r1 = r9.f6906i1
            androidx.constraintlayout.motion.widget.s r2 = r9.I
            int r2 = r2.t()
            int r3 = r9.f6927w3
            r0.a(r10, r1, r2, r3)
        L_0x0111:
            java.util.ArrayList<androidx.constraintlayout.motion.widget.MotionHelper> r0 = r9.f6904gd
            if (r0 == 0) goto L_0x0129
            java.util.Iterator r0 = r0.iterator()
        L_0x0119:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0129
            java.lang.Object r1 = r0.next()
            androidx.constraintlayout.motion.widget.MotionHelper r1 = (androidx.constraintlayout.motion.widget.MotionHelper) r1
            r1.e(r10)
            goto L_0x0119
        L_0x0129:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.dispatchDraw(android.graphics.Canvas):void");
    }

    /* access modifiers changed from: package-private */
    public void e0(float f10) {
        s sVar = this.I;
        if (sVar != null) {
            float f11 = this.V1;
            float f12 = this.f6932y1;
            if (f11 != f12 && this.f6924v2) {
                this.V1 = f12;
            }
            float f13 = this.V1;
            if (f13 != f10) {
                this.M3 = false;
                this.f6907i2 = f10;
                this.f6929x1 = ((float) sVar.t()) / 1000.0f;
                setProgress(this.f6907i2);
                this.J = null;
                this.K = this.I.x();
                this.f6924v2 = false;
                this.f6923v1 = getNanoTime();
                this.f6926w2 = true;
                this.f6932y1 = f13;
                this.V1 = f13;
                invalidate();
            }
        }
    }

    public void e1(int i10) {
        if (!isAttachedToWindow()) {
            if (this.f6934yd == null) {
                this.f6934yd = new k();
            }
            this.f6934yd.d(i10);
            return;
        }
        g1(i10, -1, -1);
    }

    public boolean f0(int i10, o oVar) {
        s sVar = this.I;
        if (sVar != null) {
            return sVar.h(i10, oVar);
        }
        return false;
    }

    public void f1(int i10, int i11) {
        if (!isAttachedToWindow()) {
            if (this.f6934yd == null) {
                this.f6934yd = new k();
            }
            this.f6934yd.d(i10);
            return;
        }
        h1(i10, -1, -1, i11);
    }

    public void g1(int i10, int i11, int i12) {
        h1(i10, i11, i12, -1);
    }

    public int[] getConstraintSetIds() {
        s sVar = this.I;
        if (sVar == null) {
            return null;
        }
        return sVar.r();
    }

    public int getCurrentState() {
        return this.P;
    }

    public ArrayList<s.b> getDefinedTransitions() {
        s sVar = this.I;
        if (sVar == null) {
            return null;
        }
        return sVar.s();
    }

    public d getDesignTool() {
        if (this.S4 == null) {
            this.S4 = new d(this);
        }
        return this.S4;
    }

    public int getEndState() {
        return this.Q;
    }

    /* access modifiers changed from: protected */
    public long getNanoTime() {
        return System.nanoTime();
    }

    public float getProgress() {
        return this.V1;
    }

    public s getScene() {
        return this.I;
    }

    public int getStartState() {
        return this.M;
    }

    public float getTargetPosition() {
        return this.f6907i2;
    }

    public Bundle getTransitionState() {
        if (this.f6934yd == null) {
            this.f6934yd = new k();
        }
        this.f6934yd.c();
        return this.f6934yd.b();
    }

    public long getTransitionTimeMs() {
        s sVar = this.I;
        if (sVar != null) {
            this.f6929x1 = ((float) sVar.t()) / 1000.0f;
        }
        return (long) (this.f6929x1 * 1000.0f);
    }

    public float getVelocity() {
        return this.L;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0091, code lost:
        if (r14 > 0) goto L_0x008c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void h1(int r11, int r12, int r13, int r14) {
        /*
            r10 = this;
            androidx.constraintlayout.motion.widget.s r0 = r10.I
            r1 = -1
            if (r0 == 0) goto L_0x0014
            androidx.constraintlayout.widget.g r0 = r0.f7261b
            if (r0 == 0) goto L_0x0014
            int r2 = r10.P
            float r12 = (float) r12
            float r13 = (float) r13
            int r12 = r0.a(r2, r11, r12, r13)
            if (r12 == r1) goto L_0x0014
            r11 = r12
        L_0x0014:
            int r12 = r10.P
            if (r12 != r11) goto L_0x0019
            return
        L_0x0019:
            int r13 = r10.M
            r0 = 1148846080(0x447a0000, float:1000.0)
            r2 = 0
            if (r13 != r11) goto L_0x002a
            r10.e0(r2)
            if (r14 <= 0) goto L_0x0029
            float r11 = (float) r14
            float r11 = r11 / r0
            r10.f6929x1 = r11
        L_0x0029:
            return
        L_0x002a:
            int r13 = r10.Q
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r13 != r11) goto L_0x003a
            r10.e0(r3)
            if (r14 <= 0) goto L_0x0039
            float r11 = (float) r14
            float r11 = r11 / r0
            r10.f6929x1 = r11
        L_0x0039:
            return
        L_0x003a:
            r10.Q = r11
            if (r12 == r1) goto L_0x0050
            r10.setTransition(r12, r11)
            r10.e0(r3)
            r10.V1 = r2
            r10.b1()
            if (r14 <= 0) goto L_0x004f
            float r11 = (float) r14
            float r11 = r11 / r0
            r10.f6929x1 = r11
        L_0x004f:
            return
        L_0x0050:
            r12 = 0
            r10.M3 = r12
            r10.f6907i2 = r3
            r10.f6932y1 = r2
            r10.V1 = r2
            long r4 = r10.getNanoTime()
            r10.f6899b2 = r4
            long r4 = r10.getNanoTime()
            r10.f6923v1 = r4
            r10.f6924v2 = r12
            r13 = 0
            r10.J = r13
            if (r14 != r1) goto L_0x0076
            androidx.constraintlayout.motion.widget.s r4 = r10.I
            int r4 = r4.t()
            float r4 = (float) r4
            float r4 = r4 / r0
            r10.f6929x1 = r4
        L_0x0076:
            r10.M = r1
            androidx.constraintlayout.motion.widget.s r4 = r10.I
            int r5 = r10.Q
            r4.n0(r1, r5)
            android.util.SparseArray r1 = new android.util.SparseArray
            r1.<init>()
            if (r14 != 0) goto L_0x0091
            androidx.constraintlayout.motion.widget.s r14 = r10.I
            int r14 = r14.t()
        L_0x008c:
            float r14 = (float) r14
            float r14 = r14 / r0
            r10.f6929x1 = r14
            goto L_0x0094
        L_0x0091:
            if (r14 <= 0) goto L_0x0094
            goto L_0x008c
        L_0x0094:
            int r14 = r10.getChildCount()
            java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.o> r0 = r10.f6906i1
            r0.clear()
            r0 = r12
        L_0x009e:
            if (r0 >= r14) goto L_0x00c0
            android.view.View r4 = r10.getChildAt(r0)
            androidx.constraintlayout.motion.widget.o r5 = new androidx.constraintlayout.motion.widget.o
            r5.<init>(r4)
            java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.o> r6 = r10.f6906i1
            r6.put(r4, r5)
            int r5 = r4.getId()
            java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.o> r6 = r10.f6906i1
            java.lang.Object r4 = r6.get(r4)
            androidx.constraintlayout.motion.widget.o r4 = (androidx.constraintlayout.motion.widget.o) r4
            r1.put(r5, r4)
            int r0 = r0 + 1
            goto L_0x009e
        L_0x00c0:
            r0 = 1
            r10.f6926w2 = r0
            androidx.constraintlayout.motion.widget.MotionLayout$h r1 = r10.Ld
            androidx.constraintlayout.core.widgets.d r4 = r10.f7554c
            androidx.constraintlayout.motion.widget.s r5 = r10.I
            androidx.constraintlayout.widget.c r11 = r5.o(r11)
            r1.h(r4, r13, r11)
            r10.T0()
            androidx.constraintlayout.motion.widget.MotionLayout$h r11 = r10.Ld
            r11.a()
            r10.l0()
            int r11 = r10.getWidth()
            int r13 = r10.getHeight()
            java.util.ArrayList<androidx.constraintlayout.motion.widget.MotionHelper> r1 = r10.f6904gd
            if (r1 == 0) goto L_0x0139
            r1 = r12
        L_0x00e8:
            if (r1 >= r14) goto L_0x0101
            java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.o> r4 = r10.f6906i1
            android.view.View r5 = r10.getChildAt(r1)
            java.lang.Object r4 = r4.get(r5)
            androidx.constraintlayout.motion.widget.o r4 = (androidx.constraintlayout.motion.widget.o) r4
            if (r4 != 0) goto L_0x00f9
            goto L_0x00fe
        L_0x00f9:
            androidx.constraintlayout.motion.widget.s r5 = r10.I
            r5.z(r4)
        L_0x00fe:
            int r1 = r1 + 1
            goto L_0x00e8
        L_0x0101:
            java.util.ArrayList<androidx.constraintlayout.motion.widget.MotionHelper> r1 = r10.f6904gd
            java.util.Iterator r1 = r1.iterator()
        L_0x0107:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L_0x0119
            java.lang.Object r4 = r1.next()
            androidx.constraintlayout.motion.widget.MotionHelper r4 = (androidx.constraintlayout.motion.widget.MotionHelper) r4
            java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.o> r5 = r10.f6906i1
            r4.c(r10, r5)
            goto L_0x0107
        L_0x0119:
            r1 = r12
        L_0x011a:
            if (r1 >= r14) goto L_0x015e
            java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.o> r4 = r10.f6906i1
            android.view.View r5 = r10.getChildAt(r1)
            java.lang.Object r4 = r4.get(r5)
            androidx.constraintlayout.motion.widget.o r4 = (androidx.constraintlayout.motion.widget.o) r4
            if (r4 != 0) goto L_0x012b
            goto L_0x0136
        L_0x012b:
            float r7 = r10.f6929x1
            long r8 = r10.getNanoTime()
            r5 = r11
            r6 = r13
            r4.a0(r5, r6, r7, r8)
        L_0x0136:
            int r1 = r1 + 1
            goto L_0x011a
        L_0x0139:
            r1 = r12
        L_0x013a:
            if (r1 >= r14) goto L_0x015e
            java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.o> r4 = r10.f6906i1
            android.view.View r5 = r10.getChildAt(r1)
            java.lang.Object r4 = r4.get(r5)
            androidx.constraintlayout.motion.widget.o r4 = (androidx.constraintlayout.motion.widget.o) r4
            if (r4 != 0) goto L_0x014b
            goto L_0x015b
        L_0x014b:
            androidx.constraintlayout.motion.widget.s r5 = r10.I
            r5.z(r4)
            float r7 = r10.f6929x1
            long r8 = r10.getNanoTime()
            r5 = r11
            r6 = r13
            r4.a0(r5, r6, r7, r8)
        L_0x015b:
            int r1 = r1 + 1
            goto L_0x013a
        L_0x015e:
            androidx.constraintlayout.motion.widget.s r11 = r10.I
            float r11 = r11.M()
            int r13 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r13 == 0) goto L_0x01ba
            r13 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r1 = -8388609(0xffffffffff7fffff, float:-3.4028235E38)
            r4 = r12
        L_0x016f:
            if (r4 >= r14) goto L_0x0191
            java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.o> r5 = r10.f6906i1
            android.view.View r6 = r10.getChildAt(r4)
            java.lang.Object r5 = r5.get(r6)
            androidx.constraintlayout.motion.widget.o r5 = (androidx.constraintlayout.motion.widget.o) r5
            float r6 = r5.t()
            float r5 = r5.u()
            float r5 = r5 + r6
            float r13 = java.lang.Math.min(r13, r5)
            float r1 = java.lang.Math.max(r1, r5)
            int r4 = r4 + 1
            goto L_0x016f
        L_0x0191:
            if (r12 >= r14) goto L_0x01ba
            java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.o> r4 = r10.f6906i1
            android.view.View r5 = r10.getChildAt(r12)
            java.lang.Object r4 = r4.get(r5)
            androidx.constraintlayout.motion.widget.o r4 = (androidx.constraintlayout.motion.widget.o) r4
            float r5 = r4.t()
            float r6 = r4.u()
            float r7 = r3 - r11
            float r7 = r3 / r7
            r4.f7216o = r7
            float r5 = r5 + r6
            float r5 = r5 - r13
            float r5 = r5 * r11
            float r6 = r1 - r13
            float r5 = r5 / r6
            float r5 = r11 - r5
            r4.f7215n = r5
            int r12 = r12 + 1
            goto L_0x0191
        L_0x01ba:
            r10.f6932y1 = r2
            r10.V1 = r2
            r10.f6926w2 = r0
            r10.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.h1(int, int, int, int):void");
    }

    public void i1() {
        this.Ld.h(this.f7554c, this.I.o(this.M), this.I.o(this.Q));
        T0();
    }

    public boolean isAttachedToWindow() {
        return super.isAttachedToWindow();
    }

    public void j1(int i10, androidx.constraintlayout.widget.c cVar) {
        s sVar = this.I;
        if (sVar != null) {
            sVar.j0(i10, cVar);
        }
        i1();
        if (this.P == i10) {
            cVar.r(this);
        }
    }

    public androidx.constraintlayout.widget.c k0(int i10) {
        s sVar = this.I;
        if (sVar == null) {
            return null;
        }
        androidx.constraintlayout.widget.c o10 = sVar.o(i10);
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.I(o10);
        return cVar;
    }

    public void k1(int i10, androidx.constraintlayout.widget.c cVar, int i11) {
        if (this.I != null && this.P == i10) {
            int i12 = e.g.view_transition;
            j1(i12, B0(i10));
            setState(i12, -1, -1);
            j1(i10, cVar);
            s.b bVar = new s.b(-1, this.I, i12, i10);
            bVar.O(i11);
            setTransition(bVar);
            b1();
        }
    }

    public void l1(int i10, View... viewArr) {
        s sVar = this.I;
        if (sVar != null) {
            sVar.t0(i10, viewArr);
        } else {
            Log.e(Zd, " no motionScene");
        }
    }

    /* access modifiers changed from: package-private */
    public void n0(boolean z10) {
        s sVar = this.I;
        if (sVar != null) {
            sVar.k(z10);
        }
    }

    public void o0(@NonNull View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (!(!this.P9 && i10 == 0 && i11 == 0)) {
            iArr[0] = iArr[0] + i12;
            iArr[1] = iArr[1] + i13;
        }
        this.P9 = false;
    }

    /* access modifiers changed from: protected */
    public void onAttachedToWindow() {
        s.b bVar;
        int i10;
        super.onAttachedToWindow();
        Display display = getDisplay();
        if (display != null) {
            this.Hd = display.getRotation();
        }
        s sVar = this.I;
        if (!(sVar == null || (i10 = this.P) == -1)) {
            androidx.constraintlayout.widget.c o10 = sVar.o(i10);
            this.I.h0(this);
            ArrayList<MotionHelper> arrayList = this.f6904gd;
            if (arrayList != null) {
                Iterator<MotionHelper> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    it2.next().b(this);
                }
            }
            if (o10 != null) {
                o10.r(this);
            }
            this.M = this.P;
        }
        Q0();
        k kVar = this.f6934yd;
        if (kVar == null) {
            s sVar2 = this.I;
            if (sVar2 != null && (bVar = sVar2.f7262c) != null && bVar.z() == 4) {
                b1();
                setState(TransitionState.SETUP);
                setState(TransitionState.MOVING);
            }
        } else if (this.Jd) {
            post(new d());
        } else {
            kVar.a();
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        v J2;
        int s10;
        RectF r10;
        s sVar = this.I;
        if (sVar != null && this.f6898b1) {
            a0 a0Var = sVar.f7278s;
            if (a0Var != null) {
                a0Var.l(motionEvent);
            }
            s.b bVar = this.I.f7262c;
            if (bVar != null && bVar.K() && (J2 = bVar.J()) != null && ((motionEvent.getAction() != 0 || (r10 = J2.r(this, new RectF())) == null || r10.contains(motionEvent.getX(), motionEvent.getY())) && (s10 = J2.s()) != -1)) {
                View view = this.Od;
                if (view == null || view.getId() != s10) {
                    this.Od = findViewById(s10);
                }
                View view2 = this.Od;
                if (view2 != null) {
                    this.Nd.set((float) view2.getLeft(), (float) this.Od.getTop(), (float) this.Od.getRight(), (float) this.Od.getBottom());
                    if (this.Nd.contains(motionEvent.getX(), motionEvent.getY()) && !H0((float) this.Od.getLeft(), (float) this.Od.getTop(), this.Od, motionEvent)) {
                        return onTouchEvent(motionEvent);
                    }
                }
            }
        }
        return false;
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        this.f6931xd = true;
        try {
            if (this.I == null) {
                super.onLayout(z10, i10, i11, i12, i13);
                return;
            }
            int i14 = i12 - i10;
            int i15 = i13 - i11;
            if (!(this.P7 == i14 && this.S7 == i15)) {
                T0();
                u0(true);
            }
            this.P7 = i14;
            this.S7 = i15;
            this.M5 = i14;
            this.G6 = i15;
            this.f6931xd = false;
        } finally {
            this.f6931xd = false;
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        if (this.I == null) {
            super.onMeasure(i10, i11);
            return;
        }
        boolean z10 = false;
        boolean z11 = (this.S == i10 && this.W == i11) ? false : true;
        if (this.Md) {
            this.Md = false;
            Q0();
            R0();
            z11 = true;
        }
        if (this.f7559h) {
            z11 = true;
        }
        this.S = i10;
        this.W = i11;
        int N = this.I.N();
        int u10 = this.I.u();
        if ((z11 || this.Ld.i(N, u10)) && this.M != -1) {
            super.onMeasure(i10, i11);
            this.Ld.h(this.f7554c, this.I.o(N), this.I.o(u10));
            this.Ld.k();
            this.Ld.l(N, u10);
        } else {
            if (z11) {
                super.onMeasure(i10, i11);
            }
            z10 = true;
        }
        if (this.f6914od || z10) {
            int paddingTop = getPaddingTop() + getPaddingBottom();
            int m02 = this.f7554c.m0() + getPaddingLeft() + getPaddingRight();
            int D = this.f7554c.D() + paddingTop;
            int i12 = this.f6921td;
            if (i12 == Integer.MIN_VALUE || i12 == 0) {
                int i13 = this.f6916pd;
                m02 = (int) (((float) i13) + (this.f6925vd * ((float) (this.f6918rd - i13))));
                requestLayout();
            }
            int i14 = this.f6922ud;
            if (i14 == Integer.MIN_VALUE || i14 == 0) {
                int i15 = this.f6917qd;
                D = (int) (((float) i15) + (this.f6925vd * ((float) (this.f6920sd - i15))));
                requestLayout();
            }
            setMeasuredDimension(m02, D);
        }
        v0();
    }

    public boolean onNestedFling(@NonNull View view, float f10, float f11, boolean z10) {
        return false;
    }

    public boolean onNestedPreFling(@NonNull View view, float f10, float f11) {
        return false;
    }

    public void onRtlPropertiesChanged(int i10) {
        s sVar = this.I;
        if (sVar != null) {
            sVar.m0(v());
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        s sVar = this.I;
        if (sVar == null || !this.f6898b1 || !sVar.r0()) {
            return super.onTouchEvent(motionEvent);
        }
        s.b bVar = this.I.f7262c;
        if (bVar != null && !bVar.K()) {
            return super.onTouchEvent(motionEvent);
        }
        this.I.f0(motionEvent, getCurrentState(), this);
        if (this.I.f7262c.L(4)) {
            return this.I.f7262c.J().t();
        }
        return true;
    }

    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (view instanceof MotionHelper) {
            MotionHelper motionHelper = (MotionHelper) view;
            if (this.f6905hd == null) {
                this.f6905hd = new CopyOnWriteArrayList<>();
            }
            this.f6905hd.add(motionHelper);
            if (motionHelper.i()) {
                if (this.f6902ed == null) {
                    this.f6902ed = new ArrayList<>();
                }
                this.f6902ed.add(motionHelper);
            }
            if (motionHelper.j()) {
                if (this.f6903fd == null) {
                    this.f6903fd = new ArrayList<>();
                }
                this.f6903fd.add(motionHelper);
            }
            if (motionHelper.k()) {
                if (this.f6904gd == null) {
                    this.f6904gd = new ArrayList<>();
                }
                this.f6904gd.add(motionHelper);
            }
        }
    }

    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        ArrayList<MotionHelper> arrayList = this.f6902ed;
        if (arrayList != null) {
            arrayList.remove(view);
        }
        ArrayList<MotionHelper> arrayList2 = this.f6903fd;
        if (arrayList2 != null) {
            arrayList2.remove(view);
        }
    }

    public void p0(int i10, boolean z10) {
        boolean z11;
        s.b F0 = F0(i10);
        if (z10) {
            z11 = true;
        } else {
            s sVar = this.I;
            if (F0 == sVar.f7262c) {
                Iterator<s.b> it2 = sVar.Q(this.P).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    s.b next = it2.next();
                    if (next.K()) {
                        this.I.f7262c = next;
                        break;
                    }
                }
            }
            z11 = false;
        }
        F0.Q(z11);
    }

    public void q0(@NonNull View view, int i10, int i11, int i12, int i13, int i14) {
    }

    public void r(@NonNull View view, @NonNull View view2, int i10, int i11) {
        this.f6901dc = getNanoTime();
        this.f6915pc = 0.0f;
        this.f6919sa = 0.0f;
        this.f6900cc = 0.0f;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r1 = r1.f7262c;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean r0(@androidx.annotation.NonNull android.view.View r1, @androidx.annotation.NonNull android.view.View r2, int r3, int r4) {
        /*
            r0 = this;
            androidx.constraintlayout.motion.widget.s r1 = r0.I
            if (r1 == 0) goto L_0x0021
            androidx.constraintlayout.motion.widget.s$b r1 = r1.f7262c
            if (r1 == 0) goto L_0x0021
            androidx.constraintlayout.motion.widget.v r1 = r1.J()
            if (r1 == 0) goto L_0x0021
            androidx.constraintlayout.motion.widget.s r1 = r0.I
            androidx.constraintlayout.motion.widget.s$b r1 = r1.f7262c
            androidx.constraintlayout.motion.widget.v r1 = r1.J()
            int r1 = r1.f()
            r1 = r1 & 2
            if (r1 == 0) goto L_0x001f
            goto L_0x0021
        L_0x001f:
            r1 = 1
            return r1
        L_0x0021:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.r0(android.view.View, android.view.View, int, int):boolean");
    }

    public void requestLayout() {
        s sVar;
        s.b bVar;
        if (!this.f6914od && this.P == -1 && (sVar = this.I) != null && (bVar = sVar.f7262c) != null) {
            int E = bVar.E();
            if (E != 0) {
                if (E == 2) {
                    int childCount = getChildCount();
                    for (int i10 = 0; i10 < childCount; i10++) {
                        this.f6906i1.get(getChildAt(i10)).P();
                    }
                    return;
                }
            } else {
                return;
            }
        }
        super.requestLayout();
    }

    public void s0(int i10, boolean z10) {
        s sVar = this.I;
        if (sVar != null) {
            sVar.l(i10, z10);
        }
    }

    public void setDebugMode(int i10) {
        this.f6927w3 = i10;
        invalidate();
    }

    public void setDelayedApplicationOfInitialState(boolean z10) {
        this.Jd = z10;
    }

    public void setInteractionEnabled(boolean z10) {
        this.f6898b1 = z10;
    }

    public void setInterpolatedProgress(float f10) {
        if (this.I != null) {
            setState(TransitionState.MOVING);
            Interpolator x10 = this.I.x();
            if (x10 != null) {
                setProgress(x10.getInterpolation(f10));
                return;
            }
        }
        setProgress(f10);
    }

    public void setOnHide(float f10) {
        ArrayList<MotionHelper> arrayList = this.f6903fd;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f6903fd.get(i10).setProgress(f10);
            }
        }
    }

    public void setOnShow(float f10) {
        ArrayList<MotionHelper> arrayList = this.f6902ed;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                this.f6902ed.get(i10).setProgress(f10);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0044, code lost:
        if (r5.V1 == 0.0f) goto L_0x0046;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0066, code lost:
        if (r5.V1 == 1.0f) goto L_0x0046;
     */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0075 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0076  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setProgress(float r6) {
        /*
            r5 = this;
            r0 = 0
            int r1 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 < 0) goto L_0x000b
            int r3 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r3 <= 0) goto L_0x0012
        L_0x000b:
            java.lang.String r3 = "MotionLayout"
            java.lang.String r4 = "Warning! Progress is defined for values between 0.0 and 1.0 inclusive"
            android.util.Log.w(r3, r4)
        L_0x0012:
            boolean r3 = r5.isAttachedToWindow()
            if (r3 != 0) goto L_0x0029
            androidx.constraintlayout.motion.widget.MotionLayout$k r0 = r5.f6934yd
            if (r0 != 0) goto L_0x0023
            androidx.constraintlayout.motion.widget.MotionLayout$k r0 = new androidx.constraintlayout.motion.widget.MotionLayout$k
            r0.<init>()
            r5.f6934yd = r0
        L_0x0023:
            androidx.constraintlayout.motion.widget.MotionLayout$k r0 = r5.f6934yd
            r0.e(r6)
            return
        L_0x0029:
            if (r1 > 0) goto L_0x0049
            float r1 = r5.V1
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 != 0) goto L_0x003c
            int r1 = r5.P
            int r2 = r5.Q
            if (r1 != r2) goto L_0x003c
            androidx.constraintlayout.motion.widget.MotionLayout$TransitionState r1 = androidx.constraintlayout.motion.widget.MotionLayout.TransitionState.MOVING
            r5.setState(r1)
        L_0x003c:
            int r1 = r5.M
            r5.P = r1
            float r1 = r5.V1
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x0071
        L_0x0046:
            androidx.constraintlayout.motion.widget.MotionLayout$TransitionState r0 = androidx.constraintlayout.motion.widget.MotionLayout.TransitionState.FINISHED
            goto L_0x006e
        L_0x0049:
            int r1 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r1 < 0) goto L_0x0069
            float r1 = r5.V1
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 != 0) goto L_0x005e
            int r0 = r5.P
            int r1 = r5.M
            if (r0 != r1) goto L_0x005e
            androidx.constraintlayout.motion.widget.MotionLayout$TransitionState r0 = androidx.constraintlayout.motion.widget.MotionLayout.TransitionState.MOVING
            r5.setState(r0)
        L_0x005e:
            int r0 = r5.Q
            r5.P = r0
            float r0 = r5.V1
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L_0x0071
            goto L_0x0046
        L_0x0069:
            r0 = -1
            r5.P = r0
            androidx.constraintlayout.motion.widget.MotionLayout$TransitionState r0 = androidx.constraintlayout.motion.widget.MotionLayout.TransitionState.MOVING
        L_0x006e:
            r5.setState(r0)
        L_0x0071:
            androidx.constraintlayout.motion.widget.s r0 = r5.I
            if (r0 != 0) goto L_0x0076
            return
        L_0x0076:
            r0 = 1
            r5.f6924v2 = r0
            r5.f6907i2 = r6
            r5.f6932y1 = r6
            r1 = -1
            r5.f6899b2 = r1
            r5.f6923v1 = r1
            r6 = 0
            r5.J = r6
            r5.f6926w2 = r0
            r5.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.setProgress(float):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0040, code lost:
        if (r3 > 0.5f) goto L_0x002f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x002d, code lost:
        if (r4 > 0) goto L_0x002f;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setProgress(float r3, float r4) {
        /*
            r2 = this;
            boolean r0 = r2.isAttachedToWindow()
            if (r0 != 0) goto L_0x001c
            androidx.constraintlayout.motion.widget.MotionLayout$k r0 = r2.f6934yd
            if (r0 != 0) goto L_0x0011
            androidx.constraintlayout.motion.widget.MotionLayout$k r0 = new androidx.constraintlayout.motion.widget.MotionLayout$k
            r0.<init>()
            r2.f6934yd = r0
        L_0x0011:
            androidx.constraintlayout.motion.widget.MotionLayout$k r0 = r2.f6934yd
            r0.e(r3)
            androidx.constraintlayout.motion.widget.MotionLayout$k r3 = r2.f6934yd
            r3.h(r4)
            return
        L_0x001c:
            r2.setProgress(r3)
            androidx.constraintlayout.motion.widget.MotionLayout$TransitionState r0 = androidx.constraintlayout.motion.widget.MotionLayout.TransitionState.MOVING
            r2.setState(r0)
            r2.L = r4
            r0 = 0
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r4 == 0) goto L_0x0034
            if (r4 <= 0) goto L_0x0030
        L_0x002f:
            r0 = r1
        L_0x0030:
            r2.e0(r0)
            goto L_0x0043
        L_0x0034:
            int r4 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r4 == 0) goto L_0x0043
            int r4 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r4 == 0) goto L_0x0043
            r4 = 1056964608(0x3f000000, float:0.5)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 <= 0) goto L_0x0030
            goto L_0x002f
        L_0x0043:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.setProgress(float, float):void");
    }

    public void setScene(s sVar) {
        this.I = sVar;
        sVar.m0(v());
        T0();
    }

    /* access modifiers changed from: package-private */
    public void setStartState(int i10) {
        if (!isAttachedToWindow()) {
            if (this.f6934yd == null) {
                this.f6934yd = new k();
            }
            this.f6934yd.f(i10);
            this.f6934yd.d(i10);
            return;
        }
        this.P = i10;
    }

    public void setState(int i10, int i11, int i12) {
        setState(TransitionState.SETUP);
        this.P = i10;
        this.M = -1;
        this.Q = -1;
        androidx.constraintlayout.widget.a aVar = this.f7562k;
        if (aVar != null) {
            aVar.e(i10, (float) i11, (float) i12);
            return;
        }
        s sVar = this.I;
        if (sVar != null) {
            sVar.o(i10).r(this);
        }
    }

    /* access modifiers changed from: package-private */
    public void setState(TransitionState transitionState) {
        TransitionState transitionState2 = TransitionState.FINISHED;
        if (transitionState != transitionState2 || this.P != -1) {
            TransitionState transitionState3 = this.Kd;
            this.Kd = transitionState;
            TransitionState transitionState4 = TransitionState.MOVING;
            if (transitionState3 == transitionState4 && transitionState == transitionState4) {
                w0();
            }
            int i10 = e.f6940a[transitionState3.ordinal()];
            if (i10 == 1 || i10 == 2) {
                if (transitionState == transitionState4) {
                    w0();
                }
                if (transitionState != transitionState2) {
                    return;
                }
            } else if (!(i10 == 3 && transitionState == transitionState2)) {
                return;
            }
            x0();
        }
    }

    public void setTransition(int i10) {
        s sVar;
        int i11;
        if (this.I != null) {
            s.b F0 = F0(i10);
            this.M = F0.I();
            this.Q = F0.B();
            if (!isAttachedToWindow()) {
                if (this.f6934yd == null) {
                    this.f6934yd = new k();
                }
                this.f6934yd.f(this.M);
                this.f6934yd.d(this.Q);
                return;
            }
            int i12 = this.P;
            float f10 = 0.0f;
            float f11 = i12 == this.M ? 0.0f : i12 == this.Q ? 1.0f : Float.NaN;
            this.I.o0(F0);
            this.Ld.h(this.f7554c, this.I.o(this.M), this.I.o(this.Q));
            T0();
            if (this.V1 != f11) {
                if (f11 == 0.0f) {
                    t0(true);
                    sVar = this.I;
                    i11 = this.M;
                } else if (f11 == 1.0f) {
                    t0(false);
                    sVar = this.I;
                    i11 = this.Q;
                }
                sVar.o(i11).r(this);
            }
            if (!Float.isNaN(f11)) {
                f10 = f11;
            }
            this.V1 = f10;
            if (Float.isNaN(f11)) {
                Log.v(Zd, c.g() + " transitionToStart ");
                d1();
                return;
            }
            setProgress(f11);
        }
    }

    public void setTransition(int i10, int i11) {
        if (!isAttachedToWindow()) {
            if (this.f6934yd == null) {
                this.f6934yd = new k();
            }
            this.f6934yd.f(i10);
            this.f6934yd.d(i11);
            return;
        }
        s sVar = this.I;
        if (sVar != null) {
            this.M = i10;
            this.Q = i11;
            sVar.n0(i10, i11);
            this.Ld.h(this.f7554c, this.I.o(i10), this.I.o(i11));
            T0();
            this.V1 = 0.0f;
            d1();
        }
    }

    /* access modifiers changed from: protected */
    public void setTransition(s.b bVar) {
        this.I.o0(bVar);
        setState(TransitionState.SETUP);
        float f10 = this.P == this.I.u() ? 1.0f : 0.0f;
        this.V1 = f10;
        this.f6932y1 = f10;
        this.f6907i2 = f10;
        this.f6899b2 = bVar.L(1) ? -1 : getNanoTime();
        int N = this.I.N();
        int u10 = this.I.u();
        if (N != this.M || u10 != this.Q) {
            this.M = N;
            this.Q = u10;
            this.I.n0(N, u10);
            this.Ld.h(this.f7554c, this.I.o(this.M), this.I.o(this.Q));
            this.Ld.l(this.M, this.Q);
            this.Ld.k();
            T0();
        }
    }

    public void setTransitionDuration(int i10) {
        s sVar = this.I;
        if (sVar == null) {
            Log.e(Zd, "MotionScene not defined");
        } else {
            sVar.k0(i10);
        }
    }

    public void setTransitionListener(l lVar) {
        this.f6933y2 = lVar;
    }

    public void setTransitionState(Bundle bundle) {
        if (this.f6934yd == null) {
            this.f6934yd = new k();
        }
        this.f6934yd.g(bundle);
        if (isAttachedToWindow()) {
            this.f6934yd.a();
        }
    }

    public void t(@NonNull View view, int i10) {
        s sVar = this.I;
        if (sVar != null) {
            float f10 = this.f6915pc;
            if (f10 != 0.0f) {
                sVar.e0(this.f6919sa / f10, this.f6900cc / f10);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void t0(boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            o oVar = this.f6906i1.get(getChildAt(i10));
            if (oVar != null) {
                oVar.i(z10);
            }
        }
    }

    public String toString() {
        Context context = getContext();
        return c.i(context, this.M) + "->" + c.i(context, this.Q) + " (pos:" + this.V1 + " Dpos/Dt:" + this.L;
    }

    public void u(@NonNull View view, int i10, int i11, @NonNull int[] iArr, int i12) {
        s.b bVar;
        v J2;
        int s10;
        s sVar = this.I;
        if (sVar != null && (bVar = sVar.f7262c) != null && bVar.K()) {
            int i13 = -1;
            if (!bVar.K() || (J2 = bVar.J()) == null || (s10 = J2.s()) == -1 || view.getId() == s10) {
                if (sVar.D()) {
                    v J3 = bVar.J();
                    if (!(J3 == null || (J3.f() & 4) == 0)) {
                        i13 = i11;
                    }
                    float f10 = this.f6932y1;
                    if ((f10 == 1.0f || f10 == 0.0f) && view.canScrollVertically(i13)) {
                        return;
                    }
                }
                if (!(bVar.J() == null || (bVar.J().f() & 1) == 0)) {
                    float F = sVar.F((float) i10, (float) i11);
                    float f11 = this.V1;
                    if ((f11 <= 0.0f && F < 0.0f) || (f11 >= 1.0f && F > 0.0f)) {
                        view.setNestedScrollingEnabled(false);
                        view.post(new c(this, view));
                        return;
                    }
                }
                float f12 = this.f6932y1;
                long nanoTime = getNanoTime();
                float f13 = (float) i10;
                this.f6919sa = f13;
                float f14 = (float) i11;
                this.f6900cc = f14;
                this.f6915pc = (float) (((double) (nanoTime - this.f6901dc)) * 1.0E-9d);
                this.f6901dc = nanoTime;
                sVar.d0(f13, f14);
                if (f12 != this.f6932y1) {
                    iArr[0] = i10;
                    iArr[1] = i11;
                }
                u0(false);
                if (iArr[0] != 0 || iArr[1] != 0) {
                    this.P9 = true;
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:156:0x0249, code lost:
        if (r1 != r2) goto L_0x024d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:162:0x0259, code lost:
        if (r1 != r2) goto L_0x024d;
     */
    /* JADX WARNING: Removed duplicated region for block: B:105:0x01a5  */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x01a7  */
    /* JADX WARNING: Removed duplicated region for block: B:115:0x01bb  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x0209 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x021f  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x010e  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x0115 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x014c  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x014e  */
    /* JADX WARNING: Removed duplicated region for block: B:91:0x0156  */
    /* JADX WARNING: Removed duplicated region for block: B:94:0x016d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void u0(boolean r23) {
        /*
            r22 = this;
            r0 = r22
            long r1 = r0.f6899b2
            r3 = -1
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L_0x0010
            long r1 = r22.getNanoTime()
            r0.f6899b2 = r1
        L_0x0010:
            float r1 = r0.V1
            r2 = 0
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r4 = -1
            r5 = 1065353216(0x3f800000, float:1.0)
            if (r3 <= 0) goto L_0x0020
            int r3 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r3 >= 0) goto L_0x0020
            r0.P = r4
        L_0x0020:
            boolean r3 = r0.f6897ad
            r6 = 1
            r7 = 0
            if (r3 != 0) goto L_0x0032
            boolean r3 = r0.f6926w2
            if (r3 == 0) goto L_0x023d
            if (r23 != 0) goto L_0x0032
            float r3 = r0.f6907i2
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 == 0) goto L_0x023d
        L_0x0032:
            float r3 = r0.f6907i2
            float r3 = r3 - r1
            float r1 = java.lang.Math.signum(r3)
            long r8 = r22.getNanoTime()
            android.view.animation.Interpolator r3 = r0.J
            boolean r10 = r3 instanceof androidx.constraintlayout.motion.widget.q
            r11 = 814313567(0x3089705f, float:1.0E-9)
            if (r10 != 0) goto L_0x0051
            long r12 = r0.f6899b2
            long r12 = r8 - r12
            float r10 = (float) r12
            float r10 = r10 * r1
            float r10 = r10 * r11
            float r12 = r0.f6929x1
            float r10 = r10 / r12
            goto L_0x0052
        L_0x0051:
            r10 = r2
        L_0x0052:
            float r12 = r0.V1
            float r12 = r12 + r10
            boolean r13 = r0.f6924v2
            if (r13 == 0) goto L_0x005b
            float r12 = r0.f6907i2
        L_0x005b:
            int r13 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r13 <= 0) goto L_0x0065
            float r14 = r0.f6907i2
            int r14 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r14 >= 0) goto L_0x006f
        L_0x0065:
            int r14 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r14 > 0) goto L_0x0075
            float r14 = r0.f6907i2
            int r14 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r14 > 0) goto L_0x0075
        L_0x006f:
            float r12 = r0.f6907i2
            r0.f6926w2 = r7
            r14 = r6
            goto L_0x0076
        L_0x0075:
            r14 = r7
        L_0x0076:
            r0.V1 = r12
            r0.f6932y1 = r12
            r0.f6899b2 = r8
            r15 = 925353388(0x3727c5ac, float:1.0E-5)
            if (r3 == 0) goto L_0x0101
            if (r14 != 0) goto L_0x0101
            boolean r14 = r0.M3
            if (r14 == 0) goto L_0x00e4
            long r4 = r0.f6923v1
            long r4 = r8 - r4
            float r4 = (float) r4
            float r4 = r4 * r11
            float r3 = r3.getInterpolation(r4)
            android.view.animation.Interpolator r4 = r0.J
            androidx.constraintlayout.motion.utils.b r5 = r0.E4
            r10 = 2
            if (r4 != r5) goto L_0x00a2
            boolean r4 = r5.e()
            if (r4 == 0) goto L_0x00a0
            r4 = r10
            goto L_0x00a3
        L_0x00a0:
            r4 = r6
            goto L_0x00a3
        L_0x00a2:
            r4 = r7
        L_0x00a3:
            r0.V1 = r3
            r0.f6899b2 = r8
            android.view.animation.Interpolator r5 = r0.J
            boolean r8 = r5 instanceof androidx.constraintlayout.motion.widget.q
            if (r8 == 0) goto L_0x00e2
            androidx.constraintlayout.motion.widget.q r5 = (androidx.constraintlayout.motion.widget.q) r5
            float r5 = r5.a()
            r0.L = r5
            float r8 = java.lang.Math.abs(r5)
            float r9 = r0.f6929x1
            float r8 = r8 * r9
            int r8 = (r8 > r15 ? 1 : (r8 == r15 ? 0 : -1))
            if (r8 > 0) goto L_0x00c4
            if (r4 != r10) goto L_0x00c4
            r0.f6926w2 = r7
        L_0x00c4:
            int r8 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r8 <= 0) goto L_0x00d4
            r8 = 1065353216(0x3f800000, float:1.0)
            int r9 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r9 < 0) goto L_0x00d4
            r0.V1 = r8
            r0.f6926w2 = r7
            r3 = 1065353216(0x3f800000, float:1.0)
        L_0x00d4:
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 >= 0) goto L_0x00e2
            int r5 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r5 > 0) goto L_0x00e2
            r0.V1 = r2
            r0.f6926w2 = r7
            r12 = r2
            goto L_0x0104
        L_0x00e2:
            r12 = r3
            goto L_0x0104
        L_0x00e4:
            float r3 = r3.getInterpolation(r12)
            android.view.animation.Interpolator r4 = r0.J
            boolean r5 = r4 instanceof androidx.constraintlayout.motion.widget.q
            if (r5 == 0) goto L_0x00f5
            androidx.constraintlayout.motion.widget.q r4 = (androidx.constraintlayout.motion.widget.q) r4
            float r4 = r4.a()
            goto L_0x00fd
        L_0x00f5:
            float r12 = r12 + r10
            float r4 = r4.getInterpolation(r12)
            float r4 = r4 - r3
            float r4 = r4 * r1
            float r4 = r4 / r10
        L_0x00fd:
            r0.L = r4
            r12 = r3
            goto L_0x0103
        L_0x0101:
            r0.L = r10
        L_0x0103:
            r4 = r7
        L_0x0104:
            float r3 = r0.L
            float r3 = java.lang.Math.abs(r3)
            int r3 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            if (r3 <= 0) goto L_0x0113
            androidx.constraintlayout.motion.widget.MotionLayout$TransitionState r3 = androidx.constraintlayout.motion.widget.MotionLayout.TransitionState.MOVING
            r0.setState(r3)
        L_0x0113:
            if (r4 == r6) goto L_0x013c
            if (r13 <= 0) goto L_0x011d
            float r3 = r0.f6907i2
            int r3 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r3 >= 0) goto L_0x0127
        L_0x011d:
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 > 0) goto L_0x012b
            float r3 = r0.f6907i2
            int r3 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r3 > 0) goto L_0x012b
        L_0x0127:
            float r12 = r0.f6907i2
            r0.f6926w2 = r7
        L_0x012b:
            r3 = 1065353216(0x3f800000, float:1.0)
            int r4 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r4 >= 0) goto L_0x0135
            int r3 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r3 > 0) goto L_0x013c
        L_0x0135:
            r0.f6926w2 = r7
            androidx.constraintlayout.motion.widget.MotionLayout$TransitionState r3 = androidx.constraintlayout.motion.widget.MotionLayout.TransitionState.FINISHED
            r0.setState(r3)
        L_0x013c:
            int r3 = r22.getChildCount()
            r0.f6897ad = r7
            long r4 = r22.getNanoTime()
            r0.f6925vd = r12
            android.view.animation.Interpolator r8 = r0.K
            if (r8 != 0) goto L_0x014e
            r8 = r12
            goto L_0x0152
        L_0x014e:
            float r8 = r8.getInterpolation(r12)
        L_0x0152:
            android.view.animation.Interpolator r9 = r0.K
            if (r9 == 0) goto L_0x016a
            float r10 = r0.f6929x1
            float r10 = r1 / r10
            float r10 = r10 + r12
            float r9 = r9.getInterpolation(r10)
            r0.L = r9
            android.view.animation.Interpolator r10 = r0.K
            float r10 = r10.getInterpolation(r12)
            float r9 = r9 - r10
            r0.L = r9
        L_0x016a:
            r9 = r7
        L_0x016b:
            if (r9 >= r3) goto L_0x0193
            android.view.View r10 = r0.getChildAt(r9)
            java.util.HashMap<android.view.View, androidx.constraintlayout.motion.widget.o> r11 = r0.f6906i1
            java.lang.Object r11 = r11.get(r10)
            r16 = r11
            androidx.constraintlayout.motion.widget.o r16 = (androidx.constraintlayout.motion.widget.o) r16
            if (r16 == 0) goto L_0x0190
            boolean r11 = r0.f6897ad
            androidx.constraintlayout.core.motion.utils.g r15 = r0.f6928wd
            r17 = r10
            r18 = r8
            r19 = r4
            r21 = r15
            boolean r10 = r16.L(r17, r18, r19, r21)
            r10 = r10 | r11
            r0.f6897ad = r10
        L_0x0190:
            int r9 = r9 + 1
            goto L_0x016b
        L_0x0193:
            if (r13 <= 0) goto L_0x019b
            float r3 = r0.f6907i2
            int r3 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r3 >= 0) goto L_0x01a5
        L_0x019b:
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 > 0) goto L_0x01a7
            float r3 = r0.f6907i2
            int r3 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r3 > 0) goto L_0x01a7
        L_0x01a5:
            r3 = r6
            goto L_0x01a8
        L_0x01a7:
            r3 = r7
        L_0x01a8:
            boolean r4 = r0.f6897ad
            if (r4 != 0) goto L_0x01b7
            boolean r4 = r0.f6926w2
            if (r4 != 0) goto L_0x01b7
            if (r3 == 0) goto L_0x01b7
            androidx.constraintlayout.motion.widget.MotionLayout$TransitionState r4 = androidx.constraintlayout.motion.widget.MotionLayout.TransitionState.FINISHED
            r0.setState(r4)
        L_0x01b7:
            boolean r4 = r0.f6914od
            if (r4 == 0) goto L_0x01be
            r22.requestLayout()
        L_0x01be:
            boolean r4 = r0.f6897ad
            r3 = r3 ^ r6
            r3 = r3 | r4
            r0.f6897ad = r3
            int r3 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r3 > 0) goto L_0x01e2
            int r3 = r0.M
            r4 = -1
            if (r3 == r4) goto L_0x01e2
            int r4 = r0.P
            if (r4 == r3) goto L_0x01e2
            r0.P = r3
            androidx.constraintlayout.motion.widget.s r4 = r0.I
            androidx.constraintlayout.widget.c r3 = r4.o(r3)
            r3.p(r0)
            androidx.constraintlayout.motion.widget.MotionLayout$TransitionState r3 = androidx.constraintlayout.motion.widget.MotionLayout.TransitionState.FINISHED
            r0.setState(r3)
            r7 = r6
        L_0x01e2:
            double r3 = (double) r12
            r8 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 < 0) goto L_0x0200
            int r3 = r0.P
            int r4 = r0.Q
            if (r3 == r4) goto L_0x0200
            r0.P = r4
            androidx.constraintlayout.motion.widget.s r3 = r0.I
            androidx.constraintlayout.widget.c r3 = r3.o(r4)
            r3.p(r0)
            androidx.constraintlayout.motion.widget.MotionLayout$TransitionState r3 = androidx.constraintlayout.motion.widget.MotionLayout.TransitionState.FINISHED
            r0.setState(r3)
            r7 = r6
        L_0x0200:
            boolean r3 = r0.f6897ad
            if (r3 != 0) goto L_0x021f
            boolean r3 = r0.f6926w2
            if (r3 == 0) goto L_0x0209
            goto L_0x021f
        L_0x0209:
            if (r13 <= 0) goto L_0x0211
            r3 = 1065353216(0x3f800000, float:1.0)
            int r4 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r4 == 0) goto L_0x0219
        L_0x0211:
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 >= 0) goto L_0x0222
            int r3 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r3 != 0) goto L_0x0222
        L_0x0219:
            androidx.constraintlayout.motion.widget.MotionLayout$TransitionState r3 = androidx.constraintlayout.motion.widget.MotionLayout.TransitionState.FINISHED
            r0.setState(r3)
            goto L_0x0222
        L_0x021f:
            r22.invalidate()
        L_0x0222:
            boolean r3 = r0.f6897ad
            if (r3 != 0) goto L_0x023d
            boolean r3 = r0.f6926w2
            if (r3 != 0) goto L_0x023d
            if (r13 <= 0) goto L_0x0232
            r3 = 1065353216(0x3f800000, float:1.0)
            int r4 = (r12 > r3 ? 1 : (r12 == r3 ? 0 : -1))
            if (r4 == 0) goto L_0x023a
        L_0x0232:
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 >= 0) goto L_0x023d
            int r1 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r1 != 0) goto L_0x023d
        L_0x023a:
            r22.Q0()
        L_0x023d:
            float r1 = r0.V1
            r3 = 1065353216(0x3f800000, float:1.0)
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 < 0) goto L_0x0251
            int r1 = r0.P
            int r2 = r0.Q
            if (r1 == r2) goto L_0x024c
            goto L_0x024d
        L_0x024c:
            r6 = r7
        L_0x024d:
            r0.P = r2
            r7 = r6
            goto L_0x025c
        L_0x0251:
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r1 > 0) goto L_0x025c
            int r1 = r0.P
            int r2 = r0.M
            if (r1 == r2) goto L_0x024c
            goto L_0x024d
        L_0x025c:
            boolean r1 = r0.Md
            r1 = r1 | r7
            r0.Md = r1
            if (r7 == 0) goto L_0x026a
            boolean r1 = r0.f6931xd
            if (r1 != 0) goto L_0x026a
            r22.requestLayout()
        L_0x026a:
            float r1 = r0.V1
            r0.f6932y1 = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.widget.MotionLayout.u0(boolean):void");
    }

    public void w(int i10) {
        s.b bVar;
        if (i10 != 0) {
            try {
                s sVar = new s(getContext(), this, i10);
                this.I = sVar;
                if (this.P == -1) {
                    this.P = sVar.N();
                    this.M = this.I.N();
                    this.Q = this.I.u();
                }
                if (isAttachedToWindow()) {
                    Display display = getDisplay();
                    this.Hd = display == null ? 0 : display.getRotation();
                    s sVar2 = this.I;
                    if (sVar2 != null) {
                        androidx.constraintlayout.widget.c o10 = sVar2.o(this.P);
                        this.I.h0(this);
                        ArrayList<MotionHelper> arrayList = this.f6904gd;
                        if (arrayList != null) {
                            Iterator<MotionHelper> it2 = arrayList.iterator();
                            while (it2.hasNext()) {
                                it2.next().b(this);
                            }
                        }
                        if (o10 != null) {
                            o10.r(this);
                        }
                        this.M = this.P;
                    }
                    Q0();
                    k kVar = this.f6934yd;
                    if (kVar == null) {
                        s sVar3 = this.I;
                        if (sVar3 != null && (bVar = sVar3.f7262c) != null && bVar.z() == 4) {
                            b1();
                            setState(TransitionState.SETUP);
                            setState(TransitionState.MOVING);
                        }
                    } else if (this.Jd) {
                        post(new a());
                    } else {
                        kVar.a();
                    }
                } else {
                    this.I = null;
                }
            } catch (Exception e10) {
                throw new IllegalArgumentException("unable to parse MotionScene file", e10);
            } catch (Exception e11) {
                throw new IllegalArgumentException("unable to parse MotionScene file", e11);
            }
        } else {
            this.I = null;
        }
    }

    /* access modifiers changed from: protected */
    public void x0() {
        int i10;
        CopyOnWriteArrayList<l> copyOnWriteArrayList;
        if ((this.f6933y2 != null || ((copyOnWriteArrayList = this.f6905hd) != null && !copyOnWriteArrayList.isEmpty())) && this.f6911ld == -1) {
            this.f6911ld = this.P;
            if (!this.Qd.isEmpty()) {
                ArrayList<Integer> arrayList = this.Qd;
                i10 = arrayList.get(arrayList.size() - 1).intValue();
            } else {
                i10 = -1;
            }
            int i11 = this.P;
            if (!(i10 == i11 || i11 == -1)) {
                this.Qd.add(Integer.valueOf(i11));
            }
        }
        R0();
        Runnable runnable = this.f6935zd;
        if (runnable != null) {
            runnable.run();
        }
        int[] iArr = this.Ad;
        if (iArr != null && this.Bd > 0) {
            e1(iArr[0]);
            int[] iArr2 = this.Ad;
            System.arraycopy(iArr2, 1, iArr2, 0, iArr2.length - 1);
            this.Bd--;
        }
    }

    /* access modifiers changed from: protected */
    public void y(int i10) {
        this.f7562k = null;
    }

    public void z0(int i10, boolean z10, float f10) {
        l lVar = this.f6933y2;
        if (lVar != null) {
            lVar.h(this, i10, z10, f10);
        }
        CopyOnWriteArrayList<l> copyOnWriteArrayList = this.f6905hd;
        if (copyOnWriteArrayList != null) {
            Iterator<l> it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                it2.next().h(this, i10, z10, f10);
            }
        }
    }
}
