package com.github.mikephil.charting.charts;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Environment;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.RequiresApi;
import com.github.mikephil.charting.animation.b;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.components.c;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.k;
import com.github.mikephil.charting.highlight.d;
import com.github.mikephil.charting.highlight.f;
import com.github.mikephil.charting.listener.ChartTouchListener;
import com.github.mikephil.charting.renderer.g;
import com.github.mikephil.charting.renderer.i;
import com.github.mikephil.charting.utils.l;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import m2.e;

public abstract class Chart<T extends k<? extends e<? extends Entry>>> extends ViewGroup implements l2.e {
    public static final String G = "MPAndroidChart";
    public static final int H = 4;
    public static final int I = 7;
    public static final int J = 11;
    public static final int K = 13;
    public static final int L = 14;
    public static final int M = 18;
    protected d[] A;
    protected float B = 0.0f;
    protected boolean C = true;
    protected com.github.mikephil.charting.components.d D;
    protected ArrayList<Runnable> E = new ArrayList<>();
    private boolean F = false;

    /* renamed from: a  reason: collision with root package name */
    protected boolean f20421a = false;

    /* renamed from: b  reason: collision with root package name */
    protected T f20422b = null;

    /* renamed from: c  reason: collision with root package name */
    protected boolean f20423c = true;

    /* renamed from: d  reason: collision with root package name */
    private boolean f20424d = true;

    /* renamed from: e  reason: collision with root package name */
    private float f20425e = 0.9f;

    /* renamed from: f  reason: collision with root package name */
    protected com.github.mikephil.charting.formatter.d f20426f = new com.github.mikephil.charting.formatter.d(0);

    /* renamed from: g  reason: collision with root package name */
    protected Paint f20427g;

    /* renamed from: h  reason: collision with root package name */
    protected Paint f20428h;

    /* renamed from: i  reason: collision with root package name */
    protected XAxis f20429i;

    /* renamed from: j  reason: collision with root package name */
    protected boolean f20430j = true;

    /* renamed from: k  reason: collision with root package name */
    protected c f20431k;

    /* renamed from: l  reason: collision with root package name */
    protected Legend f20432l;

    /* renamed from: m  reason: collision with root package name */
    protected com.github.mikephil.charting.listener.c f20433m;

    /* renamed from: n  reason: collision with root package name */
    protected ChartTouchListener f20434n;

    /* renamed from: o  reason: collision with root package name */
    private String f20435o = "No chart data available.";

    /* renamed from: p  reason: collision with root package name */
    private com.github.mikephil.charting.listener.b f20436p;

    /* renamed from: q  reason: collision with root package name */
    protected i f20437q;

    /* renamed from: r  reason: collision with root package name */
    protected g f20438r;

    /* renamed from: s  reason: collision with root package name */
    protected f f20439s;

    /* renamed from: t  reason: collision with root package name */
    protected l f20440t = new l();

    /* renamed from: u  reason: collision with root package name */
    protected com.github.mikephil.charting.animation.a f20441u;

    /* renamed from: v  reason: collision with root package name */
    private float f20442v = 0.0f;

    /* renamed from: w  reason: collision with root package name */
    private float f20443w = 0.0f;

    /* renamed from: x  reason: collision with root package name */
    private float f20444x = 0.0f;

    /* renamed from: y  reason: collision with root package name */
    private float f20445y = 0.0f;

    /* renamed from: z  reason: collision with root package name */
    private boolean f20446z = false;

    class a implements ValueAnimator.AnimatorUpdateListener {
        a() {
        }

        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            Chart.this.postInvalidate();
        }
    }

    static /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f20448a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|(3:5|6|8)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        static {
            /*
                android.graphics.Bitmap$CompressFormat[] r0 = android.graphics.Bitmap.CompressFormat.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f20448a = r0
                android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.PNG     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f20448a     // Catch:{ NoSuchFieldError -> 0x001d }
                android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.WEBP     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f20448a     // Catch:{ NoSuchFieldError -> 0x0028 }
                android.graphics.Bitmap$CompressFormat r1 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.github.mikephil.charting.charts.Chart.b.<clinit>():void");
        }
    }

    public Chart(Context context) {
        super(context);
        H();
    }

    public Chart(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        H();
    }

    public Chart(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        H();
    }

    private void V(View view) {
        if (view.getBackground() != null) {
            view.getBackground().setCallback((Drawable.Callback) null);
        }
        if (view instanceof ViewGroup) {
            int i10 = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i10 < viewGroup.getChildCount()) {
                    V(viewGroup.getChildAt(i10));
                    i10++;
                } else {
                    viewGroup.removeAllViews();
                    return;
                }
            }
        }
    }

    public void A(float f10, float f11, int i10) {
        B(f10, f11, i10, true);
    }

    public void B(float f10, float f11, int i10, boolean z10) {
        if (i10 < 0 || i10 >= this.f20422b.m()) {
            F((d) null, z10);
        } else {
            F(new d(f10, f11, i10), z10);
        }
    }

    public void C(float f10, int i10) {
        D(f10, i10, true);
    }

    public void D(float f10, int i10, boolean z10) {
        B(f10, Float.NaN, i10, z10);
    }

    public void E(d dVar) {
        F(dVar, false);
    }

    public void F(d dVar, boolean z10) {
        Entry entry = null;
        if (dVar == null) {
            this.A = null;
        } else {
            if (this.f20421a) {
                Log.i(G, "Highlighted: " + dVar.toString());
            }
            Entry s10 = this.f20422b.s(dVar);
            if (s10 == null) {
                this.A = null;
                dVar = null;
            } else {
                this.A = new d[]{dVar};
            }
            entry = s10;
        }
        setLastHighlighted(this.A);
        if (z10 && this.f20433m != null) {
            if (!W()) {
                this.f20433m.b();
            } else {
                this.f20433m.a(entry, dVar);
            }
        }
        invalidate();
    }

    public void G(d[] dVarArr) {
        this.A = dVarArr;
        setLastHighlighted(dVarArr);
        invalidate();
    }

    /* access modifiers changed from: protected */
    public void H() {
        setWillNotDraw(false);
        this.f20441u = new com.github.mikephil.charting.animation.a(new a());
        com.github.mikephil.charting.utils.k.H(getContext());
        this.B = com.github.mikephil.charting.utils.k.e(500.0f);
        this.f20431k = new c();
        Legend legend = new Legend();
        this.f20432l = legend;
        this.f20437q = new i(this.f20440t, legend);
        this.f20429i = new XAxis();
        this.f20427g = new Paint(1);
        Paint paint = new Paint(1);
        this.f20428h = paint;
        paint.setColor(Color.rgb(org.apache.commons.net.telnet.f.f95293j, 189, 51));
        this.f20428h.setTextAlign(Paint.Align.CENTER);
        this.f20428h.setTextSize(com.github.mikephil.charting.utils.k.e(12.0f));
        if (this.f20421a) {
            Log.i("", "Chart.init()");
        }
    }

    public boolean I() {
        return this.f20424d;
    }

    @Deprecated
    public boolean J() {
        return K();
    }

    public boolean K() {
        return this.C;
    }

    public boolean L() {
        T t10 = this.f20422b;
        return t10 == null || t10.r() <= 0;
    }

    public boolean M() {
        return this.f20423c;
    }

    public boolean N() {
        return this.f20421a;
    }

    public abstract void O();

    public void P(Runnable runnable) {
        this.E.remove(runnable);
    }

    public boolean Q(String str) {
        return S(str, "", "MPAndroidChart-Library Save", Bitmap.CompressFormat.PNG, 40);
    }

    public boolean R(String str, int i10) {
        return S(str, "", "MPAndroidChart-Library Save", Bitmap.CompressFormat.PNG, i10);
    }

    /* JADX WARNING: Removed duplicated region for block: B:30:0x0109  */
    /* JADX WARNING: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean S(java.lang.String r8, java.lang.String r9, java.lang.String r10, android.graphics.Bitmap.CompressFormat r11, int r12) {
        /*
            r7 = this;
            if (r12 < 0) goto L_0x0006
            r0 = 100
            if (r12 <= r0) goto L_0x0008
        L_0x0006:
            r12 = 50
        L_0x0008:
            long r0 = java.lang.System.currentTimeMillis()
            java.io.File r2 = android.os.Environment.getExternalStorageDirectory()
            java.io.File r3 = new java.io.File
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r2 = r2.getAbsolutePath()
            r4.append(r2)
            java.lang.String r2 = "/DCIM/"
            r4.append(r2)
            r4.append(r9)
            java.lang.String r9 = r4.toString()
            r3.<init>(r9)
            boolean r9 = r3.exists()
            r2 = 0
            if (r9 != 0) goto L_0x003b
            boolean r9 = r3.mkdirs()
            if (r9 != 0) goto L_0x003b
            return r2
        L_0x003b:
            int[] r9 = com.github.mikephil.charting.charts.Chart.b.f20448a
            int r4 = r11.ordinal()
            r9 = r9[r4]
            r4 = 1
            if (r9 == r4) goto L_0x0071
            r5 = 2
            if (r9 == r5) goto L_0x0061
            java.lang.String r9 = ".jpg"
            boolean r5 = r8.endsWith(r9)
            java.lang.String r6 = "image/jpeg"
            if (r5 != 0) goto L_0x008a
            java.lang.String r5 = ".jpeg"
            boolean r5 = r8.endsWith(r5)
            if (r5 != 0) goto L_0x008a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            goto L_0x0080
        L_0x0061:
            java.lang.String r9 = ".webp"
            boolean r5 = r8.endsWith(r9)
            java.lang.String r6 = "image/webp"
            if (r5 != 0) goto L_0x008a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            goto L_0x0080
        L_0x0071:
            java.lang.String r9 = ".png"
            boolean r5 = r8.endsWith(r9)
            java.lang.String r6 = "image/png"
            if (r5 != 0) goto L_0x008a
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
        L_0x0080:
            r5.append(r8)
            r5.append(r9)
            java.lang.String r8 = r5.toString()
        L_0x008a:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r3 = r3.getAbsolutePath()
            r9.append(r3)
            java.lang.String r3 = "/"
            r9.append(r3)
            r9.append(r8)
            java.lang.String r9 = r9.toString()
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch:{ IOException -> 0x010b }
            r3.<init>(r9)     // Catch:{ IOException -> 0x010b }
            android.graphics.Bitmap r5 = r7.getChartBitmap()     // Catch:{ IOException -> 0x010b }
            r5.compress(r11, r12, r3)     // Catch:{ IOException -> 0x010b }
            r3.flush()     // Catch:{ IOException -> 0x010b }
            r3.close()     // Catch:{ IOException -> 0x010b }
            java.io.File r11 = new java.io.File
            r11.<init>(r9)
            long r11 = r11.length()
            android.content.ContentValues r3 = new android.content.ContentValues
            r5 = 8
            r3.<init>(r5)
            java.lang.String r5 = "title"
            r3.put(r5, r8)
            java.lang.String r5 = "_display_name"
            r3.put(r5, r8)
            java.lang.String r8 = "date_added"
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r3.put(r8, r0)
            java.lang.String r8 = "mime_type"
            r3.put(r8, r6)
            java.lang.String r8 = "description"
            r3.put(r8, r10)
            java.lang.String r8 = "orientation"
            java.lang.Integer r10 = java.lang.Integer.valueOf(r2)
            r3.put(r8, r10)
            java.lang.String r8 = "_data"
            r3.put(r8, r9)
            java.lang.String r8 = "_size"
            java.lang.Long r9 = java.lang.Long.valueOf(r11)
            r3.put(r8, r9)
            android.content.Context r8 = r7.getContext()
            android.content.ContentResolver r8 = r8.getContentResolver()
            android.net.Uri r9 = android.provider.MediaStore.Images.Media.EXTERNAL_CONTENT_URI
            android.net.Uri r8 = r8.insert(r9, r3)
            if (r8 == 0) goto L_0x010a
            r2 = r4
        L_0x010a:
            return r2
        L_0x010b:
            r8 = move-exception
            r8.printStackTrace()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.github.mikephil.charting.charts.Chart.S(java.lang.String, java.lang.String, java.lang.String, android.graphics.Bitmap$CompressFormat, int):boolean");
    }

    public boolean T(String str, String str2) {
        Bitmap chartBitmap = getChartBitmap();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(Environment.getExternalStorageDirectory().getPath() + str2 + com.tplink.tpm5.component.more.wan.b.K + str + ".png");
            chartBitmap.compress(Bitmap.CompressFormat.PNG, 40, fileOutputStream);
            fileOutputStream.close();
            return true;
        } catch (Exception e10) {
            e10.printStackTrace();
            return false;
        }
    }

    /* access modifiers changed from: protected */
    public void U(float f10, float f11) {
        T t10 = this.f20422b;
        this.f20426f.m(com.github.mikephil.charting.utils.k.r((t10 == null || t10.r() < 2) ? Math.max(Math.abs(f10), Math.abs(f11)) : Math.abs(f11 - f10)));
    }

    public boolean W() {
        d[] dVarArr = this.A;
        return (dVarArr == null || dVarArr.length <= 0 || dVarArr[0] == null) ? false : true;
    }

    public void g(Runnable runnable) {
        if (this.f20440t.B()) {
            post(runnable);
        } else {
            this.E.add(runnable);
        }
    }

    public com.github.mikephil.charting.animation.a getAnimator() {
        return this.f20441u;
    }

    public com.github.mikephil.charting.utils.g getCenter() {
        return com.github.mikephil.charting.utils.g.c(((float) getWidth()) / 2.0f, ((float) getHeight()) / 2.0f);
    }

    public com.github.mikephil.charting.utils.g getCenterOfView() {
        return getCenter();
    }

    public com.github.mikephil.charting.utils.g getCenterOffsets() {
        return this.f20440t.p();
    }

    public Bitmap getChartBitmap() {
        Bitmap createBitmap = Bitmap.createBitmap(getWidth(), getHeight(), Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(createBitmap);
        Drawable background = getBackground();
        if (background != null) {
            background.draw(canvas);
        } else {
            canvas.drawColor(-1);
        }
        draw(canvas);
        return createBitmap;
    }

    public RectF getContentRect() {
        return this.f20440t.q();
    }

    public T getData() {
        return this.f20422b;
    }

    public com.github.mikephil.charting.formatter.l getDefaultValueFormatter() {
        return this.f20426f;
    }

    public c getDescription() {
        return this.f20431k;
    }

    public float getDragDecelerationFrictionCoef() {
        return this.f20425e;
    }

    public float getExtraBottomOffset() {
        return this.f20444x;
    }

    public float getExtraLeftOffset() {
        return this.f20445y;
    }

    public float getExtraRightOffset() {
        return this.f20443w;
    }

    public float getExtraTopOffset() {
        return this.f20442v;
    }

    public d[] getHighlighted() {
        return this.A;
    }

    public f getHighlighter() {
        return this.f20439s;
    }

    public ArrayList<Runnable> getJobs() {
        return this.E;
    }

    public Legend getLegend() {
        return this.f20432l;
    }

    public i getLegendRenderer() {
        return this.f20437q;
    }

    public com.github.mikephil.charting.components.d getMarker() {
        return this.D;
    }

    @Deprecated
    public com.github.mikephil.charting.components.d getMarkerView() {
        return getMarker();
    }

    public float getMaxHighlightDistance() {
        return this.B;
    }

    public com.github.mikephil.charting.listener.b getOnChartGestureListener() {
        return this.f20436p;
    }

    public ChartTouchListener getOnTouchListener() {
        return this.f20434n;
    }

    public g getRenderer() {
        return this.f20438r;
    }

    public l getViewPortHandler() {
        return this.f20440t;
    }

    public XAxis getXAxis() {
        return this.f20429i;
    }

    public float getXChartMax() {
        return this.f20429i.G;
    }

    public float getXChartMin() {
        return this.f20429i.H;
    }

    public float getXRange() {
        return this.f20429i.I;
    }

    public float getYMax() {
        return this.f20422b.z();
    }

    public float getYMin() {
        return this.f20422b.B();
    }

    @RequiresApi(11)
    public void h(int i10) {
        this.f20441u.a(i10);
    }

    @RequiresApi(11)
    public void i(int i10, b.c0 c0Var) {
        this.f20441u.b(i10, c0Var);
    }

    @RequiresApi(11)
    public void j(int i10, int i11) {
        this.f20441u.c(i10, i11);
    }

    @RequiresApi(11)
    public void k(int i10, int i11, b.c0 c0Var) {
        this.f20441u.d(i10, i11, c0Var);
    }

    @RequiresApi(11)
    public void l(int i10, int i11, b.c0 c0Var, b.c0 c0Var2) {
        this.f20441u.e(i10, i11, c0Var, c0Var2);
    }

    @RequiresApi(11)
    public void m(int i10) {
        this.f20441u.f(i10);
    }

    @RequiresApi(11)
    public void n(int i10, b.c0 c0Var) {
        this.f20441u.g(i10, c0Var);
    }

    /* access modifiers changed from: protected */
    public abstract void o();

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.F) {
            V(this);
        }
    }

    /* access modifiers changed from: protected */
    public void onDraw(Canvas canvas) {
        if (this.f20422b == null) {
            if (!TextUtils.isEmpty(this.f20435o)) {
                com.github.mikephil.charting.utils.g center = getCenter();
                canvas.drawText(this.f20435o, center.f20847c, center.f20848d, this.f20428h);
            }
        } else if (!this.f20446z) {
            p();
            this.f20446z = true;
        }
    }

    /* access modifiers changed from: protected */
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            getChildAt(i14).layout(i10, i11, i12, i13);
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int e10 = (int) com.github.mikephil.charting.utils.k.e(50.0f);
        setMeasuredDimension(Math.max(getSuggestedMinimumWidth(), View.resolveSize(e10, i10)), Math.max(getSuggestedMinimumHeight(), View.resolveSize(e10, i11)));
    }

    /* access modifiers changed from: protected */
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        if (this.f20421a) {
            Log.i(G, "OnSizeChanged()");
        }
        if (i10 > 0 && i11 > 0 && i10 < 10000 && i11 < 10000) {
            if (this.f20421a) {
                Log.i(G, "Setting chart dimens, width: " + i10 + ", height: " + i11);
            }
            this.f20440t.V((float) i10, (float) i11);
        } else if (this.f20421a) {
            Log.w(G, "*Avoiding* setting chart dimens! width: " + i10 + ", height: " + i11);
        }
        O();
        Iterator<Runnable> it2 = this.E.iterator();
        while (it2.hasNext()) {
            post(it2.next());
        }
        this.E.clear();
        super.onSizeChanged(i10, i11, i12, i13);
    }

    /* access modifiers changed from: protected */
    public abstract void p();

    public void q() {
        this.f20422b = null;
        this.f20446z = false;
        this.A = null;
        this.f20434n.f((d) null);
        invalidate();
    }

    public void r() {
        this.E.clear();
    }

    public void s() {
        this.f20422b.h();
        invalidate();
    }

    public void setData(T t10) {
        this.f20422b = t10;
        this.f20446z = false;
        if (t10 != null) {
            U(t10.B(), t10.z());
            for (e eVar : this.f20422b.q()) {
                if (eVar.J0() || eVar.u() == this.f20426f) {
                    eVar.N0(this.f20426f);
                }
            }
            O();
            if (this.f20421a) {
                Log.i(G, "Data is set.");
            }
        }
    }

    public void setDescription(c cVar) {
        this.f20431k = cVar;
    }

    public void setDragDecelerationEnabled(boolean z10) {
        this.f20424d = z10;
    }

    public void setDragDecelerationFrictionCoef(float f10) {
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        if (f10 >= 1.0f) {
            f10 = 0.999f;
        }
        this.f20425e = f10;
    }

    @Deprecated
    public void setDrawMarkerViews(boolean z10) {
        setDrawMarkers(z10);
    }

    public void setDrawMarkers(boolean z10) {
        this.C = z10;
    }

    public void setExtraBottomOffset(float f10) {
        this.f20444x = com.github.mikephil.charting.utils.k.e(f10);
    }

    public void setExtraLeftOffset(float f10) {
        this.f20445y = com.github.mikephil.charting.utils.k.e(f10);
    }

    public void setExtraOffsets(float f10, float f11, float f12, float f13) {
        setExtraLeftOffset(f10);
        setExtraTopOffset(f11);
        setExtraRightOffset(f12);
        setExtraBottomOffset(f13);
    }

    public void setExtraRightOffset(float f10) {
        this.f20443w = com.github.mikephil.charting.utils.k.e(f10);
    }

    public void setExtraTopOffset(float f10) {
        this.f20442v = com.github.mikephil.charting.utils.k.e(f10);
    }

    public void setHardwareAccelerationEnabled(boolean z10) {
        setLayerType(z10 ? 2 : 1, (Paint) null);
    }

    public void setHighlightPerTapEnabled(boolean z10) {
        this.f20423c = z10;
    }

    public void setHighlighter(com.github.mikephil.charting.highlight.b bVar) {
        this.f20439s = bVar;
    }

    /* access modifiers changed from: protected */
    public void setLastHighlighted(d[] dVarArr) {
        d dVar;
        if (dVarArr == null || dVarArr.length <= 0 || (dVar = dVarArr[0]) == null) {
            this.f20434n.f((d) null);
        } else {
            this.f20434n.f(dVar);
        }
    }

    public void setLogEnabled(boolean z10) {
        this.f20421a = z10;
    }

    public void setMarker(com.github.mikephil.charting.components.d dVar) {
        this.D = dVar;
    }

    @Deprecated
    public void setMarkerView(com.github.mikephil.charting.components.d dVar) {
        setMarker(dVar);
    }

    public void setMaxHighlightDistance(float f10) {
        this.B = com.github.mikephil.charting.utils.k.e(f10);
    }

    public void setNoDataText(String str) {
        this.f20435o = str;
    }

    public void setNoDataTextColor(int i10) {
        this.f20428h.setColor(i10);
    }

    public void setNoDataTextTypeface(Typeface typeface) {
        this.f20428h.setTypeface(typeface);
    }

    public void setOnChartGestureListener(com.github.mikephil.charting.listener.b bVar) {
        this.f20436p = bVar;
    }

    public void setOnChartValueSelectedListener(com.github.mikephil.charting.listener.c cVar) {
        this.f20433m = cVar;
    }

    public void setOnTouchListener(ChartTouchListener chartTouchListener) {
        this.f20434n = chartTouchListener;
    }

    public void setPaint(Paint paint, int i10) {
        if (i10 == 7) {
            this.f20428h = paint;
        } else if (i10 == 11) {
            this.f20427g = paint;
        }
    }

    public void setRenderer(g gVar) {
        if (gVar != null) {
            this.f20438r = gVar;
        }
    }

    public void setTouchEnabled(boolean z10) {
        this.f20430j = z10;
    }

    public void setUnbindEnabled(boolean z10) {
        this.F = z10;
    }

    public void t() {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }

    /* access modifiers changed from: protected */
    public void u(Canvas canvas) {
        float f10;
        float f11;
        c cVar = this.f20431k;
        if (cVar != null && cVar.f()) {
            com.github.mikephil.charting.utils.g m10 = this.f20431k.m();
            this.f20427g.setTypeface(this.f20431k.c());
            this.f20427g.setTextSize(this.f20431k.b());
            this.f20427g.setColor(this.f20431k.a());
            this.f20427g.setTextAlign(this.f20431k.o());
            if (m10 == null) {
                f11 = (((float) getWidth()) - this.f20440t.Q()) - this.f20431k.d();
                f10 = (((float) getHeight()) - this.f20440t.O()) - this.f20431k.e();
            } else {
                float f12 = m10.f20847c;
                f10 = m10.f20848d;
                f11 = f12;
            }
            canvas.drawText(this.f20431k.n(), f11, f10, this.f20427g);
        }
    }

    /* access modifiers changed from: protected */
    public void v(Canvas canvas) {
        if (this.D != null && K() && W()) {
            int i10 = 0;
            while (true) {
                d[] dVarArr = this.A;
                if (i10 < dVarArr.length) {
                    d dVar = dVarArr[i10];
                    e k10 = this.f20422b.k(dVar.d());
                    Entry s10 = this.f20422b.s(this.A[i10]);
                    int g10 = k10.g(s10);
                    if (s10 != null && ((float) g10) <= ((float) k10.f1()) * this.f20441u.h()) {
                        float[] y10 = y(dVar);
                        if (this.f20440t.G(y10[0], y10[1])) {
                            this.D.c(s10, dVar);
                            this.D.a(canvas, y10[0], y10[1]);
                        }
                    }
                    i10++;
                } else {
                    return;
                }
            }
        }
    }

    public void w() {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
    }

    public d x(float f10, float f11) {
        if (this.f20422b != null) {
            return getHighlighter().a(f10, f11);
        }
        Log.e(G, "Can't select by touch. No data set.");
        return null;
    }

    /* access modifiers changed from: protected */
    public float[] y(d dVar) {
        return new float[]{dVar.e(), dVar.f()};
    }

    public Paint z(int i10) {
        if (i10 == 7) {
            return this.f20428h;
        }
        if (i10 != 11) {
            return null;
        }
        return this.f20427g;
    }
}
