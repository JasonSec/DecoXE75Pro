package com.tplink.tpm5.component.network.device.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.tplink.design.util.accessibility.g;
import com.tplink.design.util.accessibility.i;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.device.bean.DeviceInfoItem;
import com.tplink.tpm5.component.network.device.viewmodel.DeviceTopologyHelper;
import com.tplink.tpm5.d;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import kotlin.Triple;
import lj.f;

public class DeviceDetailTopologyView extends View {
    private static final int Ad = 4;
    private static final int Bd = 5;
    private static final int Cd = 6;
    private static final int Dd = 7;
    private static final int Ed = 8;
    private static final float Fd = 1.5f;
    private static final float Gd = 1.2f;
    private static float Hd = 0.7f;
    private static final float Id = 3.0f;
    private static final long Jd = 500;

    /* renamed from: ld  reason: collision with root package name */
    private static final int f73319ld = Color.parseColor("#67D8EF");

    /* renamed from: md  reason: collision with root package name */
    private static final int f73320md = Color.parseColor("#1FE066");

    /* renamed from: nd  reason: collision with root package name */
    private static final int f73321nd = Color.parseColor("#1D2529");

    /* renamed from: od  reason: collision with root package name */
    private static final int f73322od = Color.parseColor("#FA3232");

    /* renamed from: pd  reason: collision with root package name */
    private static final int f73323pd = Color.parseColor("#1CD0E6");

    /* renamed from: qd  reason: collision with root package name */
    private static final int f73324qd = Color.parseColor("#3D1D2529");

    /* renamed from: rd  reason: collision with root package name */
    private static final int f73325rd = Color.parseColor("#1D2529");

    /* renamed from: sd  reason: collision with root package name */
    private static final int f73326sd = Color.parseColor("#0053DEFF");

    /* renamed from: td  reason: collision with root package name */
    private static final int f73327td = Color.parseColor("#CFEFFF");

    /* renamed from: ud  reason: collision with root package name */
    private static final int f73328ud = Color.parseColor("#0BD0E0");

    /* renamed from: vd  reason: collision with root package name */
    private static final int f73329vd = 1000;

    /* renamed from: wd  reason: collision with root package name */
    private static final int f73330wd = 0;

    /* renamed from: xd  reason: collision with root package name */
    private static final int f73331xd = 1;

    /* renamed from: yd  reason: collision with root package name */
    private static final int f73332yd = 2;

    /* renamed from: zd  reason: collision with root package name */
    private static final int f73333zd = 3;
    private boolean A;
    private lj.c B;
    private c C;
    private float D;
    private float E;
    private Drawable E3;
    private final Drawable E4;
    private float F;
    private float G;
    private final Drawable G5;
    private final List<Drawable> G6;
    private long H;
    private final Runnable I;
    private final d J;
    private float K;
    private final Paint L;
    private final Paint M;
    private final Drawable M3;
    private final Drawable M4;
    private f M5;
    private Drawable O2;
    private final Paint P;
    private final List<DeviceInfoItem> P7;
    private final List<DeviceInfoItem> P9;
    private final Paint Q;
    private final Paint S;
    private final Drawable S4;
    private final List<lj.c> S7;
    private final Rect V1;
    private final Drawable V2;
    private final Rect W;

    /* renamed from: a  reason: collision with root package name */
    private final float[] f73334a;

    /* renamed from: ad  reason: collision with root package name */
    private float f73335ad;

    /* renamed from: b  reason: collision with root package name */
    private int f73336b;

    /* renamed from: b1  reason: collision with root package name */
    private final TextPaint f73337b1;

    /* renamed from: b2  reason: collision with root package name */
    private final Paint f73338b2;

    /* renamed from: c  reason: collision with root package name */
    private int f73339c;

    /* renamed from: cc  reason: collision with root package name */
    private final Queue<lj.c> f73340cc;

    /* renamed from: d  reason: collision with root package name */
    private int f73341d;
    /* access modifiers changed from: private */

    /* renamed from: dc  reason: collision with root package name */
    public float f73342dc;

    /* renamed from: e  reason: collision with root package name */
    private int f73343e;

    /* renamed from: ed  reason: collision with root package name */
    protected com.tplink.design.util.accessibility.c f73344ed;

    /* renamed from: f  reason: collision with root package name */
    private int f73345f;
    /* access modifiers changed from: private */

    /* renamed from: fd  reason: collision with root package name */
    public final DeviceTopologyHelper f73346fd;

    /* renamed from: g  reason: collision with root package name */
    private int f73347g;

    /* renamed from: gd  reason: collision with root package name */
    private final Map<String, Boolean> f73348gd;

    /* renamed from: h  reason: collision with root package name */
    private int f73349h;

    /* renamed from: hd  reason: collision with root package name */
    private final List<DeviceInfoItem> f73350hd;

    /* renamed from: i  reason: collision with root package name */
    private int f73351i;

    /* renamed from: i1  reason: collision with root package name */
    private final Rect f73352i1;

    /* renamed from: i2  reason: collision with root package name */
    private final RectF f73353i2;

    /* renamed from: id  reason: collision with root package name */
    private boolean f73354id;

    /* renamed from: j  reason: collision with root package name */
    private int f73355j;

    /* renamed from: jd  reason: collision with root package name */
    private boolean f73356jd;

    /* renamed from: k  reason: collision with root package name */
    private int f73357k;

    /* renamed from: kd  reason: collision with root package name */
    private boolean f73358kd;

    /* renamed from: l  reason: collision with root package name */
    GestureDetector f73359l;

    /* renamed from: m  reason: collision with root package name */
    ScaleGestureDetector f73360m;
    /* access modifiers changed from: private */

    /* renamed from: n  reason: collision with root package name */
    public Matrix f73361n;
    /* access modifiers changed from: private */

    /* renamed from: o  reason: collision with root package name */
    public final Matrix f73362o;
    /* access modifiers changed from: private */

    /* renamed from: p  reason: collision with root package name */
    public final Matrix f73363p;

    /* renamed from: pc  reason: collision with root package name */
    private float f73364pc;

    /* renamed from: q  reason: collision with root package name */
    private float f73365q;

    /* renamed from: r  reason: collision with root package name */
    private float f73366r;

    /* renamed from: s  reason: collision with root package name */
    private float f73367s;

    /* renamed from: sa  reason: collision with root package name */
    private final List<DeviceInfoItem> f73368sa;

    /* renamed from: t  reason: collision with root package name */
    private int f73369t;

    /* renamed from: u  reason: collision with root package name */
    private int f73370u;

    /* renamed from: v  reason: collision with root package name */
    private final int f73371v;

    /* renamed from: v1  reason: collision with root package name */
    private final Paint f73372v1;

    /* renamed from: v2  reason: collision with root package name */
    private Drawable f73373v2;

    /* renamed from: w  reason: collision with root package name */
    private final int f73374w;

    /* renamed from: w2  reason: collision with root package name */
    private final Drawable f73375w2;

    /* renamed from: w3  reason: collision with root package name */
    private final Drawable f73376w3;

    /* renamed from: x  reason: collision with root package name */
    private int f73377x;

    /* renamed from: x1  reason: collision with root package name */
    private final Rect f73378x1;

    /* renamed from: x2  reason: collision with root package name */
    private Drawable f73379x2;
    /* access modifiers changed from: private */

    /* renamed from: y  reason: collision with root package name */
    public boolean f73380y;

    /* renamed from: y1  reason: collision with root package name */
    private final Paint f73381y1;

    /* renamed from: y2  reason: collision with root package name */
    private Drawable f73382y2;

    /* renamed from: z  reason: collision with root package name */
    private boolean f73383z;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Direction {
        public static final int BOTTOM = 4;
        public static final int LEFT = 6;
        public static final int LEFT_BOTTOM = 5;
        public static final int LEFT_TOP = 7;
        public static final int RIGHT = 2;
        public static final int RIGHT_BOTTOM = 3;
        public static final int RIGHT_TOP = 1;
        public static final int TOP = 0;
    }

    @Retention(RetentionPolicy.SOURCE)
    private @interface MatrixName {
    }

    class a extends GestureDetector.SimpleOnGestureListener {
        a() {
        }

        public boolean onDoubleTap(MotionEvent motionEvent) {
            if (DeviceDetailTopologyView.this.f73380y) {
                DeviceDetailTopologyView deviceDetailTopologyView = DeviceDetailTopologyView.this;
                float f10 = deviceDetailTopologyView.X(0, deviceDetailTopologyView.f73361n);
                if (DeviceDetailTopologyView.this.f73363p.isIdentity()) {
                    float[] l10 = DeviceDetailTopologyView.this.k0(motionEvent.getX(), motionEvent.getY(), DeviceDetailTopologyView.this.f73362o);
                    DeviceDetailTopologyView.this.f73363p.postScale(1.5f, 1.5f, l10[0], l10[1]);
                    DeviceDetailTopologyView.this.P();
                } else if (f10 <= DeviceDetailTopologyView.Gd) {
                    DeviceDetailTopologyView.this.f73363p.reset();
                }
                DeviceDetailTopologyView.this.p0();
                DeviceDetailTopologyView.this.invalidate();
            }
            return true;
        }

        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f10, float f11) {
            DeviceDetailTopologyView deviceDetailTopologyView = DeviceDetailTopologyView.this;
            float f12 = deviceDetailTopologyView.X(0, deviceDetailTopologyView.f73361n);
            if (DeviceDetailTopologyView.this.f73380y) {
                int g10 = com.tplink.libtputility.platform.a.g(DeviceDetailTopologyView.this.getContext());
                int f13 = com.tplink.libtputility.platform.a.f(DeviceDetailTopologyView.this.getContext());
                DeviceDetailTopologyView deviceDetailTopologyView2 = DeviceDetailTopologyView.this;
                float f14 = 1.0f - f12;
                float f15 = deviceDetailTopologyView2.X(2, deviceDetailTopologyView2.f73363p) - ((((float) g10) * f14) / 2.0f);
                DeviceDetailTopologyView deviceDetailTopologyView3 = DeviceDetailTopologyView.this;
                float f16 = (float) f13;
                float f17 = deviceDetailTopologyView3.X(5, deviceDetailTopologyView3.f73363p) - ((f14 * f16) / 2.0f);
                float f18 = ((float) (g10 * 2)) / 3.0f;
                if ((f15 <= f18 || f10 >= 0.0f) && (((-f15) <= f18 || f10 <= 0.0f) && ((f17 <= f16 / 2.0f || f11 >= 0.0f) && (((f17 + DeviceDetailTopologyView.this.f73342dc) - (f16 / 5.0f) >= 0.0f || f11 <= 0.0f) && Math.abs(f11) < 100.0f && Math.abs(f10) < 100.0f)))) {
                    DeviceDetailTopologyView.this.f73363p.preTranslate((-f10) / f12, (-f11) / f12);
                    DeviceDetailTopologyView.this.f73346fd.u(true);
                    DeviceDetailTopologyView.this.invalidate();
                }
            }
            return true;
        }
    }

    class b extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        b() {
        }

        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            if (DeviceDetailTopologyView.this.f73380y) {
                float scaleFactor = scaleGestureDetector.getScaleFactor();
                float focusX = scaleGestureDetector.getFocusX();
                float focusY = scaleGestureDetector.getFocusY();
                DeviceDetailTopologyView deviceDetailTopologyView = DeviceDetailTopologyView.this;
                float[] l10 = deviceDetailTopologyView.k0(focusX, focusY, deviceDetailTopologyView.f73362o);
                float e10 = DeviceDetailTopologyView.this.c0(scaleFactor);
                DeviceDetailTopologyView.this.f73363p.preScale(e10, e10, l10[0], l10[1]);
                DeviceDetailTopologyView.this.p0();
                DeviceDetailTopologyView.this.invalidate();
            }
            return true;
        }
    }

    public interface c {
        void a(DeviceInfoItem deviceInfoItem);
    }

    private class d {

        /* renamed from: a  reason: collision with root package name */
        private float f73386a;

        /* renamed from: b  reason: collision with root package name */
        private float f73387b;

        /* renamed from: c  reason: collision with root package name */
        private final float f73388c;

        /* renamed from: d  reason: collision with root package name */
        private final int f73389d;

        /* renamed from: e  reason: collision with root package name */
        private final int f73390e;

        /* renamed from: f  reason: collision with root package name */
        private float f73391f;

        /* renamed from: g  reason: collision with root package name */
        private float f73392g;

        /* renamed from: h  reason: collision with root package name */
        private final Paint f73393h;

        /* renamed from: i  reason: collision with root package name */
        private final Paint f73394i;

        /* renamed from: j  reason: collision with root package name */
        private int f73395j;

        /* renamed from: k  reason: collision with root package name */
        private int f73396k;

        /* renamed from: l  reason: collision with root package name */
        private boolean f73397l;

        private d() {
            float f10 = DeviceDetailTopologyView.this.getContext().getResources().getDisplayMetrics().density;
            this.f73388c = f10;
            int i10 = (int) (31.0f * f10);
            this.f73389d = i10;
            int i11 = (int) (f10 * 12.0f);
            this.f73390e = i11;
            this.f73391f = (float) i10;
            this.f73392g = (float) (i10 + i11);
            this.f73393h = new Paint();
            this.f73394i = new Paint();
            this.f73395j = (int) (((((float) ((i10 + i11) + i11)) - this.f73391f) * 255.0f) / ((float) ((i10 + i11) + i11)));
            this.f73396k = (int) (((((float) ((i10 + i11) + i11)) - this.f73392g) * 255.0f) / ((float) ((i10 + i11) + i11)));
            this.f73397l = false;
        }

        /* synthetic */ d(DeviceDetailTopologyView deviceDetailTopologyView, a aVar) {
            this();
        }

        public void a(Canvas canvas) {
            if (this.f73397l) {
                canvas.drawCircle(this.f73386a, this.f73387b, this.f73391f, this.f73393h);
                canvas.drawCircle(this.f73386a, this.f73387b, this.f73392g, this.f73394i);
            }
        }

        public void b(float f10, float f11) {
            this.f73386a = f10;
            this.f73387b = f11;
        }

        public void c() {
            if (this.f73397l) {
                float f10 = (float) (((double) this.f73391f) + 0.5d);
                this.f73391f = f10;
                float f11 = (float) (((double) this.f73392g) + 0.5d);
                this.f73392g = f11;
                int i10 = this.f73389d;
                int i11 = this.f73390e;
                if (f10 > ((float) (i10 + i11 + i11))) {
                    this.f73391f = (float) i10;
                }
                if (f11 > ((float) (i10 + i11 + i11))) {
                    this.f73392g = (float) i10;
                }
                int i12 = (int) (((((float) ((i10 + i11) + i11)) - this.f73391f) * 255.0f) / ((float) ((i10 + i11) + i11)));
                this.f73395j = i12;
                this.f73396k = (int) (((((float) ((i10 + i11) + i11)) - this.f73392g) * 255.0f) / ((float) ((i10 + i11) + i11)));
                this.f73393h.setAlpha(i12);
                this.f73394i.setAlpha(this.f73396k);
            }
        }

        public void d(int i10) {
            this.f73393h.setColor(i10);
            this.f73393h.setAlpha(this.f73395j);
            this.f73394i.setColor(i10);
            this.f73394i.setAlpha(this.f73396k);
        }

        public void e() {
            this.f73397l = true;
        }

        public void f() {
            this.f73397l = false;
        }
    }

    public DeviceDetailTopologyView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public DeviceDetailTopologyView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DeviceDetailTopologyView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Context context2 = context;
        AttributeSet attributeSet2 = attributeSet;
        this.f73334a = new float[9];
        int i11 = f73319ld;
        this.f73336b = i11;
        int i12 = f73320md;
        this.f73339c = i12;
        int i13 = f73321nd;
        this.f73341d = i13;
        int i14 = f73322od;
        this.f73343e = i14;
        int i15 = f73323pd;
        this.f73345f = i15;
        int i16 = f73324qd;
        this.f73347g = i16;
        int i17 = f73325rd;
        this.f73349h = i17;
        int i18 = f73326sd;
        this.f73351i = i18;
        int i19 = f73327td;
        this.f73355j = i19;
        int i20 = f73328ud;
        this.f73357k = i20;
        this.f73361n = new Matrix();
        this.f73362o = new Matrix();
        this.f73363p = new Matrix();
        this.f73377x = 0;
        this.B = null;
        this.I = new d1();
        d dVar = new d(this, (a) null);
        this.J = dVar;
        this.K = 0.0f;
        Paint paint = new Paint();
        this.L = paint;
        Paint paint2 = new Paint();
        this.M = paint2;
        d dVar2 = dVar;
        Paint paint3 = new Paint();
        this.P = paint3;
        Paint paint4 = paint3;
        Paint paint5 = new Paint();
        this.Q = paint5;
        Paint paint6 = paint5;
        Paint paint7 = new Paint();
        this.S = paint7;
        Paint paint8 = paint7;
        this.W = new Rect();
        TextPaint textPaint = new TextPaint();
        this.f73337b1 = textPaint;
        TextPaint textPaint2 = textPaint;
        this.f73352i1 = new Rect();
        Paint paint9 = new Paint();
        this.f73372v1 = paint9;
        Paint paint10 = paint9;
        this.f73378x1 = new Rect();
        Paint paint11 = new Paint();
        this.f73381y1 = paint11;
        Paint paint12 = paint11;
        this.V1 = new Rect();
        Paint paint13 = new Paint();
        this.f73338b2 = paint13;
        Paint paint14 = paint13;
        this.f73353i2 = new RectF();
        Paint paint15 = paint2;
        this.f73373v2 = e.a.b(getContext(), R.drawable.shape_rect_highlight_stroke_bg);
        this.f73375w2 = e.a.b(getContext(), R.drawable.shape_rect_secondary_20_stroke_bg);
        this.f73379x2 = e.a.b(getContext(), R.mipmap.ic_network);
        this.f73382y2 = e.a.b(getContext(), R.mipmap.ic_deco_main_bg);
        this.O2 = e.a.b(getContext(), R.mipmap.ic_deco_secondary_bg);
        Drawable b10 = e.a.b(getContext(), R.mipmap.ic_deco_main_dis_bg);
        this.V2 = b10;
        Drawable drawable = b10;
        this.f73376w3 = e.a.b(getContext(), R.drawable.shape_circle_secondary_40_stroke_bg);
        this.E3 = e.a.b(getContext(), R.drawable.shape_circle_highlight_40_stroke_bg);
        this.M3 = e.a.b(getContext(), R.drawable.svg_network_disconnect);
        this.E4 = e.a.b(getContext(), R.drawable.svg_warning_fail_small);
        this.M4 = e.a.b(getContext(), R.drawable.svg_warning_small);
        this.S4 = e.a.b(getContext(), R.drawable.svg_network_sim_card);
        this.G5 = e.a.b(getContext(), R.drawable.svg_network_hotspot);
        this.M5 = null;
        this.G6 = new ArrayList();
        this.P7 = new ArrayList();
        this.S7 = new ArrayList();
        this.P9 = new ArrayList();
        this.f73368sa = new ArrayList();
        this.f73340cc = new LinkedList();
        this.f73364pc = 0.0f;
        this.f73335ad = 0.0f;
        this.f73348gd = new HashMap();
        this.f73350hd = new ArrayList();
        this.f73354id = false;
        this.f73356jd = false;
        this.f73358kd = true;
        this.f73371v = T(context2.getString(R.string.location_bedroom));
        this.f73374w = com.tplink.libtputility.platform.a.b(context2, 100.0f);
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet2, d.t.TopologyView);
            this.f73336b = obtainStyledAttributes.getColor(5, i11);
            this.f73339c = obtainStyledAttributes.getColor(1, i12);
            this.f73345f = obtainStyledAttributes.getColor(6, i15);
            this.f73355j = obtainStyledAttributes.getColor(4, i19);
            this.f73357k = obtainStyledAttributes.getColor(9, i20);
            this.f73351i = obtainStyledAttributes.getColor(3, i18);
            this.f73341d = obtainStyledAttributes.getColor(8, i13);
            this.f73343e = obtainStyledAttributes.getColor(2, i14);
            this.f73347g = obtainStyledAttributes.getColor(7, i16);
            this.f73349h = obtainStyledAttributes.getColor(0, i17);
            obtainStyledAttributes.recycle();
        }
        paint.setStrokeWidth(8.0f);
        paint.setColor(this.f73341d);
        paint15.setStrokeWidth(5.0f);
        paint4.setStrokeWidth(5.0f);
        Paint paint16 = paint6;
        paint16.setStrokeWidth(5.0f);
        paint16.setColor(this.f73343e);
        Paint paint17 = paint8;
        paint17.setAntiAlias(true);
        paint17.setTextSize((float) com.tplink.libtputility.platform.a.b(context2, 10.0f));
        TextPaint textPaint3 = textPaint2;
        textPaint3.setAntiAlias(true);
        textPaint3.setTextSize((float) com.tplink.libtputility.platform.a.b(context2, 12.0f));
        textPaint3.setColor(this.f73349h);
        paint10.setTextSize((float) com.tplink.libtputility.platform.a.b(context2, 14.0f));
        Paint paint18 = paint12;
        paint18.setAntiAlias(true);
        paint18.setTextSize((float) com.tplink.libtputility.platform.a.b(context2, 14.0f));
        paint18.setColor(this.f73349h);
        paint14.setColor(Color.parseColor("#FFFFFF"));
        dVar2.d(this.f73357k);
        this.f73382y2.setAlpha(204);
        this.O2.setAlpha(204);
        if (drawable != null) {
            drawable.setAlpha(204);
        }
        setLayerType(2, (Paint) null);
        com.tplink.design.util.accessibility.c cVar = new com.tplink.design.util.accessibility.c(this);
        this.f73344ed = cVar;
        ViewCompat.B1(this, cVar);
        ViewCompat.R1(this, 1);
        this.f73346fd = new DeviceTopologyHelper(getContext(), this.f73344ed);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v6, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v16, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v18, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v19, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v7, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r15v8, resolved type: int} */
    /* JADX WARNING: type inference failed for: r25v1 */
    /* JADX WARNING: type inference failed for: r25v2 */
    /* JADX WARNING: type inference failed for: r25v3 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x07c2  */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x07c4  */
    /* JADX WARNING: Removed duplicated region for block: B:139:0x0828  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x082a  */
    /* JADX WARNING: Removed duplicated region for block: B:145:0x087d  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x087f  */
    /* JADX WARNING: Removed duplicated region for block: B:172:0x0a36  */
    /* JADX WARNING: Removed duplicated region for block: B:173:0x0a38  */
    /* JADX WARNING: Removed duplicated region for block: B:178:0x0a9c  */
    /* JADX WARNING: Removed duplicated region for block: B:179:0x0a9e  */
    /* JADX WARNING: Removed duplicated region for block: B:184:0x0af7  */
    /* JADX WARNING: Removed duplicated region for block: B:185:0x0af9  */
    /* JADX WARNING: Removed duplicated region for block: B:190:0x0b4e  */
    /* JADX WARNING: Removed duplicated region for block: B:191:0x0b50  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x03b3  */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void A(kotlin.Triple<java.lang.Integer, java.lang.Integer, java.lang.Integer> r48, android.graphics.Canvas r49, lj.c r50, lj.f r51, int r52, int r53, float r54, int r55) {
        /*
            r47 = this;
            r14 = r47
            r15 = r55
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r0 = r50.b()
            boolean r0 = r0.isGatewayDevice()
            if (r0 == 0) goto L_0x0013
            int r0 = r51.c()
            goto L_0x0017
        L_0x0013:
            int r0 = r51.m()
        L_0x0017:
            r20 = r0
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r0 = r50.b()
            boolean r0 = r0.isGatewayDevice()
            if (r0 == 0) goto L_0x0028
            int r0 = r51.b()
            goto L_0x002c
        L_0x0028:
            int r0 = r51.l()
        L_0x002c:
            r12 = r0
            int r0 = r20 / 2
            int r21 = r52 - r0
            int r9 = r52 + r0
            int r22 = r12 / 2
            int r23 = r53 - r22
            int r16 = r53 + r22
            java.util.List<lj.c> r0 = r14.S7
            r0.clear()
            java.util.List r0 = r50.a()
            java.util.Iterator r0 = r0.iterator()
        L_0x0046:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x0068
            java.lang.Object r1 = r0.next()
            lj.c r1 = (lj.c) r1
            java.util.List r2 = r1.a()
            if (r2 == 0) goto L_0x0046
            java.util.List r2 = r1.a()
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L_0x0046
            java.util.List<lj.c> r2 = r14.S7
            r2.add(r1)
            goto L_0x0046
        L_0x0068:
            java.util.List<lj.c> r0 = r14.S7
            int r13 = r0.size()
            r11 = 4
            if (r13 <= r11) goto L_0x007b
            java.util.List<lj.c> r0 = r14.S7
            com.tplink.tpm5.component.network.device.view.c1 r1 = new com.tplink.tpm5.component.network.device.view.c1
            r1.<init>(r14)
            java.util.Collections.sort(r0, r1)
        L_0x007b:
            r0 = 0
            r10 = 0
            if (r13 <= 0) goto L_0x008a
            java.util.List<lj.c> r1 = r14.S7
            java.lang.Object r1 = r1.get(r10)
            lj.c r1 = (lj.c) r1
            r24 = r1
            goto L_0x008c
        L_0x008a:
            r24 = r0
        L_0x008c:
            r8 = 1
            if (r13 <= r8) goto L_0x009a
            java.util.List<lj.c> r1 = r14.S7
            java.lang.Object r1 = r1.get(r8)
            lj.c r1 = (lj.c) r1
            r25 = r1
            goto L_0x009c
        L_0x009a:
            r25 = r0
        L_0x009c:
            r7 = 2
            if (r13 <= r7) goto L_0x00aa
            java.util.List<lj.c> r1 = r14.S7
            java.lang.Object r1 = r1.get(r7)
            lj.c r1 = (lj.c) r1
            r18 = r1
            goto L_0x00ac
        L_0x00aa:
            r18 = r0
        L_0x00ac:
            r6 = 3
            if (r13 <= r6) goto L_0x00b7
            java.util.List<lj.c> r0 = r14.S7
            java.lang.Object r0 = r0.get(r6)
            lj.c r0 = (lj.c) r0
        L_0x00b7:
            r19 = r0
            java.util.List r0 = r50.a()
            int r5 = r0.size()
            r0 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r2 = java.lang.Math.sqrt(r0)
            double r26 = r2 / r0
            int r0 = r51.e()
            int r1 = r51.l()
            int r1 = r1 + r12
            int r1 = r1 / r7
            int r0 = r0 + r1
            double r0 = (double) r0
            double r0 = r0 * r26
            int r0 = (int) r0
            int r28 = r52 - r0
            int r29 = r53 - r0
            int r30 = r52 + r0
            int r31 = r53 + r0
            r4 = 7
            if (r15 == 0) goto L_0x00eb
            if (r15 == r4) goto L_0x00eb
            if (r15 != r8) goto L_0x00e8
            goto L_0x00eb
        L_0x00e8:
            r17 = r10
            goto L_0x00ed
        L_0x00eb:
            r17 = r8
        L_0x00ed:
            r32 = 8
            r3 = 5
            r2 = 6
            if (r13 != 0) goto L_0x03e9
            if (r17 == 0) goto L_0x025c
            int r0 = r5 % 2
            if (r0 == r8) goto L_0x0102
            if (r5 <= r2) goto L_0x00fc
            goto L_0x0102
        L_0x00fc:
            r33 = r3
            r11 = r5
            r15 = r7
            r7 = r10
            goto L_0x014a
        L_0x0102:
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r8
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r4 = r48.getThird()
            java.lang.Integer r4 = (java.lang.Integer) r4
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r1.<init>(r0, r4, r6)
            java.util.List r0 = r50.a()
            java.lang.Object r0 = r0.get(r10)
            lj.c r0 = (lj.c) r0
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r4 = r0.b()
            r17 = 0
            r0 = r47
            r6 = r2
            r2 = r49
            r33 = r3
            r3 = r4
            r4 = r51
            r11 = r5
            r5 = r16
            r15 = r6
            r6 = r52
            r15 = r7
            r7 = r17
            r8 = r54
            int r0 = r0.F(r1, r2, r3, r4, r5, r6, r7, r8)
            r7 = r0
        L_0x014a:
            if (r11 < r15) goto L_0x01c1
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r8 = 1
            int r0 = r0 + r8
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r33)
            r1.<init>(r0, r2, r3)
            java.util.List r0 = r50.a()
            java.lang.Object r0 = r0.get(r7)
            lj.c r0 = (lj.c) r0
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r3 = r0.b()
            r0 = r47
            r2 = r49
            r4 = r51
            r5 = r21
            r6 = r53
            r15 = r8
            r8 = r54
            int r7 = r0.H(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r15
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r15)
            r1.<init>(r0, r2, r3)
            java.util.List r0 = r50.a()
            java.lang.Object r0 = r0.get(r7)
            lj.c r0 = (lj.c) r0
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r3 = r0.b()
            r0 = r47
            r2 = r49
            r5 = r9
            int r0 = r0.L(r1, r2, r3, r4, r5, r6, r7, r8)
            r9 = r0
            goto L_0x01c3
        L_0x01c1:
            r15 = 1
            r9 = r7
        L_0x01c3:
            r0 = 4
            if (r11 < r0) goto L_0x0250
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r2 = r48.getFirst()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            int r2 = r2 + r15
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r3 = r48.getThird()
            java.lang.Integer r3 = (java.lang.Integer) r3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.<init>(r2, r3, r0)
            java.util.List r0 = r50.a()
            java.lang.Object r0 = r0.get(r9)
            lj.c r0 = (lj.c) r0
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r3 = r0.b()
            r0 = r47
            r2 = r49
            r4 = r51
            r5 = r28
            r6 = r31
            r7 = r52
            r8 = r53
            r16 = r9
            r9 = r12
            r10 = r16
            r38 = r11
            r11 = r54
            r39 = r12
            r40 = r13
            r12 = r26
            int r10 = r0.G(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r15
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            r3 = 2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r1.<init>(r0, r2, r3)
            java.util.List r0 = r50.a()
            java.lang.Object r0 = r0.get(r10)
            lj.c r0 = (lj.c) r0
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r3 = r0.b()
            r0 = r47
            r2 = r49
            r5 = r30
            r9 = r39
            int r0 = r0.K(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r12 = r0
            r15 = r38
            goto L_0x0259
        L_0x0250:
            r16 = r9
            r39 = r12
            r40 = r13
            r15 = r11
            r12 = r16
        L_0x0259:
            r0 = 6
            goto L_0x03b1
        L_0x025c:
            r33 = r3
            r38 = r5
            r15 = r8
            r39 = r12
            r40 = r13
            r12 = r38
            int r5 = r12 % 2
            if (r5 == r15) goto L_0x0273
            r0 = 6
            if (r12 <= r0) goto L_0x026f
            goto L_0x0273
        L_0x026f:
            r0 = 2
            r7 = 0
            r13 = 0
            goto L_0x02b3
        L_0x0273:
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r15
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            r1.<init>(r0, r2, r3)
            java.util.List r0 = r50.a()
            r13 = 0
            java.lang.Object r0 = r0.get(r13)
            lj.c r0 = (lj.c) r0
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r3 = r0.b()
            r7 = 0
            r0 = r47
            r2 = r49
            r4 = r51
            r5 = r23
            r6 = r52
            r8 = r54
            int r0 = r0.N(r1, r2, r3, r4, r5, r6, r7, r8)
            r7 = r0
            r0 = 2
        L_0x02b3:
            if (r12 < r0) goto L_0x0328
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r15
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r33)
            r1.<init>(r0, r2, r3)
            java.util.List r0 = r50.a()
            java.lang.Object r0 = r0.get(r7)
            lj.c r0 = (lj.c) r0
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r3 = r0.b()
            r0 = r47
            r2 = r49
            r4 = r51
            r5 = r21
            r6 = r53
            r8 = r54
            int r7 = r0.H(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r15
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r15)
            r1.<init>(r0, r2, r3)
            java.util.List r0 = r50.a()
            java.lang.Object r0 = r0.get(r7)
            lj.c r0 = (lj.c) r0
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r3 = r0.b()
            r0 = r47
            r2 = r49
            r5 = r9
            int r0 = r0.L(r1, r2, r3, r4, r5, r6, r7, r8)
            r10 = r0
            goto L_0x0329
        L_0x0328:
            r10 = r7
        L_0x0329:
            r0 = 4
            if (r12 < r0) goto L_0x03ae
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r15
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            r3 = 6
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r1.<init>(r0, r2, r4)
            java.util.List r0 = r50.a()
            java.lang.Object r0 = r0.get(r10)
            lj.c r0 = (lj.c) r0
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r3 = r0.b()
            r0 = r47
            r2 = r49
            r4 = r51
            r5 = r28
            r6 = r29
            r7 = r52
            r8 = r53
            r9 = r39
            r11 = r54
            r41 = r12
            r12 = r26
            int r10 = r0.I(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r15
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r32)
            r1.<init>(r0, r2, r3)
            java.util.List r0 = r50.a()
            java.lang.Object r0 = r0.get(r10)
            lj.c r0 = (lj.c) r0
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r3 = r0.b()
            r0 = r47
            r2 = r49
            r5 = r30
            int r0 = r0.M(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r12 = r0
            r15 = r41
            goto L_0x0259
        L_0x03ae:
            r15 = r12
            r0 = 6
            r12 = r10
        L_0x03b1:
            if (r15 < r0) goto L_0x03e5
            java.util.List r0 = r50.a()
            r13 = 0
            lj.c[] r1 = new lj.c[r13]
            java.util.List r16 = r14.b0(r0, r1)
            r0 = r47
            r1 = r48
            r2 = r49
            r3 = r51
            r4 = r28
            r5 = r30
            r6 = r29
            r7 = r31
            r8 = r52
            r9 = r53
            r10 = r39
            r11 = r20
            r13 = r54
            r38 = r15
            r14 = r26
            r17 = r38
            r18 = r55
            r19 = r40
            r0.O(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r16, r17, r18, r19)
        L_0x03e5:
            r36 = r39
            goto L_0x0e83
        L_0x03e9:
            r33 = r3
            r38 = r5
            r15 = r8
            r39 = r12
            r40 = r13
            r13 = r10
            r37 = 1067030938(0x3f99999a, float:1.2)
            r41 = 1077936128(0x40400000, float:3.0)
            r14 = r40
            if (r14 == r15) goto L_0x0b94
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r0 = r50.b()
            boolean r0 = r0.isGatewayDevice()
            if (r0 != 0) goto L_0x0408
            goto L_0x0b94
        L_0x0408:
            r40 = 1073741824(0x40000000, float:2.0)
            r12 = 2
            if (r14 != r12) goto L_0x0601
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r0 = r50.b()
            boolean r0 = r0.isGatewayDevice()
            if (r0 == 0) goto L_0x0601
            java.util.List r0 = r50.a()
            lj.c[] r1 = new lj.c[r12]
            r1[r13] = r24
            r1[r15] = r25
            r11 = r47
            java.util.List r10 = r11.b0(r0, r1)
            r8 = r38
            if (r8 < r6) goto L_0x0464
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r15
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            r1.<init>(r0, r2, r3)
            java.lang.Object r0 = r10.get(r13)
            r3 = r0
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r3 = (com.tplink.tpm5.component.network.device.bean.DeviceInfoItem) r3
            r7 = 0
            r0 = r47
            r2 = r49
            r4 = r51
            r5 = r16
            r6 = r52
            r15 = r8
            r8 = r54
            int r0 = r0.F(r1, r2, r3, r4, r5, r6, r7, r8)
            r7 = r0
            goto L_0x0466
        L_0x0464:
            r15 = r8
            r7 = r13
        L_0x0466:
            r8 = 4
            if (r15 < r8) goto L_0x04a3
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2 = 1
            int r0 = r0 + r2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r33)
            r1.<init>(r0, r2, r3)
            java.lang.Object r0 = r10.get(r7)
            r3 = r0
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r3 = (com.tplink.tpm5.component.network.device.bean.DeviceInfoItem) r3
            r0 = r47
            r2 = r49
            r4 = r51
            r5 = r21
            r6 = r53
            r16 = r8
            r8 = r54
            int r0 = r0.H(r1, r2, r3, r4, r5, r6, r7, r8)
            r7 = r0
            goto L_0x04a5
        L_0x04a3:
            r16 = r8
        L_0x04a5:
            r8 = r33
            if (r15 < r8) goto L_0x04e3
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r17 = 1
            int r0 = r0 + 1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r17)
            r1.<init>(r0, r2, r3)
            java.lang.Object r0 = r10.get(r7)
            r3 = r0
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r3 = (com.tplink.tpm5.component.network.device.bean.DeviceInfoItem) r3
            r0 = r47
            r2 = r49
            r4 = r51
            r5 = r9
            r6 = r53
            r8 = r54
            int r0 = r0.L(r1, r2, r3, r4, r5, r6, r7, r8)
            r18 = r0
            goto L_0x04e7
        L_0x04e3:
            r17 = 1
            r18 = r7
        L_0x04e7:
            r7 = 6
            if (r15 < r7) goto L_0x051e
            r0 = r47
            r1 = r48
            r2 = r49
            r3 = r51
            r4 = r28
            r5 = r30
            r6 = r29
            r7 = r31
            r8 = r52
            r9 = r53
            r19 = r10
            r10 = r39
            r34 = r16
            r11 = r20
            r16 = r12
            r12 = r18
            r13 = r54
            r33 = r14
            r38 = r15
            r14 = r26
            r16 = r19
            r17 = r38
            r18 = r55
            r19 = r33
            r0.O(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r16, r17, r18, r19)
            goto L_0x0520
        L_0x051e:
            r34 = r16
        L_0x0520:
            int r0 = r51.e()
            r14 = 2
            int r0 = r0 * r14
            int r1 = r51.l()
            r15 = 3
            int r1 = r1 * r15
            int r1 = r1 / r14
            int r0 = r0 + r1
            int r1 = r51.l()
            int r1 = r1 / r14
            int r1 = r1 + r22
            int r1 = r1 + r0
            double r1 = (double) r1
            double r1 = r1 * r26
            int r10 = (int) r1
            float r0 = (float) r0
            r12 = r39
            float r1 = (float) r12
            float r1 = r1 / r40
            float r0 = r0 + r1
            double r2 = (double) r0
            double r2 = r2 * r26
            int r11 = (int) r2
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r2 = r24.b()
            int r13 = (r54 > r37 ? 1 : (r54 == r37 ? 0 : -1))
            r15 = r47
            if (r13 >= 0) goto L_0x0558
            int r0 = r15.f73377x
            float r0 = (float) r0
            int r0 = (r0 > r41 ? 1 : (r0 == r41 ? 0 : -1))
            if (r0 <= 0) goto L_0x0558
            r3 = 1
            goto L_0x0559
        L_0x0558:
            r3 = 0
        L_0x0559:
            int r4 = r52 - r11
            int r16 = r53 + r11
            double r0 = (double) r1
            double r0 = r0 * r26
            int r9 = (int) r0
            int r6 = r52 - r9
            int r17 = r53 + r9
            r8 = -45
            r0 = r47
            r1 = r49
            r5 = r16
            r7 = r17
            r18 = r9
            r9 = r51
            r0.r(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r9 = 1
            int r0 = r0 + r9
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r34)
            r1.<init>(r0, r2, r3)
            int r5 = r52 - r10
            int r19 = r53 + r10
            r8 = 1
            r0 = r47
            r2 = r49
            r3 = r24
            r4 = r51
            r6 = r19
            r7 = r54
            r0.A(r1, r2, r3, r4, r5, r6, r7, r8)
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r2 = r25.b()
            if (r13 >= 0) goto L_0x05b8
            int r0 = r15.f73377x
            float r0 = (float) r0
            int r0 = (r0 > r41 ? 1 : (r0 == r41 ? 0 : -1))
            if (r0 <= 0) goto L_0x05b8
            r3 = r9
            goto L_0x05b9
        L_0x05b8:
            r3 = 0
        L_0x05b9:
            int r4 = r52 + r18
            int r6 = r52 + r11
            r8 = 45
            r0 = r47
            r1 = r49
            r5 = r17
            r7 = r16
            r13 = r9
            r9 = r51
            r0.r(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r13
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r14)
            r1.<init>(r0, r2, r3)
            int r5 = r52 + r10
            r8 = 7
            r0 = r47
            r2 = r49
            r3 = r25
            r4 = r51
            r6 = r19
            r7 = r54
            r0.A(r1, r2, r3, r4, r5, r6, r7, r8)
            r36 = r12
            goto L_0x0e83
        L_0x0601:
            r11 = r47
            r13 = r15
            r8 = r33
            r7 = 6
            r34 = 4
            r15 = r6
            r33 = r14
            r14 = r12
            r12 = r39
            r10 = r33
            if (r10 != r15) goto L_0x08c5
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r0 = r50.b()
            boolean r0 = r0.isGatewayDevice()
            if (r0 == 0) goto L_0x08c5
            java.util.List r0 = r50.a()
            lj.c[] r1 = new lj.c[r15]
            r10 = 0
            r1[r10] = r24
            r1[r13] = r25
            r1[r14] = r18
            java.util.List r6 = r11.b0(r0, r1)
            r3 = r34
            r5 = r38
            if (r5 < r3) goto L_0x067c
            int r0 = r5 % 2
            if (r0 != 0) goto L_0x067c
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r13
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r15)
            r1.<init>(r0, r2, r3)
            java.lang.Object r0 = r6.get(r10)
            r3 = r0
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r3 = (com.tplink.tpm5.component.network.device.bean.DeviceInfoItem) r3
            r17 = 0
            r0 = r47
            r2 = r49
            r33 = 4
            r14 = r4
            r4 = r51
            r14 = r5
            r5 = r16
            r42 = r6
            r6 = r52
            r16 = r7
            r7 = r17
            r15 = r8
            r8 = r54
            int r0 = r0.F(r1, r2, r3, r4, r5, r6, r7, r8)
            r7 = r0
            goto L_0x0685
        L_0x067c:
            r33 = r3
            r14 = r5
            r42 = r6
            r16 = r7
            r15 = r8
            r7 = r10
        L_0x0685:
            if (r14 < r15) goto L_0x06ee
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r13
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r15)
            r1.<init>(r0, r2, r3)
            r15 = r42
            java.lang.Object r0 = r15.get(r7)
            r3 = r0
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r3 = (com.tplink.tpm5.component.network.device.bean.DeviceInfoItem) r3
            r0 = r47
            r2 = r49
            r4 = r51
            r5 = r21
            r6 = r53
            r8 = r54
            int r7 = r0.H(r1, r2, r3, r4, r5, r6, r7, r8)
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r13
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r13)
            r1.<init>(r0, r2, r3)
            java.lang.Object r0 = r15.get(r7)
            r3 = r0
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r3 = (com.tplink.tpm5.component.network.device.bean.DeviceInfoItem) r3
            r0 = r47
            r2 = r49
            r5 = r9
            int r0 = r0.L(r1, r2, r3, r4, r5, r6, r7, r8)
            r9 = r0
            goto L_0x06f1
        L_0x06ee:
            r15 = r42
            r9 = r7
        L_0x06f1:
            r0 = 7
            if (r14 != r0) goto L_0x0739
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r13
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r32)
            r1.<init>(r0, r2, r3)
            java.lang.Object r0 = r15.get(r9)
            r3 = r0
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r3 = (com.tplink.tpm5.component.network.device.bean.DeviceInfoItem) r3
            r0 = r47
            r2 = r49
            r4 = r51
            r5 = r30
            r6 = r29
            r7 = r52
            r8 = r53
            r19 = r9
            r9 = r12
            r14 = r10
            r10 = r19
            r15 = r11
            r11 = r54
            r39 = r12
            r15 = r13
            r12 = r26
            r0.M(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            goto L_0x078a
        L_0x0739:
            r19 = r9
            r39 = r12
            r34 = r15
            r12 = r10
            r15 = r13
            r13 = r11
            if (r14 <= r0) goto L_0x078a
            kotlin.Triple r0 = new kotlin.Triple
            r1 = r0
            java.lang.Object r2 = r48.getFirst()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            int r2 = r2 + r15
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r3 = r48.getThird()
            java.lang.Integer r3 = (java.lang.Integer) r3
            java.lang.Integer r4 = java.lang.Integer.valueOf(r32)
            r0.<init>(r2, r3, r4)
            r17 = 1
            r0 = r47
            r2 = r49
            r3 = r51
            r4 = r28
            r5 = r30
            r6 = r29
            r7 = r31
            r8 = r52
            r9 = r53
            r10 = r39
            r11 = r20
            r14 = r12
            r12 = r19
            r13 = r54
            r35 = r16
            r16 = r34
            r14 = r26
            r0.J(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r16, r17)
            goto L_0x078c
        L_0x078a:
            r35 = r16
        L_0x078c:
            int r0 = r51.e()
            r13 = 2
            int r0 = r0 * r13
            int r1 = r51.l()
            r12 = 3
            int r1 = r1 * r12
            int r1 = r1 / r13
            int r0 = r0 + r1
            int r1 = r51.l()
            int r1 = r1 / r13
            int r1 = r1 + r22
            int r1 = r1 + r0
            double r1 = (double) r1
            double r1 = r1 * r26
            int r10 = (int) r1
            float r0 = (float) r0
            r11 = r39
            float r1 = (float) r11
            float r1 = r1 / r40
            float r0 = r0 + r1
            double r2 = (double) r0
            double r2 = r2 * r26
            int r12 = (int) r2
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r2 = r24.b()
            int r14 = (r54 > r37 ? 1 : (r54 == r37 ? 0 : -1))
            r15 = r47
            if (r14 >= 0) goto L_0x07c4
            int r0 = r15.f73377x
            float r0 = (float) r0
            int r0 = (r0 > r41 ? 1 : (r0 == r41 ? 0 : -1))
            if (r0 <= 0) goto L_0x07c4
            r3 = 1
            goto L_0x07c5
        L_0x07c4:
            r3 = 0
        L_0x07c5:
            int r16 = r52 - r12
            int r17 = r53 + r12
            double r0 = (double) r1
            double r0 = r0 * r26
            int r9 = (int) r0
            int r19 = r52 - r9
            int r22 = r53 + r9
            r8 = -45
            r0 = r47
            r1 = r49
            r4 = r16
            r5 = r17
            r6 = r19
            r7 = r22
            r26 = r9
            r9 = r51
            r0.r(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r9 = 1
            int r0 = r0 + r9
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r33)
            r1.<init>(r0, r2, r3)
            int r27 = r52 - r10
            int r28 = r53 + r10
            r8 = 1
            r0 = r47
            r2 = r49
            r3 = r24
            r4 = r51
            r5 = r27
            r6 = r28
            r7 = r54
            r0.A(r1, r2, r3, r4, r5, r6, r7, r8)
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r2 = r25.b()
            if (r14 >= 0) goto L_0x082a
            int r0 = r15.f73377x
            float r0 = (float) r0
            int r0 = (r0 > r41 ? 1 : (r0 == r41 ? 0 : -1))
            if (r0 <= 0) goto L_0x082a
            r3 = r9
            goto L_0x082b
        L_0x082a:
            r3 = 0
        L_0x082b:
            int r4 = r52 + r26
            int r6 = r52 + r12
            r8 = 45
            r0 = r47
            r1 = r49
            r5 = r22
            r7 = r17
            r13 = r9
            r9 = r51
            r0.r(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r13
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            r3 = 2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r1.<init>(r0, r2, r3)
            int r5 = r52 + r10
            r8 = 7
            r0 = r47
            r2 = r49
            r3 = r25
            r4 = r51
            r6 = r28
            r7 = r54
            r0.A(r1, r2, r3, r4, r5, r6, r7, r8)
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r2 = r18.b()
            if (r14 >= 0) goto L_0x087f
            int r0 = r15.f73377x
            float r0 = (float) r0
            int r0 = (r0 > r41 ? 1 : (r0 == r41 ? 0 : -1))
            if (r0 <= 0) goto L_0x087f
            r3 = r13
            goto L_0x0880
        L_0x087f:
            r3 = 0
        L_0x0880:
            int r5 = r53 - r12
            int r7 = r53 - r26
            r8 = 45
            r0 = r47
            r1 = r49
            r4 = r16
            r6 = r19
            r9 = r51
            r0.r(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r13
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r35)
            r1.<init>(r0, r2, r3)
            int r6 = r53 - r10
            r8 = 3
            r0 = r47
            r2 = r49
            r3 = r18
            r4 = r51
            r5 = r27
        L_0x08be:
            r7 = r54
            r0.A(r1, r2, r3, r4, r5, r6, r7, r8)
            goto L_0x0b90
        L_0x08c5:
            r35 = r7
            r33 = r34
            r14 = r38
            r46 = r15
            r15 = r8
            r8 = r11
            r11 = r12
            r12 = r46
            r7 = r33
            if (r10 < r7) goto L_0x0b8f
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r0 = r50.b()
            boolean r0 = r0.isGatewayDevice()
            if (r0 == 0) goto L_0x0b8f
            java.util.List r0 = r50.a()
            lj.c[] r1 = new lj.c[r7]
            r10 = 0
            r1[r10] = r24
            r1[r13] = r25
            r33 = 2
            r1[r33] = r18
            r1[r12] = r19
            java.util.List r6 = r8.b0(r0, r1)
            if (r14 < r15) goto L_0x093a
            int r5 = r14 % 2
            if (r5 != r13) goto L_0x093a
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r13
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r12)
            r1.<init>(r0, r2, r3)
            java.lang.Object r0 = r6.get(r10)
            r3 = r0
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r3 = (com.tplink.tpm5.component.network.device.bean.DeviceInfoItem) r3
            r17 = 0
            r0 = r47
            r2 = r49
            r4 = r51
            r5 = r16
            r43 = r6
            r6 = r52
            r36 = r7
            r7 = r17
            r8 = r54
            int r0 = r0.F(r1, r2, r3, r4, r5, r6, r7, r8)
            r7 = r0
            goto L_0x093f
        L_0x093a:
            r43 = r6
            r36 = r7
            r7 = r10
        L_0x093f:
            r8 = r35
            if (r14 < r8) goto L_0x09fc
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r13
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r15)
            r1.<init>(r0, r2, r3)
            r15 = r43
            java.lang.Object r0 = r15.get(r7)
            r3 = r0
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r3 = (com.tplink.tpm5.component.network.device.bean.DeviceInfoItem) r3
            r0 = r47
            r2 = r49
            r4 = r51
            r5 = r21
            r6 = r53
            r35 = r8
            r8 = r54
            int r8 = r0.H(r1, r2, r3, r4, r5, r6, r7, r8)
            r0 = 7
            if (r14 != r0) goto L_0x09b4
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r13
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r13)
            r1.<init>(r0, r2, r3)
            java.lang.Object r0 = r15.get(r8)
            r3 = r0
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r3 = (com.tplink.tpm5.component.network.device.bean.DeviceInfoItem) r3
            r0 = r47
            r2 = r49
            r4 = r51
            r5 = r9
            r6 = r53
            r7 = r8
            r8 = r54
            r0.L(r1, r2, r3, r4, r5, r6, r7, r8)
            goto L_0x09fe
        L_0x09b4:
            if (r14 <= r0) goto L_0x09fe
            kotlin.Triple r0 = new kotlin.Triple
            r1 = r0
            java.lang.Object r2 = r48.getFirst()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            int r2 = r2 + r13
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r3 = r48.getThird()
            java.lang.Integer r3 = (java.lang.Integer) r3
            java.lang.Integer r4 = java.lang.Integer.valueOf(r13)
            r0.<init>(r2, r3, r4)
            r17 = 2
            r0 = r47
            r2 = r49
            r3 = r51
            r4 = r28
            r5 = r30
            r6 = r29
            r7 = r31
            r14 = r8
            r8 = r52
            r9 = r53
            r10 = r11
            r44 = r11
            r11 = r20
            r12 = r14
            r14 = r33
            r13 = r54
            r16 = r15
            r14 = r26
            r0.J(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r16, r17)
            goto L_0x0a00
        L_0x09fc:
            r35 = r8
        L_0x09fe:
            r44 = r11
        L_0x0a00:
            int r0 = r51.e()
            r12 = 2
            int r0 = r0 * r12
            int r1 = r51.l()
            r13 = 3
            int r1 = r1 * r13
            int r1 = r1 / r12
            int r0 = r0 + r1
            int r1 = r51.l()
            int r1 = r1 / r12
            int r1 = r1 + r22
            int r1 = r1 + r0
            double r1 = (double) r1
            double r1 = r1 * r26
            int r10 = (int) r1
            float r0 = (float) r0
            r11 = r44
            float r1 = (float) r11
            float r1 = r1 / r40
            float r0 = r0 + r1
            double r2 = (double) r0
            double r2 = r2 * r26
            int r13 = (int) r2
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r2 = r24.b()
            int r14 = (r54 > r37 ? 1 : (r54 == r37 ? 0 : -1))
            r15 = r47
            if (r14 >= 0) goto L_0x0a38
            int r0 = r15.f73377x
            float r0 = (float) r0
            int r0 = (r0 > r41 ? 1 : (r0 == r41 ? 0 : -1))
            if (r0 <= 0) goto L_0x0a38
            r3 = 1
            goto L_0x0a39
        L_0x0a38:
            r3 = 0
        L_0x0a39:
            int r16 = r52 - r13
            int r17 = r53 + r13
            double r0 = (double) r1
            double r0 = r0 * r26
            int r9 = (int) r0
            int r22 = r52 - r9
            int r26 = r53 + r9
            r8 = -45
            r0 = r47
            r1 = r49
            r4 = r16
            r5 = r17
            r6 = r22
            r7 = r26
            r27 = r9
            r9 = r51
            r0.r(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r9 = 1
            int r0 = r0 + r9
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r36)
            r1.<init>(r0, r2, r3)
            int r28 = r52 - r10
            int r29 = r53 + r10
            r8 = 1
            r0 = r47
            r2 = r49
            r3 = r24
            r4 = r51
            r5 = r28
            r6 = r29
            r7 = r54
            r0.A(r1, r2, r3, r4, r5, r6, r7, r8)
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r2 = r25.b()
            if (r14 >= 0) goto L_0x0a9e
            int r0 = r15.f73377x
            float r0 = (float) r0
            int r0 = (r0 > r41 ? 1 : (r0 == r41 ? 0 : -1))
            if (r0 <= 0) goto L_0x0a9e
            r3 = r9
            goto L_0x0a9f
        L_0x0a9e:
            r3 = 0
        L_0x0a9f:
            int r24 = r52 + r27
            int r30 = r52 + r13
            r8 = 45
            r0 = r47
            r1 = r49
            r4 = r24
            r5 = r26
            r6 = r30
            r7 = r17
            r12 = r9
            r9 = r51
            r0.r(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r12
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            r3 = 2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r1.<init>(r0, r2, r3)
            int r17 = r52 + r10
            r8 = 7
            r0 = r47
            r2 = r49
            r3 = r25
            r4 = r51
            r5 = r17
            r6 = r29
            r7 = r54
            r0.A(r1, r2, r3, r4, r5, r6, r7, r8)
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r2 = r18.b()
            if (r14 >= 0) goto L_0x0af9
            int r0 = r15.f73377x
            float r0 = (float) r0
            int r0 = (r0 > r41 ? 1 : (r0 == r41 ? 0 : -1))
            if (r0 <= 0) goto L_0x0af9
            r3 = r12
            goto L_0x0afa
        L_0x0af9:
            r3 = 0
        L_0x0afa:
            int r13 = r53 - r13
            int r25 = r53 - r27
            r8 = 45
            r0 = r47
            r1 = r49
            r4 = r16
            r5 = r13
            r6 = r22
            r7 = r25
            r9 = r51
            r0.r(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r12
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r35)
            r1.<init>(r0, r2, r3)
            int r10 = r53 - r10
            r8 = 3
            r0 = r47
            r2 = r49
            r3 = r18
            r4 = r51
            r5 = r28
            r6 = r10
            r7 = r54
            r0.A(r1, r2, r3, r4, r5, r6, r7, r8)
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r2 = r19.b()
            if (r14 >= 0) goto L_0x0b50
            int r0 = r15.f73377x
            float r0 = (float) r0
            int r0 = (r0 > r41 ? 1 : (r0 == r41 ? 0 : -1))
            if (r0 <= 0) goto L_0x0b50
            r3 = r12
            goto L_0x0b51
        L_0x0b50:
            r3 = 0
        L_0x0b51:
            r8 = -45
            r0 = r47
            r1 = r49
            r4 = r24
            r5 = r25
            r6 = r30
            r7 = r13
            r9 = r51
            r0.r(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r12
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r32)
            r1.<init>(r0, r2, r3)
            r8 = 5
            r0 = r47
            r2 = r49
            r3 = r19
            r4 = r51
            r5 = r17
            r6 = r10
            goto L_0x08be
        L_0x0b8f:
            r15 = r8
        L_0x0b90:
            r36 = r11
            goto L_0x0e83
        L_0x0b94:
            r8 = r47
            r13 = r6
            r10 = r14
            r12 = r15
            r15 = r33
            r14 = r38
            r11 = r39
            r35 = 6
            r36 = 4
            java.util.List r0 = r50.a()
            lj.c[] r1 = new lj.c[r12]
            r7 = 0
            r1[r7] = r24
            java.util.List r6 = r8.b0(r0, r1)
            int r0 = r51.e()
            r1 = 2
            int r0 = r0 * r1
            int r2 = r51.l()
            int r2 = r2 * r13
            int r2 = r2 / r1
            int r0 = r0 + r2
            r5 = r36
            if (r14 >= r5) goto L_0x0bd7
            java.util.List r1 = r24.a()
            java.util.Objects.requireNonNull(r1)
            java.util.List r1 = (java.util.List) r1
            int r1 = r1.size()
            r4 = r35
            if (r1 >= r4) goto L_0x0bd9
            int r0 = r51.e()
            goto L_0x0bd9
        L_0x0bd7:
            r4 = r35
        L_0x0bd9:
            r18 = r0
            r3 = 2
            if (r14 < r3) goto L_0x0c21
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r12
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r15)
            r1.<init>(r0, r2, r3)
            java.lang.Object r0 = r6.get(r7)
            r3 = r0
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r3 = (com.tplink.tpm5.component.network.device.bean.DeviceInfoItem) r3
            r19 = 0
            r0 = r47
            r2 = r49
            r22 = 2
            r35 = r4
            r4 = r51
            r15 = r5
            r5 = r21
            r15 = r6
            r6 = r53
            r25 = r7
            r7 = r19
            r8 = r54
            int r0 = r0.H(r1, r2, r3, r4, r5, r6, r7, r8)
            r7 = r0
            goto L_0x0c28
        L_0x0c21:
            r22 = r3
            r35 = r4
            r15 = r6
            r25 = r7
        L_0x0c28:
            if (r14 < r13) goto L_0x0c60
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r12
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r12)
            r1.<init>(r0, r2, r3)
            java.lang.Object r0 = r15.get(r7)
            r3 = r0
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r3 = (com.tplink.tpm5.component.network.device.bean.DeviceInfoItem) r3
            r0 = r47
            r2 = r49
            r4 = r51
            r5 = r9
            r6 = r53
            r8 = r54
            int r0 = r0.L(r1, r2, r3, r4, r5, r6, r7, r8)
            r9 = r0
            goto L_0x0c61
        L_0x0c60:
            r9 = r7
        L_0x0c61:
            if (r17 == 0) goto L_0x0d55
            r0 = 4
            if (r14 < r0) goto L_0x0cb3
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r2 = r48.getFirst()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            int r2 = r2 + r12
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            java.lang.Object r3 = r48.getThird()
            java.lang.Integer r3 = (java.lang.Integer) r3
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.<init>(r2, r3, r0)
            java.lang.Object r0 = r15.get(r9)
            r3 = r0
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r3 = (com.tplink.tpm5.component.network.device.bean.DeviceInfoItem) r3
            r0 = r47
            r2 = r49
            r4 = r51
            r5 = r28
            r6 = r31
            r7 = r52
            r8 = r53
            r17 = r9
            r9 = r11
            r19 = r10
            r10 = r17
            r36 = r11
            r11 = r54
            r39 = r15
            r38 = r22
            r15 = r12
            r22 = r13
            r12 = r26
            int r0 = r0.G(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r10 = r0
            goto L_0x0cc2
        L_0x0cb3:
            r17 = r9
            r19 = r10
            r36 = r11
            r39 = r15
            r38 = r22
            r15 = r12
            r22 = r13
            r10 = r17
        L_0x0cc2:
            r0 = 5
            if (r14 < r0) goto L_0x0d04
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r15
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r38)
            r1.<init>(r0, r2, r3)
            r12 = r39
            java.lang.Object r0 = r12.get(r10)
            r3 = r0
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r3 = (com.tplink.tpm5.component.network.device.bean.DeviceInfoItem) r3
            r0 = r47
            r2 = r49
            r4 = r51
            r5 = r30
            r6 = r31
            r7 = r52
            r8 = r53
            r9 = r36
            r11 = r54
            r12 = r26
            int r10 = r0.K(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
        L_0x0d04:
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r2 = r24.b()
            int r0 = (r54 > r37 ? 1 : (r54 == r37 ? 0 : -1))
            r13 = r47
            if (r0 >= 0) goto L_0x0d17
            int r0 = r13.f73377x
            float r0 = (float) r0
            int r0 = (r0 > r41 ? 1 : (r0 == r41 ? 0 : -1))
            if (r0 <= 0) goto L_0x0d17
            r3 = r15
            goto L_0x0d19
        L_0x0d17:
            r3 = r25
        L_0x0d19:
            int r18 = r16 + r18
            r8 = 0
            r0 = r47
            r1 = r49
            r4 = r52
            r5 = r16
            r6 = r52
            r7 = r18
            r9 = r51
            r0.r(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r15
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r22)
            r1.<init>(r0, r2, r3)
            int r0 = r51.l()
            int r0 = r0 / 2
            int r6 = r18 + r0
            goto L_0x0e40
        L_0x0d55:
            r13 = r47
            r17 = r9
            r19 = r10
            r36 = r11
            r38 = r22
            r0 = 4
            r46 = r15
            r15 = r12
            r12 = r46
            if (r14 < r0) goto L_0x0daa
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r15
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r35)
            r1.<init>(r0, r2, r3)
            r10 = r17
            java.lang.Object r0 = r12.get(r10)
            r3 = r0
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r3 = (com.tplink.tpm5.component.network.device.bean.DeviceInfoItem) r3
            r0 = r47
            r2 = r49
            r4 = r51
            r5 = r28
            r6 = r29
            r7 = r52
            r8 = r53
            r9 = r36
            r11 = r54
            r45 = r12
            r12 = r26
            int r0 = r0.I(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r10 = r0
            goto L_0x0dae
        L_0x0daa:
            r45 = r12
            r10 = r17
        L_0x0dae:
            r0 = 5
            if (r14 < r0) goto L_0x0df0
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r15
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Integer r3 = java.lang.Integer.valueOf(r32)
            r1.<init>(r0, r2, r3)
            r0 = r45
            java.lang.Object r0 = r0.get(r10)
            r3 = r0
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r3 = (com.tplink.tpm5.component.network.device.bean.DeviceInfoItem) r3
            r0 = r47
            r2 = r49
            r4 = r51
            r5 = r30
            r6 = r29
            r7 = r52
            r8 = r53
            r9 = r36
            r11 = r54
            r12 = r26
            int r10 = r0.M(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
        L_0x0df0:
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r2 = r24.b()
            int r0 = (r54 > r37 ? 1 : (r54 == r37 ? 0 : -1))
            r13 = r47
            if (r0 >= 0) goto L_0x0e03
            int r0 = r13.f73377x
            float r0 = (float) r0
            int r0 = (r0 > r41 ? 1 : (r0 == r41 ? 0 : -1))
            if (r0 <= 0) goto L_0x0e03
            r3 = r15
            goto L_0x0e05
        L_0x0e03:
            r3 = r25
        L_0x0e05:
            int r11 = r23 - r18
            r8 = 0
            r0 = r47
            r1 = r49
            r4 = r52
            r5 = r23
            r6 = r52
            r7 = r11
            r9 = r51
            r0.r(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            kotlin.Triple r1 = new kotlin.Triple
            java.lang.Object r0 = r48.getFirst()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r0 + r15
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r48.getThird()
            java.lang.Integer r2 = (java.lang.Integer) r2
            r3 = 7
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r1.<init>(r0, r2, r3)
            int r0 = r51.l()
            int r0 = r0 / 2
            int r6 = r11 - r0
            r8 = 4
        L_0x0e40:
            r0 = r47
            r2 = r49
            r3 = r24
            r4 = r51
            r5 = r52
            r7 = r54
            r0.A(r1, r2, r3, r4, r5, r6, r7, r8)
            r12 = r10
            r0 = r35
            if (r14 < r0) goto L_0x0e83
            java.util.List r0 = r50.a()
            lj.c[] r1 = new lj.c[r15]
            r1[r25] = r24
            java.util.List r16 = r13.b0(r0, r1)
            r0 = r47
            r1 = r48
            r2 = r49
            r3 = r51
            r4 = r28
            r5 = r30
            r6 = r29
            r7 = r31
            r8 = r52
            r9 = r53
            r10 = r36
            r11 = r20
            r13 = r54
            r17 = r14
            r14 = r26
            r18 = r55
            r0.O(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r16, r17, r18, r19)
        L_0x0e83:
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r3 = r50.b()
            r0 = r47
            r1 = r48
            r2 = r49
            r4 = r21
            r5 = r23
            r6 = r20
            r7 = r36
            r8 = r51
            r0.u(r1, r2, r3, r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.view.DeviceDetailTopologyView.A(kotlin.Triple, android.graphics.Canvas, lj.c, lj.f, int, int, float, int):void");
    }

    private void B(Canvas canvas, Drawable drawable, f fVar) {
        int n10 = (fVar.n() / 4) - (fVar.g() / 2);
        int d10 = (fVar.d() - fVar.f()) / 2;
        drawable.setBounds(n10, d10, fVar.g() + n10, fVar.f() + d10);
        drawable.draw(canvas);
        int n11 = ((fVar.n() * 3) / 4) - (fVar.c() / 2);
        r(canvas, this.B.b(), true, n10 + fVar.g(), fVar.d() / 2, n11, fVar.d() / 2, 0, fVar);
        u(new Triple(0, 0, 0), canvas, this.B.b(), n11, (fVar.d() - fVar.b()) / 2, fVar.c(), fVar.b(), fVar);
    }

    private void C(Canvas canvas, Drawable drawable, f fVar, DeviceInfoItem deviceInfoItem, DeviceInfoItem deviceInfoItem2, DeviceInfoItem deviceInfoItem3, boolean z10) {
        f fVar2;
        int i10;
        int i11;
        int i12;
        boolean z11;
        int i13;
        int i14;
        Canvas canvas2 = canvas;
        Drawable drawable2 = drawable;
        if (z10) {
            drawable2.setBounds((fVar.n() / 2) - (fVar.g() / 2), fVar.k(), (fVar.n() / 2) + (fVar.g() / 2), fVar.f() + fVar.k());
            drawable2.draw(canvas);
            fVar2 = fVar;
            r(canvas, deviceInfoItem, true, fVar.n() / 2, fVar.f() + fVar.k(), fVar.n() / 2, fVar.a() - fVar.b(), 0, fVar2);
            u(new Triple(1, 0, 1), canvas, deviceInfoItem2, fVar.k(), (fVar.a() - fVar.l()) - fVar.j(), fVar.m(), fVar.l(), fVar);
            r(canvas, deviceInfoItem2, false, fVar.m() + fVar.k(), fVar.a() - (fVar.b() / 2), (fVar.n() - fVar.c()) / 2, fVar.a() - (fVar.b() / 2), 0, fVar2);
            u(new Triple(0, 0, 0), canvas, deviceInfoItem, (fVar.n() / 2) - (fVar.c() / 2), fVar.a() - fVar.b(), fVar.c(), fVar.b(), fVar);
            z11 = false;
            i12 = (fVar.n() + fVar.c()) / 2;
            i11 = fVar.a() - (fVar.b() / 2);
            i10 = (fVar.n() - fVar.m()) - fVar.k();
            i14 = fVar.a();
            i13 = fVar.b() / 2;
        } else {
            drawable2.setBounds(((fVar.c() / 2) - (fVar.g() / 2)) + fVar.k(), fVar.k(), (fVar.c() / 2) + (fVar.g() / 2) + fVar.k(), fVar.f() + fVar.k());
            drawable2.draw(canvas);
            fVar2 = fVar;
            r(canvas, deviceInfoItem, true, (fVar.c() / 2) + fVar.k(), fVar.f() + fVar.k(), (fVar.c() / 2) + fVar.k(), fVar.a() - fVar.b(), 0, fVar2);
            u(new Triple(0, 0, 0), canvas, deviceInfoItem, fVar.k(), fVar.a() - fVar.b(), fVar.c(), fVar.b(), fVar);
            r(canvas, deviceInfoItem2, false, (fVar.n() - fVar.m()) / 2, fVar.a() - (fVar.b() / 2), fVar.c() + fVar.k(), fVar.a() - (fVar.b() / 2), 0, fVar2);
            u(new Triple(2, 0, 0), canvas, deviceInfoItem2, (fVar.n() / 2) - (fVar.m() / 2), (fVar.a() - fVar.l()) - fVar.j(), fVar.m(), fVar.l(), fVar);
            z11 = false;
            i12 = (fVar.n() + fVar.m()) / 2;
            i11 = (fVar.a() - (fVar.l() / 2)) - fVar.j();
            i10 = (fVar.n() - fVar.m()) - fVar.k();
            i14 = fVar.a() - (fVar.l() / 2);
            i13 = fVar.j();
        }
        r(canvas, deviceInfoItem3, z11, i12, i11, i10, i14 - i13, 0, fVar2);
        u(new Triple(1, 0, 0), canvas, deviceInfoItem3, (fVar.n() - fVar.m()) - fVar.k(), (fVar.a() - fVar.l()) - fVar.j(), fVar.m(), fVar.l(), fVar);
    }

    private void D(Canvas canvas, DeviceInfoItem deviceInfoItem, Drawable drawable, f fVar) {
        Drawable drawable2 = drawable;
        drawable2.setBounds(fVar.k(), ((fVar.k() * 4) - fVar.f()) / 2, fVar.g() + fVar.k(), ((fVar.k() * 4) + fVar.f()) / 2);
        drawable2.draw(canvas);
        u(new Triple(0, 0, 0), canvas, deviceInfoItem, (fVar.n() / 2) - (fVar.c() / 2), ((fVar.k() * 4) - fVar.b()) / 2, fVar.c(), fVar.b(), fVar);
        r(canvas, deviceInfoItem, true, fVar.g() + fVar.k(), fVar.k() * 2, (fVar.n() - fVar.c()) / 2, fVar.k() * 2, 0, fVar);
    }

    private void E(Canvas canvas, DeviceInfoItem deviceInfoItem, f fVar) {
        u(new Triple(1, 0, 0), canvas, deviceInfoItem, (fVar.n() - fVar.m()) - fVar.k(), ((fVar.k() * 4) - fVar.l()) / 2, fVar.m(), fVar.l(), fVar);
        r(canvas, deviceInfoItem, false, (fVar.n() + fVar.c()) / 2, fVar.k() * 2, (fVar.n() - fVar.m()) - fVar.k(), fVar.k() * 2, 0, fVar);
    }

    private int F(Triple<Integer, Integer, Integer> triple, Canvas canvas, DeviceInfoItem deviceInfoItem, f fVar, int i10, int i11, int i12, float f10) {
        f fVar2 = fVar;
        r(canvas, deviceInfoItem, f10 < Gd && ((float) this.f73377x) > 3.0f, i11, i10, i11, i10 + fVar.e(), 0, fVar2);
        u(triple, canvas, deviceInfoItem, i11 - (fVar.m() / 2), i10 + fVar.e(), fVar.m(), fVar.l(), fVar2);
        return i12 + 1;
    }

    private int G(Triple<Integer, Integer, Integer> triple, Canvas canvas, DeviceInfoItem deviceInfoItem, f fVar, int i10, int i11, int i12, int i13, int i14, int i15, float f10, double d10) {
        boolean z10;
        if (f10 < Gd) {
            if (((float) this.f73377x) > 3.0f) {
                z10 = true;
                int i16 = (int) (((double) (((float) i14) / 2.0f)) * d10);
                r(canvas, deviceInfoItem, z10, i10 + ((int) (((double) (fVar.l() / 2)) * d10)), i11 - ((int) (((double) (fVar.l() / 2)) * d10)), i12 - i16, i13 + i16, -45, fVar);
                u(triple, canvas, deviceInfoItem, i10 - (fVar.m() / 2), i11 - (fVar.l() / 2), fVar.m(), fVar.l(), fVar);
                return i15 + 1;
            }
        }
        z10 = false;
        int i162 = (int) (((double) (((float) i14) / 2.0f)) * d10);
        r(canvas, deviceInfoItem, z10, i10 + ((int) (((double) (fVar.l() / 2)) * d10)), i11 - ((int) (((double) (fVar.l() / 2)) * d10)), i12 - i162, i13 + i162, -45, fVar);
        u(triple, canvas, deviceInfoItem, i10 - (fVar.m() / 2), i11 - (fVar.l() / 2), fVar.m(), fVar.l(), fVar);
        return i15 + 1;
    }

    private int H(Triple<Integer, Integer, Integer> triple, Canvas canvas, DeviceInfoItem deviceInfoItem, f fVar, int i10, int i11, int i12, float f10) {
        f fVar2 = fVar;
        r(canvas, deviceInfoItem, f10 < Gd && ((float) this.f73377x) > 3.0f, i10 - fVar.e(), i11, i10, i11, 0, fVar2);
        u(triple, canvas, deviceInfoItem, (i10 - fVar.e()) - fVar.m(), i11 - (fVar.l() / 2), fVar.m(), fVar.l(), fVar2);
        return i12 + 1;
    }

    private int I(Triple<Integer, Integer, Integer> triple, Canvas canvas, DeviceInfoItem deviceInfoItem, f fVar, int i10, int i11, int i12, int i13, int i14, int i15, float f10, double d10) {
        boolean z10;
        if (f10 < Gd) {
            if (((float) this.f73377x) > 3.0f) {
                z10 = true;
                int i16 = (int) (((double) (((float) i14) / 2.0f)) * d10);
                r(canvas, deviceInfoItem, z10, i10 + ((int) (((double) (fVar.l() / 2)) * d10)), i11 + ((int) (((double) (fVar.l() / 2)) * d10)), i12 - i16, i13 - i16, 45, fVar);
                u(triple, canvas, deviceInfoItem, i10 - (fVar.m() / 2), i11 - (fVar.l() / 2), fVar.m(), fVar.l(), fVar);
                return i15 + 1;
            }
        }
        z10 = false;
        int i162 = (int) (((double) (((float) i14) / 2.0f)) * d10);
        r(canvas, deviceInfoItem, z10, i10 + ((int) (((double) (fVar.l() / 2)) * d10)), i11 + ((int) (((double) (fVar.l() / 2)) * d10)), i12 - i162, i13 - i162, 45, fVar);
        u(triple, canvas, deviceInfoItem, i10 - (fVar.m() / 2), i11 - (fVar.l() / 2), fVar.m(), fVar.l(), fVar);
        return i15 + 1;
    }

    private void J(Triple<Integer, Integer, Integer> triple, Canvas canvas, f fVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, float f10, double d10, List<DeviceInfoItem> list, int i19) {
        int m10;
        int i20;
        DeviceDetailTopologyView deviceDetailTopologyView;
        Canvas canvas2;
        DeviceInfoItem deviceInfoItem;
        boolean z10;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25 = i16;
        int i26 = i18;
        List<DeviceInfoItem> list2 = list;
        int i27 = i19;
        this.P7.clear();
        DeviceInfoItem deviceInfoItem2 = null;
        DeviceInfoItem deviceInfoItem3 = null;
        int i28 = 0;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        for (int i29 = i26; i29 < list.size(); i29++) {
            this.P7.add(list2.get(i29));
            if (i29 == i26) {
                deviceInfoItem3 = list2.get(i29);
            }
            if (list2.get(i29).getClientNum() != -1) {
                i28 += list2.get(i29).getClientNum();
            }
            if (EnumDeviceInternetErrorType.isNetworkStatusWeak(list2.get(i29).getInternetErrorType()) || EnumDeviceInternetErrorType.LOOP.equals(list2.get(i29).getInternetErrorType())) {
                z12 = true;
            }
            if (list2.get(i29).isGroupOffline()) {
                if (!deviceInfoItem3.isGroupOffline() || deviceInfoItem3.isAgentDevice()) {
                    deviceInfoItem3 = list2.get(i29);
                }
                z11 = true;
            } else {
                if (!deviceInfoItem3.isGroupOffline() && !list2.get(i29).isAgentDevice()) {
                    deviceInfoItem3 = list2.get(i29);
                }
                z13 = true;
            }
            if (list2.get(i29).isInetReBackupOnline() || list2.get(i29).isBackupDevice()) {
                deviceInfoItem2 = list2.get(i29);
            }
        }
        DeviceInfoItem deviceInfoItem4 = deviceInfoItem2 != null ? deviceInfoItem2 : deviceInfoItem3;
        if (deviceInfoItem4 != null) {
            deviceInfoItem4.setMoreDeviceItemList(this.P7);
            if (i27 == 1) {
                DeviceInfoItem deviceInfoItem5 = deviceInfoItem4;
                boolean z14 = true;
                y(triple, canvas, deviceInfoItem4, i11 - (fVar.m() / 2), i12 - (fVar.l() / 2), fVar, list.size() - i26, i28, z11, z12, z13, f10);
                if (f10 >= Gd || ((float) this.f73377x) <= 3.0f) {
                    z14 = false;
                }
                int i30 = (int) (((double) (((float) i25) / 2.0f)) * d10);
                int l10 = i11 - ((int) (((double) (fVar.l() / 2)) * d10));
                int l11 = i12 + ((int) (((double) (fVar.l() / 2)) * d10));
                i20 = -45;
                deviceDetailTopologyView = this;
                canvas2 = canvas;
                deviceInfoItem = deviceInfoItem5;
                z10 = z14;
                i21 = i14 + i30;
                i22 = i15 - i30;
                i23 = l10;
                i24 = l11;
            } else {
                DeviceInfoItem deviceInfoItem6 = deviceInfoItem4;
                boolean z15 = true;
                if (i27 == 7) {
                    y(triple, canvas, deviceInfoItem6, i10 - (fVar.m() / 2), i12 - (fVar.l() / 2), fVar, list.size() - i26, i28, z11, z12, z13, f10);
                    if (f10 >= Gd || ((float) this.f73377x) <= 3.0f) {
                        z15 = false;
                    }
                    int l12 = i10 + ((int) (((double) (fVar.l() / 2)) * d10));
                    int l13 = i12 + ((int) (((double) (fVar.l() / 2)) * d10));
                    int i31 = (int) (((double) (((float) i25) / 2.0f)) * d10);
                    int i32 = i14 - i31;
                    int i33 = i15 - i31;
                    i20 = 45;
                    deviceDetailTopologyView = this;
                    canvas2 = canvas;
                    deviceInfoItem = deviceInfoItem6;
                    z10 = z15;
                    i21 = l12;
                    i22 = l13;
                    i23 = i32;
                    i24 = i33;
                } else if (i27 == 2) {
                    int i34 = i14 + (i17 / 2);
                    y(triple, canvas, deviceInfoItem6, i34 + fVar.e(), i15 - (fVar.l() / 2), fVar, list.size() - i26, i28, z11, z12, z13, f10);
                    r(canvas, deviceInfoItem6, f10 < Gd && ((float) this.f73377x) > 3.0f, i34, i15, i34 + fVar.e(), i15, -45, fVar);
                    return;
                } else {
                    if (i27 == 5) {
                        int i35 = (int) (((double) (((float) i25) / 2.0f)) * d10);
                        r(canvas, deviceInfoItem6, f10 < Gd && ((float) this.f73377x) > 3.0f, i10 + ((int) (((double) (fVar.l() / 2)) * d10)), i13 - ((int) (((double) (fVar.l() / 2)) * d10)), i14 - i35, i15 + i35, -45, fVar);
                        m10 = i10 - (fVar.m() / 2);
                    } else if (i27 == 3) {
                        int i36 = (int) (((double) (((float) i25) / 2.0f)) * d10);
                        r(canvas, deviceInfoItem6, f10 < Gd && ((float) this.f73377x) > 3.0f, i14 + i36, i15 + i36, i11 - ((int) (((double) (fVar.l() / 2)) * d10)), i13 - ((int) (((double) (fVar.l() / 2)) * d10)), 45, fVar);
                        m10 = i11 - (fVar.m() / 2);
                    } else {
                        return;
                    }
                    y(triple, canvas, deviceInfoItem6, m10, i13 - (fVar.l() / 2), fVar, list.size() - i26, i28, z11, z12, z13, f10);
                    return;
                }
            }
            deviceDetailTopologyView.r(canvas2, deviceInfoItem, z10, i21, i22, i23, i24, i20, fVar);
        }
    }

    private int K(Triple<Integer, Integer, Integer> triple, Canvas canvas, DeviceInfoItem deviceInfoItem, f fVar, int i10, int i11, int i12, int i13, int i14, int i15, float f10, double d10) {
        boolean z10;
        int i16;
        if (f10 < Gd) {
            if (((float) this.f73377x) > 3.0f) {
                i16 = i14;
                z10 = true;
                int i17 = (int) (((double) (((float) i16) / 2.0f)) * d10);
                r(canvas, deviceInfoItem, z10, i12 + i17, i13 + i17, i10 - ((int) (((double) (fVar.l() / 2)) * d10)), i11 - ((int) (((double) (fVar.l() / 2)) * d10)), 45, fVar);
                u(triple, canvas, deviceInfoItem, i10 - (fVar.m() / 2), i11 - (fVar.l() / 2), fVar.m(), fVar.l(), fVar);
                return i15 + 1;
            }
        }
        z10 = false;
        i16 = i14;
        int i172 = (int) (((double) (((float) i16) / 2.0f)) * d10);
        r(canvas, deviceInfoItem, z10, i12 + i172, i13 + i172, i10 - ((int) (((double) (fVar.l() / 2)) * d10)), i11 - ((int) (((double) (fVar.l() / 2)) * d10)), 45, fVar);
        u(triple, canvas, deviceInfoItem, i10 - (fVar.m() / 2), i11 - (fVar.l() / 2), fVar.m(), fVar.l(), fVar);
        return i15 + 1;
    }

    private int L(Triple<Integer, Integer, Integer> triple, Canvas canvas, DeviceInfoItem deviceInfoItem, f fVar, int i10, int i11, int i12, float f10) {
        f fVar2 = fVar;
        r(canvas, deviceInfoItem, f10 < Gd && ((float) this.f73377x) > 3.0f, i10, i11, i10 + fVar.e(), i11, 0, fVar2);
        u(triple, canvas, deviceInfoItem, i10 + fVar.e(), i11 - (fVar.l() / 2), fVar.m(), fVar.l(), fVar2);
        return i12 + 1;
    }

    private int M(Triple<Integer, Integer, Integer> triple, Canvas canvas, DeviceInfoItem deviceInfoItem, f fVar, int i10, int i11, int i12, int i13, int i14, int i15, float f10, double d10) {
        boolean z10;
        int i16;
        if (f10 < Gd) {
            if (((float) this.f73377x) > 3.0f) {
                i16 = i14;
                z10 = true;
                int i17 = (int) (((double) (((float) i16) / 2.0f)) * d10);
                r(canvas, deviceInfoItem, z10, i12 + i17, i13 - i17, i10 - ((int) (((double) (fVar.l() / 2)) * d10)), i11 + ((int) (((double) (fVar.l() / 2)) * d10)), -45, fVar);
                u(triple, canvas, deviceInfoItem, i10 - (fVar.m() / 2), i11 - (fVar.l() / 2), fVar.m(), fVar.l(), fVar);
                return i15 + 1;
            }
        }
        z10 = false;
        i16 = i14;
        int i172 = (int) (((double) (((float) i16) / 2.0f)) * d10);
        r(canvas, deviceInfoItem, z10, i12 + i172, i13 - i172, i10 - ((int) (((double) (fVar.l() / 2)) * d10)), i11 + ((int) (((double) (fVar.l() / 2)) * d10)), -45, fVar);
        u(triple, canvas, deviceInfoItem, i10 - (fVar.m() / 2), i11 - (fVar.l() / 2), fVar.m(), fVar.l(), fVar);
        return i15 + 1;
    }

    private int N(Triple<Integer, Integer, Integer> triple, Canvas canvas, DeviceInfoItem deviceInfoItem, f fVar, int i10, int i11, int i12, float f10) {
        f fVar2 = fVar;
        r(canvas, deviceInfoItem, f10 < Gd && ((float) this.f73377x) > 3.0f, i11, i10, i11, i10 - fVar.e(), 0, fVar2);
        u(triple, canvas, deviceInfoItem, i11 - (fVar.m() / 2), (i10 - fVar.e()) - fVar.l(), fVar.m(), fVar.l(), fVar2);
        return i12 + 1;
    }

    private void O(Triple<Integer, Integer, Integer> triple, Canvas canvas, f fVar, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, float f10, double d10, List<DeviceInfoItem> list, int i19, int i20, int i21) {
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        f fVar2;
        Canvas canvas2;
        Triple triple2;
        DeviceDetailTopologyView deviceDetailTopologyView;
        List<DeviceInfoItem> list2;
        int G2;
        Triple triple3;
        List<DeviceInfoItem> list3;
        int I2;
        Triple triple4;
        int i32 = i18;
        List<DeviceInfoItem> list4 = list;
        int i33 = i19;
        int i34 = i20;
        if (i32 < list.size()) {
            if (i34 == 0) {
                i23 = I(new Triple(Integer.valueOf(triple.getFirst().intValue() + 1), triple.getThird(), 6), canvas, list4.get(i32), fVar, i10, i12, i14, i15, i16, i18, f10, d10);
                if (i23 >= list.size()) {
                    return;
                }
                if (i33 == 6 || i33 == 7) {
                    M(new Triple(Integer.valueOf(triple.getFirst().intValue() + 1), triple.getThird(), 8), canvas, list.get(i23), fVar, i11, i12, i14, i15, i16, i23, f10, d10);
                    return;
                } else if (i33 > 7) {
                    triple2 = r0;
                    Triple triple5 = new Triple(Integer.valueOf(triple.getFirst().intValue() + 1), triple.getThird(), 8);
                    i22 = 1;
                    deviceDetailTopologyView = this;
                    canvas2 = canvas;
                    fVar2 = fVar;
                    i31 = i10;
                    i30 = i11;
                    i29 = i12;
                    i28 = i13;
                    i27 = i14;
                    i26 = i15;
                    i25 = i16;
                    i24 = i17;
                } else {
                    return;
                }
            } else {
                List<DeviceInfoItem> list5 = list4;
                if (i34 != 7) {
                    if (i34 != 1) {
                        if (i34 == 5) {
                            if (i33 == 6) {
                                list2 = list;
                                G2 = K(new Triple(Integer.valueOf(triple.getFirst().intValue() + 1), triple.getThird(), 2), canvas, list2.get(i32), fVar, i11, i13, i14, i15, i16, i18, f10, d10);
                                if (i21 == 0 && G2 < list.size()) {
                                    triple3 = new Triple(Integer.valueOf(triple.getFirst().intValue() + 1), triple.getThird(), 7);
                                } else {
                                    return;
                                }
                            } else {
                                List<DeviceInfoItem> list6 = list;
                                triple2 = r0;
                                Triple triple6 = new Triple(Integer.valueOf(triple.getFirst().intValue() + 1), triple.getThird(), 2);
                                i22 = 3;
                            }
                        } else if (i34 != 3) {
                            return;
                        } else {
                            if (i33 == 6) {
                                list2 = list;
                                G2 = G(new Triple(Integer.valueOf(triple.getFirst().intValue() + 1), triple.getThird(), 4), canvas, list2.get(i32), fVar, i10, i13, i14, i15, i16, i18, f10, d10);
                                if (i21 == 0 && G2 < list.size()) {
                                    triple3 = new Triple(Integer.valueOf(triple.getFirst().intValue() + 1), triple.getThird(), 7);
                                } else {
                                    return;
                                }
                            } else {
                                List<DeviceInfoItem> list7 = list;
                                triple2 = r2;
                                Triple triple7 = new Triple(Integer.valueOf(triple.getFirst().intValue() + 1), triple.getThird(), 4);
                                i22 = 5;
                            }
                        }
                        N(triple3, canvas, list2.get(G2), fVar, i15 - (i16 / 2), i14, G2, f10);
                        return;
                    } else if (i33 == 6) {
                        list3 = list;
                        I2 = I(new Triple(Integer.valueOf(triple.getFirst().intValue() + 1), triple.getThird(), 6), canvas, list3.get(i32), fVar, i10, i12, i14, i15, i16, i18, f10, d10);
                        if (i21 == 0 && I2 < list.size()) {
                            triple4 = new Triple(Integer.valueOf(triple.getFirst().intValue() + 1), triple.getThird(), 3);
                        } else {
                            return;
                        }
                    } else {
                        List<DeviceInfoItem> list8 = list;
                        triple2 = r0;
                        Triple triple8 = new Triple(Integer.valueOf(triple.getFirst().intValue() + 1), triple.getThird(), 6);
                        i22 = 7;
                    }
                    deviceDetailTopologyView = this;
                    canvas2 = canvas;
                    fVar2 = fVar;
                    i31 = i10;
                    i30 = i11;
                    i29 = i12;
                    i28 = i13;
                    i27 = i14;
                    i26 = i15;
                    i25 = i16;
                    i24 = i17;
                    i23 = i18;
                } else if (i33 == 6) {
                    list3 = list5;
                    I2 = M(new Triple(Integer.valueOf(triple.getFirst().intValue() + 1), triple.getThird(), 8), canvas, list5.get(i32), fVar, i11, i12, i14, i15, i16, i18, f10, d10);
                    if (i21 == 0 && I2 < list.size()) {
                        triple4 = new Triple(Integer.valueOf(triple.getFirst().intValue() + 1), triple.getThird(), 3);
                    } else {
                        return;
                    }
                } else {
                    List<DeviceInfoItem> list9 = list5;
                    triple2 = r0;
                    Triple triple9 = new Triple(Integer.valueOf(triple.getFirst().intValue() + 1), triple.getThird(), 8);
                    i22 = 1;
                    deviceDetailTopologyView = this;
                    canvas2 = canvas;
                    fVar2 = fVar;
                    i31 = i10;
                    i30 = i11;
                    i29 = i12;
                    i28 = i13;
                    i27 = i14;
                    i26 = i15;
                    i25 = i16;
                    i24 = i17;
                    i23 = i18;
                }
                F(triple4, canvas, list3.get(I2), fVar, i15 + (i16 / 2), i14, I2, f10);
                return;
            }
            deviceDetailTopologyView.J(triple2, canvas2, fVar2, i31, i30, i29, i28, i27, i26, i25, i24, i23, f10, d10, list, i22);
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x00b3  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x00b6  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void P() {
        /*
            r11 = this;
            android.graphics.Matrix r0 = r11.getMatrix()
            float r1 = r11.f73366r
            float r2 = r11.f73367s
            r0.preTranslate(r1, r2)
            float r1 = r11.f73365q
            r0.preScale(r1, r1)
            android.graphics.Matrix r1 = r11.f73363p
            r0.preConcat(r1)
            android.graphics.Matrix r1 = new android.graphics.Matrix
            r1.<init>()
            r0.invert(r1)
            android.graphics.Matrix r1 = r11.f73363p
            r2 = 0
            float r1 = r11.X(r2, r1)
            float r3 = r11.X(r2, r0)
            int r4 = r11.f73369t
            float r4 = (float) r4
            r5 = 1073741824(0x40000000, float:2.0)
            float r4 = r4 / r5
            int r6 = r11.f73370u
            float r6 = (float) r6
            float r6 = r6 / r5
            float[] r4 = r11.k0(r4, r6, r0)
            r6 = r4[r2]
            int r7 = r11.getWidth()
            float r7 = (float) r7
            float r7 = r7 / r5
            float r6 = r6 - r7
            r7 = 1
            r4 = r4[r7]
            int r8 = r11.getHeight()
            float r8 = (float) r8
            float r8 = r8 / r5
            float r4 = r4 - r8
            int r5 = r11.f73369t
            float r5 = (float) r5
            int r8 = r11.f73370u
            float r8 = (float) r8
            float[] r5 = r11.l0(r5, r8, r0)
            r8 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r1 > 0) goto L_0x0064
            android.graphics.Matrix r0 = r11.f73363p
            float r1 = -r6
            float r1 = r1 / r3
        L_0x005d:
            float r2 = -r4
        L_0x005e:
            float r2 = r2 / r3
            r0.preTranslate(r1, r2)
            goto L_0x00d9
        L_0x0064:
            r1 = 0
            float[] r8 = r11.k0(r1, r1, r0)
            int r9 = r11.f73369t
            float r9 = (float) r9
            int r10 = r11.f73370u
            float r10 = (float) r10
            float[] r0 = r11.k0(r9, r10, r0)
            r9 = r5[r2]
            int r10 = r11.getWidth()
            float r10 = (float) r10
            int r9 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r9 >= 0) goto L_0x0085
            android.graphics.Matrix r2 = r11.f73363p
        L_0x0080:
            float r6 = r6 / r3
            r2.preTranslate(r6, r1)
            goto L_0x00a8
        L_0x0085:
            r6 = r8[r2]
            int r9 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r9 <= 0) goto L_0x008f
            android.graphics.Matrix r2 = r11.f73363p
            float r6 = -r6
            goto L_0x0080
        L_0x008f:
            r6 = r0[r2]
            int r9 = r11.getWidth()
            float r9 = (float) r9
            int r6 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r6 >= 0) goto L_0x00a8
            android.graphics.Matrix r6 = r11.f73363p
            int r9 = r11.getWidth()
            float r9 = (float) r9
            r2 = r0[r2]
            float r9 = r9 - r2
            float r9 = r9 / r3
            r6.preTranslate(r9, r1)
        L_0x00a8:
            r2 = r5[r7]
            int r5 = r11.getHeight()
            float r5 = (float) r5
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r2 >= 0) goto L_0x00b6
            android.graphics.Matrix r0 = r11.f73363p
            goto L_0x005d
        L_0x00b6:
            r2 = r8[r7]
            int r4 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r4 <= 0) goto L_0x00c0
            android.graphics.Matrix r0 = r11.f73363p
            float r2 = -r2
            goto L_0x005e
        L_0x00c0:
            r2 = r0[r7]
            int r4 = r11.getHeight()
            float r4 = (float) r4
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto L_0x00d9
            android.graphics.Matrix r2 = r11.f73363p
            int r4 = r11.getHeight()
            float r4 = (float) r4
            r0 = r0[r7]
            float r4 = r4 - r0
            float r4 = r4 / r3
            r2.preTranslate(r1, r4)
        L_0x00d9:
            r11.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.view.DeviceDetailTopologyView.P():void");
    }

    private List<DeviceInfoItem> Q(lj.c cVar) {
        this.f73368sa.clear();
        this.f73340cc.clear();
        this.f73340cc.offer(cVar);
        while (!this.f73340cc.isEmpty()) {
            lj.c poll = this.f73340cc.poll();
            if (poll != null) {
                this.f73368sa.add(poll.b());
                if (poll.a() != null && !poll.a().isEmpty()) {
                    this.f73340cc.addAll(poll.a());
                }
            }
        }
        return this.f73368sa;
    }

    private String R(DeviceInfoItem deviceInfoItem) {
        String str;
        String str2 = null;
        if (deviceInfoItem.isGatewayDevice()) {
            if (deviceInfoItem.isInetAvailable()) {
                str = getContext().getString(R.string.device_topology_work_well);
                if (this.f73354id) {
                    str2 = getContext().getString(R.string.device_resource_unstable);
                }
            } else {
                str = getContext().getString(R.string.dashboard_unable_connect_deco_title);
                str2 = getContext().getString(R.string.deco_device_status_no_internet);
            }
        } else if (deviceInfoItem.isInetAvailable()) {
            str = getContext().getString(R.string.device_topology_work_well);
        } else {
            str = getContext().getString(R.string.deco_device_status_no_internet);
            if (deviceInfoItem.isGroupOffline()) {
                str2 = deviceInfoItem.isDeviceDisconnected() ? getContext().getString(R.string.dashboard_unable_connect_deco_title) : getContext().getString(R.string.deco_device_status_no_internet);
            }
        }
        if (!this.f73358kd) {
            if (deviceInfoItem.isGatewayDevice()) {
                str2 = getContext().getString(R.string.dashboard_unable_connect_deco_title);
            }
            str = getContext().getString(R.string.dashboard_unable_connect_deco_title);
        }
        if (EnumDeviceInternetErrorType.isNetworkStatusWeak(deviceInfoItem.getInternetErrorType()) || EnumDeviceInternetErrorType.LOOP.equals(deviceInfoItem.getInternetErrorType())) {
            str2 = getContext().getString(R.string.device_resource_unstable);
        }
        if (this.A) {
            str2 = getContext().getString(R.string.eco_mode_wifi_schedule);
        }
        return str2 == null ? str == null ? getContext().getString(R.string.device_topology_work_well) : str : str2;
    }

    private String S(DeviceInfoItem deviceInfoItem) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(deviceInfoItem.getDisplayNickname());
        if (deviceInfoItem.isGatewayDevice()) {
            sb2.append(", ");
            sb2.append(getContext().getString(R.string.device_topology_main_device));
            int size = this.B.a() == null ? 0 : this.B.a().size();
            if (size > 2) {
                sb2.append(", ");
                sb2.append(getContext().getString(R.string.device_topology_device_fap_re_count, new Object[]{Integer.valueOf(size)}));
            }
        }
        sb2.append(", ");
        sb2.append(R(deviceInfoItem));
        String p10 = this.f73346fd.p(deviceInfoItem, this.f73350hd, this.f73348gd);
        if (!TextUtils.isEmpty(p10)) {
            sb2.append(", ");
            sb2.append(p10);
        }
        if (deviceInfoItem.isInetAvailable()) {
            int clientNum = deviceInfoItem.getClientNum() == -1 ? 0 : deviceInfoItem.getClientNum();
            String string = clientNum == 0 ? getContext().getString(R.string.network_client_empty) : clientNum == 1 ? getContext().getString(R.string.device_topology_device_connected_client, new Object[]{1}) : getContext().getString(R.string.device_topology_device_connected_clients, new Object[]{Integer.valueOf(clientNum)});
            sb2.append(", ");
            sb2.append(string);
        }
        return sb2.toString();
    }

    private int T(String str) {
        Paint paint = new Paint();
        paint.setTextSize(38.0f);
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        return rect.height();
    }

    private int U(String str) {
        this.f73372v1.getTextBounds(str, 0, str.length(), this.f73378x1);
        return this.f73378x1.width();
    }

    private List<lj.c> V(lj.c cVar) {
        ArrayList arrayList = new ArrayList();
        if (cVar.a() != null) {
            for (lj.c next : cVar.a()) {
                if (next.a() != null && !next.a().isEmpty()) {
                    arrayList.add(next);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0058, code lost:
        if (r7.isGroupOffline() != false) goto L_0x0031;
     */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00af  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00c7  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00e5  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00ed  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0101  */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0117  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x011a  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0128  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x012b  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x014a  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x0152  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x015a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.graphics.drawable.LayerDrawable W(com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r7, float r8) {
        /*
            r6 = this;
            boolean r0 = r7.isGatewayDevice()
            r1 = 2131234082(0x7f080d22, float:1.808432E38)
            r2 = 2131234081(0x7f080d21, float:1.8084318E38)
            r3 = 2131689638(0x7f0f00a6, float:1.9008297E38)
            r4 = 0
            if (r0 == 0) goto L_0x003a
            boolean r0 = r7.isInetAvailable()
            if (r0 == 0) goto L_0x002a
            com.tplink.tpm5.component.network.device.view.DeviceDetailTopologyView$d r0 = r6.J
            r0.e()
            android.graphics.drawable.Drawable r0 = r6.f73382y2
            boolean r2 = r6.f73354id
            if (r2 == 0) goto L_0x005b
            android.content.Context r2 = r6.getContext()
            android.graphics.drawable.Drawable r2 = e.a.b(r2, r1)
            goto L_0x005c
        L_0x002a:
            com.tplink.tpm5.component.network.device.view.DeviceDetailTopologyView$d r0 = r6.J
            r0.f()
            android.graphics.drawable.Drawable r0 = r6.V2
        L_0x0031:
            android.content.Context r5 = r6.getContext()
            android.graphics.drawable.Drawable r2 = e.a.b(r5, r2)
            goto L_0x005c
        L_0x003a:
            boolean r0 = r7.isInetAvailable()
            if (r0 == 0) goto L_0x004c
            android.content.Context r0 = r6.getContext()
            r2 = 2131689637(0x7f0f00a5, float:1.9008295E38)
            android.graphics.drawable.Drawable r0 = ik.b.e(r0, r2)
            goto L_0x005b
        L_0x004c:
            android.content.Context r0 = r6.getContext()
            android.graphics.drawable.Drawable r0 = e.a.b(r0, r3)
            boolean r5 = r7.isGroupOffline()
            if (r5 == 0) goto L_0x005b
            goto L_0x0031
        L_0x005b:
            r2 = r4
        L_0x005c:
            boolean r5 = r6.f73358kd
            if (r5 != 0) goto L_0x0078
            boolean r0 = r7.isGatewayDevice()
            if (r0 == 0) goto L_0x0070
            android.graphics.drawable.Drawable r2 = r6.M3
            android.graphics.drawable.Drawable r0 = r6.V2
            com.tplink.tpm5.component.network.device.view.DeviceDetailTopologyView$d r3 = r6.J
            r3.f()
            goto L_0x0078
        L_0x0070:
            android.content.Context r0 = r6.getContext()
            android.graphics.drawable.Drawable r0 = e.a.b(r0, r3)
        L_0x0078:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r3 = r7.getInternetErrorType()
            boolean r3 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.isNetworkStatusWeak(r3)
            if (r3 != 0) goto L_0x008e
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r3 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.LOOP
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r5 = r7.getInternetErrorType()
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L_0x0096
        L_0x008e:
            android.content.Context r2 = r6.getContext()
            android.graphics.drawable.Drawable r2 = e.a.b(r2, r1)
        L_0x0096:
            boolean r1 = r6.A
            if (r1 == 0) goto L_0x00a5
            android.content.Context r1 = r6.getContext()
            r2 = 2131234097(0x7f080d31, float:1.808435E38)
            android.graphics.drawable.Drawable r2 = e.a.b(r1, r2)
        L_0x00a5:
            boolean r1 = r6.h0(r7)
            if (r1 == 0) goto L_0x00af
            android.graphics.drawable.Drawable r1 = r6.S4
        L_0x00ad:
            r2 = r4
            goto L_0x00bd
        L_0x00af:
            boolean r1 = r7.isBackupDevice()
            if (r1 == 0) goto L_0x00bc
            boolean r1 = r6.f73356jd
            if (r1 == 0) goto L_0x00bc
            android.graphics.drawable.Drawable r1 = r6.G5
            goto L_0x00ad
        L_0x00bc:
            r1 = r4
        L_0x00bd:
            boolean r3 = r7.isGroupOffline()
            if (r3 != 0) goto L_0x00e5
            boolean r3 = r6.f73383z
            if (r3 == 0) goto L_0x00e5
            int r3 = r7.getClientNum()
            if (r3 <= 0) goto L_0x00d9
            android.content.Context r3 = r6.getContext()
            r5 = 2131233105(0x7f080951, float:1.8082338E38)
            android.graphics.drawable.Drawable r3 = ik.b.e(r3, r5)
            goto L_0x00e6
        L_0x00d9:
            android.content.Context r3 = r6.getContext()
            r5 = 2131233128(0x7f080968, float:1.8082385E38)
            android.graphics.drawable.Drawable r3 = e.a.b(r3, r5)
            goto L_0x00e6
        L_0x00e5:
            r3 = r4
        L_0x00e6:
            r5 = 1067030938(0x3f99999a, float:1.2)
            int r8 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r8 >= 0) goto L_0x00f5
            android.content.Context r8 = r6.getContext()
            android.graphics.drawable.Drawable r4 = com.tplink.tpm5.component.network.device.view.x4.a(r8, r7)
        L_0x00f5:
            java.util.List<android.graphics.drawable.Drawable> r7 = r6.G6
            r7.clear()
            java.util.List<android.graphics.drawable.Drawable> r7 = r6.G6
            r7.add(r0)
            if (r4 == 0) goto L_0x0106
            java.util.List<android.graphics.drawable.Drawable> r7 = r6.G6
            r7.add(r4)
        L_0x0106:
            r7 = -1
            if (r1 == 0) goto L_0x0117
            java.util.List<android.graphics.drawable.Drawable> r8 = r6.G6
            r8.add(r1)
            java.util.List<android.graphics.drawable.Drawable> r8 = r6.G6
            int r8 = r8.size()
            int r8 = r8 + -1
            goto L_0x0118
        L_0x0117:
            r8 = r7
        L_0x0118:
            if (r3 == 0) goto L_0x0128
            java.util.List<android.graphics.drawable.Drawable> r0 = r6.G6
            r0.add(r3)
            java.util.List<android.graphics.drawable.Drawable> r0 = r6.G6
            int r0 = r0.size()
            int r0 = r0 + -1
            goto L_0x0129
        L_0x0128:
            r0 = r7
        L_0x0129:
            if (r2 == 0) goto L_0x0138
            java.util.List<android.graphics.drawable.Drawable> r7 = r6.G6
            r7.add(r2)
            java.util.List<android.graphics.drawable.Drawable> r7 = r6.G6
            int r7 = r7.size()
            int r7 = r7 + -1
        L_0x0138:
            android.graphics.drawable.LayerDrawable r1 = new android.graphics.drawable.LayerDrawable
            java.util.List<android.graphics.drawable.Drawable> r2 = r6.G6
            r3 = 0
            android.graphics.drawable.Drawable[] r3 = new android.graphics.drawable.Drawable[r3]
            java.lang.Object[] r2 = r2.toArray(r3)
            android.graphics.drawable.Drawable[] r2 = (android.graphics.drawable.Drawable[]) r2
            r1.<init>(r2)
            if (r8 < 0) goto L_0x0150
            r2 = 8388659(0x800033, float:1.1755015E-38)
            r1.setLayerGravity(r8, r2)
        L_0x0150:
            if (r0 < 0) goto L_0x0158
            r8 = 8388693(0x800055, float:1.1755063E-38)
            r1.setLayerGravity(r0, r8)
        L_0x0158:
            if (r7 < 0) goto L_0x0160
            r8 = 8388661(0x800035, float:1.1755018E-38)
            r1.setLayerGravity(r7, r8)
        L_0x0160:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.view.DeviceDetailTopologyView.W(com.tplink.tpm5.component.network.device.bean.DeviceInfoItem, float):android.graphics.drawable.LayerDrawable");
    }

    /* access modifiers changed from: private */
    public float X(int i10, Matrix matrix) {
        matrix.getValues(this.f73334a);
        return this.f73334a[i10];
    }

    private int Y(int i10) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode == 1073741824) {
            return size;
        }
        return 1000;
    }

    private int Z(lj.c cVar) {
        int i10 = 0;
        for (lj.c next : cVar.a()) {
            if (next.a() != null && !next.a().isEmpty()) {
                i10++;
            }
        }
        return i10;
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x001d  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0034 A[ADDED_TO_REGION] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x004a  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0074  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0077  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x00a7  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00af  */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00b7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.graphics.drawable.LayerDrawable a0(com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r4, int r5, boolean r6, boolean r7, boolean r8, float r9) {
        /*
            r3 = this;
            r0 = 0
            if (r7 == 0) goto L_0x000f
            android.graphics.drawable.Drawable r7 = r3.f73376w3
            boolean r8 = r4.isDeviceDisconnected()
            if (r8 == 0) goto L_0x000c
            goto L_0x0016
        L_0x000c:
            android.graphics.drawable.Drawable r8 = r3.E4
            goto L_0x0017
        L_0x000f:
            android.graphics.drawable.Drawable r7 = r3.E3
            if (r8 == 0) goto L_0x0016
            android.graphics.drawable.Drawable r8 = r3.M4
            goto L_0x0017
        L_0x0016:
            r8 = r0
        L_0x0017:
            boolean r1 = r3.h0(r4)
            if (r1 == 0) goto L_0x0021
            android.graphics.drawable.Drawable r8 = r3.S4
        L_0x001f:
            r1 = r0
            goto L_0x0030
        L_0x0021:
            boolean r1 = r4.isBackupDevice()
            if (r1 == 0) goto L_0x002e
            boolean r1 = r3.f73356jd
            if (r1 == 0) goto L_0x002e
            android.graphics.drawable.Drawable r8 = r3.G5
            goto L_0x001f
        L_0x002e:
            r1 = r8
            r8 = r0
        L_0x0030:
            boolean r2 = r3.f73383z
            if (r2 == 0) goto L_0x0042
            if (r6 == 0) goto L_0x0042
            if (r5 <= 0) goto L_0x003f
            boolean r5 = r3.f73358kd
            if (r5 == 0) goto L_0x003f
            android.graphics.drawable.Drawable r5 = r3.f73373v2
            goto L_0x0043
        L_0x003f:
            android.graphics.drawable.Drawable r5 = r3.f73375w2
            goto L_0x0043
        L_0x0042:
            r5 = r0
        L_0x0043:
            r6 = 1067030938(0x3f99999a, float:1.2)
            int r6 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r6 >= 0) goto L_0x0052
            android.content.Context r6 = r3.getContext()
            android.graphics.drawable.Drawable r0 = com.tplink.tpm5.component.network.device.view.x4.a(r6, r4)
        L_0x0052:
            java.util.List<android.graphics.drawable.Drawable> r4 = r3.G6
            r4.clear()
            java.util.List<android.graphics.drawable.Drawable> r4 = r3.G6
            r4.add(r7)
            if (r0 == 0) goto L_0x0063
            java.util.List<android.graphics.drawable.Drawable> r4 = r3.G6
            r4.add(r0)
        L_0x0063:
            r4 = -1
            if (r8 == 0) goto L_0x0074
            java.util.List<android.graphics.drawable.Drawable> r6 = r3.G6
            r6.add(r8)
            java.util.List<android.graphics.drawable.Drawable> r6 = r3.G6
            int r6 = r6.size()
            int r6 = r6 + -1
            goto L_0x0075
        L_0x0074:
            r6 = r4
        L_0x0075:
            if (r5 == 0) goto L_0x0085
            java.util.List<android.graphics.drawable.Drawable> r7 = r3.G6
            r7.add(r5)
            java.util.List<android.graphics.drawable.Drawable> r5 = r3.G6
            int r5 = r5.size()
            int r5 = r5 + -1
            goto L_0x0086
        L_0x0085:
            r5 = r4
        L_0x0086:
            if (r1 == 0) goto L_0x0095
            java.util.List<android.graphics.drawable.Drawable> r4 = r3.G6
            r4.add(r1)
            java.util.List<android.graphics.drawable.Drawable> r4 = r3.G6
            int r4 = r4.size()
            int r4 = r4 + -1
        L_0x0095:
            android.graphics.drawable.LayerDrawable r7 = new android.graphics.drawable.LayerDrawable
            java.util.List<android.graphics.drawable.Drawable> r8 = r3.G6
            r9 = 0
            android.graphics.drawable.Drawable[] r9 = new android.graphics.drawable.Drawable[r9]
            java.lang.Object[] r8 = r8.toArray(r9)
            android.graphics.drawable.Drawable[] r8 = (android.graphics.drawable.Drawable[]) r8
            r7.<init>(r8)
            if (r6 < 0) goto L_0x00ad
            r8 = 8388659(0x800033, float:1.1755015E-38)
            r7.setLayerGravity(r6, r8)
        L_0x00ad:
            if (r5 < 0) goto L_0x00b5
            r6 = 8388693(0x800055, float:1.1755063E-38)
            r7.setLayerGravity(r5, r6)
        L_0x00b5:
            if (r4 < 0) goto L_0x00bd
            r5 = 8388661(0x800035, float:1.1755018E-38)
            r7.setLayerGravity(r4, r5)
        L_0x00bd:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.view.DeviceDetailTopologyView.a0(com.tplink.tpm5.component.network.device.bean.DeviceInfoItem, int, boolean, boolean, boolean, float):android.graphics.drawable.LayerDrawable");
    }

    private List<DeviceInfoItem> b0(List<lj.c> list, lj.c... cVarArr) {
        this.P9.clear();
        for (lj.c next : list) {
            boolean z10 = true;
            if (cVarArr != null) {
                for (lj.c b10 : cVarArr) {
                    if (next.b().getDeviceId().equals(b10.b().getDeviceId())) {
                        z10 = false;
                    }
                }
            }
            if (z10) {
                if (next.a() == null || next.a().isEmpty()) {
                    this.P9.add(next.b());
                } else {
                    this.P9.addAll(Q(next));
                }
            }
        }
        return this.P9;
    }

    /* access modifiers changed from: private */
    public float c0(float f10) {
        float X = X(0, this.f73363p);
        float f11 = X * f10;
        if (f10 > 1.0f && f11 > 1.5f) {
            return 1.5f / X;
        }
        if (f10 >= 1.0f) {
            return f10;
        }
        float f12 = Hd;
        return f11 < f12 ? f12 / X : f10;
    }

    private int d0(lj.c cVar) {
        int i10 = 0;
        if (cVar == null || cVar.b() == null || cVar.a() == null || cVar.a().isEmpty()) {
            return 0;
        }
        for (lj.c d02 : cVar.a()) {
            i10 = Math.max(i10, d0(d02));
        }
        return i10 + 1;
    }

    private void e0(MotionEvent motionEvent) {
        this.D = motionEvent.getRawX();
        this.E = motionEvent.getRawY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.F = motionEvent.getRawX();
            this.G = motionEvent.getRawY();
            this.H = Calendar.getInstance().getTimeInMillis();
            postDelayed(this.I, 500);
        } else if (action == 1) {
            i C0 = this.f73344ed.C0(motionEvent.getX(), motionEvent.getY());
            if (C0 != null) {
                this.f73344ed.H0(this, C0, 1);
                this.f73344ed.c0(C0.g());
            }
            if (g0()) {
                removeCallbacks(this.I);
            } else if (Calendar.getInstance().getTimeInMillis() - this.H <= 500) {
                removeCallbacks(this.I);
                n0(this.B, motionEvent.getX(), motionEvent.getY());
            }
        }
    }

    private void f0() {
        Context context = getContext();
        this.f73359l = new GestureDetector(context, new a());
        this.f73360m = new ScaleGestureDetector(context, new b());
    }

    private boolean g0() {
        return Math.abs(this.F - this.D) > 10.0f || Math.abs(this.G - this.E) > 10.0f;
    }

    private LayerDrawable getSimCardDrawable() {
        this.G6.clear();
        this.G6.add(this.f73379x2);
        this.G6.add(this.S4);
        LayerDrawable layerDrawable = new LayerDrawable((Drawable[]) this.G6.toArray(new Drawable[0]));
        layerDrawable.setLayerGravity(1, 8388693);
        return layerDrawable;
    }

    private boolean h0(DeviceInfoItem deviceInfoItem) {
        if ((!deviceInfoItem.isBackupDevice() || this.f73356jd) && !deviceInfoItem.isInetBackupOnline()) {
            return !deviceInfoItem.isGatewayDevice() && deviceInfoItem.isInetReBackupOnline();
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ int i0(lj.c cVar, lj.c cVar2) {
        return d0(cVar2) - d0(cVar);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void j0() {
    }

    /* access modifiers changed from: private */
    public float[] k0(float f10, float f11, Matrix matrix) {
        float[] fArr = {f10, f11};
        matrix.mapPoints(fArr);
        return fArr;
    }

    private float[] l0(float f10, float f11, Matrix matrix) {
        float[] fArr = {f10, f11};
        matrix.mapVectors(fArr);
        return fArr;
    }

    private void m0() {
        lj.c cVar = this.B;
        this.f73379x2 = cVar != null && cVar.b() != null && this.B.b().isSimCardWorkingMode() ? getSimCardDrawable() : ik.b.e(getContext(), R.mipmap.ic_network);
    }

    private void n0(lj.c cVar, float f10, float f11) {
        if (cVar != null) {
            float[] k02 = k0(cVar.b().getStart(), cVar.b().getTop(), this.f73363p);
            float[] k03 = k0(cVar.b().getEnd(), cVar.b().getBottom(), this.f73363p);
            cVar.b().setPosition(k02[0], k02[1], k03[0], k03[1]);
            if (cVar.b().getStart() > f10 || cVar.b().getEnd() < f10 || cVar.b().getTop() > f11 || cVar.b().getBottom() < f11) {
                for (lj.c n02 : cVar.a()) {
                    n0(n02, f10, f11);
                }
                return;
            }
            this.C.a(cVar.b());
        }
    }

    private void o() {
        float X = X(0, this.f73361n);
        float f10 = this.f73335ad;
        int i10 = this.f73369t;
        if ((f10 > ((float) i10) || this.f73364pc < 0.0f) && X == 1.0f) {
            float max = (((float) i10) / (Math.max(((float) (i10 / 2)) - this.f73364pc, f10 - ((float) (i10 / 2))) * 2.0f)) - 0.1f;
            Hd = Math.min(max, Hd);
            this.f73363p.postScale(max, max, ((float) this.f73369t) / 2.0f, 0.0f);
            invalidate();
        }
    }

    private f p(int i10, int i11) {
        int intrinsicWidth = this.f73375w2.getIntrinsicWidth();
        int intrinsicHeight = this.f73375w2.getIntrinsicHeight();
        int intrinsicWidth2 = this.f73379x2.getIntrinsicWidth();
        int intrinsicHeight2 = this.f73379x2.getIntrinsicHeight();
        int intrinsicWidth3 = this.f73382y2.getIntrinsicWidth();
        int intrinsicHeight3 = this.f73382y2.getIntrinsicHeight();
        int intrinsicWidth4 = this.O2.getIntrinsicWidth();
        int intrinsicHeight4 = this.O2.getIntrinsicHeight();
        return new f(i11, i10, intrinsicWidth, intrinsicHeight, intrinsicWidth2, intrinsicHeight2, intrinsicWidth3, intrinsicHeight3, intrinsicWidth4, intrinsicHeight4, (((i11 - intrinsicWidth3) / 2) - intrinsicWidth4) + intrinsicHeight2 + this.f73371v + intrinsicHeight3, (intrinsicHeight3 - intrinsicHeight4) / 2, i11 / 10);
    }

    /* access modifiers changed from: private */
    public void p0() {
        m0();
        this.f73340cc.clear();
        this.f73340cc.offer(this.B);
        float X = X(0, this.f73363p);
        while (!this.f73340cc.isEmpty()) {
            lj.c poll = this.f73340cc.poll();
            if (!(poll == null || poll.b() == null)) {
                poll.b().setLayerDrawable(W(poll.b(), X));
                if (poll.a() != null && !poll.a().isEmpty()) {
                    this.f73340cc.addAll(poll.a());
                }
            }
        }
    }

    private void q(Canvas canvas, DeviceInfoItem deviceInfoItem, float f10, float f11, float f12, float f13) {
        int i10;
        int i11;
        int i12;
        float f14;
        float f15;
        float f16;
        float f17;
        Canvas canvas2;
        DeviceDetailTopologyView deviceDetailTopologyView;
        if (deviceInfoItem.isInetAvailable() && this.f73358kd) {
            if (!deviceInfoItem.isGatewayDevice()) {
                boolean isBackupConnectionLine = deviceInfoItem.isBackupConnectionLine();
                i12 = this.f73355j;
                i11 = this.f73339c;
                i10 = this.f73351i;
                if (isBackupConnectionLine) {
                    deviceDetailTopologyView = this;
                    canvas2 = canvas;
                    f17 = f12;
                    f16 = f10;
                    f15 = f13;
                    f14 = f11;
                    deviceDetailTopologyView.x(canvas2, f17, f16, f15, f14, i12, i11, i10);
                }
            } else if (deviceInfoItem.isBackupStatus()) {
                this.M.setColor(this.f73341d);
                canvas.drawLine(f10, f11, f12, f13, this.M);
                return;
            } else {
                i12 = this.f73355j;
                i11 = this.f73336b;
                i10 = this.f73351i;
            }
            deviceDetailTopologyView = this;
            canvas2 = canvas;
            f17 = f10;
            f16 = f12;
            f15 = f11;
            f14 = f13;
            deviceDetailTopologyView.x(canvas2, f17, f16, f15, f14, i12, i11, i10);
        } else if (deviceInfoItem.isGatewayDevice() && deviceInfoItem.isBackupStatus()) {
            this.M.setColor(this.f73341d);
            canvas.drawLine(f10, f11, f12, f13, this.M);
        } else if (deviceInfoItem.isDeviceDisconnected() || !deviceInfoItem.isGroupOffline()) {
            canvas.drawLine(f10, f11, f12, f13, this.L);
        } else {
            w(canvas, f10, f11, f12, f13);
        }
    }

    private void r(Canvas canvas, DeviceInfoItem deviceInfoItem, boolean z10, int i10, int i11, int i12, int i13, int i14, f fVar) {
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        int i15 = i10;
        int i16 = i11;
        int i17 = i12;
        int i18 = i13;
        if (deviceInfoItem != null) {
            if (i17 >= fVar.n() / 2 || deviceInfoItem.isGatewayDevice()) {
                f13 = (float) i15;
                f12 = (float) i16;
                f11 = (float) i17;
                f10 = (float) i18;
            } else {
                f13 = (float) i17;
                f12 = (float) i18;
                f11 = (float) i15;
                f10 = (float) i16;
            }
            q(canvas, deviceInfoItem, f13, f12, f11, f10);
            int networkDeviceSignalResource = deviceInfoItem.getNetworkDeviceSignalResource();
            if (!z10 && !deviceInfoItem.isGroupOffline() && networkDeviceSignalResource != -1) {
                Drawable e10 = ik.b.e(getContext(), networkDeviceSignalResource);
                if (i15 == i17) {
                    f17 = (((float) (i15 + i17)) / 2.0f) + 30.0f + (((float) e10.getIntrinsicWidth()) / 2.0f);
                    f16 = ((float) (i16 + i18)) / 2.0f;
                    f15 = 0.0f;
                    f14 = 0.0f;
                } else {
                    f17 = ((float) (i15 + i17)) / 2.0f;
                    f16 = ((float) (i16 + i18)) / 2.0f;
                    f15 = -20.0f;
                    f14 = (float) i14;
                }
                s(canvas, e10, f17, f16, f15, f14);
            }
        }
    }

    private void r0(Canvas canvas, int i10, int i11, f fVar) {
        DeviceInfoItem deviceInfoItem;
        DeviceInfoItem deviceInfoItem2;
        DeviceInfoItem deviceInfoItem3;
        f fVar2;
        Canvas canvas2;
        DeviceDetailTopologyView deviceDetailTopologyView;
        Canvas canvas3 = canvas;
        f fVar3 = fVar;
        lj.c cVar = this.B;
        if (cVar != null && cVar.b() != null && this.B.b().getDevice() != null) {
            if (this.f73377x <= 1 || !this.B.a().isEmpty()) {
                int i12 = this.f73377x;
                if (i12 == 1) {
                    B(canvas3, this.f73379x2, fVar3);
                } else if (i12 == 2) {
                    DeviceInfoItem b10 = this.B.b();
                    DeviceInfoItem b11 = this.B.a().get(0).b();
                    D(canvas3, b10, this.f73379x2, fVar3);
                    E(canvas3, b11, fVar3);
                } else if (i12 == 3) {
                    DeviceInfoItem b12 = this.B.b();
                    boolean z10 = this.B.a().size() == 2;
                    lj.c cVar2 = this.B.a().get(0);
                    if (z10) {
                        deviceInfoItem = cVar2.b();
                        deviceInfoItem2 = this.B.a().get(1).b();
                    } else {
                        DeviceInfoItem b13 = cVar2.b();
                        deviceInfoItem2 = !cVar2.a().isEmpty() ? cVar2.a().get(0).b() : null;
                        deviceInfoItem = b13;
                    }
                    boolean equals = b12.getDeviceId().equals(deviceInfoItem.getParentDeviceId());
                    Drawable drawable = this.f73379x2;
                    if (equals) {
                        deviceDetailTopologyView = this;
                        canvas2 = canvas;
                        fVar2 = fVar;
                        deviceInfoItem3 = deviceInfoItem;
                    } else {
                        deviceDetailTopologyView = this;
                        canvas2 = canvas;
                        fVar2 = fVar;
                        deviceInfoItem3 = deviceInfoItem2;
                        deviceInfoItem2 = deviceInfoItem;
                    }
                    deviceDetailTopologyView.C(canvas2, drawable, fVar2, b12, deviceInfoItem3, deviceInfoItem2, z10);
                } else {
                    int d10 = this.f73380y ? fVar.d() / 2 : fVar.k() + fVar.f() + fVar.e() + (fVar.l() / 2);
                    this.f73379x2.setBounds((fVar.n() / 2) - (fVar.g() / 2), ((d10 - (fVar.b() / 2)) - fVar.e()) - fVar.f(), (fVar.n() + fVar.g()) / 2, (d10 - (fVar.b() / 2)) - fVar.e());
                    this.f73379x2.draw(canvas3);
                    r(canvas, this.B.b(), true, fVar.n() / 2, (d10 - (fVar.b() / 2)) - fVar.e(), fVar.n() / 2, d10 - (fVar.b() / 2), 0, fVar);
                    A(new Triple(0, 0, 0), canvas, this.B, fVar, fVar.n() / 2, d10, X(0, this.f73361n), 0);
                }
            }
        }
    }

    private void s(Canvas canvas, Drawable drawable, float f10, float f11, float f12, float f13) {
        float intrinsicWidth = ((float) (drawable.getIntrinsicWidth() / 20)) * 2.0f;
        drawable.setBounds((int) ((f10 - ((float) (drawable.getIntrinsicWidth() / 2))) + intrinsicWidth), (int) ((f11 - ((float) drawable.getIntrinsicWidth())) + f12 + intrinsicWidth), (int) ((((float) (drawable.getIntrinsicWidth() / 2)) + f10) - intrinsicWidth), (int) ((f12 + f11) - intrinsicWidth));
        canvas.rotate(f13, f10, f11);
        drawable.draw(canvas);
        canvas.rotate(-f13, f10, f11);
    }

    private boolean s0() {
        lj.c cVar = this.B;
        if (cVar == null || cVar.b() == null) {
            return false;
        }
        return this.B.b().isHotspotBackup();
    }

    private void t(Canvas canvas, String str, float f10, float f11, float f12, float f13) {
        this.f73381y1.getTextBounds(str, 0, str.length(), this.V1);
        int width = this.V1.width();
        int height = this.V1.height();
        RectF rectF = this.f73353i2;
        float f14 = ((float) width) / 2.0f;
        float f15 = f10 - f14;
        float f16 = (float) height;
        rectF.left = f15 - f16;
        float f17 = f12 + f11;
        float f18 = f16 / 2.0f;
        float f19 = f16 / 3.0f;
        rectF.top = (f17 - f18) - f19;
        rectF.right = f14 + f10 + f16;
        float f20 = f17 + f18;
        rectF.bottom = f19 + f20;
        canvas.rotate(f13, f10, f11);
        float f21 = ((float) (height * 5)) / 6.0f;
        canvas.drawRoundRect(this.f73353i2, f21, f21, this.f73338b2);
        canvas.drawText(str, f15, f20, this.f73381y1);
        canvas.rotate(-f13, f10, f11);
    }

    private void u(Triple<Integer, Integer, Integer> triple, Canvas canvas, DeviceInfoItem deviceInfoItem, int i10, int i11, int i12, int i13, f fVar) {
        float f10;
        int i14;
        Canvas canvas2 = canvas;
        DeviceInfoItem deviceInfoItem2 = deviceInfoItem;
        int i15 = i10;
        int i16 = i11;
        int i17 = i12;
        int i18 = i13;
        if (deviceInfoItem2 != null) {
            float X = X(0, this.f73361n);
            LayerDrawable layerDrawable = deviceInfoItem.getLayerDrawable();
            float f11 = (float) i15;
            this.f73364pc = Math.min(this.f73364pc, f11);
            int i19 = i15 + i17;
            float f12 = (float) i19;
            this.f73335ad = Math.max(this.f73335ad, f12);
            float f13 = (float) i16;
            int i20 = i16 + i18;
            float f14 = (float) i20;
            deviceInfoItem2.setPosition(f11, f13, f12, f14);
            if (deviceInfoItem.isGatewayDevice()) {
                f10 = f11;
                this.J.b((((float) i17) / 2.0f) + f11, (((float) i18) / 2.0f) + f13);
                this.J.a(canvas2);
            } else {
                f10 = f11;
            }
            layerDrawable.setBounds(i15, i16, i19, i20);
            layerDrawable.draw(canvas2);
            if (!deviceInfoItem.isGroupOffline()) {
                z(canvas2, deviceInfoItem.getClientNum() == -1 ? 0 : deviceInfoItem.getClientNum(), f12 - (((float) fVar.i()) / 2.0f), f14 - (((float) fVar.h()) / 2.0f));
            }
            if (X < Gd) {
                v(canvas, deviceInfoItem.getDisplayNickname(), f10 + (((float) i17) / 2.0f), f14, 50.0f);
                i14 = (int) (((float) (i20 + 50)) + (((float) this.f73352i1.height()) / 2.0f) + ((float) this.f73352i1.height()));
            } else {
                float f15 = f13 + (((float) i18) / 2.0f);
                v(canvas, deviceInfoItem.getDisplayNickname(), f10 + (((float) i17) / 2.0f), f15, 0.0f);
                i14 = (int) (f15 + (((float) this.f73352i1.height()) / 2.0f) + ((float) this.f73352i1.height()));
            }
            float f16 = f10 + (((float) i17) / 2.0f);
            Rect rect = new Rect(((int) Math.min(f10, f16 - (((float) Math.min(this.f73352i1.width(), this.f73374w)) / 2.0f))) - 15, i16 - 15, ((int) Math.max(f12, (f16 - (((float) Math.min(this.f73352i1.width(), this.f73374w)) / 2.0f)) + ((float) this.f73352i1.width()))) + 15, i14 + 5);
            RectF rectF = new RectF(rect);
            this.f73363p.mapRect(rectF);
            rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            if (rect.left > getRight() || rect.right < getLeft() || rect.top > getBottom() || rect.bottom < getTop()) {
                this.f73346fd.q();
            } else {
                this.f73346fd.t(rect, S(deviceInfoItem), triple);
            }
        }
    }

    private void v(Canvas canvas, String str, float f10, float f11, float f12) {
        this.f73342dc = Math.max(this.f73342dc, f11);
        this.f73337b1.getTextBounds(str, 0, str.length(), this.f73352i1);
        int height = this.f73352i1.height();
        StaticLayout build = StaticLayout.Builder.obtain(str, 0, str.length(), this.f73337b1, this.f73374w).setAlignment(Layout.Alignment.ALIGN_CENTER).setEllipsize(TextUtils.TruncateAt.END).setMaxLines(2).build();
        canvas.save();
        canvas.translate(f10 - (((float) this.f73374w) / 2.0f), (f11 + f12) - (((float) height) / 2.0f));
        build.draw(canvas);
        canvas.restore();
    }

    private void w(Canvas canvas, float f10, float f11, float f12, float f13) {
        if (f11 == f13) {
            if (f10 < f12) {
                while (f10 < f12) {
                    canvas.drawLine(f10, f11, f10 + 20.0f, f11, this.Q);
                    f10 += 30.0f;
                }
                return;
            }
            while (f10 > f12) {
                canvas.drawLine(f10, f11, f10 - 20.0f, f11, this.Q);
                f10 -= 30.0f;
            }
        } else if (f10 != f12) {
            float sqrt = (float) (Math.sqrt(2.0d) / 2.0d);
            int i10 = (f11 > f13 ? 1 : (f11 == f13 ? 0 : -1));
            if (f10 < f12) {
                if (i10 < 0) {
                    while (f10 < f12) {
                        float f14 = sqrt * 20.0f;
                        canvas.drawLine(f10, f11, f10 + f14, f11 + f14, this.Q);
                        float f15 = sqrt * 30.0f;
                        f10 += f15;
                        f11 += f15;
                    }
                    return;
                }
                while (f10 < f12) {
                    float f16 = sqrt * 20.0f;
                    canvas.drawLine(f10, f11, f10 + f16, f11 - f16, this.Q);
                    float f17 = sqrt * 30.0f;
                    f10 += f17;
                    f11 -= f17;
                }
            } else if (i10 < 0) {
                while (f10 > f12) {
                    canvas.drawLine(f10, f11, f10 - 20.0f, f11 + 20.0f, this.Q);
                    f10 -= 30.0f;
                    f11 += 30.0f;
                }
            } else {
                while (f10 > f12) {
                    float f18 = sqrt * 20.0f;
                    canvas.drawLine(f10, f11, f10 - f18, f11 - f18, this.Q);
                    float f19 = sqrt * 30.0f;
                    f10 -= f19;
                    f11 -= f19;
                }
            }
        } else if (f11 < f13) {
            while (f11 < f13) {
                canvas.drawLine(f10, f11, f10, f11 + 20.0f, this.Q);
                f11 += 30.0f;
            }
        } else {
            while (f11 > f13) {
                canvas.drawLine(f10, f11, f10, f11 - 20.0f, this.Q);
                f11 -= 30.0f;
            }
        }
    }

    private void x(Canvas canvas, float f10, float f11, float f12, float f13, int i10, int i11, int i12) {
        float f14 = f11;
        float f15 = f13;
        this.M.setColor(i10);
        canvas.drawLine(f10, f12, f11, f13, this.M);
        float f16 = this.K;
        if (f16 <= 1.0f) {
            float f17 = f14 - f10;
            float f18 = f10 + (f17 * f16);
            float f19 = f15 - f12;
            float f20 = f12 + (f16 * f19);
            float f21 = (f17 * 0.6f) + f18;
            float f22 = (f19 * 0.6f) + f20;
            float max = f10 > f14 ? Math.max(f21, f14) : Math.min(f21, f14);
            float max2 = f12 > f15 ? Math.max(f22, f15) : Math.min(f22, f15);
            this.P.setShader(new LinearGradient(f18, f20, max, max2, new int[]{i11, i12}, (float[]) null, Shader.TileMode.MIRROR));
            canvas.drawLine(f18, f20, max, max2, this.P);
        }
    }

    private void y(Triple<Integer, Integer, Integer> triple, Canvas canvas, DeviceInfoItem deviceInfoItem, int i10, int i11, f fVar, int i12, int i13, boolean z10, boolean z11, boolean z12, float f10) {
        String str;
        Canvas canvas2 = canvas;
        int i14 = i10;
        int i15 = i11;
        int i16 = i13;
        LayerDrawable a02 = a0(deviceInfoItem, i13, z12, z10, z11, f10);
        a02.setBounds(i14, i15, fVar.m() + i14, fVar.l() + i15);
        float f11 = (float) i14;
        deviceInfoItem.setPosition(f11, (float) i15, (float) (fVar.m() + i14), (float) (fVar.l() + i15));
        a02.setAlpha(204);
        a02.draw(canvas);
        a02.setAlpha(255);
        if (z12) {
            Context context = getContext();
            if (i16 == 0) {
                str = context.getString(R.string.network_client_empty);
            } else {
                Object[] objArr = new Object[1];
                if (i16 == 1) {
                    objArr[0] = 1;
                    str = context.getString(R.string.device_topology_device_connected_client, objArr);
                } else {
                    objArr[0] = Integer.valueOf(i13);
                    str = context.getString(R.string.device_topology_device_connected_clients, objArr);
                }
            }
            z(canvas, i16, ((float) (fVar.m() + i14)) - (((float) fVar.i()) / 2.0f), ((float) (fVar.l() + i15)) - (((float) fVar.h()) / 2.0f));
        } else {
            str = null;
        }
        String string = getContext().getString(R.string.device_topology_device_more_decos, new Object[]{Integer.valueOf(i12)});
        v(canvas, getResources().getString(R.string.common_decos_with_placeholder, new Object[]{Integer.valueOf(i12)}), (((float) fVar.m()) / 2.0f) + f11, (float) (fVar.l() + i15), 50.0f);
        CharSequence a10 = com.tplink.design.extentions.f.a(string, str, ", ");
        Rect rect = new Rect(((int) Math.min(f11, ((((float) fVar.l()) / 2.0f) + f11) - (((float) Math.min(this.f73352i1.width(), this.f73374w)) / 2.0f))) - 15, i15 - 15, ((int) Math.max((float) (fVar.l() + i14), ((f11 + (((float) fVar.l()) / 2.0f)) - (((float) Math.min(this.f73352i1.width(), this.f73374w)) / 2.0f)) + ((float) this.f73352i1.width()))) + 15, ((int) (((float) (fVar.l() + i15 + 50)) + (((float) this.f73352i1.height()) / 2.0f) + ((float) this.f73352i1.height()))) + 5);
        RectF rectF = new RectF(rect);
        this.f73363p.mapRect(rectF);
        rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
        if (rect.left > getRight() || rect.right < getLeft() || rect.top > getBottom() || rect.bottom < getTop()) {
            this.f73346fd.q();
            return;
        }
        Triple<Integer, Integer, Integer> triple2 = triple;
        this.f73346fd.t(rect, a10 == null ? "" : a10.toString(), triple);
    }

    private void z(Canvas canvas, int i10, float f10, float f11) {
        if (this.f73383z) {
            String valueOf = String.valueOf(i10);
            this.S.setColor((i10 <= 0 || !this.f73358kd) ? this.f73347g : this.f73345f);
            this.S.getTextBounds(valueOf, 0, valueOf.length(), this.W);
            canvas.drawText(valueOf, f10 - (((float) this.W.width()) / 2.0f), f11 + (((float) this.W.height()) / 2.0f), this.S);
        }
    }

    /* access modifiers changed from: protected */
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        com.tplink.design.util.accessibility.c cVar;
        if (!g.q(getContext()) || (cVar = this.f73344ed) == null || !cVar.R(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        com.tplink.design.util.accessibility.c cVar;
        if (!g.q(getContext()) || (cVar = this.f73344ed) == null || !cVar.S(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(this.f73380y);
        return super.dispatchTouchEvent(motionEvent);
    }

    public void n() {
        this.f73373v2 = ik.b.e(getContext(), R.drawable.shape_rect_highlight_stroke_bg);
        m0();
        this.f73382y2 = ik.b.e(getContext(), R.mipmap.ic_deco_main_bg);
        this.O2 = ik.b.e(getContext(), R.mipmap.ic_deco_secondary_bg);
        this.E3 = ik.b.e(getContext(), R.drawable.shape_circle_highlight_40_stroke_bg);
    }

    public void o0(boolean z10) {
        this.f73354id = z10;
        if (this.B != null) {
            p0();
            f0();
            invalidate();
        }
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        int width = getWidth();
        canvas.translate(this.f73366r, this.f73367s);
        float f10 = this.f73365q;
        canvas.scale(f10, f10);
        this.J.c();
        float f11 = this.K + 0.01f;
        this.K = f11;
        if (f11 > 1.05f) {
            this.K = 0.0f;
        }
        canvas.save();
        canvas.concat(this.f73363p);
        Matrix matrix = canvas.getMatrix();
        this.f73361n = matrix;
        matrix.invert(this.f73362o);
        f fVar = this.M5;
        if (fVar == null || fVar.n() != width) {
            this.M5 = p(height, width);
        }
        this.f73346fd.v();
        r0(canvas, height, width, this.M5);
        this.f73346fd.r();
        canvas.restore();
        postInvalidate();
        o();
    }

    /* access modifiers changed from: protected */
    public void onFocusChanged(boolean z10, int i10, @Nullable Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (g.q(getContext())) {
            this.f73344ed.i0(z10, i10, rect);
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.f73369t = Y(i10);
        int Y = Y(i11);
        this.f73370u = Y;
        this.f73364pc = 0.0f;
        this.f73335ad = 0.0f;
        setMeasuredDimension(this.f73369t, Y);
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        int i14 = this.f73369t;
        int i15 = this.f73370u;
        float f10 = (float) i10;
        float f11 = f10 * 1.0f;
        float f12 = (float) i11;
        if ((((float) i14) * 1.0f) / ((float) i15) > f11 / f12) {
            float f13 = f11 / ((float) i14);
            this.f73365q = f13;
            this.f73366r = 0.0f;
            this.f73367s = (f12 - (((float) i15) * f13)) / 2.0f;
        } else {
            float f14 = (f12 * 1.0f) / ((float) i15);
            this.f73365q = f14;
            this.f73366r = (f10 - (((float) i14) * f14)) / 2.0f;
            this.f73367s = 0.0f;
        }
        invalidate();
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        GestureDetector gestureDetector = this.f73359l;
        if (gestureDetector != null) {
            gestureDetector.onTouchEvent(motionEvent);
        }
        ScaleGestureDetector scaleGestureDetector = this.f73360m;
        if (scaleGestureDetector != null) {
            scaleGestureDetector.onTouchEvent(motionEvent);
        }
        e0(motionEvent);
        return true;
    }

    public void q0(lj.c cVar, boolean z10, boolean z11, int i10, boolean z12, Map<String, Boolean> map, List<DeviceInfoItem> list) {
        this.A = z12;
        this.B = cVar;
        this.f73356jd = s0();
        this.f73377x = i10;
        this.f73380y = z10;
        this.f73383z = z11;
        if (map != null) {
            this.f73348gd.clear();
            this.f73348gd.putAll(map);
        }
        if (list != null) {
            this.f73350hd.clear();
            this.f73350hd.addAll(list);
        }
        p0();
        f0();
        invalidate();
    }

    public void setDeviceOnlineColor(int i10) {
        this.f73339c = i10;
    }

    public void setLineOnlineColorBg(int i10) {
        this.f73355j = i10;
    }

    public void setNetworkOnlineColor(int i10) {
        this.f73336b = i10;
    }

    public void setNumNoZeroColor(int i10) {
        this.f73345f = i10;
    }

    public void setOnClickListener(c cVar) {
        this.C = cVar;
    }

    public void setOnlineColorAlpha(int i10) {
        this.f73351i = i10;
    }

    public void setRippleColor(int i10) {
        this.J.d(i10);
    }

    public void t0(boolean z10) {
        this.f73358kd = z10;
        if (this.B != null) {
            p0();
            f0();
            invalidate();
        }
    }
}
