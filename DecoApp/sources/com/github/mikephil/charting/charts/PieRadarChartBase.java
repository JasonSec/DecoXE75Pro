package com.github.mikephil.charting.charts;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import com.github.mikephil.charting.animation.b;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.k;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.listener.f;
import com.github.mikephil.charting.utils.g;
import m2.e;

public abstract class PieRadarChartBase<T extends k<? extends e<? extends Entry>>> extends Chart<T> {
    private float P = 270.0f;
    private float Q = 270.0f;
    protected boolean S = true;
    protected float W = 0.0f;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            PieRadarChartBase.this.postInvalidate();
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f20468a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f20469b;

        /* renamed from: c  reason: collision with root package name */
        static final /* synthetic */ int[] f20470c;

        /* JADX WARNING: Can't wrap try/catch for region: R(16:0|(2:1|2)|3|(2:5|6)|7|9|10|11|12|(2:13|14)|15|17|18|19|20|22) */
        /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x002e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0038 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0054 */
        static {
            /*
                com.github.mikephil.charting.components.Legend$LegendOrientation[] r0 = com.github.mikephil.charting.components.Legend.LegendOrientation.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f20470c = r0
                r1 = 1
                com.github.mikephil.charting.components.Legend$LegendOrientation r2 = com.github.mikephil.charting.components.Legend.LegendOrientation.VERTICAL     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = f20470c     // Catch:{ NoSuchFieldError -> 0x001d }
                com.github.mikephil.charting.components.Legend$LegendOrientation r3 = com.github.mikephil.charting.components.Legend.LegendOrientation.HORIZONTAL     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                com.github.mikephil.charting.components.Legend$LegendHorizontalAlignment[] r2 = com.github.mikephil.charting.components.Legend.LegendHorizontalAlignment.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                f20469b = r2
                com.github.mikephil.charting.components.Legend$LegendHorizontalAlignment r3 = com.github.mikephil.charting.components.Legend.LegendHorizontalAlignment.LEFT     // Catch:{ NoSuchFieldError -> 0x002e }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x002e }
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x002e }
            L_0x002e:
                int[] r2 = f20469b     // Catch:{ NoSuchFieldError -> 0x0038 }
                com.github.mikephil.charting.components.Legend$LegendHorizontalAlignment r3 = com.github.mikephil.charting.components.Legend.LegendHorizontalAlignment.RIGHT     // Catch:{ NoSuchFieldError -> 0x0038 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0038 }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x0038 }
            L_0x0038:
                int[] r2 = f20469b     // Catch:{ NoSuchFieldError -> 0x0043 }
                com.github.mikephil.charting.components.Legend$LegendHorizontalAlignment r3 = com.github.mikephil.charting.components.Legend.LegendHorizontalAlignment.CENTER     // Catch:{ NoSuchFieldError -> 0x0043 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0043 }
                r4 = 3
                r2[r3] = r4     // Catch:{ NoSuchFieldError -> 0x0043 }
            L_0x0043:
                com.github.mikephil.charting.components.Legend$LegendVerticalAlignment[] r2 = com.github.mikephil.charting.components.Legend.LegendVerticalAlignment.values()
                int r2 = r2.length
                int[] r2 = new int[r2]
                f20468a = r2
                com.github.mikephil.charting.components.Legend$LegendVerticalAlignment r3 = com.github.mikephil.charting.components.Legend.LegendVerticalAlignment.TOP     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2[r3] = r1     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r1 = f20468a     // Catch:{ NoSuchFieldError -> 0x005e }
                com.github.mikephil.charting.components.Legend$LegendVerticalAlignment r2 = com.github.mikephil.charting.components.Legend.LegendVerticalAlignment.BOTTOM     // Catch:{ NoSuchFieldError -> 0x005e }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x005e }
                r1[r2] = r0     // Catch:{ NoSuchFieldError -> 0x005e }
            L_0x005e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.github.mikephil.charting.charts.PieRadarChartBase.b.<clinit>():void");
        }
    }

    public PieRadarChartBase(Context context) {
        super(context);
    }

    public PieRadarChartBase(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public PieRadarChartBase(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    /* access modifiers changed from: protected */
    public void H() {
        super.H();
        this.f20434n = new f(this);
    }

    public void O() {
        if (this.f20422b != null) {
            o();
            if (this.f20432l != null) {
                this.f20437q.a(this.f20422b);
            }
            p();
        }
    }

    public float X(float f10, float f11) {
        g centerOffsets = getCenterOffsets();
        float f12 = centerOffsets.f20847c;
        float f13 = f10 > f12 ? f10 - f12 : f12 - f10;
        float f14 = centerOffsets.f20848d;
        float sqrt = (float) Math.sqrt(Math.pow((double) f13, 2.0d) + Math.pow((double) (f11 > f14 ? f11 - f14 : f14 - f11), 2.0d));
        g.h(centerOffsets);
        return sqrt;
    }

    public float Y(float f10, float f11) {
        g centerOffsets = getCenterOffsets();
        double d10 = (double) (f10 - centerOffsets.f20847c);
        double d11 = (double) (f11 - centerOffsets.f20848d);
        float degrees = (float) Math.toDegrees(Math.acos(d11 / Math.sqrt((d10 * d10) + (d11 * d11))));
        if (f10 > centerOffsets.f20847c) {
            degrees = 360.0f - degrees;
        }
        float f12 = degrees + 90.0f;
        if (f12 > 360.0f) {
            f12 -= 360.0f;
        }
        g.h(centerOffsets);
        return f12;
    }

    public abstract int Z(float f10);

    public g a0(g gVar, float f10, float f11) {
        g c10 = g.c(0.0f, 0.0f);
        b0(gVar, f10, f11, c10);
        return c10;
    }

    public void b0(g gVar, float f10, float f11, g gVar2) {
        double d10 = (double) f10;
        double d11 = (double) f11;
        gVar2.f20847c = (float) (((double) gVar.f20847c) + (Math.cos(Math.toRadians(d11)) * d10));
        gVar2.f20848d = (float) (((double) gVar.f20848d) + (d10 * Math.sin(Math.toRadians(d11))));
    }

    public boolean c0() {
        return this.S;
    }

    public void computeScroll() {
        ChartTouchListener chartTouchListener = this.f20434n;
        if (chartTouchListener instanceof f) {
            ((f) chartTouchListener).i();
        }
    }

    @SuppressLint({"NewApi"})
    public void d0(int i10, float f10, float f11, b.c0 c0Var) {
        setRotationAngle(f10);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "rotationAngle", new float[]{f10, f11});
        ofFloat.setDuration((long) i10);
        ofFloat.setInterpolator(c0Var);
        ofFloat.addUpdateListener(new a());
        ofFloat.start();
    }

    public float getDiameter() {
        RectF q10 = this.f20440t.q();
        q10.left += getExtraLeftOffset();
        q10.top += getExtraTopOffset();
        q10.right -= getExtraRightOffset();
        q10.bottom -= getExtraBottomOffset();
        return Math.min(q10.width(), q10.height());
    }

    public int getMaxVisibleCount() {
        return this.f20422b.r();
    }

    public float getMinOffset() {
        return this.W;
    }

    public abstract float getRadius();

    public float getRawRotationAngle() {
        return this.Q;
    }

    /* access modifiers changed from: protected */
    public abstract float getRequiredBaseOffset();

    /* access modifiers changed from: protected */
    public abstract float getRequiredLegendOffset();

    public float getRotationAngle() {
        return this.P;
    }

    public float getYChartMax() {
        return 0.0f;
    }

    public float getYChartMin() {
        return 0.0f;
    }

    /* access modifiers changed from: protected */
    public void o() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r1.f20434n;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onTouchEvent(android.view.MotionEvent r2) {
        /*
            r1 = this;
            boolean r0 = r1.f20430j
            if (r0 == 0) goto L_0x000d
            com.github.mikephil.charting.listener.ChartTouchListener r0 = r1.f20434n
            if (r0 == 0) goto L_0x000d
            boolean r2 = r0.onTouch(r1, r2)
            return r2
        L_0x000d:
            boolean r2 = super.onTouchEvent(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.mikephil.charting.charts.PieRadarChartBase.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x007b, code lost:
        if (r2 != 2) goto L_0x007d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void p() {
        /*
            r11 = this;
            com.github.mikephil.charting.components.Legend r0 = r11.f20432l
            r1 = 0
            if (r0 == 0) goto L_0x0196
            boolean r0 = r0.f()
            if (r0 == 0) goto L_0x0196
            com.github.mikephil.charting.components.Legend r0 = r11.f20432l
            boolean r0 = r0.H()
            if (r0 != 0) goto L_0x0196
            com.github.mikephil.charting.components.Legend r0 = r11.f20432l
            float r0 = r0.f20497x
            com.github.mikephil.charting.utils.l r2 = r11.f20440t
            float r2 = r2.o()
            com.github.mikephil.charting.components.Legend r3 = r11.f20432l
            float r3 = r3.z()
            float r2 = r2 * r3
            float r0 = java.lang.Math.min(r0, r2)
            int[] r2 = com.github.mikephil.charting.charts.PieRadarChartBase.b.f20470c
            com.github.mikephil.charting.components.Legend r3 = r11.f20432l
            com.github.mikephil.charting.components.Legend$LegendOrientation r3 = r3.C()
            int r3 = r3.ordinal()
            r2 = r2[r3]
            r3 = 2
            r4 = 1
            if (r2 == r4) goto L_0x008c
            if (r2 == r3) goto L_0x003d
            goto L_0x007d
        L_0x003d:
            com.github.mikephil.charting.components.Legend r0 = r11.f20432l
            com.github.mikephil.charting.components.Legend$LegendVerticalAlignment r0 = r0.E()
            com.github.mikephil.charting.components.Legend$LegendVerticalAlignment r2 = com.github.mikephil.charting.components.Legend.LegendVerticalAlignment.TOP
            if (r0 == r2) goto L_0x0051
            com.github.mikephil.charting.components.Legend r0 = r11.f20432l
            com.github.mikephil.charting.components.Legend$LegendVerticalAlignment r0 = r0.E()
            com.github.mikephil.charting.components.Legend$LegendVerticalAlignment r2 = com.github.mikephil.charting.components.Legend.LegendVerticalAlignment.BOTTOM
            if (r0 != r2) goto L_0x007d
        L_0x0051:
            float r0 = r11.getRequiredLegendOffset()
            com.github.mikephil.charting.components.Legend r2 = r11.f20432l
            float r2 = r2.f20498y
            float r2 = r2 + r0
            com.github.mikephil.charting.utils.l r0 = r11.f20440t
            float r0 = r0.n()
            com.github.mikephil.charting.components.Legend r5 = r11.f20432l
            float r5 = r5.z()
            float r0 = r0 * r5
            float r0 = java.lang.Math.min(r2, r0)
            int[] r2 = com.github.mikephil.charting.charts.PieRadarChartBase.b.f20468a
            com.github.mikephil.charting.components.Legend r5 = r11.f20432l
            com.github.mikephil.charting.components.Legend$LegendVerticalAlignment r5 = r5.E()
            int r5 = r5.ordinal()
            r2 = r2[r5]
            if (r2 == r4) goto L_0x0087
            if (r2 == r3) goto L_0x0082
        L_0x007d:
            r0 = r1
            r2 = r0
        L_0x007f:
            r3 = r2
            goto L_0x0181
        L_0x0082:
            r2 = r0
            r0 = r1
            r3 = r0
            goto L_0x0181
        L_0x0087:
            r3 = r0
            r0 = r1
            r2 = r0
            goto L_0x0181
        L_0x008c:
            com.github.mikephil.charting.components.Legend r2 = r11.f20432l
            com.github.mikephil.charting.components.Legend$LegendHorizontalAlignment r2 = r2.y()
            com.github.mikephil.charting.components.Legend$LegendHorizontalAlignment r5 = com.github.mikephil.charting.components.Legend.LegendHorizontalAlignment.LEFT
            if (r2 == r5) goto L_0x00a4
            com.github.mikephil.charting.components.Legend r2 = r11.f20432l
            com.github.mikephil.charting.components.Legend$LegendHorizontalAlignment r2 = r2.y()
            com.github.mikephil.charting.components.Legend$LegendHorizontalAlignment r5 = com.github.mikephil.charting.components.Legend.LegendHorizontalAlignment.RIGHT
            if (r2 != r5) goto L_0x00a1
            goto L_0x00a4
        L_0x00a1:
            r0 = r1
            goto L_0x0122
        L_0x00a4:
            com.github.mikephil.charting.components.Legend r2 = r11.f20432l
            com.github.mikephil.charting.components.Legend$LegendVerticalAlignment r2 = r2.E()
            com.github.mikephil.charting.components.Legend$LegendVerticalAlignment r5 = com.github.mikephil.charting.components.Legend.LegendVerticalAlignment.CENTER
            if (r2 != r5) goto L_0x00b6
            r2 = 1095761920(0x41500000, float:13.0)
            float r2 = com.github.mikephil.charting.utils.k.e(r2)
            float r0 = r0 + r2
            goto L_0x0122
        L_0x00b6:
            r2 = 1090519040(0x41000000, float:8.0)
            float r2 = com.github.mikephil.charting.utils.k.e(r2)
            float r0 = r0 + r2
            com.github.mikephil.charting.components.Legend r2 = r11.f20432l
            float r5 = r2.f20498y
            float r2 = r2.f20499z
            float r5 = r5 + r2
            com.github.mikephil.charting.utils.g r2 = r11.getCenter()
            com.github.mikephil.charting.components.Legend r6 = r11.f20432l
            com.github.mikephil.charting.components.Legend$LegendHorizontalAlignment r6 = r6.y()
            com.github.mikephil.charting.components.Legend$LegendHorizontalAlignment r7 = com.github.mikephil.charting.components.Legend.LegendHorizontalAlignment.RIGHT
            r8 = 1097859072(0x41700000, float:15.0)
            if (r6 != r7) goto L_0x00dc
            int r6 = r11.getWidth()
            float r6 = (float) r6
            float r6 = r6 - r0
            float r6 = r6 + r8
            goto L_0x00de
        L_0x00dc:
            float r6 = r0 - r8
        L_0x00de:
            float r5 = r5 + r8
            float r7 = r11.X(r6, r5)
            float r8 = r11.getRadius()
            float r6 = r11.Y(r6, r5)
            com.github.mikephil.charting.utils.g r6 = r11.a0(r2, r8, r6)
            float r8 = r6.f20847c
            float r9 = r6.f20848d
            float r8 = r11.X(r8, r9)
            r9 = 1084227584(0x40a00000, float:5.0)
            float r9 = com.github.mikephil.charting.utils.k.e(r9)
            float r10 = r2.f20848d
            int r5 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r5 < 0) goto L_0x0113
            int r5 = r11.getHeight()
            float r5 = (float) r5
            float r5 = r5 - r0
            int r10 = r11.getWidth()
            float r10 = (float) r10
            int r5 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r5 <= 0) goto L_0x0113
            goto L_0x011c
        L_0x0113:
            int r0 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r0 >= 0) goto L_0x011b
            float r8 = r8 - r7
            float r9 = r9 + r8
            r0 = r9
            goto L_0x011c
        L_0x011b:
            r0 = r1
        L_0x011c:
            com.github.mikephil.charting.utils.g.h(r2)
            com.github.mikephil.charting.utils.g.h(r6)
        L_0x0122:
            int[] r2 = com.github.mikephil.charting.charts.PieRadarChartBase.b.f20469b
            com.github.mikephil.charting.components.Legend r5 = r11.f20432l
            com.github.mikephil.charting.components.Legend$LegendHorizontalAlignment r5 = r5.y()
            int r5 = r5.ordinal()
            r2 = r2[r5]
            if (r2 == r4) goto L_0x017d
            if (r2 == r3) goto L_0x017a
            r0 = 3
            if (r2 == r0) goto L_0x0138
            goto L_0x014a
        L_0x0138:
            int[] r0 = com.github.mikephil.charting.charts.PieRadarChartBase.b.f20468a
            com.github.mikephil.charting.components.Legend r2 = r11.f20432l
            com.github.mikephil.charting.components.Legend$LegendVerticalAlignment r2 = r2.E()
            int r2 = r2.ordinal()
            r0 = r0[r2]
            if (r0 == r4) goto L_0x0163
            if (r0 == r3) goto L_0x014c
        L_0x014a:
            goto L_0x007d
        L_0x014c:
            com.github.mikephil.charting.components.Legend r0 = r11.f20432l
            float r0 = r0.f20498y
            com.github.mikephil.charting.utils.l r2 = r11.f20440t
            float r2 = r2.n()
            com.github.mikephil.charting.components.Legend r3 = r11.f20432l
            float r3 = r3.z()
            float r2 = r2 * r3
            float r0 = java.lang.Math.min(r0, r2)
            goto L_0x0082
        L_0x0163:
            com.github.mikephil.charting.components.Legend r0 = r11.f20432l
            float r0 = r0.f20498y
            com.github.mikephil.charting.utils.l r2 = r11.f20440t
            float r2 = r2.n()
            com.github.mikephil.charting.components.Legend r3 = r11.f20432l
            float r3 = r3.z()
            float r2 = r2 * r3
            float r0 = java.lang.Math.min(r0, r2)
            goto L_0x0087
        L_0x017a:
            r2 = r1
            goto L_0x007f
        L_0x017d:
            r2 = r1
            r3 = r2
            r1 = r0
            r0 = r3
        L_0x0181:
            float r4 = r11.getRequiredBaseOffset()
            float r1 = r1 + r4
            float r4 = r11.getRequiredBaseOffset()
            float r0 = r0 + r4
            float r4 = r11.getRequiredBaseOffset()
            float r3 = r3 + r4
            float r4 = r11.getRequiredBaseOffset()
            float r2 = r2 + r4
            goto L_0x0199
        L_0x0196:
            r0 = r1
            r2 = r0
            r3 = r2
        L_0x0199:
            float r4 = r11.W
            float r4 = com.github.mikephil.charting.utils.k.e(r4)
            boolean r5 = r11 instanceof com.github.mikephil.charting.charts.RadarChart
            if (r5 == 0) goto L_0x01ba
            com.github.mikephil.charting.components.XAxis r5 = r11.getXAxis()
            boolean r6 = r5.f()
            if (r6 == 0) goto L_0x01ba
            boolean r6 = r5.P()
            if (r6 == 0) goto L_0x01ba
            int r5 = r5.L
            float r5 = (float) r5
            float r4 = java.lang.Math.max(r4, r5)
        L_0x01ba:
            float r5 = r11.getExtraTopOffset()
            float r3 = r3 + r5
            float r5 = r11.getExtraRightOffset()
            float r0 = r0 + r5
            float r5 = r11.getExtraBottomOffset()
            float r2 = r2 + r5
            float r5 = r11.getExtraLeftOffset()
            float r1 = r1 + r5
            float r1 = java.lang.Math.max(r4, r1)
            float r3 = java.lang.Math.max(r4, r3)
            float r0 = java.lang.Math.max(r4, r0)
            float r5 = r11.getRequiredBaseOffset()
            float r2 = java.lang.Math.max(r5, r2)
            float r2 = java.lang.Math.max(r4, r2)
            com.github.mikephil.charting.utils.l r4 = r11.f20440t
            r4.U(r1, r3, r0, r2)
            boolean r4 = r11.f20421a
            if (r4 == 0) goto L_0x021d
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "offsetLeft: "
            r4.append(r5)
            r4.append(r1)
            java.lang.String r1 = ", offsetTop: "
            r4.append(r1)
            r4.append(r3)
            java.lang.String r1 = ", offsetRight: "
            r4.append(r1)
            r4.append(r0)
            java.lang.String r0 = ", offsetBottom: "
            r4.append(r0)
            r4.append(r2)
            java.lang.String r0 = r4.toString()
            java.lang.String r1 = "MPAndroidChart"
            android.util.Log.i(r1, r0)
        L_0x021d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.mikephil.charting.charts.PieRadarChartBase.p():void");
    }

    public void setMinOffset(float f10) {
        this.W = f10;
    }

    public void setRotationAngle(float f10) {
        this.Q = f10;
        this.P = com.github.mikephil.charting.utils.k.z(f10);
    }

    public void setRotationEnabled(boolean z10) {
        this.S = z10;
    }
}
