package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.motion.CustomAttribute;
import androidx.constraintlayout.core.motion.a;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.constraintlayout.core.parser.CLParsingException;
import androidx.constraintlayout.core.parser.c;
import androidx.constraintlayout.core.parser.d;
import androidx.constraintlayout.core.parser.e;
import androidx.constraintlayout.core.parser.f;
import androidx.constraintlayout.core.state.n;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.tpm5.component.more.wan.b;
import io.netty.util.internal.StringUtil;
import java.util.HashMap;
import java.util.Set;

public class o {

    /* renamed from: u  reason: collision with root package name */
    private static final boolean f6465u = true;

    /* renamed from: v  reason: collision with root package name */
    public static float f6466v = Float.NaN;

    /* renamed from: a  reason: collision with root package name */
    public ConstraintWidget f6467a = null;

    /* renamed from: b  reason: collision with root package name */
    public int f6468b = 0;

    /* renamed from: c  reason: collision with root package name */
    public int f6469c = 0;

    /* renamed from: d  reason: collision with root package name */
    public int f6470d = 0;

    /* renamed from: e  reason: collision with root package name */
    public int f6471e = 0;

    /* renamed from: f  reason: collision with root package name */
    public float f6472f = Float.NaN;

    /* renamed from: g  reason: collision with root package name */
    public float f6473g = Float.NaN;

    /* renamed from: h  reason: collision with root package name */
    public float f6474h = Float.NaN;

    /* renamed from: i  reason: collision with root package name */
    public float f6475i = Float.NaN;

    /* renamed from: j  reason: collision with root package name */
    public float f6476j = Float.NaN;

    /* renamed from: k  reason: collision with root package name */
    public float f6477k = Float.NaN;

    /* renamed from: l  reason: collision with root package name */
    public float f6478l = Float.NaN;

    /* renamed from: m  reason: collision with root package name */
    public float f6479m = Float.NaN;

    /* renamed from: n  reason: collision with root package name */
    public float f6480n = Float.NaN;

    /* renamed from: o  reason: collision with root package name */
    public float f6481o = Float.NaN;

    /* renamed from: p  reason: collision with root package name */
    public float f6482p = Float.NaN;

    /* renamed from: q  reason: collision with root package name */
    public float f6483q = Float.NaN;

    /* renamed from: r  reason: collision with root package name */
    public int f6484r = 0;

    /* renamed from: s  reason: collision with root package name */
    public final HashMap<String, a> f6485s = new HashMap<>();

    /* renamed from: t  reason: collision with root package name */
    public String f6486t = null;

    public o() {
    }

    public o(o oVar) {
        this.f6467a = oVar.f6467a;
        this.f6468b = oVar.f6468b;
        this.f6469c = oVar.f6469c;
        this.f6470d = oVar.f6470d;
        this.f6471e = oVar.f6471e;
        D(oVar);
    }

    public o(ConstraintWidget constraintWidget) {
        this.f6467a = constraintWidget;
    }

    private static void a(StringBuilder sb2, String str, float f10) {
        if (!Float.isNaN(f10)) {
            sb2.append(str);
            sb2.append(kl.a.f87086c);
            sb2.append(f10);
            sb2.append(",\n");
        }
    }

    private static void b(StringBuilder sb2, String str, int i10) {
        sb2.append(str);
        sb2.append(kl.a.f87086c);
        sb2.append(i10);
        sb2.append(",\n");
    }

    private static float m(float f10, float f11, float f12, float f13) {
        boolean isNaN = Float.isNaN(f10);
        boolean isNaN2 = Float.isNaN(f11);
        if (isNaN && isNaN2) {
            return Float.NaN;
        }
        if (isNaN) {
            f10 = f12;
        }
        if (isNaN2) {
            f11 = f12;
        }
        return f10 + (f13 * (f11 - f10));
    }

    public static void n(int i10, int i11, o oVar, o oVar2, o oVar3, n nVar, float f10) {
        int i12;
        float f11;
        int i13;
        int i14;
        float f12;
        float f13;
        int i15;
        int i16;
        int i17;
        float f14;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22 = i10;
        int i23 = i11;
        o oVar4 = oVar;
        o oVar5 = oVar2;
        o oVar6 = oVar3;
        n nVar2 = nVar;
        float f15 = 100.0f * f10;
        int i24 = (int) f15;
        int i25 = oVar5.f6468b;
        int i26 = oVar5.f6469c;
        int i27 = oVar6.f6468b;
        int i28 = oVar6.f6469c;
        int i29 = oVar6.f6470d - i27;
        int i30 = oVar5.f6470d - i25;
        int i31 = oVar6.f6471e - i28;
        int i32 = oVar5.f6471e - i26;
        float f16 = oVar5.f6482p;
        float f17 = oVar6.f6482p;
        float f18 = f15;
        if (oVar5.f6484r == 8) {
            i26 = (int) (((float) i26) - (((float) i31) / 2.0f));
            i12 = (int) (((float) i25) - (((float) i29) / 2.0f));
            if (Float.isNaN(f16)) {
                i13 = i31;
                i14 = i29;
                f11 = 0.0f;
            } else {
                f11 = f16;
                i14 = i29;
                i13 = i31;
            }
        } else {
            i14 = i30;
            f11 = f16;
            i13 = i32;
            i12 = i25;
        }
        if (oVar6.f6484r == 8) {
            i27 = (int) (((float) i27) - (((float) i14) / 2.0f));
            i28 = (int) (((float) i28) - (((float) i13) / 2.0f));
            i29 = i14;
            i31 = i13;
            if (Float.isNaN(f17)) {
                f17 = 0.0f;
            }
        }
        if (Float.isNaN(f11) && !Float.isNaN(f17)) {
            f11 = 1.0f;
        }
        if (!Float.isNaN(f11) && Float.isNaN(f17)) {
            f17 = 1.0f;
        }
        if (oVar5.f6484r == 4) {
            f12 = f17;
            f13 = 0.0f;
        } else {
            f13 = f11;
            f12 = f17;
        }
        float f19 = oVar6.f6484r == 4 ? 0.0f : f12;
        if (oVar4.f6467a == null || !nVar.M()) {
            i15 = i26;
            f14 = f10;
            i17 = i12;
            i16 = i27;
        } else {
            n.a w10 = nVar2.w(oVar4.f6467a.f6553o, i24);
            i15 = i26;
            n.a v10 = nVar2.v(oVar4.f6467a.f6553o, i24);
            if (w10 == v10) {
                v10 = null;
            }
            if (w10 != null) {
                i12 = (int) (w10.f6453d * ((float) i22));
                i18 = i27;
                i20 = i11;
                i15 = (int) (w10.f6454e * ((float) i20));
                i19 = w10.f6450a;
            } else {
                i20 = i11;
                i18 = i27;
                i19 = 0;
            }
            i17 = i12;
            if (v10 != null) {
                int i33 = (int) (v10.f6453d * ((float) i22));
                int i34 = (int) (v10.f6454e * ((float) i20));
                i21 = v10.f6450a;
                i16 = i33;
                i28 = i34;
            } else {
                i21 = 100;
                i16 = i18;
            }
            f14 = (f18 - ((float) i19)) / ((float) (i21 - i19));
        }
        int i35 = i15;
        oVar4.f6467a = oVar5.f6467a;
        int i36 = (int) (((float) i17) + (((float) (i16 - i17)) * f14));
        oVar4.f6468b = i36;
        int i37 = (int) (((float) i35) + (f14 * ((float) (i28 - i35))));
        oVar4.f6469c = i37;
        float f20 = f10;
        float f21 = 1.0f - f20;
        oVar4.f6470d = i36 + ((int) ((((float) i14) * f21) + (((float) i29) * f20)));
        oVar4.f6471e = i37 + ((int) ((f21 * ((float) i13)) + (((float) i31) * f20)));
        oVar4.f6472f = m(oVar5.f6472f, oVar6.f6472f, 0.5f, f20);
        oVar4.f6473g = m(oVar5.f6473g, oVar6.f6473g, 0.5f, f20);
        oVar4.f6474h = m(oVar5.f6474h, oVar6.f6474h, 0.0f, f20);
        oVar4.f6475i = m(oVar5.f6475i, oVar6.f6475i, 0.0f, f20);
        oVar4.f6476j = m(oVar5.f6476j, oVar6.f6476j, 0.0f, f20);
        oVar4.f6480n = m(oVar5.f6480n, oVar6.f6480n, 1.0f, f20);
        oVar4.f6481o = m(oVar5.f6481o, oVar6.f6481o, 1.0f, f20);
        oVar4.f6477k = m(oVar5.f6477k, oVar6.f6477k, 0.0f, f20);
        oVar4.f6478l = m(oVar5.f6478l, oVar6.f6478l, 0.0f, f20);
        oVar4.f6479m = m(oVar5.f6479m, oVar6.f6479m, 0.0f, f20);
        oVar4.f6482p = m(f13, f19, 1.0f, f20);
        Set<String> keySet = oVar6.f6485s.keySet();
        oVar4.f6485s.clear();
        for (String next : keySet) {
            if (oVar5.f6485s.containsKey(next)) {
                a aVar = oVar5.f6485s.get(next);
                a aVar2 = oVar6.f6485s.get(next);
                a aVar3 = new a(aVar);
                oVar4.f6485s.put(next, aVar3);
                if (aVar.r() == 1) {
                    aVar3.y(Float.valueOf(m(aVar.n(), aVar2.n(), 0.0f, f20)));
                } else {
                    int r10 = aVar.r();
                    float[] fArr = new float[r10];
                    float[] fArr2 = new float[r10];
                    aVar.o(fArr);
                    aVar2.o(fArr2);
                    for (int i38 = 0; i38 < r10; i38++) {
                        fArr[i38] = m(fArr[i38], fArr2[i38], 0.0f, f20);
                        aVar3.z(fArr);
                    }
                }
            }
        }
    }

    private void u(StringBuilder sb2, ConstraintAnchor.Type type) {
        ConstraintAnchor r10 = this.f6467a.r(type);
        if (r10 != null && r10.f6494f != null) {
            sb2.append("Anchor");
            sb2.append(type.name());
            sb2.append(": ['");
            String str = r10.f6494f.i().f6553o;
            if (str == null) {
                str = "#PARENT";
            }
            sb2.append(str);
            sb2.append("', '");
            sb2.append(r10.f6494f.l().name());
            sb2.append("', '");
            sb2.append(r10.f6495g);
            sb2.append("'],\n");
        }
    }

    public boolean A(String str, c cVar) throws CLParsingException {
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1881940865:
                if (str.equals("phone_orientation")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1383228885:
                if (str.equals("bottom")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1349088399:
                if (str.equals("custom")) {
                    c10 = 2;
                    break;
                }
                break;
            case -1249320806:
                if (str.equals("rotationX")) {
                    c10 = 3;
                    break;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c10 = 4;
                    break;
                }
                break;
            case -1249320804:
                if (str.equals("rotationZ")) {
                    c10 = 5;
                    break;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c10 = 6;
                    break;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c10 = 7;
                    break;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c10 = 8;
                    break;
                }
                break;
            case -987906986:
                if (str.equals("pivotX")) {
                    c10 = 9;
                    break;
                }
                break;
            case -987906985:
                if (str.equals("pivotY")) {
                    c10 = 10;
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c10 = 11;
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c10 = 12;
                    break;
                }
                break;
            case 115029:
                if (str.equals("top")) {
                    c10 = StringUtil.CARRIAGE_RETURN;
                    break;
                }
                break;
            case 3317767:
                if (str.equals("left")) {
                    c10 = 14;
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c10 = 15;
                    break;
                }
                break;
            case 108511772:
                if (str.equals("right")) {
                    c10 = 16;
                    break;
                }
                break;
            case 642850769:
                if (str.equals("interpolatedPos")) {
                    c10 = 17;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                f6466v = cVar.k();
                break;
            case 1:
                this.f6471e = cVar.m();
                break;
            case 2:
                q(cVar);
                break;
            case 3:
                this.f6474h = cVar.k();
                break;
            case 4:
                this.f6475i = cVar.k();
                break;
            case 5:
                this.f6476j = cVar.k();
                break;
            case 6:
                this.f6477k = cVar.k();
                break;
            case 7:
                this.f6478l = cVar.k();
                break;
            case 8:
                this.f6479m = cVar.k();
                break;
            case 9:
                this.f6472f = cVar.k();
                break;
            case 10:
                this.f6473g = cVar.k();
                break;
            case 11:
                this.f6480n = cVar.k();
                break;
            case 12:
                this.f6481o = cVar.k();
                break;
            case 13:
                this.f6469c = cVar.m();
                break;
            case 14:
                this.f6468b = cVar.m();
                break;
            case 15:
                this.f6482p = cVar.k();
                break;
            case 16:
                this.f6470d = cVar.m();
                break;
            case 17:
                this.f6483q = cVar.k();
                break;
            default:
                return false;
        }
        return true;
    }

    public o B() {
        ConstraintWidget constraintWidget = this.f6467a;
        if (constraintWidget != null) {
            this.f6468b = constraintWidget.L();
            this.f6469c = this.f6467a.e0();
            this.f6470d = this.f6467a.X();
            this.f6471e = this.f6467a.v();
            D(this.f6467a.f6551n);
        }
        return this;
    }

    public o C(ConstraintWidget constraintWidget) {
        if (constraintWidget == null) {
            return this;
        }
        this.f6467a = constraintWidget;
        B();
        return this;
    }

    public void D(o oVar) {
        this.f6472f = oVar.f6472f;
        this.f6473g = oVar.f6473g;
        this.f6474h = oVar.f6474h;
        this.f6475i = oVar.f6475i;
        this.f6476j = oVar.f6476j;
        this.f6477k = oVar.f6477k;
        this.f6478l = oVar.f6478l;
        this.f6479m = oVar.f6479m;
        this.f6480n = oVar.f6480n;
        this.f6481o = oVar.f6481o;
        this.f6482p = oVar.f6482p;
        this.f6484r = oVar.f6484r;
        this.f6485s.clear();
        for (a next : oVar.f6485s.values()) {
            this.f6485s.put(next.k(), next.d());
        }
    }

    public int E() {
        return Math.max(0, this.f6470d - this.f6468b);
    }

    public void c(String str, int i10) {
        w(str, v.b.f6160l, i10);
    }

    public void d(String str, float f10) {
        v(str, v.b.f6159k, f10);
    }

    public float e() {
        int i10 = this.f6468b;
        return ((float) i10) + (((float) (this.f6470d - i10)) / 2.0f);
    }

    public float f() {
        int i10 = this.f6469c;
        return ((float) i10) + (((float) (this.f6471e - i10)) / 2.0f);
    }

    public a g(String str) {
        return this.f6485s.get(str);
    }

    public Set<String> h() {
        return this.f6485s.keySet();
    }

    public int i(String str) {
        if (this.f6485s.containsKey(str)) {
            return this.f6485s.get(str).g();
        }
        return -21880;
    }

    public float j(String str) {
        if (this.f6485s.containsKey(str)) {
            return this.f6485s.get(str).h();
        }
        return Float.NaN;
    }

    public String k() {
        ConstraintWidget constraintWidget = this.f6467a;
        return constraintWidget == null ? "unknown" : constraintWidget.f6553o;
    }

    public int l() {
        return Math.max(0, this.f6471e - this.f6469c);
    }

    public boolean o() {
        return Float.isNaN(this.f6474h) && Float.isNaN(this.f6475i) && Float.isNaN(this.f6476j) && Float.isNaN(this.f6477k) && Float.isNaN(this.f6478l) && Float.isNaN(this.f6479m) && Float.isNaN(this.f6480n) && Float.isNaN(this.f6481o) && Float.isNaN(this.f6482p);
    }

    /* access modifiers changed from: package-private */
    public void p(String str) {
        StringBuilder sb2;
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String str2 = (".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName()) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + (hashCode() % 1000);
        if (this.f6467a != null) {
            sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append(b.K);
            sb2.append(this.f6467a.hashCode() % 1000);
        } else {
            sb2 = new StringBuilder();
            sb2.append(str2);
            sb2.append("/NULL");
        }
        String sb3 = sb2.toString();
        System.out.println(sb3 + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str);
    }

    /* access modifiers changed from: package-private */
    public void q(c cVar) throws CLParsingException {
        f fVar = (f) cVar;
        int size = fVar.size();
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = (d) fVar.Q(i10);
            dVar.c();
            c r02 = dVar.r0();
            String c10 = r02.c();
            if (c10.matches("#[0-9a-fA-F]+")) {
                w(dVar.c(), v.b.f6160l, Integer.parseInt(c10.substring(1), 16));
            } else {
                boolean z10 = r02 instanceof e;
                String c11 = dVar.c();
                if (z10) {
                    v(c11, v.b.f6159k, r02.k());
                } else {
                    x(c11, v.b.f6161m, c10);
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void r() {
        String str;
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        String str2 = (".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ") " + stackTraceElement.getMethodName()) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + (hashCode() % 1000);
        if (this.f6467a != null) {
            str = str2 + b.K + (this.f6467a.hashCode() % 1000) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        } else {
            str = str2 + "/NULL ";
        }
        HashMap<String, a> hashMap = this.f6485s;
        if (hashMap != null) {
            for (String str3 : hashMap.keySet()) {
                System.out.println(str + this.f6485s.get(str3).toString());
            }
        }
    }

    public StringBuilder s(StringBuilder sb2) {
        return t(sb2, false);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0101, code lost:
        r7.append(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0104, code lost:
        r7.append("',\n");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0117, code lost:
        r7.append(",\n");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.StringBuilder t(java.lang.StringBuilder r7, boolean r8) {
        /*
            r6 = this;
            java.lang.String r0 = "{\n"
            r7.append(r0)
            java.lang.String r0 = "left"
            int r1 = r6.f6468b
            b(r7, r0, r1)
            java.lang.String r0 = "top"
            int r1 = r6.f6469c
            b(r7, r0, r1)
            java.lang.String r0 = "right"
            int r1 = r6.f6470d
            b(r7, r0, r1)
            java.lang.String r0 = "bottom"
            int r1 = r6.f6471e
            b(r7, r0, r1)
            java.lang.String r0 = "pivotX"
            float r1 = r6.f6472f
            a(r7, r0, r1)
            java.lang.String r0 = "pivotY"
            float r1 = r6.f6473g
            a(r7, r0, r1)
            java.lang.String r0 = "rotationX"
            float r1 = r6.f6474h
            a(r7, r0, r1)
            java.lang.String r0 = "rotationY"
            float r1 = r6.f6475i
            a(r7, r0, r1)
            java.lang.String r0 = "rotationZ"
            float r1 = r6.f6476j
            a(r7, r0, r1)
            java.lang.String r0 = "translationX"
            float r1 = r6.f6477k
            a(r7, r0, r1)
            java.lang.String r0 = "translationY"
            float r1 = r6.f6478l
            a(r7, r0, r1)
            java.lang.String r0 = "translationZ"
            float r1 = r6.f6479m
            a(r7, r0, r1)
            java.lang.String r0 = "scaleX"
            float r1 = r6.f6480n
            a(r7, r0, r1)
            java.lang.String r0 = "scaleY"
            float r1 = r6.f6481o
            a(r7, r0, r1)
            java.lang.String r0 = "alpha"
            float r1 = r6.f6482p
            a(r7, r0, r1)
            java.lang.String r0 = "visibility"
            int r1 = r6.f6484r
            b(r7, r0, r1)
            java.lang.String r0 = "interpolatedPos"
            float r1 = r6.f6483q
            a(r7, r0, r1)
            androidx.constraintlayout.core.widgets.ConstraintWidget r0 = r6.f6467a
            if (r0 == 0) goto L_0x0090
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type[] r0 = androidx.constraintlayout.core.widgets.ConstraintAnchor.Type.values()
            int r1 = r0.length
            r2 = 0
        L_0x0086:
            if (r2 >= r1) goto L_0x0090
            r3 = r0[r2]
            r6.u(r7, r3)
            int r2 = r2 + 1
            goto L_0x0086
        L_0x0090:
            java.lang.String r0 = "phone_orientation"
            if (r8 == 0) goto L_0x0099
            float r1 = f6466v
            a(r7, r0, r1)
        L_0x0099:
            if (r8 == 0) goto L_0x00a0
            float r8 = f6466v
            a(r7, r0, r8)
        L_0x00a0:
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.a> r8 = r6.f6485s
            int r8 = r8.size()
            java.lang.String r0 = "}\n"
            if (r8 == 0) goto L_0x011e
            java.lang.String r8 = "custom : {\n"
            r7.append(r8)
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.a> r8 = r6.f6485s
            java.util.Set r8 = r8.keySet()
            java.util.Iterator r8 = r8.iterator()
        L_0x00b9:
            boolean r1 = r8.hasNext()
            if (r1 == 0) goto L_0x011b
            java.lang.Object r1 = r8.next()
            java.lang.String r1 = (java.lang.String) r1
            java.util.HashMap<java.lang.String, androidx.constraintlayout.core.motion.a> r2 = r6.f6485s
            java.lang.Object r2 = r2.get(r1)
            androidx.constraintlayout.core.motion.a r2 = (androidx.constraintlayout.core.motion.a) r2
            r7.append(r1)
            java.lang.String r1 = ": "
            r7.append(r1)
            int r1 = r2.m()
            java.lang.String r3 = ",\n"
            java.lang.String r4 = "',\n"
            java.lang.String r5 = "'"
            switch(r1) {
                case 900: goto L_0x0110;
                case 901: goto L_0x0108;
                case 902: goto L_0x00f6;
                case 903: goto L_0x00ee;
                case 904: goto L_0x00e3;
                case 905: goto L_0x0108;
                default: goto L_0x00e2;
            }
        L_0x00e2:
            goto L_0x00b9
        L_0x00e3:
            r7.append(r5)
            boolean r1 = r2.f()
            r7.append(r1)
            goto L_0x0104
        L_0x00ee:
            r7.append(r5)
            java.lang.String r1 = r2.l()
            goto L_0x0101
        L_0x00f6:
            r7.append(r5)
            int r1 = r2.i()
            java.lang.String r1 = androidx.constraintlayout.core.motion.a.c(r1)
        L_0x0101:
            r7.append(r1)
        L_0x0104:
            r7.append(r4)
            goto L_0x00b9
        L_0x0108:
            float r1 = r2.h()
            r7.append(r1)
            goto L_0x0117
        L_0x0110:
            int r1 = r2.i()
            r7.append(r1)
        L_0x0117:
            r7.append(r3)
            goto L_0x00b9
        L_0x011b:
            r7.append(r0)
        L_0x011e:
            r7.append(r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.state.o.t(java.lang.StringBuilder, boolean):java.lang.StringBuilder");
    }

    public void v(String str, int i10, float f10) {
        if (this.f6485s.containsKey(str)) {
            this.f6485s.get(str).u(f10);
        } else {
            this.f6485s.put(str, new a(str, i10, f10));
        }
    }

    public void w(String str, int i10, int i11) {
        if (this.f6485s.containsKey(str)) {
            this.f6485s.get(str).v(i11);
        } else {
            this.f6485s.put(str, new a(str, i10, i11));
        }
    }

    public void x(String str, int i10, String str2) {
        if (this.f6485s.containsKey(str)) {
            this.f6485s.get(str).x(str2);
        } else {
            this.f6485s.put(str, new a(str, i10, str2));
        }
    }

    public void y(String str, int i10, boolean z10) {
        if (this.f6485s.containsKey(str)) {
            this.f6485s.get(str).t(z10);
        } else {
            this.f6485s.put(str, new a(str, i10, z10));
        }
    }

    public void z(CustomAttribute customAttribute, float[] fArr) {
    }
}
