package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.motion.e;
import androidx.constraintlayout.core.motion.key.c;
import androidx.constraintlayout.core.motion.utils.d;
import androidx.constraintlayout.core.motion.utils.g;
import androidx.constraintlayout.core.motion.utils.u;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;
import java.util.HashMap;

public class n implements v {
    private static final int A = -1;
    private static final int B = -2;

    /* renamed from: q  reason: collision with root package name */
    public static final int f6431q = 0;

    /* renamed from: r  reason: collision with root package name */
    public static final int f6432r = 1;

    /* renamed from: s  reason: collision with root package name */
    public static final int f6433s = 2;

    /* renamed from: t  reason: collision with root package name */
    static final int f6434t = 0;

    /* renamed from: u  reason: collision with root package name */
    static final int f6435u = 1;

    /* renamed from: v  reason: collision with root package name */
    static final int f6436v = 2;

    /* renamed from: w  reason: collision with root package name */
    static final int f6437w = 3;

    /* renamed from: x  reason: collision with root package name */
    static final int f6438x = 4;

    /* renamed from: y  reason: collision with root package name */
    static final int f6439y = 5;

    /* renamed from: z  reason: collision with root package name */
    static final int f6440z = 6;

    /* renamed from: h  reason: collision with root package name */
    HashMap<Integer, HashMap<String, a>> f6441h = new HashMap<>();

    /* renamed from: i  reason: collision with root package name */
    private HashMap<String, b> f6442i = new HashMap<>();

    /* renamed from: j  reason: collision with root package name */
    u f6443j = new u();

    /* renamed from: k  reason: collision with root package name */
    private int f6444k = 0;

    /* renamed from: l  reason: collision with root package name */
    private String f6445l = null;

    /* renamed from: m  reason: collision with root package name */
    private d f6446m = null;

    /* renamed from: n  reason: collision with root package name */
    private int f6447n = 0;

    /* renamed from: o  reason: collision with root package name */
    private int f6448o = 400;

    /* renamed from: p  reason: collision with root package name */
    private float f6449p = 0.0f;

    static class a {

        /* renamed from: a  reason: collision with root package name */
        int f6450a;

        /* renamed from: b  reason: collision with root package name */
        String f6451b;

        /* renamed from: c  reason: collision with root package name */
        int f6452c;

        /* renamed from: d  reason: collision with root package name */
        float f6453d;

        /* renamed from: e  reason: collision with root package name */
        float f6454e;

        public a(String str, int i10, int i11, float f10, float f11) {
            this.f6451b = str;
            this.f6450a = i10;
            this.f6452c = i11;
            this.f6453d = f10;
            this.f6454e = f11;
        }
    }

    static class b {

        /* renamed from: a  reason: collision with root package name */
        o f6455a = new o();

        /* renamed from: b  reason: collision with root package name */
        o f6456b = new o();

        /* renamed from: c  reason: collision with root package name */
        o f6457c = new o();

        /* renamed from: d  reason: collision with root package name */
        androidx.constraintlayout.core.motion.b f6458d;

        /* renamed from: e  reason: collision with root package name */
        e f6459e = new e(this.f6455a);

        /* renamed from: f  reason: collision with root package name */
        e f6460f = new e(this.f6456b);

        /* renamed from: g  reason: collision with root package name */
        e f6461g = new e(this.f6457c);

        /* renamed from: h  reason: collision with root package name */
        g f6462h = new g();

        /* renamed from: i  reason: collision with root package name */
        int f6463i = -1;

        /* renamed from: j  reason: collision with root package name */
        int f6464j = -1;

        public b() {
            androidx.constraintlayout.core.motion.b bVar = new androidx.constraintlayout.core.motion.b(this.f6459e);
            this.f6458d = bVar;
            bVar.Y(this.f6459e);
            this.f6458d.W(this.f6460f);
        }

        public o a(int i10) {
            return i10 == 0 ? this.f6455a : i10 == 1 ? this.f6456b : this.f6457c;
        }

        public void b(int i10, int i11, float f10, n nVar) {
            this.f6463i = i11;
            this.f6464j = i10;
            this.f6458d.c0(i10, i11, 1.0f, System.nanoTime());
            o.n(i10, i11, this.f6457c, this.f6455a, this.f6456b, nVar, f10);
            this.f6457c.f6483q = f10;
            this.f6458d.P(this.f6461g, f10, System.nanoTime(), this.f6462h);
        }

        public void c(u uVar) {
            c cVar = new c();
            uVar.g(cVar);
            this.f6458d.e(cVar);
        }

        public void d(u uVar) {
            androidx.constraintlayout.core.motion.key.d dVar = new androidx.constraintlayout.core.motion.key.d();
            uVar.g(dVar);
            this.f6458d.e(dVar);
        }

        public void e(u uVar) {
            androidx.constraintlayout.core.motion.key.e eVar = new androidx.constraintlayout.core.motion.key.e();
            uVar.g(eVar);
            this.f6458d.e(eVar);
        }

        public void f(ConstraintWidget constraintWidget, int i10) {
            if (i10 == 0) {
                this.f6455a.C(constraintWidget);
                this.f6458d.Y(this.f6459e);
            } else if (i10 == 1) {
                this.f6456b.C(constraintWidget);
                this.f6458d.W(this.f6460f);
            }
            this.f6464j = -1;
        }
    }

    public static b D(int i10, String str) {
        switch (i10) {
            case -1:
                return new f(str);
            case 0:
                return new g();
            case 1:
                return new h();
            case 2:
                return new i();
            case 3:
                return new j();
            case 4:
                return new m();
            case 5:
                return new l();
            case 6:
                return new k();
            default:
                return null;
        }
    }

    private b K(String str) {
        return this.f6442i.get(str);
    }

    private b L(String str, ConstraintWidget constraintWidget, int i10) {
        b bVar = this.f6442i.get(str);
        if (bVar == null) {
            bVar = new b();
            this.f6443j.g(bVar.f6458d);
            this.f6442i.put(str, bVar);
            if (constraintWidget != null) {
                bVar.f(constraintWidget, i10);
            }
        }
        return bVar;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ float P(String str, float f10) {
        return (float) d.c(str).a((double) f10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ float Q(float f10) {
        return (float) d.c("standard").a((double) f10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ float R(float f10) {
        return (float) d.c("accelerate").a((double) f10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ float S(float f10) {
        return (float) d.c("decelerate").a((double) f10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ float T(float f10) {
        return (float) d.c("linear").a((double) f10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ float U(float f10) {
        return (float) d.c("anticipate").a((double) f10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ float V(float f10) {
        return (float) d.c("overshoot").a((double) f10);
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ float W(float f10) {
        return (float) d.c("spline(0.0, 0.2, 0.4, 0.6, 0.8 ,1.0, 0.8, 1.0, 0.9, 1.0)").a((double) f10);
    }

    public o A(ConstraintWidget constraintWidget) {
        return L(constraintWidget.f6553o, (ConstraintWidget) null, 2).f6457c;
    }

    public o B(String str) {
        b bVar = this.f6442i.get(str);
        if (bVar == null) {
            return null;
        }
        return bVar.f6457c;
    }

    public b C() {
        return D(this.f6444k, this.f6445l);
    }

    public int E(String str, float[] fArr, int[] iArr, int[] iArr2) {
        return this.f6442i.get(str).f6458d.i(fArr, iArr, iArr2);
    }

    public androidx.constraintlayout.core.motion.b F(String str) {
        return L(str, (ConstraintWidget) null, 0).f6458d;
    }

    public int G(o oVar) {
        int i10 = 0;
        for (int i11 = 0; i11 <= 100; i11++) {
            HashMap hashMap = this.f6441h.get(Integer.valueOf(i11));
            if (!(hashMap == null || ((a) hashMap.get(oVar.f6467a.f6553o)) == null)) {
                i10++;
            }
        }
        return i10;
    }

    public float[] H(String str) {
        float[] fArr = new float[124];
        this.f6442i.get(str).f6458d.j(fArr, 62);
        return fArr;
    }

    public o I(ConstraintWidget constraintWidget) {
        return L(constraintWidget.f6553o, (ConstraintWidget) null, 0).f6455a;
    }

    public o J(String str) {
        b bVar = this.f6442i.get(str);
        if (bVar == null) {
            return null;
        }
        return bVar.f6455a;
    }

    public boolean M() {
        return this.f6441h.size() > 0;
    }

    public void N(int i10, int i11, float f10) {
        d dVar = this.f6446m;
        if (dVar != null) {
            f10 = (float) dVar.a((double) f10);
        }
        for (String str : this.f6442i.keySet()) {
            this.f6442i.get(str).b(i10, i11, f10, this);
        }
    }

    public boolean O() {
        return this.f6442i.isEmpty();
    }

    public void X(u uVar) {
        uVar.f(this.f6443j);
        uVar.g(this);
    }

    public void Y(androidx.constraintlayout.core.widgets.d dVar, int i10) {
        ArrayList<ConstraintWidget> l22 = dVar.l2();
        int size = l22.size();
        for (int i11 = 0; i11 < size; i11++) {
            ConstraintWidget constraintWidget = l22.get(i11);
            L(constraintWidget.f6553o, (ConstraintWidget) null, i10).f(constraintWidget, i10);
        }
    }

    public int a(String str) {
        return 0;
    }

    public boolean b(int i10, float f10) {
        if (i10 != 706) {
            return false;
        }
        this.f6449p = f10;
        return false;
    }

    public boolean c(int i10, boolean z10) {
        return false;
    }

    public boolean d(int i10, String str) {
        if (i10 != 705) {
            return false;
        }
        this.f6445l = str;
        this.f6446m = d.c(str);
        return false;
    }

    public void m(int i10, String str, String str2, int i11) {
        L(str, (ConstraintWidget) null, i10).a(i10).c(str2, i11);
    }

    public void n(int i10, String str, String str2, float f10) {
        L(str, (ConstraintWidget) null, i10).a(i10).d(str2, f10);
    }

    public void o(String str, u uVar) {
        L(str, (ConstraintWidget) null, 0).c(uVar);
    }

    public void p(String str, u uVar) {
        L(str, (ConstraintWidget) null, 0).d(uVar);
    }

    public void q(String str, int i10, int i11, float f10, float f11) {
        u uVar = new u();
        uVar.b(v.g.f6263r, 2);
        uVar.b(100, i10);
        uVar.a(v.g.f6259n, f10);
        uVar.a(v.g.f6260o, f11);
        L(str, (ConstraintWidget) null, 0).e(uVar);
        a aVar = new a(str, i10, i11, f10, f11);
        HashMap hashMap = this.f6441h.get(Integer.valueOf(i10));
        if (hashMap == null) {
            hashMap = new HashMap();
            this.f6441h.put(Integer.valueOf(i10), hashMap);
        }
        hashMap.put(str, aVar);
    }

    public void r(String str, u uVar) {
        L(str, (ConstraintWidget) null, 0).e(uVar);
    }

    public void s() {
        this.f6442i.clear();
    }

    public boolean setValue(int i10, int i11) {
        return false;
    }

    public boolean t(String str) {
        return this.f6442i.containsKey(str);
    }

    public void u(o oVar, float[] fArr, float[] fArr2, float[] fArr3) {
        a aVar;
        int i10 = 0;
        for (int i11 = 0; i11 <= 100; i11++) {
            HashMap hashMap = this.f6441h.get(Integer.valueOf(i11));
            if (!(hashMap == null || (aVar = (a) hashMap.get(oVar.f6467a.f6553o)) == null)) {
                fArr[i10] = aVar.f6453d;
                fArr2[i10] = aVar.f6454e;
                fArr3[i10] = (float) aVar.f6450a;
                i10++;
            }
        }
    }

    public a v(String str, int i10) {
        a aVar;
        while (i10 <= 100) {
            HashMap hashMap = this.f6441h.get(Integer.valueOf(i10));
            if (hashMap != null && (aVar = (a) hashMap.get(str)) != null) {
                return aVar;
            }
            i10++;
        }
        return null;
    }

    public a w(String str, int i10) {
        a aVar;
        while (i10 >= 0) {
            HashMap hashMap = this.f6441h.get(Integer.valueOf(i10));
            if (hashMap != null && (aVar = (a) hashMap.get(str)) != null) {
                return aVar;
            }
            i10--;
        }
        return null;
    }

    public int x() {
        return this.f6447n;
    }

    public o y(ConstraintWidget constraintWidget) {
        return L(constraintWidget.f6553o, (ConstraintWidget) null, 1).f6456b;
    }

    public o z(String str) {
        b bVar = this.f6442i.get(str);
        if (bVar == null) {
            return null;
        }
        return bVar.f6456b;
    }
}
