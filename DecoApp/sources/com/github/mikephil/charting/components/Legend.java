package com.github.mikephil.charting.components;

import android.graphics.DashPathEffect;
import android.graphics.Paint;
import com.github.mikephil.charting.utils.c;
import com.github.mikephil.charting.utils.k;
import com.github.mikephil.charting.utils.l;
import java.util.ArrayList;
import java.util.List;

public class Legend extends b {
    public float A;
    private boolean B;
    private List<c> C;
    private List<Boolean> D;
    private List<c> E;

    /* renamed from: g  reason: collision with root package name */
    private e[] f20480g;

    /* renamed from: h  reason: collision with root package name */
    private e[] f20481h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f20482i;

    /* renamed from: j  reason: collision with root package name */
    private LegendHorizontalAlignment f20483j;

    /* renamed from: k  reason: collision with root package name */
    private LegendVerticalAlignment f20484k;

    /* renamed from: l  reason: collision with root package name */
    private LegendOrientation f20485l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f20486m;

    /* renamed from: n  reason: collision with root package name */
    private LegendDirection f20487n;

    /* renamed from: o  reason: collision with root package name */
    private LegendForm f20488o;

    /* renamed from: p  reason: collision with root package name */
    private float f20489p;

    /* renamed from: q  reason: collision with root package name */
    private float f20490q;

    /* renamed from: r  reason: collision with root package name */
    private DashPathEffect f20491r;

    /* renamed from: s  reason: collision with root package name */
    private float f20492s;

    /* renamed from: t  reason: collision with root package name */
    private float f20493t;

    /* renamed from: u  reason: collision with root package name */
    private float f20494u;

    /* renamed from: v  reason: collision with root package name */
    private float f20495v;

    /* renamed from: w  reason: collision with root package name */
    private float f20496w;

    /* renamed from: x  reason: collision with root package name */
    public float f20497x;

    /* renamed from: y  reason: collision with root package name */
    public float f20498y;

    /* renamed from: z  reason: collision with root package name */
    public float f20499z;

    public enum LegendDirection {
        LEFT_TO_RIGHT,
        RIGHT_TO_LEFT
    }

    public enum LegendForm {
        NONE,
        EMPTY,
        DEFAULT,
        SQUARE,
        CIRCLE,
        LINE
    }

    public enum LegendHorizontalAlignment {
        LEFT,
        CENTER,
        RIGHT
    }

    public enum LegendOrientation {
        HORIZONTAL,
        VERTICAL
    }

    public enum LegendVerticalAlignment {
        TOP,
        CENTER,
        BOTTOM
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f20500a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.github.mikephil.charting.components.Legend$LegendOrientation[] r0 = com.github.mikephil.charting.components.Legend.LegendOrientation.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f20500a = r0
                com.github.mikephil.charting.components.Legend$LegendOrientation r1 = com.github.mikephil.charting.components.Legend.LegendOrientation.VERTICAL     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f20500a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.github.mikephil.charting.components.Legend$LegendOrientation r1 = com.github.mikephil.charting.components.Legend.LegendOrientation.HORIZONTAL     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.github.mikephil.charting.components.Legend.a.<clinit>():void");
        }
    }

    public Legend() {
        this.f20480g = new e[0];
        this.f20482i = false;
        this.f20483j = LegendHorizontalAlignment.LEFT;
        this.f20484k = LegendVerticalAlignment.BOTTOM;
        this.f20485l = LegendOrientation.HORIZONTAL;
        this.f20486m = false;
        this.f20487n = LegendDirection.LEFT_TO_RIGHT;
        this.f20488o = LegendForm.SQUARE;
        this.f20489p = 8.0f;
        this.f20490q = 3.0f;
        this.f20491r = null;
        this.f20492s = 6.0f;
        this.f20493t = 0.0f;
        this.f20494u = 5.0f;
        this.f20495v = 3.0f;
        this.f20496w = 0.95f;
        this.f20497x = 0.0f;
        this.f20498y = 0.0f;
        this.f20499z = 0.0f;
        this.A = 0.0f;
        this.B = false;
        this.C = new ArrayList(16);
        this.D = new ArrayList(16);
        this.E = new ArrayList(16);
        this.f20535e = k.e(10.0f);
        this.f20532b = k.e(5.0f);
        this.f20533c = k.e(3.0f);
    }

    public Legend(e[] eVarArr) {
        this();
        if (eVarArr != null) {
            this.f20480g = eVarArr;
            return;
        }
        throw new IllegalArgumentException("entries array is NULL");
    }

    public float A(Paint paint) {
        float f10 = 0.0f;
        for (e eVar : this.f20480g) {
            String str = eVar.f20540a;
            if (str != null) {
                float a10 = (float) k.a(paint, str);
                if (a10 > f10) {
                    f10 = a10;
                }
            }
        }
        return f10;
    }

    public float B(Paint paint) {
        float e10 = k.e(this.f20494u);
        float f10 = 0.0f;
        float f11 = 0.0f;
        for (e eVar : this.f20480g) {
            float e11 = k.e(Float.isNaN(eVar.f20542c) ? this.f20489p : eVar.f20542c);
            if (e11 > f11) {
                f11 = e11;
            }
            String str = eVar.f20540a;
            if (str != null) {
                float d10 = (float) k.d(paint, str);
                if (d10 > f10) {
                    f10 = d10;
                }
            }
        }
        return f10 + f11 + e10;
    }

    public LegendOrientation C() {
        return this.f20485l;
    }

    public float D() {
        return this.f20495v;
    }

    public LegendVerticalAlignment E() {
        return this.f20484k;
    }

    public float F() {
        return this.f20492s;
    }

    public float G() {
        return this.f20493t;
    }

    public boolean H() {
        return this.f20486m;
    }

    public boolean I() {
        return this.f20482i;
    }

    public boolean J() {
        return this.B;
    }

    public void K() {
        this.f20482i = false;
    }

    public void L(List<e> list) {
        this.f20480g = (e[]) list.toArray(new e[list.size()]);
        this.f20482i = true;
    }

    public void M(e[] eVarArr) {
        this.f20480g = eVarArr;
        this.f20482i = true;
    }

    public void N(LegendDirection legendDirection) {
        this.f20487n = legendDirection;
    }

    public void O(boolean z10) {
        this.f20486m = z10;
    }

    public void P(List<e> list) {
        this.f20480g = (e[]) list.toArray(new e[list.size()]);
    }

    public void Q(List<e> list) {
        this.f20481h = (e[]) list.toArray(new e[list.size()]);
    }

    public void R(int[] iArr, String[] strArr) {
        LegendForm legendForm;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < Math.min(iArr.length, strArr.length); i10++) {
            e eVar = new e();
            int i11 = iArr[i10];
            eVar.f20545f = i11;
            eVar.f20540a = strArr[i10];
            if (i11 == 1122868 || i11 == 0) {
                legendForm = LegendForm.NONE;
            } else if (i11 == 1122867) {
                legendForm = LegendForm.EMPTY;
            } else {
                arrayList.add(eVar);
            }
            eVar.f20541b = legendForm;
            arrayList.add(eVar);
        }
        this.f20481h = (e[]) arrayList.toArray(new e[arrayList.size()]);
    }

    public void S(e[] eVarArr) {
        if (eVarArr == null) {
            eVarArr = new e[0];
        }
        this.f20481h = eVarArr;
    }

    public void T(LegendForm legendForm) {
        this.f20488o = legendForm;
    }

    public void U(DashPathEffect dashPathEffect) {
        this.f20491r = dashPathEffect;
    }

    public void V(float f10) {
        this.f20490q = f10;
    }

    public void W(float f10) {
        this.f20489p = f10;
    }

    public void X(float f10) {
        this.f20494u = f10;
    }

    public void Y(LegendHorizontalAlignment legendHorizontalAlignment) {
        this.f20483j = legendHorizontalAlignment;
    }

    public void Z(float f10) {
        this.f20496w = f10;
    }

    public void a0(LegendOrientation legendOrientation) {
        this.f20485l = legendOrientation;
    }

    public void b0(float f10) {
        this.f20495v = f10;
    }

    public void c0(LegendVerticalAlignment legendVerticalAlignment) {
        this.f20484k = legendVerticalAlignment;
    }

    public void d0(boolean z10) {
        this.B = z10;
    }

    public void e0(float f10) {
        this.f20492s = f10;
    }

    public void f0(float f10) {
        this.f20493t = f10;
    }

    public void m(Paint paint, l lVar) {
        float f10;
        float f11;
        float f12;
        Paint paint2 = paint;
        float e10 = k.e(this.f20489p);
        float e11 = k.e(this.f20495v);
        float e12 = k.e(this.f20494u);
        float e13 = k.e(this.f20492s);
        float e14 = k.e(this.f20493t);
        boolean z10 = this.B;
        e[] eVarArr = this.f20480g;
        int length = eVarArr.length;
        this.A = B(paint);
        this.f20499z = A(paint);
        int i10 = a.f20500a[this.f20485l.ordinal()];
        if (i10 == 1) {
            float f13 = e10;
            float f14 = e11;
            e[] eVarArr2 = eVarArr;
            float t10 = k.t(paint);
            float f15 = 0.0f;
            float f16 = 0.0f;
            float f17 = 0.0f;
            boolean z11 = false;
            for (int i11 = 0; i11 < length; i11++) {
                e eVar = eVarArr2[i11];
                boolean z12 = eVar.f20541b != LegendForm.NONE;
                float e15 = Float.isNaN(eVar.f20542c) ? f13 : k.e(eVar.f20542c);
                String str = eVar.f20540a;
                if (!z11) {
                    f17 = 0.0f;
                }
                if (z12) {
                    if (z11) {
                        f17 += f14;
                    }
                    f17 += e15;
                }
                if (str != null) {
                    if (z12 && !z11) {
                        f17 += e12;
                    } else if (z11) {
                        f15 = Math.max(f15, f17);
                        f16 += t10 + e14;
                        f17 = 0.0f;
                        z11 = false;
                    }
                    f17 += (float) k.d(paint2, str);
                    if (i11 < length - 1) {
                        f16 += t10 + e14;
                    }
                } else {
                    f17 += e15;
                    if (i11 < length - 1) {
                        f17 += f14;
                    }
                    z11 = true;
                }
                f15 = Math.max(f15, f17);
            }
            this.f20497x = f15;
            this.f20498y = f16;
        } else if (i10 == 2) {
            float t11 = k.t(paint);
            float v10 = k.v(paint) + e14;
            float k10 = lVar.k() * this.f20496w;
            this.D.clear();
            this.C.clear();
            this.E.clear();
            int i12 = 0;
            float f18 = 0.0f;
            int i13 = -1;
            float f19 = 0.0f;
            float f20 = 0.0f;
            while (i12 < length) {
                e eVar2 = eVarArr[i12];
                float f21 = e10;
                float f22 = e13;
                boolean z13 = eVar2.f20541b != LegendForm.NONE;
                float e16 = Float.isNaN(eVar2.f20542c) ? f21 : k.e(eVar2.f20542c);
                String str2 = eVar2.f20540a;
                e[] eVarArr3 = eVarArr;
                float f23 = v10;
                this.D.add(Boolean.FALSE);
                float f24 = i13 == -1 ? 0.0f : f19 + e11;
                if (str2 != null) {
                    f10 = e11;
                    this.C.add(k.b(paint2, str2));
                    f11 = f24 + (z13 ? e12 + e16 : 0.0f) + this.C.get(i12).f20839c;
                } else {
                    f10 = e11;
                    float f25 = e16;
                    this.C.add(c.b(0.0f, 0.0f));
                    f11 = f24 + (z13 ? f25 : 0.0f);
                    if (i13 == -1) {
                        i13 = i12;
                    }
                }
                if (str2 != null || i12 == length - 1) {
                    float f26 = f20;
                    int i14 = (f26 > 0.0f ? 1 : (f26 == 0.0f ? 0 : -1));
                    float f27 = i14 == 0 ? 0.0f : f22;
                    if (!z10 || i14 == 0 || k10 - f26 >= f27 + f11) {
                        f12 = f26 + f27 + f11;
                    } else {
                        this.E.add(c.b(f26, t11));
                        float max = Math.max(f18, f26);
                        this.D.set(i13 > -1 ? i13 : i12, Boolean.TRUE);
                        f18 = max;
                        f12 = f11;
                    }
                    if (i12 == length - 1) {
                        this.E.add(c.b(f12, t11));
                        f18 = Math.max(f18, f12);
                    }
                    f20 = f12;
                }
                if (str2 != null) {
                    i13 = -1;
                }
                i12++;
                e11 = f10;
                e10 = f21;
                e13 = f22;
                v10 = f23;
                f19 = f11;
                eVarArr = eVarArr3;
            }
            float f28 = v10;
            this.f20497x = f18;
            this.f20498y = (t11 * ((float) this.E.size())) + (f28 * ((float) (this.E.size() == 0 ? 0 : this.E.size() - 1)));
        }
        this.f20498y += this.f20533c;
        this.f20497x += this.f20532b;
    }

    public List<Boolean> n() {
        return this.D;
    }

    public List<c> o() {
        return this.C;
    }

    public List<c> p() {
        return this.E;
    }

    public LegendDirection q() {
        return this.f20487n;
    }

    public e[] r() {
        return this.f20480g;
    }

    public e[] s() {
        return this.f20481h;
    }

    public LegendForm t() {
        return this.f20488o;
    }

    public DashPathEffect u() {
        return this.f20491r;
    }

    public float v() {
        return this.f20490q;
    }

    public float w() {
        return this.f20489p;
    }

    public float x() {
        return this.f20494u;
    }

    public LegendHorizontalAlignment y() {
        return this.f20483j;
    }

    public float z() {
        return this.f20496w;
    }
}
