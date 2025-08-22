package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.utils.v;
import androidx.constraintlayout.core.state.o;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.Set;

public class e implements v {
    public static final int A = 0;
    public static final int B = 0;
    public static final int C = -1;
    public static final int D = -1;
    public static final int E = -2;
    public static final int F = Integer.MIN_VALUE;
    public static final int G = 1;

    /* renamed from: m  reason: collision with root package name */
    public static final int f5773m = 0;

    /* renamed from: n  reason: collision with root package name */
    public static final int f5774n = 1;

    /* renamed from: o  reason: collision with root package name */
    private static final int f5775o = -1;

    /* renamed from: p  reason: collision with root package name */
    private static final int f5776p = -2;

    /* renamed from: q  reason: collision with root package name */
    public static final int f5777q = 0;

    /* renamed from: r  reason: collision with root package name */
    public static final int f5778r = 4;

    /* renamed from: s  reason: collision with root package name */
    private static final int f5779s = -3;

    /* renamed from: t  reason: collision with root package name */
    private static final int f5780t = -4;

    /* renamed from: u  reason: collision with root package name */
    public static final int f5781u = 0;

    /* renamed from: v  reason: collision with root package name */
    public static final int f5782v = 1;

    /* renamed from: w  reason: collision with root package name */
    public static final int f5783w = 2;

    /* renamed from: x  reason: collision with root package name */
    public static final int f5784x = 3;

    /* renamed from: y  reason: collision with root package name */
    public static final int f5785y = 4;

    /* renamed from: z  reason: collision with root package name */
    public static final int f5786z = -1;

    /* renamed from: h  reason: collision with root package name */
    o f5787h = new o();

    /* renamed from: i  reason: collision with root package name */
    a f5788i = new a();

    /* renamed from: j  reason: collision with root package name */
    b f5789j = new b();

    /* renamed from: k  reason: collision with root package name */
    private float f5790k;

    /* renamed from: l  reason: collision with root package name */
    float f5791l;

    public static class a {

        /* renamed from: n  reason: collision with root package name */
        private static final int f5792n = -2;

        /* renamed from: o  reason: collision with root package name */
        private static final int f5793o = -1;

        /* renamed from: p  reason: collision with root package name */
        private static final int f5794p = -3;

        /* renamed from: a  reason: collision with root package name */
        public int f5795a = -1;

        /* renamed from: b  reason: collision with root package name */
        public int f5796b = 0;

        /* renamed from: c  reason: collision with root package name */
        public String f5797c = null;

        /* renamed from: d  reason: collision with root package name */
        public int f5798d = -1;

        /* renamed from: e  reason: collision with root package name */
        public int f5799e = 0;

        /* renamed from: f  reason: collision with root package name */
        public float f5800f = Float.NaN;

        /* renamed from: g  reason: collision with root package name */
        public int f5801g = -1;

        /* renamed from: h  reason: collision with root package name */
        public float f5802h = Float.NaN;

        /* renamed from: i  reason: collision with root package name */
        public float f5803i = Float.NaN;

        /* renamed from: j  reason: collision with root package name */
        public int f5804j = -1;

        /* renamed from: k  reason: collision with root package name */
        public String f5805k = null;

        /* renamed from: l  reason: collision with root package name */
        public int f5806l = -3;

        /* renamed from: m  reason: collision with root package name */
        public int f5807m = -1;
    }

    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public int f5808a = 4;

        /* renamed from: b  reason: collision with root package name */
        public int f5809b = 0;

        /* renamed from: c  reason: collision with root package name */
        public float f5810c = 1.0f;

        /* renamed from: d  reason: collision with root package name */
        public float f5811d = Float.NaN;
    }

    public e() {
    }

    public e(o oVar) {
        this.f5787h = oVar;
    }

    public int A() {
        return this.f5789j.f5808a;
    }

    public o B() {
        return this.f5787h;
    }

    public int C() {
        o oVar = this.f5787h;
        return oVar.f6470d - oVar.f6468b;
    }

    public int D() {
        return this.f5787h.f6468b;
    }

    public int E() {
        return this.f5787h.f6469c;
    }

    public void F(int i10, int i11, int i12, int i13) {
        G(i10, i11, i12, i13);
    }

    public void G(int i10, int i11, int i12, int i13) {
        if (this.f5787h == null) {
            this.f5787h = new o((ConstraintWidget) null);
        }
        o oVar = this.f5787h;
        oVar.f6469c = i11;
        oVar.f6468b = i10;
        oVar.f6470d = i12;
        oVar.f6471e = i13;
    }

    public void H(String str, int i10, float f10) {
        this.f5787h.v(str, i10, f10);
    }

    public void I(String str, int i10, int i11) {
        this.f5787h.w(str, i10, i11);
    }

    public void J(String str, int i10, String str2) {
        this.f5787h.x(str, i10, str2);
    }

    public void K(String str, int i10, boolean z10) {
        this.f5787h.y(str, i10, z10);
    }

    public void L(CustomAttribute customAttribute, float[] fArr) {
        this.f5787h.v(customAttribute.f5665b, v.b.f6159k, fArr[0]);
    }

    public void M(float f10) {
        this.f5787h.f6472f = f10;
    }

    public void N(float f10) {
        this.f5787h.f6473g = f10;
    }

    public void O(float f10) {
        this.f5787h.f6474h = f10;
    }

    public void P(float f10) {
        this.f5787h.f6475i = f10;
    }

    public void Q(float f10) {
        this.f5787h.f6476j = f10;
    }

    public void R(float f10) {
        this.f5787h.f6480n = f10;
    }

    public void S(float f10) {
        this.f5787h.f6481o = f10;
    }

    public void T(float f10) {
        this.f5787h.f6477k = f10;
    }

    public void U(float f10) {
        this.f5787h.f6478l = f10;
    }

    public void V(float f10) {
        this.f5787h.f6479m = f10;
    }

    public boolean W(int i10, float f10) {
        switch (i10) {
            case 303:
                this.f5787h.f6482p = f10;
                return true;
            case 304:
                this.f5787h.f6477k = f10;
                return true;
            case 305:
                this.f5787h.f6478l = f10;
                return true;
            case 306:
                this.f5787h.f6479m = f10;
                return true;
            case 308:
                this.f5787h.f6474h = f10;
                return true;
            case 309:
                this.f5787h.f6475i = f10;
                return true;
            case 310:
                this.f5787h.f6476j = f10;
                return true;
            case 311:
                this.f5787h.f6480n = f10;
                return true;
            case 312:
                this.f5787h.f6481o = f10;
                return true;
            case 313:
                this.f5787h.f6472f = f10;
                return true;
            case 314:
                this.f5787h.f6473g = f10;
                return true;
            case 315:
                this.f5790k = f10;
                return true;
            case v.a.f6139q /*316*/:
                this.f5791l = f10;
                return true;
            default:
                return false;
        }
    }

    public boolean X(int i10, float f10) {
        switch (i10) {
            case 600:
                this.f5788i.f5800f = f10;
                return true;
            case 601:
                this.f5788i.f5802h = f10;
                return true;
            case v.e.f6214r /*602*/:
                this.f5788i.f5803i = f10;
                return true;
            default:
                return false;
        }
    }

    public boolean Y(int i10, int i11) {
        switch (i10) {
            case v.e.f6217u /*605*/:
                this.f5788i.f5795a = i11;
                return true;
            case v.e.f6218v /*606*/:
                this.f5788i.f5796b = i11;
                return true;
            case v.e.f6219w /*607*/:
                this.f5788i.f5798d = i11;
                return true;
            case v.e.f6220x /*608*/:
                this.f5788i.f5799e = i11;
                return true;
            case v.e.f6221y /*609*/:
                this.f5788i.f5801g = i11;
                return true;
            case v.e.f6222z /*610*/:
                this.f5788i.f5804j = i11;
                return true;
            case v.e.A /*611*/:
                this.f5788i.f5806l = i11;
                return true;
            case v.e.B /*612*/:
                this.f5788i.f5807m = i11;
                return true;
            default:
                return false;
        }
    }

    public boolean Z(int i10, String str) {
        if (i10 == 603) {
            this.f5788i.f5797c = str;
            return true;
        } else if (i10 != 604) {
            return false;
        } else {
            this.f5788i.f5805k = str;
            return true;
        }
    }

    public int a(String str) {
        int a10 = v.a.a(str);
        return a10 != -1 ? a10 : v.e.a(str);
    }

    public void a0(int i10) {
        this.f5789j.f5808a = i10;
    }

    public boolean b(int i10, float f10) {
        if (W(i10, f10)) {
            return true;
        }
        return X(i10, f10);
    }

    public boolean c(int i10, boolean z10) {
        return false;
    }

    public boolean d(int i10, String str) {
        return Z(i10, str);
    }

    public e e(int i10) {
        return null;
    }

    public float f() {
        return this.f5789j.f5810c;
    }

    public int g() {
        return this.f5787h.f6471e;
    }

    public a h(String str) {
        return this.f5787h.g(str);
    }

    public Set<String> i() {
        return this.f5787h.h();
    }

    public int j() {
        o oVar = this.f5787h;
        return oVar.f6471e - oVar.f6469c;
    }

    public int k() {
        return this.f5787h.f6468b;
    }

    public String l() {
        return this.f5787h.k();
    }

    public e m() {
        return null;
    }

    public float n() {
        return this.f5787h.f6472f;
    }

    public float o() {
        return this.f5787h.f6473g;
    }

    public int p() {
        return this.f5787h.f6470d;
    }

    public float q() {
        return this.f5787h.f6474h;
    }

    public float r() {
        return this.f5787h.f6475i;
    }

    public float s() {
        return this.f5787h.f6476j;
    }

    public boolean setValue(int i10, int i11) {
        return W(i10, (float) i11);
    }

    public float t() {
        return this.f5787h.f6480n;
    }

    public String toString() {
        return this.f5787h.f6468b + ", " + this.f5787h.f6469c + ", " + this.f5787h.f6470d + ", " + this.f5787h.f6471e;
    }

    public float u() {
        return this.f5787h.f6481o;
    }

    public int v() {
        return this.f5787h.f6469c;
    }

    public float w() {
        return this.f5787h.f6477k;
    }

    public float x() {
        return this.f5787h.f6478l;
    }

    public float y() {
        return this.f5787h.f6479m;
    }

    public float z(int i10) {
        switch (i10) {
            case 303:
                return this.f5787h.f6482p;
            case 304:
                return this.f5787h.f6477k;
            case 305:
                return this.f5787h.f6478l;
            case 306:
                return this.f5787h.f6479m;
            case 308:
                return this.f5787h.f6474h;
            case 309:
                return this.f5787h.f6475i;
            case 310:
                return this.f5787h.f6476j;
            case 311:
                return this.f5787h.f6480n;
            case 312:
                return this.f5787h.f6481o;
            case 313:
                return this.f5787h.f6472f;
            case 314:
                return this.f5787h.f6473g;
            case 315:
                return this.f5790k;
            case v.a.f6139q /*316*/:
                return this.f5791l;
            default:
                return Float.NaN;
        }
    }
}
