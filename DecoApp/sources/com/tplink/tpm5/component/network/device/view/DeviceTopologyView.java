package com.tplink.tpm5.component.network.device.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.tplink.design.util.accessibility.c;
import com.tplink.design.util.accessibility.g;
import com.tplink.design.util.accessibility.i;
import com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType;
import com.tplink.tpm5.R;
import com.tplink.tpm5.component.network.device.bean.DeviceInfoItem;
import com.tplink.tpm5.component.network.device.viewmodel.DeviceTopologyHelper;
import com.tplink.tpm5.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Triple;

public class DeviceTopologyView extends View {
    private static final int E3 = Color.parseColor("#0BD0E0");
    private static final int E4 = 1;
    private static final int M3 = 1;
    private static final int M4 = 2;
    private static final int O2 = Color.parseColor("#1D2529");
    private static final int S4 = 3;
    private static final int V2 = Color.parseColor("#0053DEFF");

    /* renamed from: b2  reason: collision with root package name */
    private static final int f73469b2 = Color.parseColor("#67D8EF");

    /* renamed from: i2  reason: collision with root package name */
    private static final int f73470i2 = Color.parseColor("#1FE066");

    /* renamed from: v2  reason: collision with root package name */
    private static final int f73471v2 = Color.parseColor("#3D1D2529");

    /* renamed from: w2  reason: collision with root package name */
    private static final int f73472w2 = Color.parseColor("#FA3232");

    /* renamed from: w3  reason: collision with root package name */
    private static final int f73473w3 = Color.parseColor("#CFEFFF");

    /* renamed from: x2  reason: collision with root package name */
    private static final int f73474x2 = Color.parseColor("#1CD0E6");

    /* renamed from: y2  reason: collision with root package name */
    private static final int f73475y2 = Color.parseColor("#3D1D2529");
    private Drawable A;
    private Drawable B;
    private Drawable C;
    private final Drawable D;
    private final Drawable E;
    private final Drawable F;
    private Drawable G;
    private final Drawable H;
    private final Drawable I;
    private final Drawable J;
    private final Drawable K;
    private final Drawable L;
    private final Drawable M;
    private List<DeviceInfoItem> P;
    private final List<Drawable> Q;
    private boolean S;
    private final Map<String, Boolean> V1;
    private boolean W;

    /* renamed from: a  reason: collision with root package name */
    private int f73476a;

    /* renamed from: b  reason: collision with root package name */
    private int f73477b;

    /* renamed from: b1  reason: collision with root package name */
    private boolean f73478b1;

    /* renamed from: c  reason: collision with root package name */
    private int f73479c;

    /* renamed from: d  reason: collision with root package name */
    private int f73480d;

    /* renamed from: e  reason: collision with root package name */
    private int f73481e;

    /* renamed from: f  reason: collision with root package name */
    private int f73482f;

    /* renamed from: g  reason: collision with root package name */
    private int f73483g;

    /* renamed from: h  reason: collision with root package name */
    private int f73484h;

    /* renamed from: i  reason: collision with root package name */
    private int f73485i;

    /* renamed from: i1  reason: collision with root package name */
    private boolean f73486i1;

    /* renamed from: j  reason: collision with root package name */
    private int f73487j;

    /* renamed from: k  reason: collision with root package name */
    private int f73488k;

    /* renamed from: l  reason: collision with root package name */
    private int f73489l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f73490m;

    /* renamed from: n  reason: collision with root package name */
    private final Paint f73491n;

    /* renamed from: o  reason: collision with root package name */
    private final Paint f73492o;

    /* renamed from: p  reason: collision with root package name */
    private final Paint f73493p;

    /* renamed from: q  reason: collision with root package name */
    private final Paint f73494q;

    /* renamed from: r  reason: collision with root package name */
    private final Paint f73495r;

    /* renamed from: s  reason: collision with root package name */
    private final Rect f73496s;

    /* renamed from: t  reason: collision with root package name */
    private final TextPaint f73497t;

    /* renamed from: u  reason: collision with root package name */
    private final Rect f73498u;

    /* renamed from: v  reason: collision with root package name */
    private final int f73499v;

    /* renamed from: v1  reason: collision with root package name */
    private boolean f73500v1;

    /* renamed from: w  reason: collision with root package name */
    private final b f73501w;

    /* renamed from: x  reason: collision with root package name */
    private float f73502x;

    /* renamed from: x1  reason: collision with root package name */
    protected c f73503x1;

    /* renamed from: y  reason: collision with root package name */
    private Drawable f73504y;

    /* renamed from: y1  reason: collision with root package name */
    private final DeviceTopologyHelper f73505y1;

    /* renamed from: z  reason: collision with root package name */
    private final Drawable f73506z;

    private class b {

        /* renamed from: a  reason: collision with root package name */
        private float f73507a;

        /* renamed from: b  reason: collision with root package name */
        private float f73508b;

        /* renamed from: c  reason: collision with root package name */
        private final float f73509c;

        /* renamed from: d  reason: collision with root package name */
        private final int f73510d;

        /* renamed from: e  reason: collision with root package name */
        private final int f73511e;

        /* renamed from: f  reason: collision with root package name */
        private float f73512f;

        /* renamed from: g  reason: collision with root package name */
        private float f73513g;

        /* renamed from: h  reason: collision with root package name */
        private final Paint f73514h;

        /* renamed from: i  reason: collision with root package name */
        private final Paint f73515i;

        /* renamed from: j  reason: collision with root package name */
        private int f73516j;

        /* renamed from: k  reason: collision with root package name */
        private int f73517k;

        /* renamed from: l  reason: collision with root package name */
        private boolean f73518l;

        private b() {
            float f10 = DeviceTopologyView.this.getContext().getResources().getDisplayMetrics().density;
            this.f73509c = f10;
            int i10 = (int) (31.0f * f10);
            this.f73510d = i10;
            int i11 = (int) (f10 * 12.0f);
            this.f73511e = i11;
            this.f73512f = (float) i10;
            this.f73513g = (float) (i10 + i11);
            this.f73514h = new Paint();
            this.f73515i = new Paint();
            this.f73516j = (int) (((((float) ((i10 + i11) + i11)) - this.f73512f) * 255.0f) / ((float) ((i10 + i11) + i11)));
            this.f73517k = (int) (((((float) ((i10 + i11) + i11)) - this.f73513g) * 255.0f) / ((float) ((i10 + i11) + i11)));
            this.f73518l = false;
        }

        public void a(Canvas canvas) {
            if (this.f73518l) {
                canvas.drawCircle(this.f73507a, this.f73508b, this.f73512f, this.f73514h);
                canvas.drawCircle(this.f73507a, this.f73508b, this.f73513g, this.f73515i);
            }
        }

        public void b(float f10, float f11) {
            this.f73507a = f10;
            this.f73508b = f11;
        }

        public void c() {
            if (this.f73518l) {
                float f10 = (float) (((double) this.f73512f) + 0.5d);
                this.f73512f = f10;
                float f11 = (float) (((double) this.f73513g) + 0.5d);
                this.f73513g = f11;
                int i10 = this.f73510d;
                int i11 = this.f73511e;
                if (f10 > ((float) (i10 + i11 + i11))) {
                    this.f73512f = (float) i10;
                }
                if (f11 > ((float) (i10 + i11 + i11))) {
                    this.f73513g = (float) i10;
                }
                int i12 = (int) (((((float) ((i10 + i11) + i11)) - this.f73512f) * 255.0f) / ((float) ((i10 + i11) + i11)));
                this.f73516j = i12;
                this.f73517k = (int) (((((float) ((i10 + i11) + i11)) - this.f73513g) * 255.0f) / ((float) ((i10 + i11) + i11)));
                this.f73514h.setAlpha(i12);
                this.f73515i.setAlpha(this.f73517k);
            }
        }

        public void d(int i10) {
            this.f73514h.setColor(i10);
            this.f73514h.setAlpha(this.f73516j);
            this.f73515i.setColor(i10);
            this.f73515i.setAlpha(this.f73517k);
        }

        public void e() {
            this.f73518l = true;
        }

        public void f() {
            this.f73518l = false;
        }
    }

    public DeviceTopologyView(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public DeviceTopologyView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DeviceTopologyView(Context context, @Nullable AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Context context2 = context;
        AttributeSet attributeSet2 = attributeSet;
        int i11 = f73469b2;
        this.f73476a = i11;
        int i12 = f73470i2;
        this.f73477b = i12;
        int i13 = f73472w2;
        this.f73479c = i13;
        int i14 = f73471v2;
        this.f73480d = i14;
        int i15 = f73474x2;
        this.f73481e = i15;
        int i16 = f73475y2;
        this.f73482f = i16;
        int i17 = O2;
        this.f73483g = i17;
        int i18 = V2;
        this.f73484h = i18;
        int i19 = f73473w3;
        this.f73485i = i19;
        int i20 = E3;
        this.f73487j = i20;
        this.f73490m = false;
        Paint paint = new Paint();
        this.f73491n = paint;
        Paint paint2 = new Paint();
        this.f73492o = paint2;
        Paint paint3 = new Paint();
        this.f73493p = paint3;
        Paint paint4 = paint3;
        Paint paint5 = new Paint();
        this.f73494q = paint5;
        Paint paint6 = paint5;
        Paint paint7 = new Paint();
        this.f73495r = paint7;
        Paint paint8 = paint7;
        this.f73496s = new Rect();
        TextPaint textPaint = new TextPaint();
        this.f73497t = textPaint;
        TextPaint textPaint2 = textPaint;
        this.f73498u = new Rect();
        Paint paint9 = paint2;
        b bVar = new b();
        this.f73501w = bVar;
        this.f73502x = 0.0f;
        b bVar2 = bVar;
        this.f73504y = ik.b.e(getContext(), R.drawable.shape_rect_highlight_stroke_bg);
        this.f73506z = e.a.b(getContext(), R.drawable.shape_rect_secondary_20_stroke_bg);
        this.A = ik.b.e(getContext(), R.mipmap.ic_network);
        this.B = ik.b.e(getContext(), R.mipmap.ic_deco_main_bg);
        this.C = ik.b.e(getContext(), R.mipmap.ic_deco_secondary_bg);
        Drawable b10 = e.a.b(getContext(), R.mipmap.ic_deco_main_dis_bg);
        this.D = b10;
        Drawable drawable = b10;
        this.E = e.a.b(getContext(), R.mipmap.ic_deco_secondary_dis_bg);
        this.F = e.a.b(getContext(), R.drawable.shape_circle_secondary_40_stroke_bg);
        this.G = e.a.b(getContext(), R.drawable.shape_circle_highlight_40_stroke_bg);
        this.H = e.a.b(getContext(), R.drawable.svg_network_disconnect);
        this.I = e.a.b(getContext(), R.drawable.svg_warning_fail_small);
        this.J = e.a.b(getContext(), R.drawable.svg_warning_small);
        this.K = e.a.b(getContext(), R.drawable.svg_wifi_off_grey_16);
        this.L = e.a.b(getContext(), R.drawable.svg_network_sim_card);
        this.M = e.a.b(getContext(), R.drawable.svg_network_hotspot);
        this.P = new ArrayList();
        this.Q = new ArrayList();
        this.f73486i1 = false;
        this.f73500v1 = true;
        this.f73503x1 = null;
        this.V1 = new HashMap();
        this.f73499v = com.tplink.libtputility.platform.a.b(context2, 90.0f);
        if (attributeSet2 != null) {
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet2, d.t.TopologyView);
            this.f73476a = obtainStyledAttributes.getColor(5, i11);
            this.f73477b = obtainStyledAttributes.getColor(1, i12);
            this.f73481e = obtainStyledAttributes.getColor(6, i15);
            this.f73485i = obtainStyledAttributes.getColor(4, i19);
            this.f73487j = obtainStyledAttributes.getColor(9, i20);
            this.f73484h = obtainStyledAttributes.getColor(3, i18);
            this.f73480d = obtainStyledAttributes.getColor(8, i14);
            this.f73479c = obtainStyledAttributes.getColor(2, i13);
            this.f73482f = obtainStyledAttributes.getColor(7, i16);
            this.f73483g = obtainStyledAttributes.getColor(0, i17);
            obtainStyledAttributes.recycle();
        }
        paint.setStrokeWidth(8.0f);
        paint.setColor(this.f73480d);
        paint9.setStrokeWidth(8.0f);
        paint4.setStrokeWidth(5.0f);
        Paint paint10 = paint6;
        paint10.setStrokeWidth(5.0f);
        paint10.setColor(this.f73479c);
        Paint paint11 = paint8;
        paint11.setAntiAlias(true);
        paint11.setTextSize((float) com.tplink.libtputility.platform.a.b(context2, 10.0f));
        TextPaint textPaint3 = textPaint2;
        textPaint3.setAntiAlias(true);
        textPaint3.setTextSize((float) com.tplink.libtputility.platform.a.b(context2, 12.0f));
        textPaint3.setColor(this.f73483g);
        bVar2.d(this.f73487j);
        this.B.setAlpha(204);
        this.C.setAlpha(204);
        if (drawable != null) {
            drawable.setAlpha(204);
        }
        c cVar = new c(this);
        this.f73503x1 = cVar;
        ViewCompat.B1(this, cVar);
        ViewCompat.R1(this, 1);
        this.f73505y1 = new DeviceTopologyHelper(getContext(), this.f73503x1);
    }

    private void a(Triple<Integer, Integer, Integer> triple, int i10, int i11, int i12, int i13, int i14, int i15, String str) {
        float f10 = (float) i13;
        this.f73505y1.t(new Rect(((int) Math.min((float) i10, f10 - (((float) Math.min(this.f73498u.width(), this.f73499v)) / 2.0f))) - 15, i12 - 15, ((int) Math.max((float) i11, (f10 - (((float) Math.min(this.f73498u.width(), this.f73499v)) / 2.0f)) + ((float) this.f73498u.width()))) + 15, ((int) (((float) (i14 + i15)) + (((float) this.f73498u.height()) / 2.0f) + ((float) this.f73498u.height()))) + 5), str, triple);
    }

    private void c(Canvas canvas, DeviceInfoItem deviceInfoItem, float f10, float f11, float f12, float f13) {
        int i10;
        int i11;
        int i12;
        float f14;
        float f15;
        float f16;
        float f17;
        Canvas canvas2;
        DeviceTopologyView deviceTopologyView;
        if (deviceInfoItem != null) {
            if (deviceInfoItem.isInetAvailable() && this.f73500v1) {
                if (!deviceInfoItem.isGatewayDevice()) {
                    boolean isBackupConnectionLine = deviceInfoItem.isBackupConnectionLine();
                    i12 = this.f73485i;
                    i11 = this.f73477b;
                    i10 = this.f73484h;
                    if (isBackupConnectionLine) {
                        deviceTopologyView = this;
                        canvas2 = canvas;
                        f17 = f12;
                        f16 = f10;
                        f15 = f13;
                        f14 = f11;
                        deviceTopologyView.g(canvas2, f17, f16, f15, f14, i12, i11, i10);
                    }
                } else if (deviceInfoItem.isBackupStatus()) {
                    this.f73492o.setColor(this.f73480d);
                    canvas.drawLine(f10, f11, f12, f13, this.f73492o);
                    return;
                } else {
                    i12 = this.f73485i;
                    i11 = this.f73476a;
                    i10 = this.f73484h;
                }
                deviceTopologyView = this;
                canvas2 = canvas;
                f17 = f10;
                f16 = f12;
                f15 = f11;
                f14 = f13;
                deviceTopologyView.g(canvas2, f17, f16, f15, f14, i12, i11, i10);
            } else if (deviceInfoItem.isGatewayDevice() && deviceInfoItem.isBackupStatus()) {
                this.f73492o.setColor(this.f73480d);
                canvas.drawLine(f10, f11, f12, f13, this.f73492o);
            } else if (deviceInfoItem.isDeviceDisconnected() || !deviceInfoItem.isGroupOffline()) {
                canvas.drawLine(f10, f11, f12, f13, this.f73491n);
            } else {
                f(canvas, f10, f11, f12, f13);
            }
        }
    }

    private void d(Canvas canvas, Drawable drawable, float f10, float f11, float f12) {
        float intrinsicWidth = ((float) (drawable.getIntrinsicWidth() / 20)) * 2.0f;
        drawable.setBounds((int) ((f10 - ((float) (drawable.getIntrinsicWidth() / 2))) + intrinsicWidth), (int) ((f11 - ((float) drawable.getIntrinsicWidth())) + f12 + intrinsicWidth), (int) ((f10 + ((float) (drawable.getIntrinsicWidth() / 2))) - intrinsicWidth), (int) ((f11 + f12) - intrinsicWidth));
        drawable.draw(canvas);
    }

    private void e(Canvas canvas, String str, float f10, float f11, float f12) {
        this.f73497t.getTextBounds(str, 0, str.length(), this.f73498u);
        int height = this.f73498u.height();
        StaticLayout build = StaticLayout.Builder.obtain(str, 0, str.length(), this.f73497t, this.f73499v).setAlignment(Layout.Alignment.ALIGN_CENTER).setEllipsize(TextUtils.TruncateAt.END).setMaxLines(2).build();
        canvas.save();
        canvas.translate(f10 - (((float) this.f73499v) / 2.0f), (f11 + f12) - (((float) height) / 2.0f));
        build.draw(canvas);
        canvas.restore();
    }

    private void f(Canvas canvas, float f10, float f11, float f12, float f13) {
        if (f11 == f13) {
            if (f10 < f12) {
                while (f10 < f12) {
                    canvas.drawLine(f10, f11, f10 + 20.0f, f11, this.f73494q);
                    f10 += 30.0f;
                }
                return;
            }
            while (f10 > f12) {
                canvas.drawLine(f10, f11, f10 - 20.0f, f11, this.f73494q);
                f10 -= 30.0f;
            }
        } else if (f10 != f12) {
            float sqrt = (float) (Math.sqrt(2.0d) / 2.0d);
            int i10 = (f11 > f13 ? 1 : (f11 == f13 ? 0 : -1));
            if (f10 < f12) {
                if (i10 < 0) {
                    while (f10 < f12) {
                        float f14 = sqrt * 20.0f;
                        canvas.drawLine(f10, f11, f10 + f14, f11 + f14, this.f73494q);
                        float f15 = sqrt * 30.0f;
                        f10 += f15;
                        f11 += f15;
                    }
                    return;
                }
                while (f10 < f12) {
                    float f16 = sqrt * 20.0f;
                    canvas.drawLine(f10, f11, f10 + f16, f11 - f16, this.f73494q);
                    float f17 = sqrt * 30.0f;
                    f10 += f17;
                    f11 -= f17;
                }
            } else if (i10 < 0) {
                while (f10 > f12) {
                    canvas.drawLine(f10, f11, f10 - 20.0f, f11 + 20.0f, this.f73494q);
                    f10 -= 30.0f;
                    f11 += 30.0f;
                }
            } else {
                while (f10 > f12) {
                    float f18 = sqrt * 20.0f;
                    canvas.drawLine(f10, f11, f10 - f18, f11 - f18, this.f73494q);
                    float f19 = sqrt * 30.0f;
                    f10 -= f19;
                    f11 -= f19;
                }
            }
        } else if (f11 < f13) {
            while (f11 < f13) {
                canvas.drawLine(f10, f11, f10, f11 + 20.0f, this.f73494q);
                f11 += 30.0f;
            }
        } else {
            while (f11 > f13) {
                canvas.drawLine(f10, f11, f10, f11 - 20.0f, this.f73494q);
                f11 -= 30.0f;
            }
        }
    }

    private void g(Canvas canvas, float f10, float f11, float f12, float f13, int i10, int i11, int i12) {
        float f14 = f11;
        float f15 = f13;
        this.f73492o.setColor(i10);
        canvas.drawLine(f10, f12, f11, f13, this.f73492o);
        float f16 = this.f73502x;
        if (f16 <= 1.0f) {
            float f17 = f14 - f10;
            float f18 = f10 + (f17 * f16);
            float f19 = f15 - f12;
            float f20 = f12 + (f16 * f19);
            float f21 = (f17 * 0.6f) + f18;
            float f22 = (f19 * 0.6f) + f20;
            float max = f10 > f14 ? Math.max(f21, f14) : Math.min(f21, f14);
            float max2 = f12 > f15 ? Math.max(f22, f15) : Math.min(f22, f15);
            this.f73493p.setShader(new LinearGradient(f18, f20, max, max2, new int[]{i11, i12}, (float[]) null, Shader.TileMode.MIRROR));
            canvas.drawLine(f18, f20, max, max2, this.f73493p);
        }
    }

    private LayerDrawable getSimCardDrawable() {
        this.Q.clear();
        this.Q.add(this.A);
        this.Q.add(this.L);
        LayerDrawable layerDrawable = new LayerDrawable((Drawable[]) this.Q.toArray(new Drawable[0]));
        layerDrawable.setLayerGravity(1, 8388693);
        return layerDrawable;
    }

    /* JADX WARNING: Removed duplicated region for block: B:58:0x01ed  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void h(android.graphics.Canvas r26, android.graphics.drawable.Drawable r27, int r28, int r29, int r30, int r31, int r32, int r33, int r34, int r35, int r36, int r37, int r38) {
        /*
            r25 = this;
            r13 = r25
            r14 = r26
            r15 = r28
            r12 = r29
            r11 = r32
            r10 = r38
            java.util.List<com.tplink.tpm5.component.network.device.bean.DeviceInfoItem> r0 = r13.P
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
            r16 = 0
            java.lang.Integer r9 = java.lang.Integer.valueOf(r16)
            r2 = r1
            r3 = r2
            r6 = r16
            r7 = r6
            r8 = r7
            r17 = r8
            r18 = r17
            r19 = r18
        L_0x0025:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x009d
            java.lang.Object r4 = r0.next()
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r4 = (com.tplink.tpm5.component.network.device.bean.DeviceInfoItem) r4
            boolean r20 = r4.isGatewayDevice()
            if (r20 == 0) goto L_0x003b
            r21 = r0
            r3 = r4
            goto L_0x009a
        L_0x003b:
            if (r2 != 0) goto L_0x003e
            r2 = r4
        L_0x003e:
            int r5 = r4.getClientNum()
            r21 = r0
            r0 = -1
            if (r5 == r0) goto L_0x004c
            int r0 = r4.getClientNum()
            int r8 = r8 + r0
        L_0x004c:
            boolean r0 = r4.isGroupOffline()
            if (r0 == 0) goto L_0x0064
            int r7 = r7 + 1
            boolean r0 = r2.isGroupOffline()
            if (r0 == 0) goto L_0x0060
            boolean r0 = r2.isAgentDevice()
            if (r0 == 0) goto L_0x0061
        L_0x0060:
            r2 = r4
        L_0x0061:
            r17 = 1
            goto L_0x0073
        L_0x0064:
            boolean r0 = r2.isGroupOffline()
            if (r0 != 0) goto L_0x0071
            boolean r0 = r4.isAgentDevice()
            if (r0 != 0) goto L_0x0071
            r2 = r4
        L_0x0071:
            r19 = 1
        L_0x0073:
            boolean r0 = r4.isInetReBackupOnline()
            if (r0 != 0) goto L_0x007f
            boolean r0 = r4.isBackupDevice()
            if (r0 == 0) goto L_0x0080
        L_0x007f:
            r1 = r4
        L_0x0080:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r0 = r4.getInternetErrorType()
            boolean r0 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.isNetworkStatusWeak(r0)
            if (r0 != 0) goto L_0x0096
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r0 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.LOOP
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r4 = r4.getInternetErrorType()
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L_0x009a
        L_0x0096:
            int r6 = r6 + 1
            r18 = 1
        L_0x009a:
            r0 = r21
            goto L_0x0025
        L_0x009d:
            if (r1 == 0) goto L_0x00a2
            r21 = r1
            goto L_0x00a4
        L_0x00a2:
            r21 = r2
        L_0x00a4:
            if (r3 == 0) goto L_0x0249
            if (r21 != 0) goto L_0x00aa
            goto L_0x0249
        L_0x00aa:
            r0 = r25
            r1 = r26
            r2 = r3
            r3 = r27
            r4 = r28
            r5 = r29
            r22 = r6
            r6 = r30
            r23 = r7
            r7 = r31
            r20 = r8
            r8 = r34
            r24 = r9
            r9 = r35
            r13 = r10
            r10 = r36
            r14 = r11
            r11 = r37
            r12 = r38
            r0.l(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r1 = r21
            r2 = r20
            r3 = r17
            r4 = r18
            r5 = r19
            android.graphics.drawable.LayerDrawable r0 = r0.q(r1, r2, r3, r4, r5)
            int r1 = r15 - r14
            int r1 = r1 - r13
            r2 = r29
            int r3 = r2 - r33
            int r3 = r3 / 2
            int r4 = r15 - r13
            int r5 = r2 + r33
            int r6 = r5 / 2
            r0.setBounds(r1, r3, r4, r6)
            r6 = 204(0xcc, float:2.86E-43)
            r0.setAlpha(r6)
            r6 = r26
            r7 = r14
            r0.draw(r6)
            r8 = 255(0xff, float:3.57E-43)
            r0.setAlpha(r8)
            r0 = 1073741824(0x40000000, float:2.0)
            if (r19 == 0) goto L_0x011c
            float r8 = (float) r15
            r9 = r34
            float r9 = (float) r9
            float r9 = r9 / r0
            float r8 = r8 - r9
            float r9 = (float) r13
            float r8 = r8 - r9
            float r5 = (float) r5
            float r5 = r5 / r0
            r9 = r35
            float r9 = (float) r9
            float r9 = r9 / r0
            float r5 = r5 - r9
            r9 = r25
            r10 = r13
            r11 = r20
            r9.i(r6, r11, r8, r5)
            goto L_0x0121
        L_0x011c:
            r9 = r25
            r10 = r13
            r11 = r20
        L_0x0121:
            float r5 = (float) r15
            float r8 = r5 / r0
            r12 = r30
            float r12 = (float) r12
            float r12 = r12 / r0
            float r8 = r8 + r12
            float r12 = (float) r2
            float r12 = r12 / r0
            float r7 = (float) r7
            float r13 = r5 - r7
            float r10 = (float) r10
            float r13 = r13 - r10
            r32 = r25
            r33 = r26
            r34 = r21
            r35 = r8
            r36 = r12
            r37 = r13
            r38 = r12
            r32.c(r33, r34, r35, r36, r37, r38)
            android.content.res.Resources r8 = r25.getResources()
            r12 = 1
            java.lang.Object[] r13 = new java.lang.Object[r12]
            java.util.List<com.tplink.tpm5.component.network.device.bean.DeviceInfoItem> r14 = r9.P
            int r14 = r14.size()
            int r14 = r14 - r12
            java.lang.Integer r14 = java.lang.Integer.valueOf(r14)
            r13[r16] = r14
            r14 = 2131953072(0x7f1305b0, float:1.9542605E38)
            java.lang.String r8 = r8.getString(r14, r13)
            float r7 = r7 / r0
            float r5 = r5 - r7
            float r5 = r5 - r10
            int r2 = r2 + r31
            float r2 = (float) r2
            float r2 = r2 / r0
            r0 = 1112014848(0x42480000, float:50.0)
            r27 = r25
            r28 = r26
            r29 = r8
            r30 = r5
            r31 = r2
            r32 = r0
            r27.e(r28, r29, r30, r31, r32)
            android.content.Context r0 = r25.getContext()
            java.lang.Object[] r6 = new java.lang.Object[r12]
            java.util.List<com.tplink.tpm5.component.network.device.bean.DeviceInfoItem> r7 = r9.P
            int r7 = r7.size()
            int r7 = r7 - r12
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r6[r16] = r7
            r7 = 2131953688(0x7f130818, float:1.9543854E38)
            java.lang.String r0 = r0.getString(r7, r6)
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r0)
            java.lang.String r0 = ", "
            if (r17 == 0) goto L_0x01c3
            r7 = r23
            android.content.Context r8 = r25.getContext()
            java.lang.Object[] r10 = new java.lang.Object[r12]
            if (r7 <= r12) goto L_0x01af
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r10[r16] = r7
            r7 = 2131953689(0x7f130819, float:1.9543856E38)
            java.lang.String r7 = r8.getString(r7, r10)
            goto L_0x01bc
        L_0x01af:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r10[r16] = r7
            r7 = 2131953686(0x7f130816, float:1.954385E38)
            java.lang.String r7 = r8.getString(r7, r10)
        L_0x01bc:
            r6.append(r0)
            r6.append(r7)
            goto L_0x01eb
        L_0x01c3:
            if (r18 == 0) goto L_0x01eb
            r7 = r22
            android.content.Context r8 = r25.getContext()
            java.lang.Object[] r10 = new java.lang.Object[r12]
            if (r7 <= r12) goto L_0x01dd
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r10[r16] = r7
            r7 = 2131953690(0x7f13081a, float:1.9543858E38)
            java.lang.String r7 = r8.getString(r7, r10)
            goto L_0x01bc
        L_0x01dd:
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            r10[r16] = r7
            r7 = 2131953687(0x7f130817, float:1.9543852E38)
            java.lang.String r7 = r8.getString(r7, r10)
            goto L_0x01bc
        L_0x01eb:
            if (r19 == 0) goto L_0x0220
            android.content.Context r7 = r25.getContext()
            if (r11 != 0) goto L_0x01fb
            r8 = 2131957950(0x7f1318be, float:1.9552498E38)
            java.lang.String r7 = r7.getString(r8)
            goto L_0x021a
        L_0x01fb:
            java.lang.Object[] r8 = new java.lang.Object[r12]
            if (r11 != r12) goto L_0x020d
            java.lang.Integer r10 = java.lang.Integer.valueOf(r12)
            r8[r16] = r10
            r10 = 2131953682(0x7f130812, float:1.9543842E38)
            java.lang.String r7 = r7.getString(r10, r8)
            goto L_0x021a
        L_0x020d:
            java.lang.Integer r10 = java.lang.Integer.valueOf(r11)
            r8[r16] = r10
            r10 = 2131953683(0x7f130813, float:1.9543844E38)
            java.lang.String r7 = r7.getString(r10, r8)
        L_0x021a:
            r6.append(r0)
            r6.append(r7)
        L_0x0220:
            kotlin.Triple r0 = new kotlin.Triple
            java.lang.Integer r7 = java.lang.Integer.valueOf(r12)
            r8 = r24
            r0.<init>(r7, r8, r8)
            int r5 = (int) r5
            int r2 = (int) r2
            r7 = 50
            java.lang.String r6 = r6.toString()
            r26 = r25
            r27 = r0
            r28 = r1
            r29 = r4
            r30 = r3
            r31 = r5
            r32 = r2
            r33 = r7
            r34 = r6
            r26.a(r27, r28, r29, r30, r31, r32, r33, r34)
            return
        L_0x0249:
            r9 = r13
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.view.DeviceTopologyView.h(android.graphics.Canvas, android.graphics.drawable.Drawable, int, int, int, int, int, int, int, int, int, int, int):void");
    }

    private void i(Canvas canvas, int i10, float f10, float f11) {
        if (this.S) {
            String valueOf = String.valueOf(i10);
            this.f73495r.setColor((i10 <= 0 || !this.f73500v1) ? this.f73482f : this.f73481e);
            this.f73495r.getTextBounds(valueOf, 0, valueOf.length(), this.f73496s);
            canvas.drawText(valueOf, f10 - (((float) this.f73496s.width()) / 2.0f), f11 + (((float) this.f73496s.height()) / 2.0f), this.f73495r);
        }
    }

    private void j(Canvas canvas, Drawable drawable, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        Canvas canvas2 = canvas;
        Drawable drawable2 = drawable;
        int i18 = i10;
        int i19 = i12;
        int i20 = i13;
        int i21 = i14;
        List<DeviceInfoItem> list = this.P;
        if (list != null && !list.isEmpty()) {
            DeviceInfoItem deviceInfoItem = this.P.get(0);
            LayerDrawable p10 = p(deviceInfoItem);
            int i22 = (i11 / 4) - (i21 / 2);
            int i23 = (i18 - i15) / 2;
            drawable2.setBounds(i22, i23, i22 + i21, i23 + i15);
            drawable2.draw(canvas2);
            int i24 = ((i11 * 3) / 4) - (i19 / 2);
            int i25 = (i18 - i20) / 2;
            int i26 = i24 + i19;
            int i27 = i25 + i20;
            p10.setBounds(i24, i25, i26, i27);
            float f10 = (float) i24;
            float f11 = (((float) i19) / 2.0f) + f10;
            float f12 = (float) i25;
            float f13 = (float) i20;
            int i28 = i25;
            this.f73501w.b(f11, f12 + (f13 / 2.0f));
            this.f73501w.a(canvas2);
            p10.draw(canvas2);
            float f14 = ((float) i18) / 2.0f;
            c(canvas, deviceInfoItem, ((float) i21) + ((float) i22), f14, f10, f14);
            i(canvas2, deviceInfoItem.getClientNum() == -1 ? 0 : deviceInfoItem.getClientNum(), ((float) i26) - (((float) i16) / 2.0f), ((float) i27) - (((float) i17) / 2.0f));
            e(canvas, deviceInfoItem.getDisplayNickname(), f11, f13 + f12, 50.0f);
            a(new Triple(0, 0, 0), i24, i26, i28, (int) f11, i27, 50, o(deviceInfoItem));
        }
    }

    private void k(Canvas canvas, Drawable drawable, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, DeviceInfoItem deviceInfoItem, DeviceInfoItem deviceInfoItem2, DeviceInfoItem deviceInfoItem3, boolean z10, int i20, int i21) {
        int i22;
        DeviceTopologyView deviceTopologyView;
        int i23;
        int i24;
        Integer num;
        DeviceInfoItem deviceInfoItem4;
        float f10;
        DeviceTopologyView deviceTopologyView2;
        Integer num2;
        LayerDrawable layerDrawable;
        DeviceTopologyView deviceTopologyView3;
        Canvas canvas2 = canvas;
        Drawable drawable2 = drawable;
        int i25 = i11;
        int i26 = i12;
        int i27 = i13;
        int i28 = i14;
        int i29 = i15;
        int i30 = i16;
        int i31 = i17;
        int i32 = i18;
        int i33 = i19;
        DeviceInfoItem deviceInfoItem5 = deviceInfoItem;
        DeviceInfoItem deviceInfoItem6 = deviceInfoItem2;
        DeviceInfoItem deviceInfoItem7 = deviceInfoItem3;
        int i34 = i20;
        int i35 = i21;
        LayerDrawable p10 = p(deviceInfoItem5);
        Integer num3 = 1;
        LayerDrawable p11 = p(deviceInfoItem6);
        if (z10) {
            int i36 = i26 / 2;
            int i37 = i10 / 2;
            drawable2.setBounds(i36 - i37, 0, i36 + i37, i25);
            drawable2.draw(canvas2);
            float f11 = (float) i26;
            float f12 = f11 / 2.0f;
            float f13 = (float) i25;
            float f14 = (float) i27;
            float f15 = (float) i29;
            float f16 = f15;
            float f17 = f14;
            float f18 = f11;
            int i38 = i20;
            float f19 = f12;
            DeviceInfoItem deviceInfoItem8 = deviceInfoItem6;
            int i39 = i33;
            c(canvas, deviceInfoItem, f12, f13, f19, f14 - f15);
            int i40 = (i27 - i31) - i38;
            int i41 = i30 + i35;
            LayerDrawable layerDrawable2 = p11;
            layerDrawable2.setBounds(i35, i40, i41, i27 - i38);
            layerDrawable2.draw(canvas2);
            float f20 = (float) i30;
            float f21 = (float) i35;
            float f22 = (float) i38;
            float f23 = f22;
            float f24 = (f20 / 2.0f) + f21;
            float f25 = f21;
            float f26 = f20;
            int i42 = i41;
            e(canvas, deviceInfoItem2.getDisplayNickname(), f24, f17, 50.0f - f22);
            if (!deviceInfoItem2.isGroupOffline()) {
                layerDrawable = p10;
                deviceTopologyView3 = this;
                num2 = 1;
                deviceTopologyView3.i(canvas2, deviceInfoItem2.getClientNum(), (f26 - (((float) i18) / 2.0f)) + f25, (f17 - (((float) i39) / 2.0f)) - f23);
            } else {
                deviceTopologyView3 = this;
                int i43 = i18;
                layerDrawable = p10;
                num2 = 1;
            }
            int i44 = i14;
            float f27 = ((float) (i26 - i44)) / 2.0f;
            float f28 = f17 - (f16 / 2.0f);
            int i45 = i21;
            int i46 = i44;
            DeviceTopologyView deviceTopologyView4 = deviceTopologyView3;
            LayerDrawable layerDrawable3 = layerDrawable;
            int i47 = i40;
            c(canvas, deviceInfoItem2, f27, f28, f26 + f25, f28);
            float f29 = (((float) i42) + f27) / 2.0f;
            int networkDeviceSignalResource = deviceInfoItem2.getNetworkDeviceSignalResource();
            if (!deviceInfoItem2.isGroupOffline() && networkDeviceSignalResource != -1) {
                d(canvas, ik.b.e(getContext(), networkDeviceSignalResource), f29, f28, -30.0f);
            }
            num3 = num2;
            a(new Triple(num2, 0, num2), i21, i42, i47, (int) f24, i13, 50 - i38, deviceTopologyView4.o(deviceInfoItem2));
            int i48 = i46 / 2;
            int i49 = i36 - i48;
            int i50 = i27 - i15;
            int i51 = i36 + i48;
            layerDrawable3.setBounds(i49, i50, i51, i27);
            float f30 = f19;
            float f31 = f28;
            deviceTopologyView4.f73501w.b(f30, f31);
            deviceTopologyView4.f73501w.a(canvas2);
            layerDrawable3.draw(canvas2);
            float f32 = f31;
            float f33 = f30;
            e(canvas, deviceInfoItem.getDisplayNickname(), f30, f17, 50.0f);
            deviceTopologyView4.i(canvas2, deviceInfoItem.getClientNum(), (f33 + (((float) i46) / 2.0f)) - (((float) i18) / 2.0f), f17 - (((float) i19) / 2.0f));
            i23 = i12;
            float f34 = ((float) (i23 + i46)) / 2.0f;
            c(canvas, deviceInfoItem3, f34, f32, (f18 - f26) - f25, f32);
            a(new Triple(null, null, null), i49, i51, i50, (int) f33, i13, 50, deviceTopologyView4.o(deviceInfoItem));
            float f35 = (((f34 + f18) - f26) - f25) / 2.0f;
            DeviceInfoItem deviceInfoItem9 = deviceInfoItem3;
            int networkDeviceSignalResource2 = deviceInfoItem9 == null ? -1 : deviceInfoItem3.getNetworkDeviceSignalResource();
            if (!(deviceInfoItem9 == null || deviceInfoItem3.isGroupOffline() || networkDeviceSignalResource2 == -1)) {
                d(canvas, ik.b.e(getContext(), networkDeviceSignalResource2), f35, f32, -30.0f);
            }
            i22 = i16;
            i24 = i20;
            deviceInfoItem4 = deviceInfoItem9;
            num = null;
            deviceTopologyView = deviceTopologyView4;
        } else {
            int i52 = i14;
            int i53 = i18;
            int i54 = i29;
            DeviceInfoItem deviceInfoItem10 = deviceInfoItem7;
            DeviceInfoItem deviceInfoItem11 = deviceInfoItem5;
            int i55 = i33;
            LayerDrawable layerDrawable4 = p10;
            DeviceInfoItem deviceInfoItem12 = deviceInfoItem6;
            LayerDrawable layerDrawable5 = p11;
            int i56 = i52 / 2;
            int i57 = i10 / 2;
            int i58 = i21;
            LayerDrawable layerDrawable6 = layerDrawable5;
            drawable2.setBounds((i56 - i57) + i58, 0, i56 + i57 + i58, i25);
            drawable2.draw(canvas2);
            float f36 = (float) i52;
            float f37 = (float) i58;
            int i59 = i13;
            float f38 = (float) i59;
            float f39 = (float) i54;
            int i60 = i59;
            float f40 = (float) i25;
            Canvas canvas3 = canvas;
            float f41 = (f36 / 2.0f) + f37;
            float f42 = f37;
            float f43 = f36;
            LayerDrawable layerDrawable7 = layerDrawable4;
            c(canvas3, deviceInfoItem, f41, f40, f41, f38 - f39);
            int i61 = i60 - i54;
            int i62 = i52 + i58;
            layerDrawable7.setBounds(i58, i61, i62, i60);
            float f44 = f38 - (f39 / 2.0f);
            float f45 = f41;
            this.f73501w.b(f45, f44);
            this.f73501w.a(canvas2);
            layerDrawable7.draw(canvas2);
            e(canvas3, deviceInfoItem.getDisplayNickname(), f45, f38, 50.0f);
            int i63 = i18;
            float f46 = f38 - (((float) i19) / 2.0f);
            i(canvas2, deviceInfoItem.getClientNum(), (f43 - (((float) i63) / 2.0f)) + f42, f46);
            float f47 = ((float) (i12 - i16)) / 2.0f;
            float f48 = f46;
            c(canvas, deviceInfoItem2, f43 + f42, f44, f47, f44);
            String o10 = o(deviceInfoItem);
            int i64 = i61;
            DeviceInfoItem deviceInfoItem13 = deviceInfoItem3;
            LayerDrawable layerDrawable8 = layerDrawable6;
            a(new Triple(null, null, null), i21, i62, i64, (int) f45, i13, 50, o10);
            float f49 = (((float) i62) + f47) / 2.0f;
            int networkDeviceSignalResource3 = deviceInfoItem2.getNetworkDeviceSignalResource();
            if (!deviceInfoItem2.isGroupOffline() && networkDeviceSignalResource3 != -1) {
                d(canvas, ik.b.e(getContext(), networkDeviceSignalResource3), f49, f44, -30.0f);
            }
            i23 = i12;
            int i65 = i23 / 2;
            i22 = i16;
            int i66 = i22 / 2;
            int i67 = i65 - i66;
            int i68 = i17;
            int i69 = i20;
            int i70 = (i60 - i68) - i69;
            int i71 = i65 + i66;
            int i72 = i60 - i69;
            layerDrawable8.setBounds(i67, i70, i71, i72);
            layerDrawable8.draw(canvas2);
            float f50 = (float) i23;
            float f51 = (float) i69;
            float f52 = f50 / 2.0f;
            float f53 = f50;
            int i73 = i72;
            int i74 = i71;
            int i75 = i70;
            num = null;
            float f54 = f51;
            e(canvas, deviceInfoItem2.getDisplayNickname(), f52, f38 - f51, 50.0f);
            if (!deviceInfoItem2.isGroupOffline()) {
                f10 = f52;
                deviceTopologyView2 = this;
                deviceTopologyView2.i(canvas2, deviceInfoItem2.getClientNum(), (((float) (i22 - i63)) / 2.0f) + f10, f48 - f54);
            } else {
                deviceTopologyView2 = this;
                f10 = f52;
            }
            float f55 = ((float) (i23 + i22)) / 2.0f;
            float f56 = (f38 - (((float) i68) / 2.0f)) - f54;
            float f57 = (float) i22;
            deviceTopologyView = deviceTopologyView2;
            i24 = i69;
            c(canvas, deviceInfoItem3, f55, f56, (f53 - f57) - f42, f56);
            a(new Triple(2, null, null), i67, i74, i75, (int) f10, i73, 50, deviceTopologyView.o(deviceInfoItem2));
            float f58 = (((f55 + f53) - f57) - f42) / 2.0f;
            deviceInfoItem4 = deviceInfoItem3;
            int networkDeviceSignalResource4 = deviceInfoItem4 == null ? -1 : deviceInfoItem3.getNetworkDeviceSignalResource();
            if (!(deviceInfoItem4 == null || deviceInfoItem3.isGroupOffline() || networkDeviceSignalResource4 == -1)) {
                d(canvas, ik.b.e(getContext(), networkDeviceSignalResource4), f58, f56, -30.0f);
            }
        }
        LayerDrawable p12 = deviceTopologyView.p(deviceInfoItem4);
        int i76 = i21;
        int i77 = (i23 - i22) - i76;
        int i78 = i13;
        Integer num4 = num;
        int i79 = (i78 - i17) - i24;
        int i80 = i23 - i76;
        int i81 = i78 - i24;
        p12.setBounds(i77, i79, i80, i81);
        Canvas canvas4 = canvas;
        p12.draw(canvas4);
        float f59 = (float) i23;
        float f60 = (float) i76;
        float f61 = (f59 - (((float) i22) / 2.0f)) - f60;
        float f62 = (float) i78;
        float f63 = (float) i24;
        e(canvas, deviceInfoItem3.getDisplayNickname(), f61, f62 - f63, 50.0f);
        if (!deviceInfoItem3.isGroupOffline()) {
            deviceTopologyView.i(canvas4, deviceInfoItem3.getClientNum(), (f59 - (((float) i18) / 2.0f)) - f60, (f62 - (((float) i19) / 2.0f)) - f63);
        }
        a(new Triple(num3, num4, num4), i77, i80, i79, (int) f61, i81, 50, deviceTopologyView.o(deviceInfoItem4));
    }

    private void l(Canvas canvas, DeviceInfoItem deviceInfoItem, Drawable drawable, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        Canvas canvas2 = canvas;
        DeviceInfoItem deviceInfoItem2 = deviceInfoItem;
        Drawable drawable2 = drawable;
        int i19 = i10;
        int i20 = i11;
        int i21 = i17;
        int i22 = i18;
        drawable2.setBounds(i22, (i20 - i16) / 2, i21 + i22, (i20 + i16) / 2);
        drawable2.draw(canvas2);
        LayerDrawable p10 = p(deviceInfoItem2);
        int i23 = i19 / 2;
        int i24 = i12 / 2;
        int i25 = i23 - i24;
        int i26 = (i20 - i13) / 2;
        int i27 = i23 + i24;
        int i28 = i20 + i13;
        p10.setBounds(i25, i26, i27, i28 / 2);
        float f10 = ((float) i19) / 2.0f;
        float f11 = ((float) i20) / 2.0f;
        this.f73501w.b(f10, f11);
        this.f73501w.a(canvas2);
        p10.draw(canvas2);
        float f12 = ((float) i28) / 2.0f;
        i(canvas2, deviceInfoItem.getClientNum(), (((float) (i19 + i12)) / 2.0f) - (((float) i14) / 2.0f), f12 - (((float) i15) / 2.0f));
        float f13 = f12;
        float f14 = f11;
        e(canvas, deviceInfoItem.getDisplayNickname(), f10, f13, 50.0f);
        c(canvas, deviceInfoItem, ((float) i21) + ((float) i22), f14, ((float) (i19 - i12)) / 2.0f, f14);
        a(new Triple(0, 0, 0), i25, i27, i26, (int) f10, (int) f13, 50, o(deviceInfoItem2));
    }

    private void m(Canvas canvas, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        float f10;
        float f11;
        int i18;
        int i19;
        Canvas canvas2 = canvas;
        int i20 = i10;
        int i21 = i11;
        int i22 = i12;
        int i23 = i16;
        int i24 = i17;
        DeviceInfoItem deviceInfoItem = (DeviceInfoItem) (this.P.get(0).isGatewayDevice() ? this.P.get(1) : this.P.get(0));
        LayerDrawable p10 = p(deviceInfoItem);
        int i25 = (i20 - i22) - i24;
        int i26 = (i21 - i13) / 2;
        int i27 = i20 - i24;
        int i28 = i21 + i13;
        p10.setBounds(i25, i26, i27, i28 / 2);
        p10.draw(canvas2);
        float f12 = (float) i22;
        float f13 = (float) i24;
        float f14 = ((((((float) (i20 * 3)) / 2.0f) + (((float) i23) / 2.0f)) - f12) - f13) / 2.0f;
        int networkDeviceSignalResource = deviceInfoItem.getNetworkDeviceSignalResource();
        if (deviceInfoItem.isGroupOffline() || networkDeviceSignalResource == -1) {
            f11 = f13;
            f10 = f12;
            i19 = i28;
            i18 = i27;
        } else {
            f11 = f13;
            f10 = f12;
            i19 = i28;
            i18 = i27;
            d(canvas, ik.b.e(getContext(), networkDeviceSignalResource), f14, ((float) i21) / 2.0f, -30.0f);
        }
        if (!deviceInfoItem.isGroupOffline()) {
            i(canvas2, deviceInfoItem.getClientNum(), (((float) i20) - (((float) i14) / 2.0f)) - f11, (((float) i19) / 2.0f) - (((float) i15) / 2.0f));
        }
        float f15 = (float) i20;
        float f16 = (f15 - (f10 / 2.0f)) - f11;
        float f17 = ((float) i19) / 2.0f;
        e(canvas, deviceInfoItem.getDisplayNickname(), f16, f17, 50.0f);
        float f18 = ((float) i21) / 2.0f;
        c(canvas, deviceInfoItem, ((float) (i20 + i23)) / 2.0f, f18, (f15 - f10) - f11, f18);
        a(new Triple(1, 0, 0), i25, i18, i26, (int) f16, (int) f17, 50, o(deviceInfoItem));
    }

    private String n(DeviceInfoItem deviceInfoItem) {
        String str;
        String str2 = null;
        if (deviceInfoItem.isInetAvailable()) {
            if (deviceInfoItem.isGatewayDevice() && this.f73478b1) {
                str2 = getContext().getString(R.string.device_resource_unstable);
            }
            str = getContext().getString(R.string.device_topology_work_well);
        } else {
            if (deviceInfoItem.isGatewayDevice()) {
                str2 = getContext().getString(R.string.dashboard_unable_connect_deco_title);
            } else if (deviceInfoItem.isGroupOffline()) {
                str2 = deviceInfoItem.isDeviceDisconnected() ? getContext().getString(R.string.dashboard_unable_connect_deco_title) : getContext().getString(R.string.deco_device_status_no_internet);
            }
            str = getContext().getString(R.string.dashboard_unable_connect_deco_title);
        }
        if (!this.f73500v1) {
            if (deviceInfoItem.isGatewayDevice()) {
                str2 = getContext().getString(R.string.dashboard_unable_connect_deco_title);
            }
            str = getContext().getString(R.string.dashboard_unable_connect_deco_title);
        }
        if (EnumDeviceInternetErrorType.isNetworkStatusWeak(deviceInfoItem.getInternetErrorType()) || EnumDeviceInternetErrorType.LOOP.equals(deviceInfoItem.getInternetErrorType())) {
            str2 = getContext().getString(R.string.device_resource_unstable);
        }
        if (this.W) {
            str2 = getContext().getString(R.string.eco_mode_wifi_schedule);
        }
        return str2 == null ? str == null ? getContext().getString(R.string.device_topology_work_well) : str : str2;
    }

    private String o(DeviceInfoItem deviceInfoItem) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(deviceInfoItem.getDisplayNickname());
        if (deviceInfoItem.isGatewayDevice()) {
            sb2.append(", ");
            sb2.append(getContext().getString(R.string.device_topology_main_device));
        }
        sb2.append(", ");
        sb2.append(n(deviceInfoItem));
        String p10 = this.f73505y1.p(deviceInfoItem, this.P, this.V1);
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

    /* JADX WARNING: Removed duplicated region for block: B:54:0x00e2  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00e5  */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0104  */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x010c  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x0114  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.graphics.drawable.LayerDrawable p(com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r7) {
        /*
            r6 = this;
            boolean r0 = r7.isInetAvailable()
            r1 = 0
            if (r0 == 0) goto L_0x001c
            boolean r0 = r7.isGatewayDevice()
            if (r0 == 0) goto L_0x0019
            android.graphics.drawable.Drawable r0 = r6.B
            r6.t()
            boolean r2 = r6.f73478b1
            if (r2 == 0) goto L_0x0048
            android.graphics.drawable.Drawable r1 = r6.J
            goto L_0x0048
        L_0x0019:
            android.graphics.drawable.Drawable r0 = r6.C
            goto L_0x0048
        L_0x001c:
            boolean r0 = r7.isGatewayDevice()
            if (r0 == 0) goto L_0x002d
            android.graphics.drawable.Drawable r0 = r6.I
            android.graphics.drawable.Drawable r2 = r6.D
            r6.u()
            r5 = r2
            r2 = r0
            r0 = r5
            goto L_0x0030
        L_0x002d:
            android.graphics.drawable.Drawable r0 = r6.E
            r2 = r1
        L_0x0030:
            boolean r3 = r7.isGatewayDevice()
            if (r3 != 0) goto L_0x003f
            boolean r3 = r7.isGroupOffline()
            if (r3 == 0) goto L_0x003d
            goto L_0x003f
        L_0x003d:
            r1 = r2
            goto L_0x0048
        L_0x003f:
            boolean r2 = r7.isDeviceDisconnected()
            if (r2 == 0) goto L_0x0046
            goto L_0x0048
        L_0x0046:
            android.graphics.drawable.Drawable r1 = r6.I
        L_0x0048:
            boolean r2 = r6.f73500v1
            if (r2 != 0) goto L_0x005c
            boolean r0 = r7.isGatewayDevice()
            if (r0 == 0) goto L_0x005a
            android.graphics.drawable.Drawable r1 = r6.H
            android.graphics.drawable.Drawable r0 = r6.D
            r6.u()
            goto L_0x005c
        L_0x005a:
            android.graphics.drawable.Drawable r0 = r6.E
        L_0x005c:
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r2 = r7.getInternetErrorType()
            boolean r2 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.isNetworkStatusWeak(r2)
            if (r2 != 0) goto L_0x0072
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r2 = com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType.LOOP
            com.tplink.libtpnetwork.mesh.repository.bo.EnumDeviceInternetErrorType r3 = r7.getInternetErrorType()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0074
        L_0x0072:
            android.graphics.drawable.Drawable r1 = r6.J
        L_0x0074:
            boolean r2 = r6.W
            if (r2 == 0) goto L_0x007a
            android.graphics.drawable.Drawable r1 = r6.K
        L_0x007a:
            android.content.Context r2 = r6.getContext()
            android.graphics.drawable.Drawable r2 = com.tplink.tpm5.component.network.device.view.x4.a(r2, r7)
            java.util.List<android.graphics.drawable.Drawable> r3 = r6.Q
            r3.clear()
            java.util.List<android.graphics.drawable.Drawable> r3 = r6.Q
            r3.add(r0)
            java.util.List<android.graphics.drawable.Drawable> r0 = r6.Q
            r0.add(r2)
            boolean r0 = r6.r(r7)
            r2 = -1
            if (r0 == 0) goto L_0x00aa
            java.util.List<android.graphics.drawable.Drawable> r0 = r6.Q
            android.graphics.drawable.Drawable r1 = r6.L
        L_0x009c:
            r0.add(r1)
            java.util.List<android.graphics.drawable.Drawable> r0 = r6.Q
            int r0 = r0.size()
            int r0 = r0 + -1
            r1 = r0
            r0 = r2
            goto L_0x00cc
        L_0x00aa:
            boolean r0 = r7.isBackupDevice()
            if (r0 == 0) goto L_0x00b9
            boolean r0 = r6.f73486i1
            if (r0 == 0) goto L_0x00b9
            java.util.List<android.graphics.drawable.Drawable> r0 = r6.Q
            android.graphics.drawable.Drawable r1 = r6.M
            goto L_0x009c
        L_0x00b9:
            if (r1 == 0) goto L_0x00ca
            java.util.List<android.graphics.drawable.Drawable> r0 = r6.Q
            r0.add(r1)
            java.util.List<android.graphics.drawable.Drawable> r0 = r6.Q
            int r0 = r0.size()
            int r0 = r0 + -1
            r1 = r2
            goto L_0x00cc
        L_0x00ca:
            r0 = r2
            r1 = r0
        L_0x00cc:
            boolean r3 = r6.S
            if (r3 == 0) goto L_0x00f2
            boolean r3 = r7.isGroupOffline()
            if (r3 != 0) goto L_0x00f2
            java.util.List<android.graphics.drawable.Drawable> r2 = r6.Q
            int r7 = r7.getClientNum()
            if (r7 <= 0) goto L_0x00e5
            boolean r7 = r6.f73500v1
            if (r7 == 0) goto L_0x00e5
            android.graphics.drawable.Drawable r7 = r6.f73504y
            goto L_0x00e7
        L_0x00e5:
            android.graphics.drawable.Drawable r7 = r6.f73506z
        L_0x00e7:
            r2.add(r7)
            java.util.List<android.graphics.drawable.Drawable> r7 = r6.Q
            int r7 = r7.size()
            int r2 = r7 + -1
        L_0x00f2:
            android.graphics.drawable.LayerDrawable r7 = new android.graphics.drawable.LayerDrawable
            java.util.List<android.graphics.drawable.Drawable> r3 = r6.Q
            r4 = 0
            android.graphics.drawable.Drawable[] r4 = new android.graphics.drawable.Drawable[r4]
            java.lang.Object[] r3 = r3.toArray(r4)
            android.graphics.drawable.Drawable[] r3 = (android.graphics.drawable.Drawable[]) r3
            r7.<init>(r3)
            if (r1 < 0) goto L_0x010a
            r3 = 8388659(0x800033, float:1.1755015E-38)
            r7.setLayerGravity(r1, r3)
        L_0x010a:
            if (r2 < 0) goto L_0x0112
            r1 = 8388693(0x800055, float:1.1755063E-38)
            r7.setLayerGravity(r2, r1)
        L_0x0112:
            if (r0 < 0) goto L_0x011a
            r1 = 8388661(0x800035, float:1.1755018E-38)
            r7.setLayerGravity(r0, r1)
        L_0x011a:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.view.DeviceTopologyView.p(com.tplink.tpm5.component.network.device.bean.DeviceInfoItem):android.graphics.drawable.LayerDrawable");
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0076  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0079  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0098  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00a0  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00a8  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.graphics.drawable.LayerDrawable q(com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r3, int r4, boolean r5, boolean r6, boolean r7) {
        /*
            r2 = this;
            r0 = 0
            if (r5 == 0) goto L_0x0010
            android.graphics.drawable.Drawable r5 = r2.F
            boolean r6 = r3.isDeviceDisconnected()
            if (r6 == 0) goto L_0x000c
            goto L_0x0016
        L_0x000c:
            android.graphics.drawable.Drawable r6 = r2.I
            r0 = r6
            goto L_0x0016
        L_0x0010:
            android.graphics.drawable.Drawable r5 = r2.G
            if (r6 == 0) goto L_0x0016
            android.graphics.drawable.Drawable r0 = r2.J
        L_0x0016:
            android.content.Context r6 = r2.getContext()
            android.graphics.drawable.Drawable r6 = com.tplink.tpm5.component.network.device.view.x4.a(r6, r3)
            java.util.List<android.graphics.drawable.Drawable> r1 = r2.Q
            r1.clear()
            java.util.List<android.graphics.drawable.Drawable> r1 = r2.Q
            r1.add(r5)
            java.util.List<android.graphics.drawable.Drawable> r5 = r2.Q
            r5.add(r6)
            boolean r5 = r2.r(r3)
            r6 = -1
            if (r5 == 0) goto L_0x0046
            java.util.List<android.graphics.drawable.Drawable> r3 = r2.Q
            android.graphics.drawable.Drawable r5 = r2.L
        L_0x0038:
            r3.add(r5)
            java.util.List<android.graphics.drawable.Drawable> r3 = r2.Q
            int r3 = r3.size()
            int r3 = r3 + -1
            r5 = r3
            r3 = r6
            goto L_0x0068
        L_0x0046:
            boolean r3 = r3.isBackupDevice()
            if (r3 == 0) goto L_0x0055
            boolean r3 = r2.f73486i1
            if (r3 == 0) goto L_0x0055
            java.util.List<android.graphics.drawable.Drawable> r3 = r2.Q
            android.graphics.drawable.Drawable r5 = r2.M
            goto L_0x0038
        L_0x0055:
            if (r0 == 0) goto L_0x0066
            java.util.List<android.graphics.drawable.Drawable> r3 = r2.Q
            r3.add(r0)
            java.util.List<android.graphics.drawable.Drawable> r3 = r2.Q
            int r3 = r3.size()
            int r3 = r3 + -1
            r5 = r6
            goto L_0x0068
        L_0x0066:
            r3 = r6
            r5 = r3
        L_0x0068:
            boolean r0 = r2.S
            if (r0 == 0) goto L_0x0086
            if (r7 == 0) goto L_0x0086
            java.util.List<android.graphics.drawable.Drawable> r6 = r2.Q
            if (r4 <= 0) goto L_0x0079
            boolean r4 = r2.f73500v1
            if (r4 == 0) goto L_0x0079
            android.graphics.drawable.Drawable r4 = r2.f73504y
            goto L_0x007b
        L_0x0079:
            android.graphics.drawable.Drawable r4 = r2.f73506z
        L_0x007b:
            r6.add(r4)
            java.util.List<android.graphics.drawable.Drawable> r4 = r2.Q
            int r4 = r4.size()
            int r6 = r4 + -1
        L_0x0086:
            android.graphics.drawable.LayerDrawable r4 = new android.graphics.drawable.LayerDrawable
            java.util.List<android.graphics.drawable.Drawable> r7 = r2.Q
            r0 = 0
            android.graphics.drawable.Drawable[] r0 = new android.graphics.drawable.Drawable[r0]
            java.lang.Object[] r7 = r7.toArray(r0)
            android.graphics.drawable.Drawable[] r7 = (android.graphics.drawable.Drawable[]) r7
            r4.<init>(r7)
            if (r5 < 0) goto L_0x009e
            r7 = 8388659(0x800033, float:1.1755015E-38)
            r4.setLayerGravity(r5, r7)
        L_0x009e:
            if (r6 < 0) goto L_0x00a6
            r5 = 8388693(0x800055, float:1.1755063E-38)
            r4.setLayerGravity(r6, r5)
        L_0x00a6:
            if (r3 < 0) goto L_0x00ae
            r5 = 8388661(0x800035, float:1.1755018E-38)
            r4.setLayerGravity(r3, r5)
        L_0x00ae:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.view.DeviceTopologyView.q(com.tplink.tpm5.component.network.device.bean.DeviceInfoItem, int, boolean, boolean, boolean):android.graphics.drawable.LayerDrawable");
    }

    private boolean r(DeviceInfoItem deviceInfoItem) {
        if ((!deviceInfoItem.isBackupDevice() || this.f73486i1) && !deviceInfoItem.isInetBackupOnline()) {
            return !deviceInfoItem.isGatewayDevice() && deviceInfoItem.isInetReBackupOnline();
        }
        return true;
    }

    private void s() {
        DeviceInfoItem deviceInfoItem;
        Iterator<DeviceInfoItem> it2 = this.P.iterator();
        while (true) {
            if (!it2.hasNext()) {
                deviceInfoItem = null;
                break;
            }
            deviceInfoItem = it2.next();
            if (deviceInfoItem.isGatewayDevice()) {
                break;
            }
        }
        this.A = deviceInfoItem != null && deviceInfoItem.isSimCardWorkingMode() ? getSimCardDrawable() : ik.b.e(getContext(), R.mipmap.ic_network);
    }

    private int v(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x0155  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0158  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0170  */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x0187  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void y(android.graphics.Canvas r26, int r27, int r28) {
        /*
            r25 = this;
            r15 = r25
            java.util.List<com.tplink.tpm5.component.network.device.bean.DeviceInfoItem> r0 = r15.P
            if (r0 == 0) goto L_0x01bf
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x01bf
            android.content.Context r0 = r25.getContext()
            r1 = 1101004800(0x41a00000, float:20.0)
            int r18 = com.tplink.libtputility.platform.a.b(r0, r1)
            android.graphics.drawable.Drawable r0 = r15.f73506z
            int r13 = r0.getIntrinsicWidth()
            android.graphics.drawable.Drawable r0 = r15.f73506z
            int r14 = r0.getIntrinsicHeight()
            android.graphics.drawable.Drawable r0 = r15.A
            int r12 = r0.getIntrinsicWidth()
            android.graphics.drawable.Drawable r0 = r15.A
            int r11 = r0.getIntrinsicHeight()
            android.graphics.drawable.Drawable r0 = r15.B
            int r16 = r0.getIntrinsicWidth()
            android.graphics.drawable.Drawable r0 = r15.B
            int r8 = r0.getIntrinsicHeight()
            android.graphics.drawable.Drawable r0 = r15.C
            int r17 = r0.getIntrinsicWidth()
            android.graphics.drawable.Drawable r0 = r15.C
            int r19 = r0.getIntrinsicHeight()
            java.util.List<com.tplink.tpm5.component.network.device.bean.DeviceInfoItem> r0 = r15.P
            int r0 = r0.size()
            r1 = 1
            if (r0 != r1) goto L_0x0065
            android.graphics.drawable.Drawable r2 = r15.A
            r0 = r25
            r1 = r26
            r3 = r27
            r4 = r28
            r5 = r16
            r6 = r8
            r7 = r12
            r8 = r11
            r9 = r13
            r10 = r14
            r0.j(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            goto L_0x01bf
        L_0x0065:
            java.util.List<com.tplink.tpm5.component.network.device.bean.DeviceInfoItem> r0 = r15.P
            int r0 = r0.size()
            r2 = 2
            r3 = 0
            if (r0 != r2) goto L_0x00b6
            java.util.List<com.tplink.tpm5.component.network.device.bean.DeviceInfoItem> r0 = r15.P
            java.lang.Object r0 = r0.get(r3)
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r0 = (com.tplink.tpm5.component.network.device.bean.DeviceInfoItem) r0
            boolean r0 = r0.isGatewayDevice()
            if (r0 == 0) goto L_0x0084
            java.util.List<com.tplink.tpm5.component.network.device.bean.DeviceInfoItem> r0 = r15.P
            java.lang.Object r0 = r0.get(r3)
            goto L_0x008a
        L_0x0084:
            java.util.List<com.tplink.tpm5.component.network.device.bean.DeviceInfoItem> r0 = r15.P
            java.lang.Object r0 = r0.get(r1)
        L_0x008a:
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r0 = (com.tplink.tpm5.component.network.device.bean.DeviceInfoItem) r0
            r2 = r0
            android.graphics.drawable.Drawable r3 = r15.A
            r0 = r25
            r1 = r26
            r4 = r28
            r5 = r27
            r6 = r16
            r7 = r8
            r8 = r13
            r9 = r14
            r10 = r11
            r11 = r12
            r12 = r18
            r0.l(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r2 = r28
            r3 = r27
            r4 = r17
            r5 = r19
            r6 = r13
            r7 = r14
            r8 = r16
            r9 = r18
            r0.m(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            goto L_0x01bf
        L_0x00b6:
            java.util.List<com.tplink.tpm5.component.network.device.bean.DeviceInfoItem> r0 = r15.P
            int r0 = r0.size()
            r4 = 3
            if (r0 != r4) goto L_0x01a7
            java.util.List<com.tplink.tpm5.component.network.device.bean.DeviceInfoItem> r0 = r15.P
            java.lang.Object r0 = r0.get(r3)
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r0 = (com.tplink.tpm5.component.network.device.bean.DeviceInfoItem) r0
            boolean r0 = r0.isGatewayDevice()
            if (r0 == 0) goto L_0x00ec
            java.util.List<com.tplink.tpm5.component.network.device.bean.DeviceInfoItem> r0 = r15.P
            java.lang.Object r0 = r0.get(r3)
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r0 = (com.tplink.tpm5.component.network.device.bean.DeviceInfoItem) r0
            java.util.List<com.tplink.tpm5.component.network.device.bean.DeviceInfoItem> r4 = r15.P
            java.lang.Object r4 = r4.get(r1)
        L_0x00db:
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r4 = (com.tplink.tpm5.component.network.device.bean.DeviceInfoItem) r4
            java.util.List<com.tplink.tpm5.component.network.device.bean.DeviceInfoItem> r5 = r15.P
            java.lang.Object r5 = r5.get(r2)
        L_0x00e3:
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r5 = (com.tplink.tpm5.component.network.device.bean.DeviceInfoItem) r5
            r20 = r0
            r22 = r4
            r21 = r5
            goto L_0x0120
        L_0x00ec:
            java.util.List<com.tplink.tpm5.component.network.device.bean.DeviceInfoItem> r0 = r15.P
            java.lang.Object r0 = r0.get(r1)
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r0 = (com.tplink.tpm5.component.network.device.bean.DeviceInfoItem) r0
            boolean r0 = r0.isGatewayDevice()
            if (r0 == 0) goto L_0x0109
            java.util.List<com.tplink.tpm5.component.network.device.bean.DeviceInfoItem> r0 = r15.P
            java.lang.Object r0 = r0.get(r1)
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r0 = (com.tplink.tpm5.component.network.device.bean.DeviceInfoItem) r0
            java.util.List<com.tplink.tpm5.component.network.device.bean.DeviceInfoItem> r4 = r15.P
            java.lang.Object r4 = r4.get(r3)
            goto L_0x00db
        L_0x0109:
            java.util.List<com.tplink.tpm5.component.network.device.bean.DeviceInfoItem> r0 = r15.P
            java.lang.Object r0 = r0.get(r2)
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r0 = (com.tplink.tpm5.component.network.device.bean.DeviceInfoItem) r0
            java.util.List<com.tplink.tpm5.component.network.device.bean.DeviceInfoItem> r4 = r15.P
            java.lang.Object r4 = r4.get(r3)
            com.tplink.tpm5.component.network.device.bean.DeviceInfoItem r4 = (com.tplink.tpm5.component.network.device.bean.DeviceInfoItem) r4
            java.util.List<com.tplink.tpm5.component.network.device.bean.DeviceInfoItem> r5 = r15.P
            java.lang.Object r5 = r5.get(r1)
            goto L_0x00e3
        L_0x0120:
            java.lang.String r0 = r20.getDeviceId()
            java.lang.String r4 = r22.getParentDeviceId()
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L_0x0134
            java.lang.String r0 = r22.getParentDeviceId()
            if (r0 != 0) goto L_0x0148
        L_0x0134:
            java.lang.String r0 = r20.getDeviceId()
            java.lang.String r4 = r21.getParentDeviceId()
            boolean r0 = r0.equals(r4)
            if (r0 != 0) goto L_0x0158
            java.lang.String r0 = r21.getParentDeviceId()
            if (r0 == 0) goto L_0x0158
        L_0x0148:
            boolean r0 = r22.isGroupOffline()
            if (r0 != 0) goto L_0x0158
            boolean r0 = r21.isGroupOffline()
            if (r0 == 0) goto L_0x0155
            goto L_0x0158
        L_0x0155:
            r23 = r3
            goto L_0x015a
        L_0x0158:
            r23 = r1
        L_0x015a:
            int r6 = r27 + -120
            int r0 = r8 - r19
            int r24 = r0 / 2
            java.lang.String r0 = r20.getDeviceId()
            java.lang.String r1 = r22.getParentDeviceId()
            boolean r0 = r0.equals(r1)
            android.graphics.drawable.Drawable r2 = r15.A
            if (r0 == 0) goto L_0x0187
            r0 = r25
            r1 = r26
            r3 = r12
            r4 = r11
            r5 = r28
            r7 = r16
            r9 = r17
            r10 = r19
            r11 = r13
            r12 = r14
            r13 = r20
            r14 = r22
            r15 = r21
            goto L_0x019d
        L_0x0187:
            r0 = r25
            r1 = r26
            r3 = r12
            r4 = r11
            r5 = r28
            r7 = r16
            r9 = r17
            r10 = r19
            r11 = r13
            r12 = r14
            r13 = r20
            r14 = r21
            r15 = r22
        L_0x019d:
            r16 = r23
            r17 = r24
            r0.k(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            r15 = r25
            goto L_0x01bf
        L_0x01a7:
            android.graphics.drawable.Drawable r2 = r15.A
            r0 = r25
            r1 = r26
            r3 = r28
            r4 = r27
            r5 = r16
            r6 = r8
            r7 = r17
            r8 = r19
            r9 = r13
            r10 = r14
            r13 = r18
            r0.h(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
        L_0x01bf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.tpm5.component.network.device.view.DeviceTopologyView.y(android.graphics.Canvas, int, int):void");
    }

    private boolean z() {
        List<DeviceInfoItem> list = this.P;
        if (list != null && !list.isEmpty()) {
            for (DeviceInfoItem next : this.P) {
                if (next.isGatewayDevice()) {
                    return next.isHotspotBackup();
                }
            }
        }
        return false;
    }

    public void A(boolean z10) {
        this.f73500v1 = z10;
        if (this.P != null) {
            s();
            invalidate();
        }
    }

    public void b() {
        this.f73504y = ik.b.e(getContext(), R.drawable.shape_rect_highlight_stroke_bg);
        s();
        this.B = ik.b.e(getContext(), R.mipmap.ic_deco_main_bg);
        this.C = ik.b.e(getContext(), R.mipmap.ic_deco_secondary_bg);
        this.G = ik.b.e(getContext(), R.drawable.shape_circle_highlight_40_stroke_bg);
    }

    /* access modifiers changed from: protected */
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        c cVar;
        if (!g.q(getContext()) || (cVar = this.f73503x1) == null || !cVar.R(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        return true;
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        c cVar;
        if (!g.q(getContext()) || (cVar = this.f73503x1) == null || !cVar.S(keyEvent)) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.f73490m) {
            this.f73488k = getHeight();
            this.f73489l = getWidth();
        }
        this.f73505y1.v();
        y(canvas, this.f73488k, this.f73489l);
        this.f73505y1.r();
        this.f73501w.c();
        float f10 = this.f73502x + 0.01f;
        this.f73502x = f10;
        if (f10 > 1.05f) {
            this.f73502x = 0.0f;
        }
        postInvalidate();
    }

    /* access modifiers changed from: protected */
    public void onFocusChanged(boolean z10, int i10, @Nullable Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (g.q(getContext())) {
            this.f73503x1.i0(z10, i10, rect);
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        i C0;
        if (motionEvent.getAction() == 1 && (C0 = this.f73503x1.C0(motionEvent.getX(), motionEvent.getY())) != null) {
            this.f73503x1.H0(this, C0, 1);
            this.f73503x1.c0(C0.g());
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setDeviceOnlineColor(int i10) {
        this.f73477b = i10;
    }

    public void setLineOnlineColorBg(int i10) {
        this.f73485i = i10;
    }

    public void setNetworkOnlineColor(int i10) {
        this.f73476a = i10;
    }

    public void setNumNoZeroColor(int i10) {
        this.f73481e = i10;
    }

    public void setOnlineColorAlpha(int i10) {
        this.f73484h = i10;
    }

    public void setRippleColor(int i10) {
        this.f73501w.d(i10);
    }

    public void setViewParams(int i10, int i11) {
        this.f73488k = i11;
        this.f73489l = i10;
        this.f73490m = true;
    }

    public void t() {
        this.f73501w.e();
    }

    public void u() {
        this.f73501w.f();
    }

    public void w(boolean z10) {
        this.f73478b1 = z10;
        if (this.P != null) {
            s();
            invalidate();
        }
    }

    public void x(List<DeviceInfoItem> list, boolean z10, boolean z11, Map<String, Boolean> map) {
        this.W = z11;
        if (map != null) {
            this.V1.clear();
            this.V1.putAll(map);
        }
        if (list != null) {
            this.P = list;
            this.S = z10;
            s();
            invalidate();
        }
        this.f73486i1 = z();
    }
}
