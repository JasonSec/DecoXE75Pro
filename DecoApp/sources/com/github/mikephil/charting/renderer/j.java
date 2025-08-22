package com.github.mikephil.charting.renderer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathEffect;
import android.graphics.drawable.Drawable;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.data.m;
import com.github.mikephil.charting.highlight.d;
import com.github.mikephil.charting.renderer.c;
import com.github.mikephil.charting.utils.i;
import com.github.mikephil.charting.utils.k;
import com.github.mikephil.charting.utils.l;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import l2.g;
import m2.e;
import m2.f;

public class j extends k {

    /* renamed from: i  reason: collision with root package name */
    protected g f20762i;

    /* renamed from: j  reason: collision with root package name */
    protected Paint f20763j;

    /* renamed from: k  reason: collision with root package name */
    protected WeakReference<Bitmap> f20764k;

    /* renamed from: l  reason: collision with root package name */
    protected Canvas f20765l;

    /* renamed from: m  reason: collision with root package name */
    protected Bitmap.Config f20766m = Bitmap.Config.ARGB_8888;

    /* renamed from: n  reason: collision with root package name */
    protected Path f20767n = new Path();

    /* renamed from: o  reason: collision with root package name */
    protected Path f20768o = new Path();

    /* renamed from: p  reason: collision with root package name */
    private float[] f20769p = new float[4];

    /* renamed from: q  reason: collision with root package name */
    protected Path f20770q = new Path();

    /* renamed from: r  reason: collision with root package name */
    private HashMap<e, b> f20771r = new HashMap<>();

    /* renamed from: s  reason: collision with root package name */
    private float[] f20772s = new float[2];

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f20773a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                com.github.mikephil.charting.data.LineDataSet$Mode[] r0 = com.github.mikephil.charting.data.LineDataSet.Mode.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f20773a = r0
                com.github.mikephil.charting.data.LineDataSet$Mode r1 = com.github.mikephil.charting.data.LineDataSet.Mode.LINEAR     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f20773a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.github.mikephil.charting.data.LineDataSet$Mode r1 = com.github.mikephil.charting.data.LineDataSet.Mode.STEPPED     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f20773a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.github.mikephil.charting.data.LineDataSet$Mode r1 = com.github.mikephil.charting.data.LineDataSet.Mode.CUBIC_BEZIER     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f20773a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.github.mikephil.charting.data.LineDataSet$Mode r1 = com.github.mikephil.charting.data.LineDataSet.Mode.HORIZONTAL_BEZIER     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.github.mikephil.charting.renderer.j.a.<clinit>():void");
        }
    }

    private class b {

        /* renamed from: a  reason: collision with root package name */
        private Path f20774a;

        /* renamed from: b  reason: collision with root package name */
        private Bitmap[] f20775b;

        private b() {
            this.f20774a = new Path();
        }

        /* synthetic */ b(j jVar, a aVar) {
            this();
        }

        /* access modifiers changed from: protected */
        public void a(f fVar, boolean z10, boolean z11) {
            int d02 = fVar.d0();
            float B0 = fVar.B0();
            float j12 = fVar.j1();
            for (int i10 = 0; i10 < d02; i10++) {
                int i11 = (int) (((double) B0) * 2.1d);
                Bitmap createBitmap = Bitmap.createBitmap(i11, i11, Bitmap.Config.ARGB_4444);
                Canvas canvas = new Canvas(createBitmap);
                this.f20775b[i10] = createBitmap;
                j.this.f20747c.setColor(fVar.e1(i10));
                if (z11) {
                    this.f20774a.reset();
                    this.f20774a.addCircle(B0, B0, B0, Path.Direction.CW);
                    this.f20774a.addCircle(B0, B0, j12, Path.Direction.CCW);
                    canvas.drawPath(this.f20774a, j.this.f20747c);
                } else {
                    canvas.drawCircle(B0, B0, B0, j.this.f20747c);
                    if (z10) {
                        canvas.drawCircle(B0, B0, j12, j.this.f20763j);
                    }
                }
            }
        }

        /* access modifiers changed from: protected */
        public Bitmap b(int i10) {
            Bitmap[] bitmapArr = this.f20775b;
            return bitmapArr[i10 % bitmapArr.length];
        }

        /* access modifiers changed from: protected */
        public boolean c(f fVar) {
            int d02 = fVar.d0();
            Bitmap[] bitmapArr = this.f20775b;
            if (bitmapArr == null) {
                this.f20775b = new Bitmap[d02];
                return true;
            } else if (bitmapArr.length == d02) {
                return false;
            } else {
                this.f20775b = new Bitmap[d02];
                return true;
            }
        }
    }

    public j(g gVar, com.github.mikephil.charting.animation.a aVar, l lVar) {
        super(aVar, lVar);
        this.f20762i = gVar;
        Paint paint = new Paint(1);
        this.f20763j = paint;
        paint.setStyle(Paint.Style.FILL);
        this.f20763j.setColor(-1);
    }

    private void y(f fVar, int i10, int i11, Path path) {
        float a10 = fVar.j0().a(fVar, this.f20762i);
        float i12 = this.f20746b.i();
        boolean z10 = fVar.a() == LineDataSet.Mode.STEPPED;
        path.reset();
        Entry w10 = fVar.w(i10);
        path.moveTo(w10.o(), a10);
        path.lineTo(w10.o(), w10.d() * i12);
        int i13 = i10 + 1;
        Entry entry = null;
        while (i13 <= i11) {
            entry = fVar.w(i13);
            if (z10) {
                path.lineTo(entry.o(), w10.d() * i12);
            }
            path.lineTo(entry.o(), entry.d() * i12);
            i13++;
            w10 = entry;
        }
        if (entry != null) {
            path.lineTo(entry.o(), a10);
        }
        path.close();
    }

    public void A() {
        Canvas canvas = this.f20765l;
        if (canvas != null) {
            canvas.setBitmap((Bitmap) null);
            this.f20765l = null;
        }
        WeakReference<Bitmap> weakReference = this.f20764k;
        if (weakReference != null) {
            Bitmap bitmap = weakReference.get();
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.f20764k.clear();
            this.f20764k = null;
        }
    }

    public void B(Bitmap.Config config) {
        this.f20766m = config;
        A();
    }

    public void b(Canvas canvas) {
        int o10 = (int) this.f20800a.o();
        int n10 = (int) this.f20800a.n();
        WeakReference<Bitmap> weakReference = this.f20764k;
        Bitmap bitmap = weakReference == null ? null : weakReference.get();
        if (!(bitmap != null && bitmap.getWidth() == o10 && bitmap.getHeight() == n10)) {
            if (o10 > 0 && n10 > 0) {
                bitmap = Bitmap.createBitmap(o10, n10, this.f20766m);
                this.f20764k = new WeakReference<>(bitmap);
                this.f20765l = new Canvas(bitmap);
            } else {
                return;
            }
        }
        bitmap.eraseColor(0);
        for (f fVar : this.f20762i.getLineData().q()) {
            if (fVar.isVisible()) {
                u(canvas, fVar);
            }
        }
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.f20747c);
    }

    public void c(Canvas canvas) {
        r(canvas);
    }

    public void d(Canvas canvas, d[] dVarArr) {
        m lineData = this.f20762i.getLineData();
        for (d dVar : dVarArr) {
            f fVar = (f) lineData.k(dVar.d());
            if (fVar != null && fVar.i1()) {
                Entry n02 = fVar.n0(dVar.h(), dVar.j());
                if (l(n02, fVar)) {
                    com.github.mikephil.charting.utils.f f10 = this.f20762i.a(fVar.U()).f(n02.o(), n02.d() * this.f20746b.i());
                    dVar.n((float) f10.f20843c, (float) f10.f20844d);
                    n(canvas, (float) f10.f20843c, (float) f10.f20844d, fVar);
                }
            }
        }
    }

    public void e(Canvas canvas, String str, float f10, float f11, int i10) {
        this.f20750f.setColor(i10);
        canvas.drawText(str, f10, f11, this.f20750f);
    }

    public void f(Canvas canvas) {
        int i10;
        f fVar;
        Entry entry;
        if (k(this.f20762i)) {
            List q10 = this.f20762i.getLineData().q();
            for (int i11 = 0; i11 < q10.size(); i11++) {
                f fVar2 = (f) q10.get(i11);
                if (m(fVar2) && fVar2.f1() >= 1) {
                    a(fVar2);
                    i a10 = this.f20762i.a(fVar2.U());
                    int B0 = (int) (fVar2.B0() * 1.75f);
                    if (!fVar2.h1()) {
                        B0 /= 2;
                    }
                    int i12 = B0;
                    this.f20727g.a(this.f20762i, fVar2);
                    float h10 = this.f20746b.h();
                    float i13 = this.f20746b.i();
                    c.a aVar = this.f20727g;
                    float[] c10 = a10.c(fVar2, h10, i13, aVar.f20728a, aVar.f20729b);
                    com.github.mikephil.charting.formatter.l u10 = fVar2.u();
                    com.github.mikephil.charting.utils.g d10 = com.github.mikephil.charting.utils.g.d(fVar2.g1());
                    d10.f20847c = k.e(d10.f20847c);
                    d10.f20848d = k.e(d10.f20848d);
                    int i14 = 0;
                    while (i14 < c10.length) {
                        float f10 = c10[i14];
                        float f11 = c10[i14 + 1];
                        if (!this.f20800a.J(f10)) {
                            break;
                        }
                        if (!this.f20800a.I(f10) || !this.f20800a.M(f11)) {
                            i10 = i12;
                            fVar = fVar2;
                        } else {
                            int i15 = i14 / 2;
                            Entry w10 = fVar2.w(this.f20727g.f20728a + i15);
                            if (fVar2.S()) {
                                entry = w10;
                                i10 = i12;
                                fVar = fVar2;
                                e(canvas, u10.j(w10), f10, f11 - ((float) i12), fVar2.E(i15));
                            } else {
                                entry = w10;
                                i10 = i12;
                                fVar = fVar2;
                            }
                            if (entry.c() != null && fVar.p0()) {
                                Drawable c11 = entry.c();
                                k.k(canvas, c11, (int) (f10 + d10.f20847c), (int) (f11 + d10.f20848d), c11.getIntrinsicWidth(), c11.getIntrinsicHeight());
                            }
                        }
                        i14 += 2;
                        fVar2 = fVar;
                        i12 = i10;
                    }
                    com.github.mikephil.charting.utils.g.h(d10);
                }
            }
        }
    }

    public void j() {
    }

    /* access modifiers changed from: protected */
    public void r(Canvas canvas) {
        b bVar;
        Bitmap b10;
        this.f20747c.setStyle(Paint.Style.FILL);
        float i10 = this.f20746b.i();
        float[] fArr = this.f20772s;
        boolean z10 = false;
        float f10 = 0.0f;
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        List q10 = this.f20762i.getLineData().q();
        int i11 = 0;
        while (i11 < q10.size()) {
            f fVar = (f) q10.get(i11);
            if (fVar.isVisible() && fVar.h1() && fVar.f1() != 0) {
                this.f20763j.setColor(fVar.n());
                i a10 = this.f20762i.a(fVar.U());
                this.f20727g.a(this.f20762i, fVar);
                float B0 = fVar.B0();
                float j12 = fVar.j1();
                boolean z11 = (!fVar.q1() || j12 >= B0 || j12 <= f10) ? z10 : true;
                boolean z12 = (!z11 || fVar.n() != 1122867) ? z10 : true;
                if (this.f20771r.containsKey(fVar)) {
                    bVar = this.f20771r.get(fVar);
                } else {
                    bVar = new b(this, (a) null);
                    this.f20771r.put(fVar, bVar);
                }
                if (bVar.c(fVar)) {
                    bVar.a(fVar, z11, z12);
                }
                c.a aVar = this.f20727g;
                int i12 = aVar.f20730c;
                int i13 = aVar.f20728a;
                int i14 = i12 + i13;
                char c10 = z10;
                while (i13 <= i14) {
                    Entry w10 = fVar.w(i13);
                    if (w10 == null) {
                        break;
                    }
                    this.f20772s[c10] = w10.o();
                    this.f20772s[1] = w10.d() * i10;
                    a10.o(this.f20772s);
                    if (!this.f20800a.J(this.f20772s[c10])) {
                        break;
                    }
                    if (!this.f20800a.I(this.f20772s[c10]) || !this.f20800a.M(this.f20772s[1]) || (b10 = bVar.b(i13)) == null) {
                        Canvas canvas2 = canvas;
                    } else {
                        float[] fArr2 = this.f20772s;
                        canvas.drawBitmap(b10, fArr2[c10] - B0, fArr2[1] - B0, (Paint) null);
                    }
                    i13++;
                    c10 = 0;
                }
            }
            Canvas canvas3 = canvas;
            i11++;
            z10 = false;
            f10 = 0.0f;
        }
    }

    /* access modifiers changed from: protected */
    public void s(f fVar) {
        f fVar2 = fVar;
        float i10 = this.f20746b.i();
        i a10 = this.f20762i.a(fVar.U());
        this.f20727g.a(this.f20762i, fVar2);
        float r10 = fVar.r();
        this.f20767n.reset();
        c.a aVar = this.f20727g;
        if (aVar.f20730c >= 1) {
            int i11 = aVar.f20728a + 1;
            Entry w10 = fVar2.w(Math.max(i11 - 2, 0));
            Entry w11 = fVar2.w(Math.max(i11 - 1, 0));
            if (w11 != null) {
                this.f20767n.moveTo(w11.o(), w11.d() * i10);
                int i12 = this.f20727g.f20728a + 1;
                int i13 = -1;
                Entry entry = w11;
                while (true) {
                    c.a aVar2 = this.f20727g;
                    if (i12 > aVar2.f20730c + aVar2.f20728a) {
                        break;
                    }
                    if (i13 != i12) {
                        w11 = fVar2.w(i12);
                    }
                    int i14 = i12 + 1;
                    if (i14 < fVar.f1()) {
                        i12 = i14;
                    }
                    Entry w12 = fVar2.w(i12);
                    this.f20767n.cubicTo(entry.o() + ((w11.o() - w10.o()) * r10), (entry.d() + ((w11.d() - w10.d()) * r10)) * i10, w11.o() - ((w12.o() - entry.o()) * r10), (w11.d() - ((w12.d() - entry.d()) * r10)) * i10, w11.o(), w11.d() * i10);
                    w10 = entry;
                    entry = w11;
                    w11 = w12;
                    int i15 = i12;
                    i12 = i14;
                    i13 = i15;
                }
            } else {
                return;
            }
        }
        if (fVar.C0()) {
            this.f20768o.reset();
            this.f20768o.addPath(this.f20767n);
            t(this.f20765l, fVar, this.f20768o, a10, this.f20727g);
        }
        this.f20747c.setColor(fVar.getColor());
        this.f20747c.setStyle(Paint.Style.STROKE);
        a10.l(this.f20767n);
        this.f20765l.drawPath(this.f20767n, this.f20747c);
        this.f20747c.setPathEffect((PathEffect) null);
    }

    /* access modifiers changed from: protected */
    public void t(Canvas canvas, f fVar, Path path, i iVar, c.a aVar) {
        float a10 = fVar.j0().a(fVar, this.f20762i);
        path.lineTo(fVar.w(aVar.f20728a + aVar.f20730c).o(), a10);
        path.lineTo(fVar.w(aVar.f20728a).o(), a10);
        path.close();
        iVar.l(path);
        Drawable t10 = fVar.t();
        if (t10 != null) {
            q(canvas, path, t10);
        } else {
            p(canvas, path, fVar.e0(), fVar.e());
        }
    }

    /* access modifiers changed from: protected */
    public void u(Canvas canvas, f fVar) {
        if (fVar.f1() >= 1) {
            this.f20747c.setStrokeWidth(fVar.i());
            this.f20747c.setPathEffect(fVar.v0());
            int i10 = a.f20773a[fVar.a().ordinal()];
            if (i10 == 3) {
                s(fVar);
            } else if (i10 != 4) {
                w(canvas, fVar);
            } else {
                v(fVar);
            }
            this.f20747c.setPathEffect((PathEffect) null);
        }
    }

    /* access modifiers changed from: protected */
    public void v(f fVar) {
        float i10 = this.f20746b.i();
        i a10 = this.f20762i.a(fVar.U());
        this.f20727g.a(this.f20762i, fVar);
        this.f20767n.reset();
        c.a aVar = this.f20727g;
        if (aVar.f20730c >= 1) {
            Entry w10 = fVar.w(aVar.f20728a);
            this.f20767n.moveTo(w10.o(), w10.d() * i10);
            int i11 = this.f20727g.f20728a + 1;
            while (true) {
                c.a aVar2 = this.f20727g;
                if (i11 > aVar2.f20730c + aVar2.f20728a) {
                    break;
                }
                Entry w11 = fVar.w(i11);
                float o10 = w10.o() + ((w11.o() - w10.o()) / 2.0f);
                this.f20767n.cubicTo(o10, w10.d() * i10, o10, w11.d() * i10, w11.o(), w11.d() * i10);
                i11++;
                w10 = w11;
            }
        }
        if (fVar.C0()) {
            this.f20768o.reset();
            this.f20768o.addPath(this.f20767n);
            t(this.f20765l, fVar, this.f20768o, a10, this.f20727g);
        }
        this.f20747c.setColor(fVar.getColor());
        this.f20747c.setStyle(Paint.Style.STROKE);
        a10.l(this.f20767n);
        this.f20765l.drawPath(this.f20767n, this.f20747c);
        this.f20747c.setPathEffect((PathEffect) null);
    }

    /* access modifiers changed from: protected */
    public void w(Canvas canvas, f fVar) {
        f fVar2 = fVar;
        int f12 = fVar.f1();
        boolean z10 = fVar.a() == LineDataSet.Mode.STEPPED;
        int i10 = z10 ? 4 : 2;
        i a10 = this.f20762i.a(fVar.U());
        float i11 = this.f20746b.i();
        this.f20747c.setStyle(Paint.Style.STROKE);
        Canvas canvas2 = fVar.l() ? this.f20765l : canvas;
        this.f20727g.a(this.f20762i, fVar2);
        if (fVar.C0() && f12 > 0) {
            x(canvas, fVar2, a10, this.f20727g);
        }
        if (fVar.I().size() > 1) {
            int i12 = i10 * 2;
            if (this.f20769p.length <= i12) {
                this.f20769p = new float[(i10 * 4)];
            }
            int i13 = this.f20727g.f20728a;
            while (true) {
                c.a aVar = this.f20727g;
                if (i13 > aVar.f20730c + aVar.f20728a) {
                    break;
                }
                Entry w10 = fVar2.w(i13);
                if (w10 != null) {
                    this.f20769p[0] = w10.o();
                    this.f20769p[1] = w10.d() * i11;
                    if (i13 < this.f20727g.f20729b) {
                        Entry w11 = fVar2.w(i13 + 1);
                        if (w11 == null) {
                            break;
                        }
                        float[] fArr = this.f20769p;
                        float o10 = w11.o();
                        if (z10) {
                            fArr[2] = o10;
                            float[] fArr2 = this.f20769p;
                            float f10 = fArr2[1];
                            fArr2[3] = f10;
                            fArr2[4] = fArr2[2];
                            fArr2[5] = f10;
                            fArr2[6] = w11.o();
                            this.f20769p[7] = w11.d() * i11;
                        } else {
                            fArr[2] = o10;
                            this.f20769p[3] = w11.d() * i11;
                        }
                    } else {
                        float[] fArr3 = this.f20769p;
                        fArr3[2] = fArr3[0];
                        fArr3[3] = fArr3[1];
                    }
                    a10.o(this.f20769p);
                    if (!this.f20800a.J(this.f20769p[0])) {
                        break;
                    } else if (this.f20800a.I(this.f20769p[2]) && (this.f20800a.K(this.f20769p[1]) || this.f20800a.H(this.f20769p[3]))) {
                        this.f20747c.setColor(fVar2.E0(i13));
                        canvas2.drawLines(this.f20769p, 0, i12, this.f20747c);
                    }
                }
                i13++;
            }
        } else {
            int i14 = f12 * i10;
            if (this.f20769p.length < Math.max(i14, i10) * 2) {
                this.f20769p = new float[(Math.max(i14, i10) * 4)];
            }
            if (fVar2.w(this.f20727g.f20728a) != null) {
                int i15 = this.f20727g.f20728a;
                int i16 = 0;
                while (true) {
                    c.a aVar2 = this.f20727g;
                    if (i15 > aVar2.f20730c + aVar2.f20728a) {
                        break;
                    }
                    Entry w12 = fVar2.w(i15 == 0 ? 0 : i15 - 1);
                    Entry w13 = fVar2.w(i15);
                    if (!(w12 == null || w13 == null)) {
                        int i17 = i16 + 1;
                        this.f20769p[i16] = w12.o();
                        int i18 = i17 + 1;
                        this.f20769p[i17] = w12.d() * i11;
                        if (z10) {
                            int i19 = i18 + 1;
                            this.f20769p[i18] = w13.o();
                            int i20 = i19 + 1;
                            this.f20769p[i19] = w12.d() * i11;
                            int i21 = i20 + 1;
                            this.f20769p[i20] = w13.o();
                            i18 = i21 + 1;
                            this.f20769p[i21] = w12.d() * i11;
                        }
                        int i22 = i18 + 1;
                        this.f20769p[i18] = w13.o();
                        this.f20769p[i22] = w13.d() * i11;
                        i16 = i22 + 1;
                    }
                    i15++;
                }
                if (i16 > 0) {
                    a10.o(this.f20769p);
                    this.f20747c.setColor(fVar.getColor());
                    canvas2.drawLines(this.f20769p, 0, Math.max((this.f20727g.f20730c + 1) * i10, i10) * 2, this.f20747c);
                }
            }
        }
        this.f20747c.setPathEffect((PathEffect) null);
    }

    /* access modifiers changed from: protected */
    public void x(Canvas canvas, f fVar, i iVar, c.a aVar) {
        int i10;
        int i11;
        Path path = this.f20770q;
        int i12 = aVar.f20728a;
        int i13 = aVar.f20730c + i12;
        int i14 = 0;
        do {
            i10 = (i14 * 128) + i12;
            i11 = i10 + 128;
            if (i11 > i13) {
                i11 = i13;
            }
            if (i10 <= i11) {
                y(fVar, i10, i11, path);
                iVar.l(path);
                Drawable t10 = fVar.t();
                if (t10 != null) {
                    q(canvas, path, t10);
                } else {
                    p(canvas, path, fVar.e0(), fVar.e());
                }
            }
            i14++;
        } while (i10 <= i11);
    }

    public Bitmap.Config z() {
        return this.f20766m;
    }
}
