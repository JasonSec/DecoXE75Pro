package com.tplink.design.picker.internal;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import pb.b;

public class TPLoopView extends View {
    private static final int L = ((int) (Resources.getSystem().getDisplayMetrics().density * 15.0f));
    private static final float M = 2.0f;
    private static final int P = 9;
    String[] A;
    int B;
    int C;
    int D;
    int E;
    private int F = 0;
    private float G;
    long H = 0;
    private final Rect I = new Rect();
    private int J;
    private int K;

    /* renamed from: a  reason: collision with root package name */
    private float f46545a = 1.05f;

    /* renamed from: b  reason: collision with root package name */
    private Context f46546b;

    /* renamed from: c  reason: collision with root package name */
    Handler f46547c;

    /* renamed from: d  reason: collision with root package name */
    private GestureDetector f46548d;

    /* renamed from: e  reason: collision with root package name */
    e f46549e;

    /* renamed from: f  reason: collision with root package name */
    ScheduledExecutorService f46550f = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: g  reason: collision with root package name */
    private ScheduledFuture<?> f46551g;

    /* renamed from: h  reason: collision with root package name */
    private Paint f46552h;

    /* renamed from: i  reason: collision with root package name */
    private Paint f46553i;

    /* renamed from: j  reason: collision with root package name */
    private Paint f46554j;

    /* renamed from: k  reason: collision with root package name */
    List<String> f46555k;

    /* renamed from: l  reason: collision with root package name */
    int f46556l;

    /* renamed from: m  reason: collision with root package name */
    int f46557m;

    /* renamed from: n  reason: collision with root package name */
    int f46558n;

    /* renamed from: o  reason: collision with root package name */
    int f46559o;

    /* renamed from: p  reason: collision with root package name */
    int f46560p;

    /* renamed from: q  reason: collision with root package name */
    float f46561q;

    /* renamed from: r  reason: collision with root package name */
    boolean f46562r;

    /* renamed from: s  reason: collision with root package name */
    int f46563s;

    /* renamed from: t  reason: collision with root package name */
    int f46564t;

    /* renamed from: u  reason: collision with root package name */
    int f46565u;

    /* renamed from: v  reason: collision with root package name */
    int f46566v;

    /* renamed from: w  reason: collision with root package name */
    private int f46567w;

    /* renamed from: x  reason: collision with root package name */
    int f46568x;

    /* renamed from: y  reason: collision with root package name */
    int f46569y;

    /* renamed from: z  reason: collision with root package name */
    int f46570z;

    public enum ACTION {
        CLICK,
        FLING,
        DAGGLE
    }

    public TPLoopView(Context context) {
        super(context);
        c(context, (AttributeSet) null);
    }

    public TPLoopView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c(context, attributeSet);
    }

    public TPLoopView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        c(context, attributeSet);
    }

    private int b(String str, Paint paint, Rect rect) {
        paint.getTextBounds(str, 0, str.length(), rect);
        int i10 = this.C;
        int i11 = this.J;
        return (((i10 - i11) - ((int) (((float) rect.width()) * this.f46545a))) / 2) + i11;
    }

    private void c(Context context, AttributeSet attributeSet) {
        this.f46546b = context;
        this.f46547c = new c(this);
        GestureDetector gestureDetector = new GestureDetector(context, new b(this));
        this.f46548d = gestureDetector;
        gestureDetector.setIsLongpressEnabled(false);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b.q.TPLoopView);
        this.f46556l = obtainStyledAttributes.getDimensionPixelOffset(b.q.TPLoopView_tp_lv_textSize, L);
        this.f46561q = obtainStyledAttributes.getFloat(b.q.TPLoopView_tp_lv_lineSpace, 2.0f);
        this.f46559o = obtainStyledAttributes.getInteger(b.q.TPLoopView_tp_lv_centerTextColor, -13553359);
        this.f46558n = obtainStyledAttributes.getInteger(b.q.TPLoopView_tp_lv_outerTextColor, -5263441);
        this.f46560p = obtainStyledAttributes.getInteger(b.q.TPLoopView_tp_lv_dividerTextColor, -3815995);
        int integer = obtainStyledAttributes.getInteger(b.q.TPLoopView_tp_lv_itemsVisibleCount, 9);
        this.f46570z = integer;
        if (integer % 2 == 0) {
            this.f46570z = 9;
        }
        this.f46562r = obtainStyledAttributes.getBoolean(b.q.TPLoopView_tp_lv_isLoop, true);
        obtainStyledAttributes.recycle();
        this.A = new String[this.f46570z];
        this.f46565u = 0;
        this.f46566v = -1;
        d();
    }

    private void d() {
        Paint paint = new Paint();
        this.f46552h = paint;
        paint.setColor(this.f46558n);
        this.f46552h.setAntiAlias(true);
        this.f46552h.setTypeface(Typeface.MONOSPACE);
        this.f46552h.setTextSize((float) this.f46556l);
        Paint paint2 = new Paint();
        this.f46553i = paint2;
        paint2.setColor(this.f46559o);
        this.f46553i.setAntiAlias(true);
        this.f46553i.setTextScaleX(this.f46545a);
        this.f46553i.setTypeface(Typeface.MONOSPACE);
        this.f46553i.setTextSize((float) this.f46556l);
        Paint paint3 = new Paint();
        this.f46554j = paint3;
        paint3.setColor(this.f46560p);
        this.f46554j.setAntiAlias(true);
    }

    private void f() {
        if (this.f46555k != null) {
            this.C = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            this.B = measuredHeight;
            if (this.C != 0 && measuredHeight != 0) {
                this.J = getPaddingLeft();
                int paddingRight = getPaddingRight();
                this.K = paddingRight;
                this.C -= paddingRight;
                this.f46553i.getTextBounds("星期", 0, 2, this.I);
                this.I.height();
                int i10 = this.B;
                int i11 = (int) ((((double) i10) * 3.141592653589793d) / 2.0d);
                this.D = i11;
                float f10 = this.f46561q;
                int i12 = (int) (((float) i11) / (((float) (this.f46570z - 1)) * f10));
                this.f46557m = i12;
                this.E = i10 / 2;
                this.f46563s = (int) ((((float) i10) - (((float) i12) * f10)) / 2.0f);
                this.f46564t = (int) ((((float) i10) + (f10 * ((float) i12))) / 2.0f);
                if (this.f46566v == -1) {
                    if (this.f46562r) {
                        this.f46566v = (this.f46555k.size() + 1) / 2;
                    } else {
                        this.f46566v = 0;
                    }
                }
                this.f46568x = this.f46566v;
            }
        }
    }

    public void a() {
        ScheduledFuture<?> scheduledFuture = this.f46551g;
        if (scheduledFuture != null && !scheduledFuture.isCancelled()) {
            this.f46551g.cancel(true);
            this.f46551g = null;
        }
    }

    /* access modifiers changed from: protected */
    public final void e() {
        if (this.f46549e != null) {
            postDelayed(new f(this), 200);
        }
    }

    /* access modifiers changed from: protected */
    public final void g(float f10) {
        a();
        this.f46551g = this.f46550f.scheduleWithFixedDelay(new a(this, f10), 0, (long) 10, TimeUnit.MILLISECONDS);
    }

    public String getSelectedItem() {
        return this.f46555k.get(getSelectedItemPosition());
    }

    public final int getSelectedItemPosition() {
        return this.f46567w;
    }

    /* access modifiers changed from: package-private */
    public void h(ACTION action) {
        a();
        if (action == ACTION.FLING || action == ACTION.DAGGLE) {
            float f10 = this.f46561q * ((float) this.f46557m);
            int i10 = (int) (((((float) this.f46565u) % f10) + f10) % f10);
            this.F = i10;
            this.F = ((float) i10) > f10 / 2.0f ? (int) (f10 - ((float) i10)) : -i10;
        }
        this.f46551g = this.f46550f.scheduleWithFixedDelay(new g(this, this.F), 0, 10, TimeUnit.MILLISECONDS);
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00ed  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00c8 A[EDGE_INSN: B:60:0x00c8->B:35:0x00c8 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onDraw(android.graphics.Canvas r13) {
        /*
            r12 = this;
            java.util.List<java.lang.String> r0 = r12.f46555k
            if (r0 != 0) goto L_0x0005
            return
        L_0x0005:
            int r1 = r12.f46565u
            float r1 = (float) r1
            float r2 = r12.f46561q
            int r3 = r12.f46557m
            float r3 = (float) r3
            float r2 = r2 * r3
            float r1 = r1 / r2
            int r1 = (int) r1
            r12.f46569y = r1
            int r2 = r12.f46566v
            int r0 = r0.size()
            int r1 = r1 % r0
            int r2 = r2 + r1
            r12.f46568x = r2
            boolean r0 = r12.f46562r
            r1 = 0
            if (r0 != 0) goto L_0x003a
            if (r2 >= 0) goto L_0x0025
            r12.f46568x = r1
        L_0x0025:
            int r0 = r12.f46568x
            java.util.List<java.lang.String> r2 = r12.f46555k
            int r2 = r2.size()
            int r2 = r2 + -1
            if (r0 <= r2) goto L_0x005e
            java.util.List<java.lang.String> r0 = r12.f46555k
            int r0 = r0.size()
            int r0 = r0 + -1
            goto L_0x005c
        L_0x003a:
            if (r2 >= 0) goto L_0x0047
            java.util.List<java.lang.String> r0 = r12.f46555k
            int r0 = r0.size()
            int r2 = r12.f46568x
            int r0 = r0 + r2
            r12.f46568x = r0
        L_0x0047:
            int r0 = r12.f46568x
            java.util.List<java.lang.String> r2 = r12.f46555k
            int r2 = r2.size()
            int r2 = r2 + -1
            if (r0 <= r2) goto L_0x005e
            int r0 = r12.f46568x
            java.util.List<java.lang.String> r2 = r12.f46555k
            int r2 = r2.size()
            int r0 = r0 - r2
        L_0x005c:
            r12.f46568x = r0
        L_0x005e:
            int r0 = r12.f46565u
            float r0 = (float) r0
            float r2 = r12.f46561q
            int r3 = r12.f46557m
            float r3 = (float) r3
            float r2 = r2 * r3
            float r0 = r0 % r2
            int r0 = (int) r0
            r2 = r1
        L_0x006a:
            int r3 = r12.f46570z
            if (r2 >= r3) goto L_0x00c8
            int r4 = r12.f46568x
            int r3 = r3 / 2
            int r3 = r3 - r2
            int r4 = r4 - r3
            boolean r3 = r12.f46562r
            if (r3 == 0) goto L_0x00a1
        L_0x0078:
            if (r4 >= 0) goto L_0x0082
            java.util.List<java.lang.String> r3 = r12.f46555k
            int r3 = r3.size()
            int r4 = r4 + r3
            goto L_0x0078
        L_0x0082:
            java.util.List<java.lang.String> r3 = r12.f46555k
            int r3 = r3.size()
            int r3 = r3 + -1
            if (r4 <= r3) goto L_0x0094
            java.util.List<java.lang.String> r3 = r12.f46555k
            int r3 = r3.size()
            int r4 = r4 - r3
            goto L_0x0082
        L_0x0094:
            java.lang.String[] r3 = r12.A
            java.util.List<java.lang.String> r5 = r12.f46555k
            java.lang.Object r4 = r5.get(r4)
            java.lang.String r4 = (java.lang.String) r4
            r3[r2] = r4
            goto L_0x00c5
        L_0x00a1:
            java.lang.String r3 = ""
            if (r4 >= 0) goto L_0x00aa
            java.lang.String[] r4 = r12.A
            r4[r2] = r3
            goto L_0x00c5
        L_0x00aa:
            java.util.List<java.lang.String> r5 = r12.f46555k
            int r5 = r5.size()
            int r5 = r5 + -1
            if (r4 <= r5) goto L_0x00b9
            java.lang.String[] r4 = r12.A
            r4[r2] = r3
            goto L_0x00c5
        L_0x00b9:
            java.lang.String[] r3 = r12.A
            java.util.List<java.lang.String> r5 = r12.f46555k
            java.lang.Object r4 = r5.get(r4)
            java.lang.String r4 = (java.lang.String) r4
            r3[r2] = r4
        L_0x00c5:
            int r2 = r2 + 1
            goto L_0x006a
        L_0x00c8:
            int r2 = r12.J
            float r4 = (float) r2
            int r2 = r12.f46563s
            float r5 = (float) r2
            int r3 = r12.C
            float r6 = (float) r3
            float r7 = (float) r2
            android.graphics.Paint r8 = r12.f46554j
            r3 = r13
            r3.drawLine(r4, r5, r6, r7, r8)
            int r2 = r12.J
            float r4 = (float) r2
            int r2 = r12.f46564t
            float r5 = (float) r2
            int r3 = r12.C
            float r6 = (float) r3
            float r7 = (float) r2
            android.graphics.Paint r8 = r12.f46554j
            r3 = r13
            r3.drawLine(r4, r5, r6, r7, r8)
            r2 = r1
        L_0x00e9:
            int r3 = r12.f46570z
            if (r2 >= r3) goto L_0x0227
            r13.save()
            int r3 = r12.f46557m
            float r3 = (float) r3
            float r4 = r12.f46561q
            float r3 = r3 * r4
            float r4 = (float) r2
            float r4 = r4 * r3
            float r5 = (float) r0
            float r4 = r4 - r5
            double r4 = (double) r4
            r6 = 4614256656552045848(0x400921fb54442d18, double:3.141592653589793)
            double r4 = r4 * r6
            int r8 = r12.D
            double r8 = (double) r8
            double r4 = r4 / r8
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 >= 0) goto L_0x0220
            r6 = 0
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 > 0) goto L_0x0111
            goto L_0x0220
        L_0x0111:
            int r6 = r12.E
            double r6 = (double) r6
            double r8 = java.lang.Math.cos(r4)
            int r10 = r12.E
            double r10 = (double) r10
            double r8 = r8 * r10
            double r6 = r6 - r8
            double r8 = java.lang.Math.sin(r4)
            int r10 = r12.f46557m
            double r10 = (double) r10
            double r8 = r8 * r10
            r10 = 4611686018427387904(0x4000000000000000, double:2.0)
            double r8 = r8 / r10
            double r6 = r6 - r8
            int r6 = (int) r6
            r7 = 0
            float r8 = (float) r6
            r13.translate(r7, r8)
            double r4 = java.lang.Math.sin(r4)
            float r4 = (float) r4
            r5 = 1065353216(0x3f800000, float:1.0)
            r13.scale(r5, r4)
            int r4 = r12.f46563s
            if (r6 > r4) goto L_0x018b
            int r5 = r12.f46557m
            int r5 = r5 + r6
            if (r5 < r4) goto L_0x018b
            r13.save()
            int r4 = r12.C
            int r5 = r12.f46563s
            int r5 = r5 - r6
            r13.clipRect(r1, r1, r4, r5)
            java.lang.String[] r4 = r12.A
            r4 = r4[r2]
            android.graphics.Paint r5 = r12.f46552h
            android.graphics.Rect r7 = r12.I
            int r5 = r12.b(r4, r5, r7)
            float r5 = (float) r5
            int r7 = r12.f46557m
            float r7 = (float) r7
            android.graphics.Paint r8 = r12.f46552h
            r13.drawText(r4, r5, r7, r8)
            r13.restore()
            r13.save()
            int r4 = r12.f46563s
            int r4 = r4 - r6
            int r5 = r12.C
            int r3 = (int) r3
            r13.clipRect(r1, r4, r5, r3)
            java.lang.String[] r3 = r12.A
            r3 = r3[r2]
            android.graphics.Paint r4 = r12.f46553i
            android.graphics.Rect r5 = r12.I
            int r4 = r12.b(r3, r4, r5)
            float r4 = (float) r4
            int r5 = r12.f46557m
            float r5 = (float) r5
            android.graphics.Paint r6 = r12.f46553i
        L_0x0183:
            r13.drawText(r3, r4, r5, r6)
            r13.restore()
            goto L_0x0220
        L_0x018b:
            int r5 = r12.f46564t
            if (r6 > r5) goto L_0x01d6
            int r7 = r12.f46557m
            int r7 = r7 + r6
            if (r7 < r5) goto L_0x01d6
            r13.save()
            int r4 = r12.C
            int r5 = r12.f46564t
            int r5 = r5 - r6
            r13.clipRect(r1, r1, r4, r5)
            java.lang.String[] r4 = r12.A
            r4 = r4[r2]
            android.graphics.Paint r5 = r12.f46553i
            android.graphics.Rect r7 = r12.I
            int r5 = r12.b(r4, r5, r7)
            float r5 = (float) r5
            int r7 = r12.f46557m
            float r7 = (float) r7
            android.graphics.Paint r8 = r12.f46553i
            r13.drawText(r4, r5, r7, r8)
            r13.restore()
            r13.save()
            int r4 = r12.f46564t
            int r4 = r4 - r6
            int r5 = r12.C
            int r3 = (int) r3
            r13.clipRect(r1, r4, r5, r3)
            java.lang.String[] r3 = r12.A
            r3 = r3[r2]
            android.graphics.Paint r4 = r12.f46552h
            android.graphics.Rect r5 = r12.I
            int r4 = r12.b(r3, r4, r5)
            float r4 = (float) r4
            int r5 = r12.f46557m
            float r5 = (float) r5
            android.graphics.Paint r6 = r12.f46552h
            goto L_0x0183
        L_0x01d6:
            if (r6 < r4) goto L_0x0205
            int r4 = r12.f46557m
            int r4 = r4 + r6
            if (r4 > r5) goto L_0x0205
            int r4 = r12.C
            int r3 = (int) r3
            r13.clipRect(r1, r1, r4, r3)
            java.lang.String[] r3 = r12.A
            r3 = r3[r2]
            android.graphics.Paint r4 = r12.f46553i
            android.graphics.Rect r5 = r12.I
            int r4 = r12.b(r3, r4, r5)
            float r4 = (float) r4
            int r5 = r12.f46557m
            float r5 = (float) r5
            android.graphics.Paint r6 = r12.f46553i
            r13.drawText(r3, r4, r5, r6)
            java.util.List<java.lang.String> r3 = r12.f46555k
            java.lang.String[] r4 = r12.A
            r4 = r4[r2]
            int r3 = r3.indexOf(r4)
            r12.f46567w = r3
            goto L_0x0220
        L_0x0205:
            int r4 = r12.C
            int r3 = (int) r3
            r13.clipRect(r1, r1, r4, r3)
            java.lang.String[] r3 = r12.A
            r3 = r3[r2]
            android.graphics.Paint r4 = r12.f46552h
            android.graphics.Rect r5 = r12.I
            int r4 = r12.b(r3, r4, r5)
            float r4 = (float) r4
            int r5 = r12.f46557m
            float r5 = (float) r5
            android.graphics.Paint r6 = r12.f46552h
            r13.drawText(r3, r4, r5, r6)
        L_0x0220:
            r13.restore()
            int r2 = r2 + 1
            goto L_0x00e9
        L_0x0227:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.design.picker.internal.TPLoopView.onDraw(android.graphics.Canvas):void");
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        f();
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i10;
        boolean onTouchEvent = this.f46548d.onTouchEvent(motionEvent);
        float f10 = this.f46561q * ((float) this.f46557m);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.H = System.currentTimeMillis();
            a();
            this.G = motionEvent.getRawY();
            getParent().requestDisallowInterceptTouchEvent(true);
        } else if (action != 2) {
            if (!onTouchEvent) {
                float y10 = motionEvent.getY();
                int i11 = this.E;
                this.F = (int) (((((float) ((int) (((Math.acos((double) ((((float) i11) - y10) / ((float) i11))) * ((double) this.E)) + ((double) (f10 / 2.0f))) / ((double) f10)))) - (((float) this.f46570z) / 2.0f)) * f10) - (((((float) this.f46565u) % f10) + f10) % f10));
                h(System.currentTimeMillis() - this.H > 120 ? ACTION.DAGGLE : ACTION.CLICK);
            }
            getParent().requestDisallowInterceptTouchEvent(false);
        } else {
            this.G = motionEvent.getRawY();
            this.f46565u = (int) (((float) this.f46565u) + (this.G - motionEvent.getRawY()));
            if (!this.f46562r) {
                float f11 = ((float) (-this.f46566v)) * f10;
                float size = ((float) ((this.f46555k.size() - 1) - this.f46566v)) * f10;
                int i12 = this.f46565u;
                if (((float) i12) < f11) {
                    i10 = (int) f11;
                } else if (((float) i12) > size) {
                    i10 = (int) size;
                }
                this.f46565u = i10;
            }
        }
        invalidate();
        return true;
    }

    public void setCenterTextColor(int i10) {
        this.f46559o = i10;
        this.f46553i.setColor(i10);
    }

    public void setCurrentPosition(int i10) {
        if (i10 >= 0 && i10 < this.f46555k.size() && i10 != this.f46567w) {
            this.f46566v = i10;
            this.f46565u = 0;
            this.F = 0;
            invalidate();
        }
    }

    public void setDividerColor(int i10) {
        this.f46560p = i10;
        this.f46554j.setColor(i10);
    }

    public final void setInitPosition(int i10) {
        if (i10 < 0) {
            i10 = 0;
        } else {
            List<String> list = this.f46555k;
            if (list == null || list.size() <= i10) {
                return;
            }
        }
        this.f46566v = i10;
    }

    public final void setItems(List<String> list) {
        this.f46555k = list;
        f();
        invalidate();
    }

    public void setItemsVisibleCount(int i10) {
        if (i10 % 2 != 0 && i10 != this.f46570z) {
            this.f46570z = i10;
            this.A = new String[i10];
        }
    }

    public void setLineSpacingMultiplier(float f10) {
        if (f10 > 1.0f) {
            this.f46561q = f10;
        }
    }

    public final void setListener(e eVar) {
        this.f46549e = eVar;
    }

    public void setLoop(boolean z10) {
        this.f46562r = z10;
    }

    public void setNotLoop() {
        setLoop(false);
    }

    public void setOuterTextColor(int i10) {
        this.f46558n = i10;
        this.f46552h.setColor(i10);
    }

    public void setScaleX(float f10) {
        this.f46545a = f10;
    }

    public final void setTextSize(float f10) {
        if (f10 > 0.0f) {
            int i10 = (int) (this.f46546b.getResources().getDisplayMetrics().density * f10);
            this.f46556l = i10;
            this.f46552h.setTextSize((float) i10);
            this.f46553i.setTextSize((float) this.f46556l);
        }
    }
}
