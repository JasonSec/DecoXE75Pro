package androidx.constraintlayout.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.motion.utils.v;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.h;
import androidx.constraintlayout.motion.widget.s;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Constraints;
import androidx.constraintlayout.widget.e;
import androidx.exifinterface.media.ExifInterface;
import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.tplink.tpm5.component.antivirus.avira.reposity.bo.AntivirusInfoType;
import java.io.IOException;
import java.io.Writer;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

public class c {
    public static final int A = 1;
    private static final int A0 = 29;
    private static final int A1 = 81;
    public static final int B = 0;
    private static final int B0 = 30;
    private static final int B1 = 82;
    public static final int C = 1;
    private static final int C0 = 31;
    private static final int C1 = 83;
    public static final int D = 0;
    private static final int D0 = 32;
    private static final int D1 = 84;
    public static final int E = 4;
    private static final int E0 = 33;
    private static final int E1 = 85;
    public static final int F = 8;
    private static final int F0 = 34;
    private static final int F1 = 86;
    public static final int G = 1;
    private static final int G0 = 35;
    private static final int G1 = 87;
    public static final int H = 2;
    private static final int H0 = 36;
    private static final int H1 = 88;
    public static final int I = 3;
    private static final int I0 = 37;
    private static final int I1 = 89;
    public static final int J = 4;
    private static final int J0 = 38;
    private static final int J1 = 90;
    public static final int K = 5;
    private static final int K0 = 39;
    private static final int K1 = 91;
    public static final int L = 6;
    private static final int L0 = 40;
    private static final int L1 = 92;
    public static final int M = 7;
    private static final int M0 = 41;
    private static final int M1 = 93;
    public static final int N = 8;
    private static final int N0 = 42;
    private static final int N1 = 94;
    public static final int O = 0;
    private static final int O0 = 43;
    private static final int O1 = 95;
    public static final int P = 1;
    private static final int P0 = 44;
    private static final int P1 = 96;
    public static final int Q = 0;
    private static final int Q0 = 45;
    private static final int Q1 = 97;
    public static final int R = 1;
    private static final int R0 = 46;
    private static final int R1 = 98;
    public static final int S = 2;
    private static final int S0 = 47;
    private static final int S1 = 99;
    private static final boolean T = false;
    private static final int T0 = 48;
    private static final String T1 = "weight";
    /* access modifiers changed from: private */
    public static final int[] U = {0, 4, 8};
    private static final int U0 = 49;
    private static final String U1 = "ratio";
    private static final int V = 1;
    private static final int V0 = 50;
    private static final String V1 = "parent";
    private static SparseIntArray W = new SparseIntArray();
    private static final int W0 = 51;
    private static SparseIntArray X = new SparseIntArray();
    private static final int X0 = 52;
    private static final int Y = 1;
    private static final int Y0 = 53;
    private static final int Z = 2;
    private static final int Z0 = 54;

    /* renamed from: a0  reason: collision with root package name */
    private static final int f7728a0 = 3;

    /* renamed from: a1  reason: collision with root package name */
    private static final int f7729a1 = 55;

    /* renamed from: b0  reason: collision with root package name */
    private static final int f7730b0 = 4;

    /* renamed from: b1  reason: collision with root package name */
    private static final int f7731b1 = 56;

    /* renamed from: c0  reason: collision with root package name */
    private static final int f7732c0 = 5;

    /* renamed from: c1  reason: collision with root package name */
    private static final int f7733c1 = 57;

    /* renamed from: d0  reason: collision with root package name */
    private static final int f7734d0 = 6;

    /* renamed from: d1  reason: collision with root package name */
    private static final int f7735d1 = 58;

    /* renamed from: e0  reason: collision with root package name */
    private static final int f7736e0 = 7;

    /* renamed from: e1  reason: collision with root package name */
    private static final int f7737e1 = 59;

    /* renamed from: f0  reason: collision with root package name */
    private static final int f7738f0 = 8;

    /* renamed from: f1  reason: collision with root package name */
    private static final int f7739f1 = 60;

    /* renamed from: g0  reason: collision with root package name */
    private static final int f7740g0 = 9;

    /* renamed from: g1  reason: collision with root package name */
    private static final int f7741g1 = 61;

    /* renamed from: h  reason: collision with root package name */
    private static final String f7742h = "ConstraintSet";

    /* renamed from: h0  reason: collision with root package name */
    private static final int f7743h0 = 10;

    /* renamed from: h1  reason: collision with root package name */
    private static final int f7744h1 = 62;

    /* renamed from: i  reason: collision with root package name */
    private static final String f7745i = "XML parser error must be within a Constraint ";

    /* renamed from: i0  reason: collision with root package name */
    private static final int f7746i0 = 11;

    /* renamed from: i1  reason: collision with root package name */
    private static final int f7747i1 = 63;

    /* renamed from: j  reason: collision with root package name */
    private static final int f7748j = -1;

    /* renamed from: j0  reason: collision with root package name */
    private static final int f7749j0 = 12;

    /* renamed from: j1  reason: collision with root package name */
    private static final int f7750j1 = 64;

    /* renamed from: k  reason: collision with root package name */
    private static final int f7751k = -2;

    /* renamed from: k0  reason: collision with root package name */
    private static final int f7752k0 = 13;

    /* renamed from: k1  reason: collision with root package name */
    private static final int f7753k1 = 65;

    /* renamed from: l  reason: collision with root package name */
    private static final int f7754l = -3;

    /* renamed from: l0  reason: collision with root package name */
    private static final int f7755l0 = 14;

    /* renamed from: l1  reason: collision with root package name */
    private static final int f7756l1 = 66;

    /* renamed from: m  reason: collision with root package name */
    private static final int f7757m = -4;

    /* renamed from: m0  reason: collision with root package name */
    private static final int f7758m0 = 15;

    /* renamed from: m1  reason: collision with root package name */
    private static final int f7759m1 = 67;

    /* renamed from: n  reason: collision with root package name */
    public static final int f7760n = 0;

    /* renamed from: n0  reason: collision with root package name */
    private static final int f7761n0 = 16;

    /* renamed from: n1  reason: collision with root package name */
    private static final int f7762n1 = 68;

    /* renamed from: o  reason: collision with root package name */
    public static final int f7763o = 1;

    /* renamed from: o0  reason: collision with root package name */
    private static final int f7764o0 = 17;

    /* renamed from: o1  reason: collision with root package name */
    private static final int f7765o1 = 69;

    /* renamed from: p  reason: collision with root package name */
    public static final int f7766p = 2;

    /* renamed from: p0  reason: collision with root package name */
    private static final int f7767p0 = 18;

    /* renamed from: p1  reason: collision with root package name */
    private static final int f7768p1 = 70;

    /* renamed from: q  reason: collision with root package name */
    public static final int f7769q = 3;

    /* renamed from: q0  reason: collision with root package name */
    private static final int f7770q0 = 19;

    /* renamed from: q1  reason: collision with root package name */
    private static final int f7771q1 = 71;

    /* renamed from: r  reason: collision with root package name */
    public static final int f7772r = 4;

    /* renamed from: r0  reason: collision with root package name */
    private static final int f7773r0 = 20;

    /* renamed from: r1  reason: collision with root package name */
    private static final int f7774r1 = 72;

    /* renamed from: s  reason: collision with root package name */
    public static final int f7775s = -1;

    /* renamed from: s0  reason: collision with root package name */
    private static final int f7776s0 = 21;

    /* renamed from: s1  reason: collision with root package name */
    private static final int f7777s1 = 73;

    /* renamed from: t  reason: collision with root package name */
    public static final int f7778t = 0;

    /* renamed from: t0  reason: collision with root package name */
    private static final int f7779t0 = 22;

    /* renamed from: t1  reason: collision with root package name */
    private static final int f7780t1 = 74;

    /* renamed from: u  reason: collision with root package name */
    public static final int f7781u = -2;

    /* renamed from: u0  reason: collision with root package name */
    private static final int f7782u0 = 23;

    /* renamed from: u1  reason: collision with root package name */
    private static final int f7783u1 = 75;

    /* renamed from: v  reason: collision with root package name */
    public static final int f7784v = 1;

    /* renamed from: v0  reason: collision with root package name */
    private static final int f7785v0 = 24;

    /* renamed from: v1  reason: collision with root package name */
    private static final int f7786v1 = 76;

    /* renamed from: w  reason: collision with root package name */
    public static final int f7787w = 0;

    /* renamed from: w0  reason: collision with root package name */
    private static final int f7788w0 = 25;

    /* renamed from: w1  reason: collision with root package name */
    private static final int f7789w1 = 77;

    /* renamed from: x  reason: collision with root package name */
    public static final int f7790x = 2;

    /* renamed from: x0  reason: collision with root package name */
    private static final int f7791x0 = 26;

    /* renamed from: x1  reason: collision with root package name */
    private static final int f7792x1 = 78;

    /* renamed from: y  reason: collision with root package name */
    public static final int f7793y = 0;

    /* renamed from: y0  reason: collision with root package name */
    private static final int f7794y0 = 27;

    /* renamed from: y1  reason: collision with root package name */
    private static final int f7795y1 = 79;

    /* renamed from: z  reason: collision with root package name */
    public static final int f7796z = 0;

    /* renamed from: z0  reason: collision with root package name */
    private static final int f7797z0 = 28;

    /* renamed from: z1  reason: collision with root package name */
    private static final int f7798z1 = 80;

    /* renamed from: a  reason: collision with root package name */
    private boolean f7799a;

    /* renamed from: b  reason: collision with root package name */
    public String f7800b;

    /* renamed from: c  reason: collision with root package name */
    public String f7801c = "";

    /* renamed from: d  reason: collision with root package name */
    public int f7802d = 0;

    /* renamed from: e  reason: collision with root package name */
    private HashMap<String, ConstraintAttribute> f7803e = new HashMap<>();

    /* renamed from: f  reason: collision with root package name */
    private boolean f7804f = true;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public HashMap<Integer, a> f7805g = new HashMap<>();

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        int f7806a;

        /* renamed from: b  reason: collision with root package name */
        String f7807b;

        /* renamed from: c  reason: collision with root package name */
        public final d f7808c = new d();

        /* renamed from: d  reason: collision with root package name */
        public final C0052c f7809d = new C0052c();

        /* renamed from: e  reason: collision with root package name */
        public final b f7810e = new b();

        /* renamed from: f  reason: collision with root package name */
        public final e f7811f = new e();

        /* renamed from: g  reason: collision with root package name */
        public HashMap<String, ConstraintAttribute> f7812g = new HashMap<>();

        /* renamed from: h  reason: collision with root package name */
        C0051a f7813h;

        /* renamed from: androidx.constraintlayout.widget.c$a$a  reason: collision with other inner class name */
        static class C0051a {

            /* renamed from: m  reason: collision with root package name */
            private static final int f7814m = 4;

            /* renamed from: n  reason: collision with root package name */
            private static final int f7815n = 10;

            /* renamed from: o  reason: collision with root package name */
            private static final int f7816o = 10;

            /* renamed from: p  reason: collision with root package name */
            private static final int f7817p = 5;

            /* renamed from: a  reason: collision with root package name */
            int[] f7818a = new int[10];

            /* renamed from: b  reason: collision with root package name */
            int[] f7819b = new int[10];

            /* renamed from: c  reason: collision with root package name */
            int f7820c = 0;

            /* renamed from: d  reason: collision with root package name */
            int[] f7821d = new int[10];

            /* renamed from: e  reason: collision with root package name */
            float[] f7822e = new float[10];

            /* renamed from: f  reason: collision with root package name */
            int f7823f = 0;

            /* renamed from: g  reason: collision with root package name */
            int[] f7824g = new int[5];

            /* renamed from: h  reason: collision with root package name */
            String[] f7825h = new String[5];

            /* renamed from: i  reason: collision with root package name */
            int f7826i = 0;

            /* renamed from: j  reason: collision with root package name */
            int[] f7827j = new int[4];

            /* renamed from: k  reason: collision with root package name */
            boolean[] f7828k = new boolean[4];

            /* renamed from: l  reason: collision with root package name */
            int f7829l = 0;

            C0051a() {
            }

            /* access modifiers changed from: package-private */
            public void a(int i10, float f10) {
                int i11 = this.f7823f;
                int[] iArr = this.f7821d;
                if (i11 >= iArr.length) {
                    this.f7821d = Arrays.copyOf(iArr, iArr.length * 2);
                    float[] fArr = this.f7822e;
                    this.f7822e = Arrays.copyOf(fArr, fArr.length * 2);
                }
                int[] iArr2 = this.f7821d;
                int i12 = this.f7823f;
                iArr2[i12] = i10;
                float[] fArr2 = this.f7822e;
                this.f7823f = i12 + 1;
                fArr2[i12] = f10;
            }

            /* access modifiers changed from: package-private */
            public void b(int i10, int i11) {
                int i12 = this.f7820c;
                int[] iArr = this.f7818a;
                if (i12 >= iArr.length) {
                    this.f7818a = Arrays.copyOf(iArr, iArr.length * 2);
                    int[] iArr2 = this.f7819b;
                    this.f7819b = Arrays.copyOf(iArr2, iArr2.length * 2);
                }
                int[] iArr3 = this.f7818a;
                int i13 = this.f7820c;
                iArr3[i13] = i10;
                int[] iArr4 = this.f7819b;
                this.f7820c = i13 + 1;
                iArr4[i13] = i11;
            }

            /* access modifiers changed from: package-private */
            public void c(int i10, String str) {
                int i11 = this.f7826i;
                int[] iArr = this.f7824g;
                if (i11 >= iArr.length) {
                    this.f7824g = Arrays.copyOf(iArr, iArr.length * 2);
                    String[] strArr = this.f7825h;
                    this.f7825h = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                }
                int[] iArr2 = this.f7824g;
                int i12 = this.f7826i;
                iArr2[i12] = i10;
                String[] strArr2 = this.f7825h;
                this.f7826i = i12 + 1;
                strArr2[i12] = str;
            }

            /* access modifiers changed from: package-private */
            public void d(int i10, boolean z10) {
                int i11 = this.f7829l;
                int[] iArr = this.f7827j;
                if (i11 >= iArr.length) {
                    this.f7827j = Arrays.copyOf(iArr, iArr.length * 2);
                    boolean[] zArr = this.f7828k;
                    this.f7828k = Arrays.copyOf(zArr, zArr.length * 2);
                }
                int[] iArr2 = this.f7827j;
                int i12 = this.f7829l;
                iArr2[i12] = i10;
                boolean[] zArr2 = this.f7828k;
                this.f7829l = i12 + 1;
                zArr2[i12] = z10;
            }

            /* access modifiers changed from: package-private */
            public void e(a aVar) {
                for (int i10 = 0; i10 < this.f7820c; i10++) {
                    c.S0(aVar, this.f7818a[i10], this.f7819b[i10]);
                }
                for (int i11 = 0; i11 < this.f7823f; i11++) {
                    c.R0(aVar, this.f7821d[i11], this.f7822e[i11]);
                }
                for (int i12 = 0; i12 < this.f7826i; i12++) {
                    c.T0(aVar, this.f7824g[i12], this.f7825h[i12]);
                }
                for (int i13 = 0; i13 < this.f7829l; i13++) {
                    c.U0(aVar, this.f7827j[i13], this.f7828k[i13]);
                }
            }

            /* access modifiers changed from: package-private */
            @SuppressLint({"LogConditional"})
            public void f(String str) {
                Log.v(str, "int");
                for (int i10 = 0; i10 < this.f7820c; i10++) {
                    Log.v(str, this.f7818a[i10] + " = " + this.f7819b[i10]);
                }
                Log.v(str, v.b.f6151c);
                for (int i11 = 0; i11 < this.f7823f; i11++) {
                    Log.v(str, this.f7821d[i11] + " = " + this.f7822e[i11]);
                }
                Log.v(str, "strings");
                for (int i12 = 0; i12 < this.f7826i; i12++) {
                    Log.v(str, this.f7824g[i12] + " = " + this.f7825h[i12]);
                }
                Log.v(str, v.b.f6154f);
                for (int i13 = 0; i13 < this.f7829l; i13++) {
                    Log.v(str, this.f7827j[i13] + " = " + this.f7828k[i13]);
                }
            }
        }

        /* access modifiers changed from: private */
        public void k(int i10, ConstraintLayout.b bVar) {
            this.f7806a = i10;
            b bVar2 = this.f7810e;
            bVar2.f7883j = bVar.f7589e;
            bVar2.f7885k = bVar.f7591f;
            bVar2.f7887l = bVar.f7593g;
            bVar2.f7889m = bVar.f7595h;
            bVar2.f7891n = bVar.f7597i;
            bVar2.f7893o = bVar.f7599j;
            bVar2.f7895p = bVar.f7601k;
            bVar2.f7897q = bVar.f7603l;
            bVar2.f7899r = bVar.f7605m;
            bVar2.f7900s = bVar.f7607n;
            bVar2.f7901t = bVar.f7609o;
            bVar2.f7902u = bVar.f7617s;
            bVar2.f7903v = bVar.f7619t;
            bVar2.f7904w = bVar.f7621u;
            bVar2.f7905x = bVar.f7623v;
            bVar2.f7906y = bVar.G;
            bVar2.f7907z = bVar.H;
            bVar2.A = bVar.I;
            bVar2.B = bVar.f7611p;
            bVar2.C = bVar.f7613q;
            bVar2.D = bVar.f7615r;
            bVar2.E = bVar.X;
            bVar2.F = bVar.Y;
            bVar2.G = bVar.Z;
            bVar2.f7879h = bVar.f7585c;
            bVar2.f7875f = bVar.f7581a;
            bVar2.f7877g = bVar.f7583b;
            bVar2.f7871d = bVar.width;
            bVar2.f7873e = bVar.height;
            bVar2.H = bVar.leftMargin;
            bVar2.I = bVar.rightMargin;
            bVar2.J = bVar.topMargin;
            bVar2.K = bVar.bottomMargin;
            bVar2.N = bVar.D;
            bVar2.V = bVar.M;
            bVar2.W = bVar.L;
            bVar2.Y = bVar.O;
            bVar2.X = bVar.N;
            bVar2.f7892n0 = bVar.f7582a0;
            bVar2.f7894o0 = bVar.f7584b0;
            bVar2.Z = bVar.P;
            bVar2.f7866a0 = bVar.Q;
            bVar2.f7868b0 = bVar.T;
            bVar2.f7870c0 = bVar.U;
            bVar2.f7872d0 = bVar.R;
            bVar2.f7874e0 = bVar.S;
            bVar2.f7876f0 = bVar.V;
            bVar2.f7878g0 = bVar.W;
            bVar2.f7890m0 = bVar.f7586c0;
            bVar2.P = bVar.f7627x;
            bVar2.R = bVar.f7629z;
            bVar2.O = bVar.f7625w;
            bVar2.Q = bVar.f7628y;
            bVar2.T = bVar.A;
            bVar2.S = bVar.B;
            bVar2.U = bVar.C;
            bVar2.f7898q0 = bVar.f7588d0;
            bVar2.L = bVar.getMarginEnd();
            this.f7810e.M = bVar.getMarginStart();
        }

        /* access modifiers changed from: private */
        public void l(int i10, Constraints.a aVar) {
            k(i10, aVar);
            this.f7808c.f7937d = aVar.V0;
            e eVar = this.f7811f;
            eVar.f7952b = aVar.Y0;
            eVar.f7953c = aVar.Z0;
            eVar.f7954d = aVar.f7675a1;
            eVar.f7955e = aVar.f7676b1;
            eVar.f7956f = aVar.f7677c1;
            eVar.f7957g = aVar.f7678d1;
            eVar.f7958h = aVar.f7679e1;
            eVar.f7960j = aVar.f7680f1;
            eVar.f7961k = aVar.f7681g1;
            eVar.f7962l = aVar.f7682h1;
            eVar.f7964n = aVar.X0;
            eVar.f7963m = aVar.W0;
        }

        /* access modifiers changed from: private */
        public void m(ConstraintHelper constraintHelper, int i10, Constraints.a aVar) {
            l(i10, aVar);
            if (constraintHelper instanceof Barrier) {
                b bVar = this.f7810e;
                bVar.f7884j0 = 1;
                Barrier barrier = (Barrier) constraintHelper;
                bVar.f7880h0 = barrier.getType();
                this.f7810e.f7886k0 = barrier.getReferencedIds();
                this.f7810e.f7882i0 = barrier.getMargin();
            }
        }

        private ConstraintAttribute n(String str, ConstraintAttribute.AttributeType attributeType) {
            if (this.f7812g.containsKey(str)) {
                ConstraintAttribute constraintAttribute = this.f7812g.get(str);
                if (constraintAttribute.j() == attributeType) {
                    return constraintAttribute;
                }
                throw new IllegalArgumentException("ConstraintAttribute is already a " + constraintAttribute.j().name());
            }
            ConstraintAttribute constraintAttribute2 = new ConstraintAttribute(str, attributeType);
            this.f7812g.put(str, constraintAttribute2);
            return constraintAttribute2;
        }

        /* access modifiers changed from: private */
        public void p(String str, int i10) {
            n(str, ConstraintAttribute.AttributeType.COLOR_TYPE).s(i10);
        }

        /* access modifiers changed from: private */
        public void q(String str, float f10) {
            n(str, ConstraintAttribute.AttributeType.FLOAT_TYPE).t(f10);
        }

        /* access modifiers changed from: private */
        public void r(String str, int i10) {
            n(str, ConstraintAttribute.AttributeType.INT_TYPE).u(i10);
        }

        /* access modifiers changed from: private */
        public void s(String str, String str2) {
            n(str, ConstraintAttribute.AttributeType.STRING_TYPE).v(str2);
        }

        public void h(a aVar) {
            C0051a aVar2 = this.f7813h;
            if (aVar2 != null) {
                aVar2.e(aVar);
            }
        }

        public void i(ConstraintLayout.b bVar) {
            b bVar2 = this.f7810e;
            bVar.f7589e = bVar2.f7883j;
            bVar.f7591f = bVar2.f7885k;
            bVar.f7593g = bVar2.f7887l;
            bVar.f7595h = bVar2.f7889m;
            bVar.f7597i = bVar2.f7891n;
            bVar.f7599j = bVar2.f7893o;
            bVar.f7601k = bVar2.f7895p;
            bVar.f7603l = bVar2.f7897q;
            bVar.f7605m = bVar2.f7899r;
            bVar.f7607n = bVar2.f7900s;
            bVar.f7609o = bVar2.f7901t;
            bVar.f7617s = bVar2.f7902u;
            bVar.f7619t = bVar2.f7903v;
            bVar.f7621u = bVar2.f7904w;
            bVar.f7623v = bVar2.f7905x;
            bVar.leftMargin = bVar2.H;
            bVar.rightMargin = bVar2.I;
            bVar.topMargin = bVar2.J;
            bVar.bottomMargin = bVar2.K;
            bVar.A = bVar2.T;
            bVar.B = bVar2.S;
            bVar.f7627x = bVar2.P;
            bVar.f7629z = bVar2.R;
            bVar.G = bVar2.f7906y;
            bVar.H = bVar2.f7907z;
            bVar.f7611p = bVar2.B;
            bVar.f7613q = bVar2.C;
            bVar.f7615r = bVar2.D;
            bVar.I = bVar2.A;
            bVar.X = bVar2.E;
            bVar.Y = bVar2.F;
            bVar.M = bVar2.V;
            bVar.L = bVar2.W;
            bVar.O = bVar2.Y;
            bVar.N = bVar2.X;
            bVar.f7582a0 = bVar2.f7892n0;
            bVar.f7584b0 = bVar2.f7894o0;
            bVar.P = bVar2.Z;
            bVar.Q = bVar2.f7866a0;
            bVar.T = bVar2.f7868b0;
            bVar.U = bVar2.f7870c0;
            bVar.R = bVar2.f7872d0;
            bVar.S = bVar2.f7874e0;
            bVar.V = bVar2.f7876f0;
            bVar.W = bVar2.f7878g0;
            bVar.Z = bVar2.G;
            bVar.f7585c = bVar2.f7879h;
            bVar.f7581a = bVar2.f7875f;
            bVar.f7583b = bVar2.f7877g;
            bVar.width = bVar2.f7871d;
            bVar.height = bVar2.f7873e;
            String str = bVar2.f7890m0;
            if (str != null) {
                bVar.f7586c0 = str;
            }
            bVar.f7588d0 = bVar2.f7898q0;
            bVar.setMarginStart(bVar2.M);
            bVar.setMarginEnd(this.f7810e.L);
            bVar.e();
        }

        /* renamed from: j */
        public a clone() {
            a aVar = new a();
            aVar.f7810e.a(this.f7810e);
            aVar.f7809d.a(this.f7809d);
            aVar.f7808c.a(this.f7808c);
            aVar.f7811f.a(this.f7811f);
            aVar.f7806a = this.f7806a;
            aVar.f7813h = this.f7813h;
            return aVar;
        }

        public void o(String str) {
            C0051a aVar = this.f7813h;
            if (aVar != null) {
                aVar.f(str);
            } else {
                Log.v(str, "DELTA IS NULL");
            }
        }
    }

    public static class b {
        private static final int A0 = 7;
        private static final int A1 = 82;
        private static final int B0 = 8;
        private static final int B1 = 83;
        private static final int C0 = 9;
        private static final int C1 = 84;
        private static final int D0 = 10;
        private static final int D1 = 85;
        private static final int E0 = 11;
        private static final int E1 = 86;
        private static final int F0 = 12;
        private static final int F1 = 87;
        private static final int G0 = 13;
        private static final int G1 = 88;
        private static final int H0 = 14;
        private static final int H1 = 89;
        private static final int I0 = 15;
        private static final int I1 = 90;
        private static final int J0 = 16;
        private static final int J1 = 91;
        private static final int K0 = 17;
        private static final int L0 = 18;
        private static final int M0 = 19;
        private static final int N0 = 20;
        private static final int O0 = 21;
        private static final int P0 = 22;
        private static final int Q0 = 23;
        private static final int R0 = 24;
        private static final int S0 = 25;
        private static final int T0 = 26;
        private static final int U0 = 27;
        private static final int V0 = 28;
        private static final int W0 = 29;
        private static final int X0 = 30;
        private static final int Y0 = 31;
        private static final int Z0 = 32;

        /* renamed from: a1  reason: collision with root package name */
        private static final int f7830a1 = 33;

        /* renamed from: b1  reason: collision with root package name */
        private static final int f7831b1 = 34;

        /* renamed from: c1  reason: collision with root package name */
        private static final int f7832c1 = 35;

        /* renamed from: d1  reason: collision with root package name */
        private static final int f7833d1 = 36;

        /* renamed from: e1  reason: collision with root package name */
        private static final int f7834e1 = 37;

        /* renamed from: f1  reason: collision with root package name */
        private static final int f7835f1 = 38;

        /* renamed from: g1  reason: collision with root package name */
        private static final int f7836g1 = 39;

        /* renamed from: h1  reason: collision with root package name */
        private static final int f7837h1 = 40;

        /* renamed from: i1  reason: collision with root package name */
        private static final int f7838i1 = 41;

        /* renamed from: j1  reason: collision with root package name */
        private static final int f7839j1 = 42;

        /* renamed from: k1  reason: collision with root package name */
        private static final int f7840k1 = 61;

        /* renamed from: l1  reason: collision with root package name */
        private static final int f7841l1 = 62;

        /* renamed from: m1  reason: collision with root package name */
        private static final int f7842m1 = 63;

        /* renamed from: n1  reason: collision with root package name */
        private static final int f7843n1 = 69;

        /* renamed from: o1  reason: collision with root package name */
        private static final int f7844o1 = 70;

        /* renamed from: p1  reason: collision with root package name */
        private static final int f7845p1 = 71;

        /* renamed from: q1  reason: collision with root package name */
        private static final int f7846q1 = 72;

        /* renamed from: r0  reason: collision with root package name */
        public static final int f7847r0 = -1;

        /* renamed from: r1  reason: collision with root package name */
        private static final int f7848r1 = 73;

        /* renamed from: s0  reason: collision with root package name */
        public static final int f7849s0 = Integer.MIN_VALUE;

        /* renamed from: s1  reason: collision with root package name */
        private static final int f7850s1 = 74;

        /* renamed from: t0  reason: collision with root package name */
        private static SparseIntArray f7851t0 = null;

        /* renamed from: t1  reason: collision with root package name */
        private static final int f7852t1 = 75;

        /* renamed from: u0  reason: collision with root package name */
        private static final int f7853u0 = 1;

        /* renamed from: u1  reason: collision with root package name */
        private static final int f7854u1 = 76;

        /* renamed from: v0  reason: collision with root package name */
        private static final int f7855v0 = 2;

        /* renamed from: v1  reason: collision with root package name */
        private static final int f7856v1 = 77;

        /* renamed from: w0  reason: collision with root package name */
        private static final int f7857w0 = 3;

        /* renamed from: w1  reason: collision with root package name */
        private static final int f7858w1 = 78;

        /* renamed from: x0  reason: collision with root package name */
        private static final int f7859x0 = 4;

        /* renamed from: x1  reason: collision with root package name */
        private static final int f7860x1 = 79;

        /* renamed from: y0  reason: collision with root package name */
        private static final int f7861y0 = 5;

        /* renamed from: y1  reason: collision with root package name */
        private static final int f7862y1 = 80;

        /* renamed from: z0  reason: collision with root package name */
        private static final int f7863z0 = 6;

        /* renamed from: z1  reason: collision with root package name */
        private static final int f7864z1 = 81;
        public String A = null;
        public int B = -1;
        public int C = 0;
        public float D = 0.0f;
        public int E = -1;
        public int F = -1;
        public int G = -1;
        public int H = 0;
        public int I = 0;
        public int J = 0;
        public int K = 0;
        public int L = 0;
        public int M = 0;
        public int N = 0;
        public int O = Integer.MIN_VALUE;
        public int P = Integer.MIN_VALUE;
        public int Q = Integer.MIN_VALUE;
        public int R = Integer.MIN_VALUE;
        public int S = Integer.MIN_VALUE;
        public int T = Integer.MIN_VALUE;
        public int U = Integer.MIN_VALUE;
        public float V = -1.0f;
        public float W = -1.0f;
        public int X = 0;
        public int Y = 0;
        public int Z = 0;

        /* renamed from: a  reason: collision with root package name */
        public boolean f7865a = false;

        /* renamed from: a0  reason: collision with root package name */
        public int f7866a0 = 0;

        /* renamed from: b  reason: collision with root package name */
        public boolean f7867b = false;

        /* renamed from: b0  reason: collision with root package name */
        public int f7868b0 = 0;

        /* renamed from: c  reason: collision with root package name */
        public boolean f7869c = false;

        /* renamed from: c0  reason: collision with root package name */
        public int f7870c0 = 0;

        /* renamed from: d  reason: collision with root package name */
        public int f7871d;

        /* renamed from: d0  reason: collision with root package name */
        public int f7872d0 = 0;

        /* renamed from: e  reason: collision with root package name */
        public int f7873e;

        /* renamed from: e0  reason: collision with root package name */
        public int f7874e0 = 0;

        /* renamed from: f  reason: collision with root package name */
        public int f7875f = -1;

        /* renamed from: f0  reason: collision with root package name */
        public float f7876f0 = 1.0f;

        /* renamed from: g  reason: collision with root package name */
        public int f7877g = -1;

        /* renamed from: g0  reason: collision with root package name */
        public float f7878g0 = 1.0f;

        /* renamed from: h  reason: collision with root package name */
        public float f7879h = -1.0f;

        /* renamed from: h0  reason: collision with root package name */
        public int f7880h0 = -1;

        /* renamed from: i  reason: collision with root package name */
        public boolean f7881i = true;

        /* renamed from: i0  reason: collision with root package name */
        public int f7882i0 = 0;

        /* renamed from: j  reason: collision with root package name */
        public int f7883j = -1;

        /* renamed from: j0  reason: collision with root package name */
        public int f7884j0 = -1;

        /* renamed from: k  reason: collision with root package name */
        public int f7885k = -1;

        /* renamed from: k0  reason: collision with root package name */
        public int[] f7886k0;

        /* renamed from: l  reason: collision with root package name */
        public int f7887l = -1;

        /* renamed from: l0  reason: collision with root package name */
        public String f7888l0;

        /* renamed from: m  reason: collision with root package name */
        public int f7889m = -1;

        /* renamed from: m0  reason: collision with root package name */
        public String f7890m0;

        /* renamed from: n  reason: collision with root package name */
        public int f7891n = -1;

        /* renamed from: n0  reason: collision with root package name */
        public boolean f7892n0 = false;

        /* renamed from: o  reason: collision with root package name */
        public int f7893o = -1;

        /* renamed from: o0  reason: collision with root package name */
        public boolean f7894o0 = false;

        /* renamed from: p  reason: collision with root package name */
        public int f7895p = -1;

        /* renamed from: p0  reason: collision with root package name */
        public boolean f7896p0 = true;

        /* renamed from: q  reason: collision with root package name */
        public int f7897q = -1;

        /* renamed from: q0  reason: collision with root package name */
        public int f7898q0 = 0;

        /* renamed from: r  reason: collision with root package name */
        public int f7899r = -1;

        /* renamed from: s  reason: collision with root package name */
        public int f7900s = -1;

        /* renamed from: t  reason: collision with root package name */
        public int f7901t = -1;

        /* renamed from: u  reason: collision with root package name */
        public int f7902u = -1;

        /* renamed from: v  reason: collision with root package name */
        public int f7903v = -1;

        /* renamed from: w  reason: collision with root package name */
        public int f7904w = -1;

        /* renamed from: x  reason: collision with root package name */
        public int f7905x = -1;

        /* renamed from: y  reason: collision with root package name */
        public float f7906y = 0.5f;

        /* renamed from: z  reason: collision with root package name */
        public float f7907z = 0.5f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f7851t0 = sparseIntArray;
            sparseIntArray.append(e.m.Layout_layout_constraintLeft_toLeftOf, 24);
            f7851t0.append(e.m.Layout_layout_constraintLeft_toRightOf, 25);
            f7851t0.append(e.m.Layout_layout_constraintRight_toLeftOf, 28);
            f7851t0.append(e.m.Layout_layout_constraintRight_toRightOf, 29);
            f7851t0.append(e.m.Layout_layout_constraintTop_toTopOf, 35);
            f7851t0.append(e.m.Layout_layout_constraintTop_toBottomOf, 34);
            f7851t0.append(e.m.Layout_layout_constraintBottom_toTopOf, 4);
            f7851t0.append(e.m.Layout_layout_constraintBottom_toBottomOf, 3);
            f7851t0.append(e.m.Layout_layout_constraintBaseline_toBaselineOf, 1);
            f7851t0.append(e.m.Layout_layout_editor_absoluteX, 6);
            f7851t0.append(e.m.Layout_layout_editor_absoluteY, 7);
            f7851t0.append(e.m.Layout_layout_constraintGuide_begin, 17);
            f7851t0.append(e.m.Layout_layout_constraintGuide_end, 18);
            f7851t0.append(e.m.Layout_layout_constraintGuide_percent, 19);
            f7851t0.append(e.m.Layout_guidelineUseRtl, 90);
            f7851t0.append(e.m.Layout_android_orientation, 26);
            f7851t0.append(e.m.Layout_layout_constraintStart_toEndOf, 31);
            f7851t0.append(e.m.Layout_layout_constraintStart_toStartOf, 32);
            f7851t0.append(e.m.Layout_layout_constraintEnd_toStartOf, 10);
            f7851t0.append(e.m.Layout_layout_constraintEnd_toEndOf, 9);
            f7851t0.append(e.m.Layout_layout_goneMarginLeft, 13);
            f7851t0.append(e.m.Layout_layout_goneMarginTop, 16);
            f7851t0.append(e.m.Layout_layout_goneMarginRight, 14);
            f7851t0.append(e.m.Layout_layout_goneMarginBottom, 11);
            f7851t0.append(e.m.Layout_layout_goneMarginStart, 15);
            f7851t0.append(e.m.Layout_layout_goneMarginEnd, 12);
            f7851t0.append(e.m.Layout_layout_constraintVertical_weight, 38);
            f7851t0.append(e.m.Layout_layout_constraintHorizontal_weight, 37);
            f7851t0.append(e.m.Layout_layout_constraintHorizontal_chainStyle, 39);
            f7851t0.append(e.m.Layout_layout_constraintVertical_chainStyle, 40);
            f7851t0.append(e.m.Layout_layout_constraintHorizontal_bias, 20);
            f7851t0.append(e.m.Layout_layout_constraintVertical_bias, 36);
            f7851t0.append(e.m.Layout_layout_constraintDimensionRatio, 5);
            f7851t0.append(e.m.Layout_layout_constraintLeft_creator, 91);
            f7851t0.append(e.m.Layout_layout_constraintTop_creator, 91);
            f7851t0.append(e.m.Layout_layout_constraintRight_creator, 91);
            f7851t0.append(e.m.Layout_layout_constraintBottom_creator, 91);
            f7851t0.append(e.m.Layout_layout_constraintBaseline_creator, 91);
            f7851t0.append(e.m.Layout_android_layout_marginLeft, 23);
            f7851t0.append(e.m.Layout_android_layout_marginRight, 27);
            f7851t0.append(e.m.Layout_android_layout_marginStart, 30);
            f7851t0.append(e.m.Layout_android_layout_marginEnd, 8);
            f7851t0.append(e.m.Layout_android_layout_marginTop, 33);
            f7851t0.append(e.m.Layout_android_layout_marginBottom, 2);
            f7851t0.append(e.m.Layout_android_layout_width, 22);
            f7851t0.append(e.m.Layout_android_layout_height, 21);
            f7851t0.append(e.m.Layout_layout_constraintWidth, 41);
            f7851t0.append(e.m.Layout_layout_constraintHeight, 42);
            f7851t0.append(e.m.Layout_layout_constrainedWidth, 41);
            f7851t0.append(e.m.Layout_layout_constrainedHeight, 42);
            f7851t0.append(e.m.Layout_layout_wrapBehaviorInParent, 76);
            f7851t0.append(e.m.Layout_layout_constraintCircle, 61);
            f7851t0.append(e.m.Layout_layout_constraintCircleRadius, 62);
            f7851t0.append(e.m.Layout_layout_constraintCircleAngle, 63);
            f7851t0.append(e.m.Layout_layout_constraintWidth_percent, 69);
            f7851t0.append(e.m.Layout_layout_constraintHeight_percent, 70);
            f7851t0.append(e.m.Layout_chainUseRtl, 71);
            f7851t0.append(e.m.Layout_barrierDirection, 72);
            f7851t0.append(e.m.Layout_barrierMargin, 73);
            f7851t0.append(e.m.Layout_constraint_referenced_ids, 74);
            f7851t0.append(e.m.Layout_barrierAllowsGoneWidgets, 75);
        }

        public void a(b bVar) {
            this.f7865a = bVar.f7865a;
            this.f7871d = bVar.f7871d;
            this.f7867b = bVar.f7867b;
            this.f7873e = bVar.f7873e;
            this.f7875f = bVar.f7875f;
            this.f7877g = bVar.f7877g;
            this.f7879h = bVar.f7879h;
            this.f7881i = bVar.f7881i;
            this.f7883j = bVar.f7883j;
            this.f7885k = bVar.f7885k;
            this.f7887l = bVar.f7887l;
            this.f7889m = bVar.f7889m;
            this.f7891n = bVar.f7891n;
            this.f7893o = bVar.f7893o;
            this.f7895p = bVar.f7895p;
            this.f7897q = bVar.f7897q;
            this.f7899r = bVar.f7899r;
            this.f7900s = bVar.f7900s;
            this.f7901t = bVar.f7901t;
            this.f7902u = bVar.f7902u;
            this.f7903v = bVar.f7903v;
            this.f7904w = bVar.f7904w;
            this.f7905x = bVar.f7905x;
            this.f7906y = bVar.f7906y;
            this.f7907z = bVar.f7907z;
            this.A = bVar.A;
            this.B = bVar.B;
            this.C = bVar.C;
            this.D = bVar.D;
            this.E = bVar.E;
            this.F = bVar.F;
            this.G = bVar.G;
            this.H = bVar.H;
            this.I = bVar.I;
            this.J = bVar.J;
            this.K = bVar.K;
            this.L = bVar.L;
            this.M = bVar.M;
            this.N = bVar.N;
            this.O = bVar.O;
            this.P = bVar.P;
            this.Q = bVar.Q;
            this.R = bVar.R;
            this.S = bVar.S;
            this.T = bVar.T;
            this.U = bVar.U;
            this.V = bVar.V;
            this.W = bVar.W;
            this.X = bVar.X;
            this.Y = bVar.Y;
            this.Z = bVar.Z;
            this.f7866a0 = bVar.f7866a0;
            this.f7868b0 = bVar.f7868b0;
            this.f7870c0 = bVar.f7870c0;
            this.f7872d0 = bVar.f7872d0;
            this.f7874e0 = bVar.f7874e0;
            this.f7876f0 = bVar.f7876f0;
            this.f7878g0 = bVar.f7878g0;
            this.f7880h0 = bVar.f7880h0;
            this.f7882i0 = bVar.f7882i0;
            this.f7884j0 = bVar.f7884j0;
            this.f7890m0 = bVar.f7890m0;
            int[] iArr = bVar.f7886k0;
            if (iArr == null || bVar.f7888l0 != null) {
                this.f7886k0 = null;
            } else {
                this.f7886k0 = Arrays.copyOf(iArr, iArr.length);
            }
            this.f7888l0 = bVar.f7888l0;
            this.f7892n0 = bVar.f7892n0;
            this.f7894o0 = bVar.f7894o0;
            this.f7896p0 = bVar.f7896p0;
            this.f7898q0 = bVar.f7898q0;
        }

        /* JADX WARNING: type inference failed for: r2v8, types: [java.lang.String] */
        /* JADX WARNING: Multi-variable type inference failed */
        /* JADX WARNING: Unknown variable types count: 1 */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void b(androidx.constraintlayout.motion.widget.s r10, java.lang.StringBuilder r11) {
            /*
                r9 = this;
                java.lang.Class r0 = r9.getClass()
                java.lang.reflect.Field[] r0 = r0.getDeclaredFields()
                java.lang.String r1 = "\n"
                r11.append(r1)
                r1 = 0
            L_0x000e:
                int r2 = r0.length
                if (r1 >= r2) goto L_0x007d
                r2 = r0[r1]
                java.lang.String r3 = r2.getName()
                int r4 = r2.getModifiers()
                boolean r4 = java.lang.reflect.Modifier.isStatic(r4)
                if (r4 == 0) goto L_0x0022
                goto L_0x007a
            L_0x0022:
                java.lang.Object r4 = r2.get(r9)     // Catch:{ IllegalAccessException -> 0x0076 }
                java.lang.Class r2 = r2.getType()     // Catch:{ IllegalAccessException -> 0x0076 }
                java.lang.Class r5 = java.lang.Integer.TYPE     // Catch:{ IllegalAccessException -> 0x0076 }
                java.lang.String r6 = "\"\n"
                java.lang.String r7 = " = \""
                java.lang.String r8 = "    "
                if (r2 != r5) goto L_0x0059
                java.lang.Integer r4 = (java.lang.Integer) r4     // Catch:{ IllegalAccessException -> 0x0076 }
                int r2 = r4.intValue()     // Catch:{ IllegalAccessException -> 0x0076 }
                r5 = -1
                if (r2 == r5) goto L_0x007a
                int r2 = r4.intValue()     // Catch:{ IllegalAccessException -> 0x0076 }
                java.lang.String r2 = r10.X(r2)     // Catch:{ IllegalAccessException -> 0x0076 }
                r11.append(r8)     // Catch:{ IllegalAccessException -> 0x0076 }
                r11.append(r3)     // Catch:{ IllegalAccessException -> 0x0076 }
                r11.append(r7)     // Catch:{ IllegalAccessException -> 0x0076 }
                if (r2 != 0) goto L_0x0051
                goto L_0x0052
            L_0x0051:
                r4 = r2
            L_0x0052:
                r11.append(r4)     // Catch:{ IllegalAccessException -> 0x0076 }
            L_0x0055:
                r11.append(r6)     // Catch:{ IllegalAccessException -> 0x0076 }
                goto L_0x007a
            L_0x0059:
                java.lang.Class r5 = java.lang.Float.TYPE     // Catch:{ IllegalAccessException -> 0x0076 }
                if (r2 != r5) goto L_0x007a
                java.lang.Float r4 = (java.lang.Float) r4     // Catch:{ IllegalAccessException -> 0x0076 }
                float r2 = r4.floatValue()     // Catch:{ IllegalAccessException -> 0x0076 }
                r5 = -1082130432(0xffffffffbf800000, float:-1.0)
                int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
                if (r2 == 0) goto L_0x007a
                r11.append(r8)     // Catch:{ IllegalAccessException -> 0x0076 }
                r11.append(r3)     // Catch:{ IllegalAccessException -> 0x0076 }
                r11.append(r7)     // Catch:{ IllegalAccessException -> 0x0076 }
                r11.append(r4)     // Catch:{ IllegalAccessException -> 0x0076 }
                goto L_0x0055
            L_0x0076:
                r2 = move-exception
                r2.printStackTrace()
            L_0x007a:
                int r1 = r1 + 1
                goto L_0x000e
            L_0x007d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.c.b.b(androidx.constraintlayout.motion.widget.s, java.lang.StringBuilder):void");
        }

        /* access modifiers changed from: package-private */
        public void c(Context context, AttributeSet attributeSet) {
            StringBuilder sb2;
            String str;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.m.Layout);
            this.f7867b = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                int i11 = f7851t0.get(index);
                switch (i11) {
                    case 1:
                        this.f7899r = c.y0(obtainStyledAttributes, index, this.f7899r);
                        break;
                    case 2:
                        this.K = obtainStyledAttributes.getDimensionPixelSize(index, this.K);
                        break;
                    case 3:
                        this.f7897q = c.y0(obtainStyledAttributes, index, this.f7897q);
                        break;
                    case 4:
                        this.f7895p = c.y0(obtainStyledAttributes, index, this.f7895p);
                        break;
                    case 5:
                        this.A = obtainStyledAttributes.getString(index);
                        break;
                    case 6:
                        this.E = obtainStyledAttributes.getDimensionPixelOffset(index, this.E);
                        break;
                    case 7:
                        this.F = obtainStyledAttributes.getDimensionPixelOffset(index, this.F);
                        break;
                    case 8:
                        this.L = obtainStyledAttributes.getDimensionPixelSize(index, this.L);
                        break;
                    case 9:
                        this.f7905x = c.y0(obtainStyledAttributes, index, this.f7905x);
                        break;
                    case 10:
                        this.f7904w = c.y0(obtainStyledAttributes, index, this.f7904w);
                        break;
                    case 11:
                        this.R = obtainStyledAttributes.getDimensionPixelSize(index, this.R);
                        break;
                    case 12:
                        this.S = obtainStyledAttributes.getDimensionPixelSize(index, this.S);
                        break;
                    case 13:
                        this.O = obtainStyledAttributes.getDimensionPixelSize(index, this.O);
                        break;
                    case 14:
                        this.Q = obtainStyledAttributes.getDimensionPixelSize(index, this.Q);
                        break;
                    case 15:
                        this.T = obtainStyledAttributes.getDimensionPixelSize(index, this.T);
                        break;
                    case 16:
                        this.P = obtainStyledAttributes.getDimensionPixelSize(index, this.P);
                        break;
                    case 17:
                        this.f7875f = obtainStyledAttributes.getDimensionPixelOffset(index, this.f7875f);
                        break;
                    case 18:
                        this.f7877g = obtainStyledAttributes.getDimensionPixelOffset(index, this.f7877g);
                        break;
                    case 19:
                        this.f7879h = obtainStyledAttributes.getFloat(index, this.f7879h);
                        break;
                    case 20:
                        this.f7906y = obtainStyledAttributes.getFloat(index, this.f7906y);
                        break;
                    case 21:
                        this.f7873e = obtainStyledAttributes.getLayoutDimension(index, this.f7873e);
                        break;
                    case 22:
                        this.f7871d = obtainStyledAttributes.getLayoutDimension(index, this.f7871d);
                        break;
                    case 23:
                        this.H = obtainStyledAttributes.getDimensionPixelSize(index, this.H);
                        break;
                    case 24:
                        this.f7883j = c.y0(obtainStyledAttributes, index, this.f7883j);
                        break;
                    case 25:
                        this.f7885k = c.y0(obtainStyledAttributes, index, this.f7885k);
                        break;
                    case 26:
                        this.G = obtainStyledAttributes.getInt(index, this.G);
                        break;
                    case 27:
                        this.I = obtainStyledAttributes.getDimensionPixelSize(index, this.I);
                        break;
                    case 28:
                        this.f7887l = c.y0(obtainStyledAttributes, index, this.f7887l);
                        break;
                    case 29:
                        this.f7889m = c.y0(obtainStyledAttributes, index, this.f7889m);
                        break;
                    case 30:
                        this.M = obtainStyledAttributes.getDimensionPixelSize(index, this.M);
                        break;
                    case 31:
                        this.f7902u = c.y0(obtainStyledAttributes, index, this.f7902u);
                        break;
                    case 32:
                        this.f7903v = c.y0(obtainStyledAttributes, index, this.f7903v);
                        break;
                    case 33:
                        this.J = obtainStyledAttributes.getDimensionPixelSize(index, this.J);
                        break;
                    case 34:
                        this.f7893o = c.y0(obtainStyledAttributes, index, this.f7893o);
                        break;
                    case 35:
                        this.f7891n = c.y0(obtainStyledAttributes, index, this.f7891n);
                        break;
                    case 36:
                        this.f7907z = obtainStyledAttributes.getFloat(index, this.f7907z);
                        break;
                    case 37:
                        this.W = obtainStyledAttributes.getFloat(index, this.W);
                        break;
                    case 38:
                        this.V = obtainStyledAttributes.getFloat(index, this.V);
                        break;
                    case 39:
                        this.X = obtainStyledAttributes.getInt(index, this.X);
                        break;
                    case 40:
                        this.Y = obtainStyledAttributes.getInt(index, this.Y);
                        break;
                    case 41:
                        c.A0(this, obtainStyledAttributes, index, 0);
                        break;
                    case 42:
                        c.A0(this, obtainStyledAttributes, index, 1);
                        break;
                    default:
                        switch (i11) {
                            case 61:
                                this.B = c.y0(obtainStyledAttributes, index, this.B);
                                break;
                            case 62:
                                this.C = obtainStyledAttributes.getDimensionPixelSize(index, this.C);
                                break;
                            case 63:
                                this.D = obtainStyledAttributes.getFloat(index, this.D);
                                break;
                            default:
                                switch (i11) {
                                    case 69:
                                        this.f7876f0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                        continue;
                                    case 70:
                                        this.f7878g0 = obtainStyledAttributes.getFloat(index, 1.0f);
                                        continue;
                                    case 71:
                                        Log.e(c.f7742h, "CURRENTLY UNSUPPORTED");
                                        continue;
                                    case 72:
                                        this.f7880h0 = obtainStyledAttributes.getInt(index, this.f7880h0);
                                        continue;
                                    case 73:
                                        this.f7882i0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f7882i0);
                                        continue;
                                    case 74:
                                        this.f7888l0 = obtainStyledAttributes.getString(index);
                                        continue;
                                    case 75:
                                        this.f7896p0 = obtainStyledAttributes.getBoolean(index, this.f7896p0);
                                        continue;
                                    case 76:
                                        this.f7898q0 = obtainStyledAttributes.getInt(index, this.f7898q0);
                                        continue;
                                    case 77:
                                        this.f7900s = c.y0(obtainStyledAttributes, index, this.f7900s);
                                        continue;
                                    case 78:
                                        this.f7901t = c.y0(obtainStyledAttributes, index, this.f7901t);
                                        continue;
                                    case 79:
                                        this.U = obtainStyledAttributes.getDimensionPixelSize(index, this.U);
                                        continue;
                                    case 80:
                                        this.N = obtainStyledAttributes.getDimensionPixelSize(index, this.N);
                                        continue;
                                    case 81:
                                        this.Z = obtainStyledAttributes.getInt(index, this.Z);
                                        continue;
                                    case 82:
                                        this.f7866a0 = obtainStyledAttributes.getInt(index, this.f7866a0);
                                        continue;
                                    case 83:
                                        this.f7870c0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f7870c0);
                                        continue;
                                    case 84:
                                        this.f7868b0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f7868b0);
                                        continue;
                                    case 85:
                                        this.f7874e0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f7874e0);
                                        continue;
                                    case 86:
                                        this.f7872d0 = obtainStyledAttributes.getDimensionPixelSize(index, this.f7872d0);
                                        continue;
                                    case 87:
                                        this.f7892n0 = obtainStyledAttributes.getBoolean(index, this.f7892n0);
                                        continue;
                                    case 88:
                                        this.f7894o0 = obtainStyledAttributes.getBoolean(index, this.f7894o0);
                                        continue;
                                    case 89:
                                        this.f7890m0 = obtainStyledAttributes.getString(index);
                                        continue;
                                    case 90:
                                        this.f7881i = obtainStyledAttributes.getBoolean(index, this.f7881i);
                                        continue;
                                    case 91:
                                        sb2 = new StringBuilder();
                                        str = "unused attribute 0x";
                                        break;
                                    default:
                                        sb2 = new StringBuilder();
                                        str = "Unknown attribute 0x";
                                        break;
                                }
                                sb2.append(str);
                                sb2.append(Integer.toHexString(index));
                                sb2.append("   ");
                                sb2.append(f7851t0.get(index));
                                Log.w(c.f7742h, sb2.toString());
                                break;
                        }
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    /* renamed from: androidx.constraintlayout.widget.c$c  reason: collision with other inner class name */
    public static class C0052c {
        private static final int A = 9;
        private static final int B = 10;

        /* renamed from: o  reason: collision with root package name */
        private static final int f7908o = -2;

        /* renamed from: p  reason: collision with root package name */
        private static final int f7909p = -1;

        /* renamed from: q  reason: collision with root package name */
        private static final int f7910q = -3;

        /* renamed from: r  reason: collision with root package name */
        private static SparseIntArray f7911r = null;

        /* renamed from: s  reason: collision with root package name */
        private static final int f7912s = 1;

        /* renamed from: t  reason: collision with root package name */
        private static final int f7913t = 2;

        /* renamed from: u  reason: collision with root package name */
        private static final int f7914u = 3;

        /* renamed from: v  reason: collision with root package name */
        private static final int f7915v = 4;

        /* renamed from: w  reason: collision with root package name */
        private static final int f7916w = 5;

        /* renamed from: x  reason: collision with root package name */
        private static final int f7917x = 6;

        /* renamed from: y  reason: collision with root package name */
        private static final int f7918y = 7;

        /* renamed from: z  reason: collision with root package name */
        private static final int f7919z = 8;

        /* renamed from: a  reason: collision with root package name */
        public boolean f7920a = false;

        /* renamed from: b  reason: collision with root package name */
        public int f7921b = -1;

        /* renamed from: c  reason: collision with root package name */
        public int f7922c = 0;

        /* renamed from: d  reason: collision with root package name */
        public String f7923d = null;

        /* renamed from: e  reason: collision with root package name */
        public int f7924e = -1;

        /* renamed from: f  reason: collision with root package name */
        public int f7925f = 0;

        /* renamed from: g  reason: collision with root package name */
        public float f7926g = Float.NaN;

        /* renamed from: h  reason: collision with root package name */
        public int f7927h = -1;

        /* renamed from: i  reason: collision with root package name */
        public float f7928i = Float.NaN;

        /* renamed from: j  reason: collision with root package name */
        public float f7929j = Float.NaN;

        /* renamed from: k  reason: collision with root package name */
        public int f7930k = -1;

        /* renamed from: l  reason: collision with root package name */
        public String f7931l = null;

        /* renamed from: m  reason: collision with root package name */
        public int f7932m = -3;

        /* renamed from: n  reason: collision with root package name */
        public int f7933n = -1;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f7911r = sparseIntArray;
            sparseIntArray.append(e.m.Motion_motionPathRotate, 1);
            f7911r.append(e.m.Motion_pathMotionArc, 2);
            f7911r.append(e.m.Motion_transitionEasing, 3);
            f7911r.append(e.m.Motion_drawPath, 4);
            f7911r.append(e.m.Motion_animateRelativeTo, 5);
            f7911r.append(e.m.Motion_animateCircleAngleTo, 6);
            f7911r.append(e.m.Motion_motionStagger, 7);
            f7911r.append(e.m.Motion_quantizeMotionSteps, 8);
            f7911r.append(e.m.Motion_quantizeMotionPhase, 9);
            f7911r.append(e.m.Motion_quantizeMotionInterpolator, 10);
        }

        public void a(C0052c cVar) {
            this.f7920a = cVar.f7920a;
            this.f7921b = cVar.f7921b;
            this.f7923d = cVar.f7923d;
            this.f7924e = cVar.f7924e;
            this.f7925f = cVar.f7925f;
            this.f7928i = cVar.f7928i;
            this.f7926g = cVar.f7926g;
            this.f7927h = cVar.f7927h;
        }

        /* access modifiers changed from: package-private */
        public void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.m.Motion);
            this.f7920a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                switch (f7911r.get(index)) {
                    case 1:
                        this.f7928i = obtainStyledAttributes.getFloat(index, this.f7928i);
                        break;
                    case 2:
                        this.f7924e = obtainStyledAttributes.getInt(index, this.f7924e);
                        break;
                    case 3:
                        this.f7923d = obtainStyledAttributes.peekValue(index).type == 3 ? obtainStyledAttributes.getString(index) : androidx.constraintlayout.core.motion.utils.d.f5923o[obtainStyledAttributes.getInteger(index, 0)];
                        break;
                    case 4:
                        this.f7925f = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 5:
                        this.f7921b = c.y0(obtainStyledAttributes, index, this.f7921b);
                        break;
                    case 6:
                        this.f7922c = obtainStyledAttributes.getInteger(index, this.f7922c);
                        break;
                    case 7:
                        this.f7926g = obtainStyledAttributes.getFloat(index, this.f7926g);
                        break;
                    case 8:
                        this.f7930k = obtainStyledAttributes.getInteger(index, this.f7930k);
                        break;
                    case 9:
                        this.f7929j = obtainStyledAttributes.getFloat(index, this.f7929j);
                        break;
                    case 10:
                        int i11 = obtainStyledAttributes.peekValue(index).type;
                        if (i11 != 1) {
                            if (i11 != 3) {
                                this.f7932m = obtainStyledAttributes.getInteger(index, this.f7933n);
                                break;
                            } else {
                                String string = obtainStyledAttributes.getString(index);
                                this.f7931l = string;
                                if (string.indexOf(com.tplink.tpm5.component.more.wan.b.K) <= 0) {
                                    this.f7932m = -1;
                                    break;
                                } else {
                                    this.f7933n = obtainStyledAttributes.getResourceId(index, -1);
                                }
                            }
                        } else {
                            int resourceId = obtainStyledAttributes.getResourceId(index, -1);
                            this.f7933n = resourceId;
                            if (resourceId == -1) {
                                break;
                            }
                        }
                        this.f7932m = -2;
                        break;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public boolean f7934a = false;

        /* renamed from: b  reason: collision with root package name */
        public int f7935b = 0;

        /* renamed from: c  reason: collision with root package name */
        public int f7936c = 0;

        /* renamed from: d  reason: collision with root package name */
        public float f7937d = 1.0f;

        /* renamed from: e  reason: collision with root package name */
        public float f7938e = Float.NaN;

        public void a(d dVar) {
            this.f7934a = dVar.f7934a;
            this.f7935b = dVar.f7935b;
            this.f7937d = dVar.f7937d;
            this.f7938e = dVar.f7938e;
            this.f7936c = dVar.f7936c;
        }

        /* access modifiers changed from: package-private */
        public void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.m.PropertySet);
            this.f7934a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == e.m.PropertySet_android_alpha) {
                    this.f7937d = obtainStyledAttributes.getFloat(index, this.f7937d);
                } else if (index == e.m.PropertySet_android_visibility) {
                    this.f7935b = obtainStyledAttributes.getInt(index, this.f7935b);
                    this.f7935b = c.U[this.f7935b];
                } else if (index == e.m.PropertySet_visibilityMode) {
                    this.f7936c = obtainStyledAttributes.getInt(index, this.f7936c);
                } else if (index == e.m.PropertySet_motionProgress) {
                    this.f7938e = obtainStyledAttributes.getFloat(index, this.f7938e);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public static class e {
        private static final int A = 12;

        /* renamed from: o  reason: collision with root package name */
        private static SparseIntArray f7939o = null;

        /* renamed from: p  reason: collision with root package name */
        private static final int f7940p = 1;

        /* renamed from: q  reason: collision with root package name */
        private static final int f7941q = 2;

        /* renamed from: r  reason: collision with root package name */
        private static final int f7942r = 3;

        /* renamed from: s  reason: collision with root package name */
        private static final int f7943s = 4;

        /* renamed from: t  reason: collision with root package name */
        private static final int f7944t = 5;

        /* renamed from: u  reason: collision with root package name */
        private static final int f7945u = 6;

        /* renamed from: v  reason: collision with root package name */
        private static final int f7946v = 7;

        /* renamed from: w  reason: collision with root package name */
        private static final int f7947w = 8;

        /* renamed from: x  reason: collision with root package name */
        private static final int f7948x = 9;

        /* renamed from: y  reason: collision with root package name */
        private static final int f7949y = 10;

        /* renamed from: z  reason: collision with root package name */
        private static final int f7950z = 11;

        /* renamed from: a  reason: collision with root package name */
        public boolean f7951a = false;

        /* renamed from: b  reason: collision with root package name */
        public float f7952b = 0.0f;

        /* renamed from: c  reason: collision with root package name */
        public float f7953c = 0.0f;

        /* renamed from: d  reason: collision with root package name */
        public float f7954d = 0.0f;

        /* renamed from: e  reason: collision with root package name */
        public float f7955e = 1.0f;

        /* renamed from: f  reason: collision with root package name */
        public float f7956f = 1.0f;

        /* renamed from: g  reason: collision with root package name */
        public float f7957g = Float.NaN;

        /* renamed from: h  reason: collision with root package name */
        public float f7958h = Float.NaN;

        /* renamed from: i  reason: collision with root package name */
        public int f7959i = -1;

        /* renamed from: j  reason: collision with root package name */
        public float f7960j = 0.0f;

        /* renamed from: k  reason: collision with root package name */
        public float f7961k = 0.0f;

        /* renamed from: l  reason: collision with root package name */
        public float f7962l = 0.0f;

        /* renamed from: m  reason: collision with root package name */
        public boolean f7963m = false;

        /* renamed from: n  reason: collision with root package name */
        public float f7964n = 0.0f;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f7939o = sparseIntArray;
            sparseIntArray.append(e.m.Transform_android_rotation, 1);
            f7939o.append(e.m.Transform_android_rotationX, 2);
            f7939o.append(e.m.Transform_android_rotationY, 3);
            f7939o.append(e.m.Transform_android_scaleX, 4);
            f7939o.append(e.m.Transform_android_scaleY, 5);
            f7939o.append(e.m.Transform_android_transformPivotX, 6);
            f7939o.append(e.m.Transform_android_transformPivotY, 7);
            f7939o.append(e.m.Transform_android_translationX, 8);
            f7939o.append(e.m.Transform_android_translationY, 9);
            f7939o.append(e.m.Transform_android_translationZ, 10);
            f7939o.append(e.m.Transform_android_elevation, 11);
            f7939o.append(e.m.Transform_transformPivotTarget, 12);
        }

        public void a(e eVar) {
            this.f7951a = eVar.f7951a;
            this.f7952b = eVar.f7952b;
            this.f7953c = eVar.f7953c;
            this.f7954d = eVar.f7954d;
            this.f7955e = eVar.f7955e;
            this.f7956f = eVar.f7956f;
            this.f7957g = eVar.f7957g;
            this.f7958h = eVar.f7958h;
            this.f7959i = eVar.f7959i;
            this.f7960j = eVar.f7960j;
            this.f7961k = eVar.f7961k;
            this.f7962l = eVar.f7962l;
            this.f7963m = eVar.f7963m;
            this.f7964n = eVar.f7964n;
        }

        /* access modifiers changed from: package-private */
        public void b(Context context, AttributeSet attributeSet) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.m.Transform);
            this.f7951a = true;
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                switch (f7939o.get(index)) {
                    case 1:
                        this.f7952b = obtainStyledAttributes.getFloat(index, this.f7952b);
                        break;
                    case 2:
                        this.f7953c = obtainStyledAttributes.getFloat(index, this.f7953c);
                        break;
                    case 3:
                        this.f7954d = obtainStyledAttributes.getFloat(index, this.f7954d);
                        break;
                    case 4:
                        this.f7955e = obtainStyledAttributes.getFloat(index, this.f7955e);
                        break;
                    case 5:
                        this.f7956f = obtainStyledAttributes.getFloat(index, this.f7956f);
                        break;
                    case 6:
                        this.f7957g = obtainStyledAttributes.getDimension(index, this.f7957g);
                        break;
                    case 7:
                        this.f7958h = obtainStyledAttributes.getDimension(index, this.f7958h);
                        break;
                    case 8:
                        this.f7960j = obtainStyledAttributes.getDimension(index, this.f7960j);
                        break;
                    case 9:
                        this.f7961k = obtainStyledAttributes.getDimension(index, this.f7961k);
                        break;
                    case 10:
                        this.f7962l = obtainStyledAttributes.getDimension(index, this.f7962l);
                        break;
                    case 11:
                        this.f7963m = true;
                        this.f7964n = obtainStyledAttributes.getDimension(index, this.f7964n);
                        break;
                    case 12:
                        this.f7959i = c.y0(obtainStyledAttributes, index, this.f7959i);
                        break;
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    class f {

        /* renamed from: o  reason: collision with root package name */
        private static final String f7965o = "       ";

        /* renamed from: a  reason: collision with root package name */
        Writer f7966a;

        /* renamed from: b  reason: collision with root package name */
        ConstraintLayout f7967b;

        /* renamed from: c  reason: collision with root package name */
        Context f7968c;

        /* renamed from: d  reason: collision with root package name */
        int f7969d;

        /* renamed from: e  reason: collision with root package name */
        int f7970e = 0;

        /* renamed from: f  reason: collision with root package name */
        final String f7971f = "'left'";

        /* renamed from: g  reason: collision with root package name */
        final String f7972g = "'right'";

        /* renamed from: h  reason: collision with root package name */
        final String f7973h = "'baseline'";

        /* renamed from: i  reason: collision with root package name */
        final String f7974i = "'bottom'";

        /* renamed from: j  reason: collision with root package name */
        final String f7975j = "'top'";

        /* renamed from: k  reason: collision with root package name */
        final String f7976k = "'start'";

        /* renamed from: l  reason: collision with root package name */
        final String f7977l = "'end'";

        /* renamed from: m  reason: collision with root package name */
        HashMap<Integer, String> f7978m = new HashMap<>();

        f(Writer writer, ConstraintLayout constraintLayout, int i10) throws IOException {
            this.f7966a = writer;
            this.f7967b = constraintLayout;
            this.f7968c = constraintLayout.getContext();
            this.f7969d = i10;
        }

        private void e(String str, int i10, int i11, float f10, int i12, int i13, boolean z10) throws IOException {
            Writer writer;
            StringBuilder sb2;
            String str2;
            Writer writer2;
            StringBuilder sb3;
            String str3;
            StringBuilder sb4;
            Writer writer3;
            String str4;
            if (i10 == 0) {
                if (i13 == -1 && i12 == -1) {
                    if (i11 == 1) {
                        writer3 = this.f7966a;
                        sb4 = new StringBuilder();
                        sb4.append(f7965o);
                        sb4.append(str);
                        str4 = ": '???????????',\n";
                    } else if (i11 == 2) {
                        writer3 = this.f7966a;
                        sb4 = new StringBuilder();
                        sb4.append(f7965o);
                        sb4.append(str);
                        sb4.append(": '");
                        sb4.append(f10);
                        str4 = "%',\n";
                    } else {
                        return;
                    }
                    sb4.append(str4);
                } else if (i11 != 0) {
                    if (i11 == 1) {
                        writer2 = this.f7966a;
                        sb3 = new StringBuilder();
                        sb3.append(f7965o);
                        sb3.append(str);
                        str3 = ": {'wrap' ,";
                    } else if (i11 == 2) {
                        writer2 = this.f7966a;
                        sb3 = new StringBuilder();
                        sb3.append(f7965o);
                        sb3.append(str);
                        sb3.append(": {'");
                        sb3.append(f10);
                        str3 = "'% ,";
                    } else {
                        return;
                    }
                    sb4.append(str3);
                    sb4.append(i12);
                    sb4.append(", ");
                    sb4.append(i13);
                    sb4.append("}\n");
                } else {
                    Writer writer4 = this.f7966a;
                    writer4.write(f7965o + str + ": {'spread' ," + i12 + ", " + i13 + "}\n");
                    return;
                }
                writer3.write(sb4.toString());
                return;
            }
            if (i10 == -2) {
                writer = this.f7966a;
                sb2 = new StringBuilder();
                sb2.append(f7965o);
                sb2.append(str);
                str2 = ": 'wrap'\n";
            } else if (i10 == -1) {
                writer = this.f7966a;
                sb2 = new StringBuilder();
                sb2.append(f7965o);
                sb2.append(str);
                str2 = ": 'parent'\n";
            } else {
                Writer writer5 = this.f7966a;
                writer5.write(f7965o + str + kl.a.f87086c + i10 + ",\n");
                return;
            }
            sb2.append(str2);
            writer.write(sb2.toString());
        }

        private void f(int i10, int i11, int i12, float f10) {
        }

        /* access modifiers changed from: package-private */
        public String a(int i10) {
            if (this.f7978m.containsKey(Integer.valueOf(i10))) {
                return "'" + this.f7978m.get(Integer.valueOf(i10)) + "'";
            } else if (i10 == 0) {
                return "'parent'";
            } else {
                String b10 = b(i10);
                this.f7978m.put(Integer.valueOf(i10), b10);
                return "'" + b10 + "'";
            }
        }

        /* access modifiers changed from: package-private */
        public String b(int i10) {
            if (i10 != -1) {
                try {
                    return this.f7968c.getResources().getResourceEntryName(i10);
                } catch (Exception unused) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("unknown");
                    int i11 = this.f7970e + 1;
                    this.f7970e = i11;
                    sb2.append(i11);
                    return sb2.toString();
                }
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("unknown");
                int i12 = this.f7970e + 1;
                this.f7970e = i12;
                sb3.append(i12);
                return sb3.toString();
            }
        }

        /* access modifiers changed from: package-private */
        public void c(int i10, float f10, int i11) throws IOException {
            if (i10 != -1) {
                this.f7966a.write("       circle");
                this.f7966a.write(":[");
                this.f7966a.write(a(i10));
                Writer writer = this.f7966a;
                writer.write(", " + f10);
                Writer writer2 = this.f7966a;
                writer2.write(i11 + "]");
            }
        }

        /* access modifiers changed from: package-private */
        public void d(String str, int i10, String str2, int i11, int i12) throws IOException {
            if (i10 != -1) {
                Writer writer = this.f7966a;
                writer.write(f7965o + str);
                this.f7966a.write(":[");
                this.f7966a.write(a(i10));
                this.f7966a.write(" , ");
                this.f7966a.write(str2);
                if (i11 != 0) {
                    Writer writer2 = this.f7966a;
                    writer2.write(" , " + i11);
                }
                this.f7966a.write("],\n");
            }
        }

        /* access modifiers changed from: package-private */
        public void g() throws IOException {
            this.f7966a.write("\n'ConstraintSet':{\n");
            for (Integer num : c.this.f7805g.keySet()) {
                String a10 = a(num.intValue());
                Writer writer = this.f7966a;
                writer.write(a10 + ":{\n");
                b bVar = ((a) c.this.f7805g.get(num)).f7810e;
                e("height", bVar.f7873e, bVar.f7866a0, bVar.f7878g0, bVar.f7874e0, bVar.f7870c0, bVar.f7894o0);
                e("width", bVar.f7871d, bVar.Z, bVar.f7876f0, bVar.f7872d0, bVar.f7868b0, bVar.f7892n0);
                d("'left'", bVar.f7883j, "'left'", bVar.H, bVar.O);
                d("'left'", bVar.f7885k, "'right'", bVar.H, bVar.O);
                d("'right'", bVar.f7887l, "'left'", bVar.I, bVar.Q);
                d("'right'", bVar.f7889m, "'right'", bVar.I, bVar.Q);
                d("'baseline'", bVar.f7899r, "'baseline'", -1, bVar.U);
                d("'baseline'", bVar.f7900s, "'top'", -1, bVar.U);
                d("'baseline'", bVar.f7901t, "'bottom'", -1, bVar.U);
                d("'top'", bVar.f7893o, "'bottom'", bVar.J, bVar.P);
                d("'top'", bVar.f7891n, "'top'", bVar.J, bVar.P);
                d("'bottom'", bVar.f7897q, "'bottom'", bVar.K, bVar.R);
                d("'bottom'", bVar.f7895p, "'top'", bVar.K, bVar.R);
                d("'start'", bVar.f7903v, "'start'", bVar.M, bVar.T);
                d("'start'", bVar.f7902u, "'end'", bVar.M, bVar.T);
                d("'end'", bVar.f7904w, "'start'", bVar.L, bVar.S);
                d("'end'", bVar.f7905x, "'end'", bVar.L, bVar.S);
                i("'horizontalBias'", bVar.f7906y, 0.5f);
                i("'verticalBias'", bVar.f7907z, 0.5f);
                c(bVar.B, bVar.D, bVar.C);
                f(bVar.G, bVar.f7875f, bVar.f7877g, bVar.f7879h);
                k("'dimensionRatio'", bVar.A);
                j("'barrierMargin'", bVar.f7882i0);
                j("'type'", bVar.f7884j0);
                k("'ReferenceId'", bVar.f7888l0);
                m("'mBarrierAllowsGoneWidgets'", bVar.f7896p0, true);
                j("'WrapBehavior'", bVar.f7898q0);
                h("'verticalWeight'", bVar.V);
                h("'horizontalWeight'", bVar.W);
                j("'horizontalChainStyle'", bVar.X);
                j("'verticalChainStyle'", bVar.Y);
                j("'barrierDirection'", bVar.f7880h0);
                int[] iArr = bVar.f7886k0;
                if (iArr != null) {
                    n("'ReferenceIds'", iArr);
                }
                this.f7966a.write("}\n");
            }
            this.f7966a.write("}\n");
        }

        /* access modifiers changed from: package-private */
        public void h(String str, float f10) throws IOException {
            if (f10 != -1.0f) {
                Writer writer = this.f7966a;
                writer.write(f7965o + str);
                Writer writer2 = this.f7966a;
                writer2.write(kl.a.f87086c + f10);
                this.f7966a.write(",\n");
            }
        }

        /* access modifiers changed from: package-private */
        public void i(String str, float f10, float f11) throws IOException {
            if (f10 != f11) {
                Writer writer = this.f7966a;
                writer.write(f7965o + str);
                Writer writer2 = this.f7966a;
                writer2.write(kl.a.f87086c + f10);
                this.f7966a.write(",\n");
            }
        }

        /* access modifiers changed from: package-private */
        public void j(String str, int i10) throws IOException {
            if (i10 != 0 && i10 != -1) {
                Writer writer = this.f7966a;
                writer.write(f7965o + str);
                this.f7966a.write(":");
                Writer writer2 = this.f7966a;
                writer2.write(", " + i10);
                this.f7966a.write("\n");
            }
        }

        /* access modifiers changed from: package-private */
        public void k(String str, String str2) throws IOException {
            if (str2 != null) {
                Writer writer = this.f7966a;
                writer.write(f7965o + str);
                this.f7966a.write(":");
                Writer writer2 = this.f7966a;
                writer2.write(", " + str2);
                this.f7966a.write("\n");
            }
        }

        /* access modifiers changed from: package-private */
        public void l(String str, boolean z10) throws IOException {
            if (z10) {
                Writer writer = this.f7966a;
                writer.write(f7965o + str);
                Writer writer2 = this.f7966a;
                writer2.write(kl.a.f87086c + z10);
                this.f7966a.write(",\n");
            }
        }

        /* access modifiers changed from: package-private */
        public void m(String str, boolean z10, boolean z11) throws IOException {
            if (z10 != z11) {
                Writer writer = this.f7966a;
                writer.write(f7965o + str);
                Writer writer2 = this.f7966a;
                writer2.write(kl.a.f87086c + z10);
                this.f7966a.write(",\n");
            }
        }

        /* access modifiers changed from: package-private */
        public void n(String str, int[] iArr) throws IOException {
            if (iArr != null) {
                Writer writer = this.f7966a;
                writer.write(f7965o + str);
                this.f7966a.write(kl.a.f87086c);
                int i10 = 0;
                while (i10 < iArr.length) {
                    Writer writer2 = this.f7966a;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i10 == 0 ? "[" : ", ");
                    sb2.append(a(iArr[i10]));
                    writer2.write(sb2.toString());
                    i10++;
                }
                this.f7966a.write("],\n");
            }
        }
    }

    class g {

        /* renamed from: o  reason: collision with root package name */
        private static final String f7980o = "\n       ";

        /* renamed from: a  reason: collision with root package name */
        Writer f7981a;

        /* renamed from: b  reason: collision with root package name */
        ConstraintLayout f7982b;

        /* renamed from: c  reason: collision with root package name */
        Context f7983c;

        /* renamed from: d  reason: collision with root package name */
        int f7984d;

        /* renamed from: e  reason: collision with root package name */
        int f7985e = 0;

        /* renamed from: f  reason: collision with root package name */
        final String f7986f = "'left'";

        /* renamed from: g  reason: collision with root package name */
        final String f7987g = "'right'";

        /* renamed from: h  reason: collision with root package name */
        final String f7988h = "'baseline'";

        /* renamed from: i  reason: collision with root package name */
        final String f7989i = "'bottom'";

        /* renamed from: j  reason: collision with root package name */
        final String f7990j = "'top'";

        /* renamed from: k  reason: collision with root package name */
        final String f7991k = "'start'";

        /* renamed from: l  reason: collision with root package name */
        final String f7992l = "'end'";

        /* renamed from: m  reason: collision with root package name */
        HashMap<Integer, String> f7993m = new HashMap<>();

        g(Writer writer, ConstraintLayout constraintLayout, int i10) throws IOException {
            this.f7981a = writer;
            this.f7982b = constraintLayout;
            this.f7983c = constraintLayout.getContext();
            this.f7984d = i10;
        }

        private void c(String str, int i10, int i11) throws IOException {
            Writer writer;
            StringBuilder sb2;
            String str2;
            if (i10 != i11) {
                if (i10 == -2) {
                    writer = this.f7981a;
                    sb2 = new StringBuilder();
                    sb2.append(f7980o);
                    sb2.append(str);
                    str2 = "=\"wrap_content\"";
                } else if (i10 == -1) {
                    writer = this.f7981a;
                    sb2 = new StringBuilder();
                    sb2.append(f7980o);
                    sb2.append(str);
                    str2 = "=\"match_parent\"";
                } else {
                    Writer writer2 = this.f7981a;
                    writer2.write(f7980o + str + "=\"" + i10 + "dp\"");
                    return;
                }
                sb2.append(str2);
                writer.write(sb2.toString());
            }
        }

        private void d(String str, boolean z10, boolean z11) throws IOException {
            if (z10 != z11) {
                Writer writer = this.f7981a;
                writer.write(f7980o + str + "=\"" + z10 + "dp\"");
            }
        }

        private void g(String str, int i10, int i11) throws IOException {
            if (i10 != i11) {
                Writer writer = this.f7981a;
                writer.write(f7980o + str + "=\"" + i10 + "dp\"");
            }
        }

        private void h(String str, int i10, String[] strArr, int i11) throws IOException {
            if (i10 != i11) {
                Writer writer = this.f7981a;
                writer.write(f7980o + str + "=\"" + strArr[i10] + "\"");
            }
        }

        /* access modifiers changed from: package-private */
        public String a(int i10) {
            if (this.f7993m.containsKey(Integer.valueOf(i10))) {
                return "@+id/" + this.f7993m.get(Integer.valueOf(i10)) + "";
            } else if (i10 == 0) {
                return c.V1;
            } else {
                String b10 = b(i10);
                this.f7993m.put(Integer.valueOf(i10), b10);
                return "@+id/" + b10 + "";
            }
        }

        /* access modifiers changed from: package-private */
        public String b(int i10) {
            if (i10 != -1) {
                try {
                    return this.f7983c.getResources().getResourceEntryName(i10);
                } catch (Exception unused) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("unknown");
                    int i11 = this.f7985e + 1;
                    this.f7985e = i11;
                    sb2.append(i11);
                    return sb2.toString();
                }
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("unknown");
                int i12 = this.f7985e + 1;
                this.f7985e = i12;
                sb3.append(i12);
                return sb3.toString();
            }
        }

        /* access modifiers changed from: package-private */
        public void e(int i10, float f10, int i11) throws IOException {
            if (i10 != -1) {
                this.f7981a.write("circle");
                this.f7981a.write(":[");
                this.f7981a.write(a(i10));
                Writer writer = this.f7981a;
                writer.write(", " + f10);
                Writer writer2 = this.f7981a;
                writer2.write(i11 + "]");
            }
        }

        /* access modifiers changed from: package-private */
        public void f(String str, int i10, String str2, int i11, int i12) throws IOException {
            if (i10 != -1) {
                Writer writer = this.f7981a;
                writer.write(f7980o + str);
                this.f7981a.write(":[");
                this.f7981a.write(a(i10));
                this.f7981a.write(" , ");
                this.f7981a.write(str2);
                if (i11 != 0) {
                    Writer writer2 = this.f7981a;
                    writer2.write(" , " + i11);
                }
                this.f7981a.write("],\n");
            }
        }

        /* access modifiers changed from: package-private */
        public void i() throws IOException {
            this.f7981a.write("\n<ConstraintSet>\n");
            for (Integer num : c.this.f7805g.keySet()) {
                String a10 = a(num.intValue());
                this.f7981a.write("  <Constraint");
                Writer writer = this.f7981a;
                writer.write("\n       android:id=\"" + a10 + "\"");
                b bVar = ((a) c.this.f7805g.get(num)).f7810e;
                c("android:layout_width", bVar.f7871d, -5);
                c("android:layout_height", bVar.f7873e, -5);
                j("app:layout_constraintGuide_begin", (float) bVar.f7875f, -1.0f);
                j("app:layout_constraintGuide_end", (float) bVar.f7877g, -1.0f);
                j("app:layout_constraintGuide_percent", bVar.f7879h, -1.0f);
                j("app:layout_constraintHorizontal_bias", bVar.f7906y, 0.5f);
                j("app:layout_constraintVertical_bias", bVar.f7907z, 0.5f);
                m("app:layout_constraintDimensionRatio", bVar.A, (String) null);
                o("app:layout_constraintCircle", bVar.B);
                j("app:layout_constraintCircleRadius", (float) bVar.C, 0.0f);
                j("app:layout_constraintCircleAngle", bVar.D, 0.0f);
                j("android:orientation", (float) bVar.G, -1.0f);
                j("app:layout_constraintVertical_weight", bVar.V, -1.0f);
                j("app:layout_constraintHorizontal_weight", bVar.W, -1.0f);
                j("app:layout_constraintHorizontal_chainStyle", (float) bVar.X, 0.0f);
                j("app:layout_constraintVertical_chainStyle", (float) bVar.Y, 0.0f);
                j("app:barrierDirection", (float) bVar.f7880h0, -1.0f);
                j("app:barrierMargin", (float) bVar.f7882i0, 0.0f);
                g("app:layout_marginLeft", bVar.H, 0);
                g("app:layout_goneMarginLeft", bVar.O, Integer.MIN_VALUE);
                g("app:layout_marginRight", bVar.I, 0);
                g("app:layout_goneMarginRight", bVar.Q, Integer.MIN_VALUE);
                g("app:layout_marginStart", bVar.M, 0);
                g("app:layout_goneMarginStart", bVar.T, Integer.MIN_VALUE);
                g("app:layout_marginEnd", bVar.L, 0);
                g("app:layout_goneMarginEnd", bVar.S, Integer.MIN_VALUE);
                g("app:layout_marginTop", bVar.J, 0);
                g("app:layout_goneMarginTop", bVar.P, Integer.MIN_VALUE);
                g("app:layout_marginBottom", bVar.K, 0);
                g("app:layout_goneMarginBottom", bVar.R, Integer.MIN_VALUE);
                g("app:goneBaselineMargin", bVar.U, Integer.MIN_VALUE);
                g("app:baselineMargin", bVar.N, 0);
                d("app:layout_constrainedWidth", bVar.f7892n0, false);
                d("app:layout_constrainedHeight", bVar.f7894o0, false);
                d("app:barrierAllowsGoneWidgets", bVar.f7896p0, true);
                j("app:layout_wrapBehaviorInParent", (float) bVar.f7898q0, 0.0f);
                o("app:baselineToBaseline", bVar.f7899r);
                o("app:baselineToBottom", bVar.f7901t);
                o("app:baselineToTop", bVar.f7900s);
                o("app:layout_constraintBottom_toBottomOf", bVar.f7897q);
                o("app:layout_constraintBottom_toTopOf", bVar.f7895p);
                o("app:layout_constraintEnd_toEndOf", bVar.f7905x);
                o("app:layout_constraintEnd_toStartOf", bVar.f7904w);
                o("app:layout_constraintLeft_toLeftOf", bVar.f7883j);
                o("app:layout_constraintLeft_toRightOf", bVar.f7885k);
                o("app:layout_constraintRight_toLeftOf", bVar.f7887l);
                o("app:layout_constraintRight_toRightOf", bVar.f7889m);
                o("app:layout_constraintStart_toEndOf", bVar.f7902u);
                o("app:layout_constraintStart_toStartOf", bVar.f7903v);
                o("app:layout_constraintTop_toBottomOf", bVar.f7893o);
                o("app:layout_constraintTop_toTopOf", bVar.f7891n);
                String[] strArr = {"spread", "wrap", "percent"};
                h("app:layout_constraintHeight_default", bVar.f7866a0, strArr, 0);
                j("app:layout_constraintHeight_percent", bVar.f7878g0, 1.0f);
                g("app:layout_constraintHeight_min", bVar.f7874e0, 0);
                g("app:layout_constraintHeight_max", bVar.f7870c0, 0);
                d("android:layout_constrainedHeight", bVar.f7894o0, false);
                h("app:layout_constraintWidth_default", bVar.Z, strArr, 0);
                j("app:layout_constraintWidth_percent", bVar.f7876f0, 1.0f);
                g("app:layout_constraintWidth_min", bVar.f7872d0, 0);
                g("app:layout_constraintWidth_max", bVar.f7868b0, 0);
                d("android:layout_constrainedWidth", bVar.f7892n0, false);
                j("app:layout_constraintVertical_weight", bVar.V, -1.0f);
                j("app:layout_constraintHorizontal_weight", bVar.W, -1.0f);
                k("app:layout_constraintHorizontal_chainStyle", bVar.X);
                k("app:layout_constraintVertical_chainStyle", bVar.Y);
                h("app:barrierDirection", bVar.f7880h0, new String[]{"left", "right", "top", "bottom", "start", "end"}, -1);
                m("app:layout_constraintTag", bVar.f7890m0, (String) null);
                int[] iArr = bVar.f7886k0;
                if (iArr != null) {
                    n("'ReferenceIds'", iArr);
                }
                this.f7981a.write(" />\n");
            }
            this.f7981a.write("</ConstraintSet>\n");
        }

        /* access modifiers changed from: package-private */
        public void j(String str, float f10, float f11) throws IOException {
            if (f10 != f11) {
                Writer writer = this.f7981a;
                writer.write(f7980o + str);
                Writer writer2 = this.f7981a;
                writer2.write("=\"" + f10 + "\"");
            }
        }

        /* access modifiers changed from: package-private */
        public void k(String str, int i10) throws IOException {
            if (i10 != 0 && i10 != -1) {
                Writer writer = this.f7981a;
                writer.write(f7980o + str + "=\"" + i10 + "\"\n");
            }
        }

        /* access modifiers changed from: package-private */
        public void l(String str, String str2) throws IOException {
            if (str2 != null) {
                this.f7981a.write(str);
                this.f7981a.write(":");
                Writer writer = this.f7981a;
                writer.write(", " + str2);
                this.f7981a.write("\n");
            }
        }

        /* access modifiers changed from: package-private */
        public void m(String str, String str2, String str3) throws IOException {
            if (str2 != null && !str2.equals(str3)) {
                Writer writer = this.f7981a;
                writer.write(f7980o + str);
                Writer writer2 = this.f7981a;
                writer2.write("=\"" + str2 + "\"");
            }
        }

        /* access modifiers changed from: package-private */
        public void n(String str, int[] iArr) throws IOException {
            if (iArr != null) {
                Writer writer = this.f7981a;
                writer.write(f7980o + str);
                this.f7981a.write(":");
                int i10 = 0;
                while (i10 < iArr.length) {
                    Writer writer2 = this.f7981a;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i10 == 0 ? "[" : ", ");
                    sb2.append(a(iArr[i10]));
                    writer2.write(sb2.toString());
                    i10++;
                }
                this.f7981a.write("],\n");
            }
        }

        /* access modifiers changed from: package-private */
        public void o(String str, int i10) throws IOException {
            if (i10 != -1) {
                Writer writer = this.f7981a;
                writer.write(f7980o + str);
                Writer writer2 = this.f7981a;
                writer2.write("=\"" + a(i10) + "\"");
            }
        }
    }

    static {
        W.append(e.m.Constraint_layout_constraintLeft_toLeftOf, 25);
        W.append(e.m.Constraint_layout_constraintLeft_toRightOf, 26);
        W.append(e.m.Constraint_layout_constraintRight_toLeftOf, 29);
        W.append(e.m.Constraint_layout_constraintRight_toRightOf, 30);
        W.append(e.m.Constraint_layout_constraintTop_toTopOf, 36);
        W.append(e.m.Constraint_layout_constraintTop_toBottomOf, 35);
        W.append(e.m.Constraint_layout_constraintBottom_toTopOf, 4);
        W.append(e.m.Constraint_layout_constraintBottom_toBottomOf, 3);
        W.append(e.m.Constraint_layout_constraintBaseline_toBaselineOf, 1);
        W.append(e.m.Constraint_layout_constraintBaseline_toTopOf, 91);
        W.append(e.m.Constraint_layout_constraintBaseline_toBottomOf, 92);
        W.append(e.m.Constraint_layout_editor_absoluteX, 6);
        W.append(e.m.Constraint_layout_editor_absoluteY, 7);
        W.append(e.m.Constraint_layout_constraintGuide_begin, 17);
        W.append(e.m.Constraint_layout_constraintGuide_end, 18);
        W.append(e.m.Constraint_layout_constraintGuide_percent, 19);
        W.append(e.m.Constraint_guidelineUseRtl, 99);
        W.append(e.m.Constraint_android_orientation, 27);
        W.append(e.m.Constraint_layout_constraintStart_toEndOf, 32);
        W.append(e.m.Constraint_layout_constraintStart_toStartOf, 33);
        W.append(e.m.Constraint_layout_constraintEnd_toStartOf, 10);
        W.append(e.m.Constraint_layout_constraintEnd_toEndOf, 9);
        W.append(e.m.Constraint_layout_goneMarginLeft, 13);
        W.append(e.m.Constraint_layout_goneMarginTop, 16);
        W.append(e.m.Constraint_layout_goneMarginRight, 14);
        W.append(e.m.Constraint_layout_goneMarginBottom, 11);
        W.append(e.m.Constraint_layout_goneMarginStart, 15);
        W.append(e.m.Constraint_layout_goneMarginEnd, 12);
        W.append(e.m.Constraint_layout_constraintVertical_weight, 40);
        W.append(e.m.Constraint_layout_constraintHorizontal_weight, 39);
        W.append(e.m.Constraint_layout_constraintHorizontal_chainStyle, 41);
        W.append(e.m.Constraint_layout_constraintVertical_chainStyle, 42);
        W.append(e.m.Constraint_layout_constraintHorizontal_bias, 20);
        W.append(e.m.Constraint_layout_constraintVertical_bias, 37);
        W.append(e.m.Constraint_layout_constraintDimensionRatio, 5);
        W.append(e.m.Constraint_layout_constraintLeft_creator, 87);
        W.append(e.m.Constraint_layout_constraintTop_creator, 87);
        W.append(e.m.Constraint_layout_constraintRight_creator, 87);
        W.append(e.m.Constraint_layout_constraintBottom_creator, 87);
        W.append(e.m.Constraint_layout_constraintBaseline_creator, 87);
        W.append(e.m.Constraint_android_layout_marginLeft, 24);
        W.append(e.m.Constraint_android_layout_marginRight, 28);
        W.append(e.m.Constraint_android_layout_marginStart, 31);
        W.append(e.m.Constraint_android_layout_marginEnd, 8);
        W.append(e.m.Constraint_android_layout_marginTop, 34);
        W.append(e.m.Constraint_android_layout_marginBottom, 2);
        W.append(e.m.Constraint_android_layout_width, 23);
        W.append(e.m.Constraint_android_layout_height, 21);
        W.append(e.m.Constraint_layout_constraintWidth, 95);
        W.append(e.m.Constraint_layout_constraintHeight, 96);
        W.append(e.m.Constraint_android_visibility, 22);
        W.append(e.m.Constraint_android_alpha, 43);
        W.append(e.m.Constraint_android_elevation, 44);
        W.append(e.m.Constraint_android_rotationX, 45);
        W.append(e.m.Constraint_android_rotationY, 46);
        W.append(e.m.Constraint_android_rotation, 60);
        W.append(e.m.Constraint_android_scaleX, 47);
        W.append(e.m.Constraint_android_scaleY, 48);
        W.append(e.m.Constraint_android_transformPivotX, 49);
        W.append(e.m.Constraint_android_transformPivotY, 50);
        W.append(e.m.Constraint_android_translationX, 51);
        W.append(e.m.Constraint_android_translationY, 52);
        W.append(e.m.Constraint_android_translationZ, 53);
        W.append(e.m.Constraint_layout_constraintWidth_default, 54);
        W.append(e.m.Constraint_layout_constraintHeight_default, 55);
        W.append(e.m.Constraint_layout_constraintWidth_max, 56);
        W.append(e.m.Constraint_layout_constraintHeight_max, 57);
        W.append(e.m.Constraint_layout_constraintWidth_min, 58);
        W.append(e.m.Constraint_layout_constraintHeight_min, 59);
        W.append(e.m.Constraint_layout_constraintCircle, 61);
        W.append(e.m.Constraint_layout_constraintCircleRadius, 62);
        W.append(e.m.Constraint_layout_constraintCircleAngle, 63);
        W.append(e.m.Constraint_animateRelativeTo, 64);
        W.append(e.m.Constraint_transitionEasing, 65);
        W.append(e.m.Constraint_drawPath, 66);
        W.append(e.m.Constraint_transitionPathRotate, 67);
        W.append(e.m.Constraint_motionStagger, 79);
        W.append(e.m.Constraint_android_id, 38);
        W.append(e.m.Constraint_motionProgress, 68);
        W.append(e.m.Constraint_layout_constraintWidth_percent, 69);
        W.append(e.m.Constraint_layout_constraintHeight_percent, 70);
        W.append(e.m.Constraint_layout_wrapBehaviorInParent, 97);
        W.append(e.m.Constraint_chainUseRtl, 71);
        W.append(e.m.Constraint_barrierDirection, 72);
        W.append(e.m.Constraint_barrierMargin, 73);
        W.append(e.m.Constraint_constraint_referenced_ids, 74);
        W.append(e.m.Constraint_barrierAllowsGoneWidgets, 75);
        W.append(e.m.Constraint_pathMotionArc, 76);
        W.append(e.m.Constraint_layout_constraintTag, 77);
        W.append(e.m.Constraint_visibilityMode, 78);
        W.append(e.m.Constraint_layout_constrainedWidth, 80);
        W.append(e.m.Constraint_layout_constrainedHeight, 81);
        W.append(e.m.Constraint_polarRelativeTo, 82);
        W.append(e.m.Constraint_transformPivotTarget, 83);
        W.append(e.m.Constraint_quantizeMotionSteps, 84);
        W.append(e.m.Constraint_quantizeMotionPhase, 85);
        W.append(e.m.Constraint_quantizeMotionInterpolator, 86);
        SparseIntArray sparseIntArray = X;
        int i10 = e.m.ConstraintOverride_layout_editor_absoluteY;
        sparseIntArray.append(i10, 6);
        X.append(i10, 7);
        X.append(e.m.ConstraintOverride_android_orientation, 27);
        X.append(e.m.ConstraintOverride_layout_goneMarginLeft, 13);
        X.append(e.m.ConstraintOverride_layout_goneMarginTop, 16);
        X.append(e.m.ConstraintOverride_layout_goneMarginRight, 14);
        X.append(e.m.ConstraintOverride_layout_goneMarginBottom, 11);
        X.append(e.m.ConstraintOverride_layout_goneMarginStart, 15);
        X.append(e.m.ConstraintOverride_layout_goneMarginEnd, 12);
        X.append(e.m.ConstraintOverride_layout_constraintVertical_weight, 40);
        X.append(e.m.ConstraintOverride_layout_constraintHorizontal_weight, 39);
        X.append(e.m.ConstraintOverride_layout_constraintHorizontal_chainStyle, 41);
        X.append(e.m.ConstraintOverride_layout_constraintVertical_chainStyle, 42);
        X.append(e.m.ConstraintOverride_layout_constraintHorizontal_bias, 20);
        X.append(e.m.ConstraintOverride_layout_constraintVertical_bias, 37);
        X.append(e.m.ConstraintOverride_layout_constraintDimensionRatio, 5);
        X.append(e.m.ConstraintOverride_layout_constraintLeft_creator, 87);
        X.append(e.m.ConstraintOverride_layout_constraintTop_creator, 87);
        X.append(e.m.ConstraintOverride_layout_constraintRight_creator, 87);
        X.append(e.m.ConstraintOverride_layout_constraintBottom_creator, 87);
        X.append(e.m.ConstraintOverride_layout_constraintBaseline_creator, 87);
        X.append(e.m.ConstraintOverride_android_layout_marginLeft, 24);
        X.append(e.m.ConstraintOverride_android_layout_marginRight, 28);
        X.append(e.m.ConstraintOverride_android_layout_marginStart, 31);
        X.append(e.m.ConstraintOverride_android_layout_marginEnd, 8);
        X.append(e.m.ConstraintOverride_android_layout_marginTop, 34);
        X.append(e.m.ConstraintOverride_android_layout_marginBottom, 2);
        X.append(e.m.ConstraintOverride_android_layout_width, 23);
        X.append(e.m.ConstraintOverride_android_layout_height, 21);
        X.append(e.m.ConstraintOverride_layout_constraintWidth, 95);
        X.append(e.m.ConstraintOverride_layout_constraintHeight, 96);
        X.append(e.m.ConstraintOverride_android_visibility, 22);
        X.append(e.m.ConstraintOverride_android_alpha, 43);
        X.append(e.m.ConstraintOverride_android_elevation, 44);
        X.append(e.m.ConstraintOverride_android_rotationX, 45);
        X.append(e.m.ConstraintOverride_android_rotationY, 46);
        X.append(e.m.ConstraintOverride_android_rotation, 60);
        X.append(e.m.ConstraintOverride_android_scaleX, 47);
        X.append(e.m.ConstraintOverride_android_scaleY, 48);
        X.append(e.m.ConstraintOverride_android_transformPivotX, 49);
        X.append(e.m.ConstraintOverride_android_transformPivotY, 50);
        X.append(e.m.ConstraintOverride_android_translationX, 51);
        X.append(e.m.ConstraintOverride_android_translationY, 52);
        X.append(e.m.ConstraintOverride_android_translationZ, 53);
        X.append(e.m.ConstraintOverride_layout_constraintWidth_default, 54);
        X.append(e.m.ConstraintOverride_layout_constraintHeight_default, 55);
        X.append(e.m.ConstraintOverride_layout_constraintWidth_max, 56);
        X.append(e.m.ConstraintOverride_layout_constraintHeight_max, 57);
        X.append(e.m.ConstraintOverride_layout_constraintWidth_min, 58);
        X.append(e.m.ConstraintOverride_layout_constraintHeight_min, 59);
        X.append(e.m.ConstraintOverride_layout_constraintCircleRadius, 62);
        X.append(e.m.ConstraintOverride_layout_constraintCircleAngle, 63);
        X.append(e.m.ConstraintOverride_animateRelativeTo, 64);
        X.append(e.m.ConstraintOverride_transitionEasing, 65);
        X.append(e.m.ConstraintOverride_drawPath, 66);
        X.append(e.m.ConstraintOverride_transitionPathRotate, 67);
        X.append(e.m.ConstraintOverride_motionStagger, 79);
        X.append(e.m.ConstraintOverride_android_id, 38);
        X.append(e.m.ConstraintOverride_motionTarget, 98);
        X.append(e.m.ConstraintOverride_motionProgress, 68);
        X.append(e.m.ConstraintOverride_layout_constraintWidth_percent, 69);
        X.append(e.m.ConstraintOverride_layout_constraintHeight_percent, 70);
        X.append(e.m.ConstraintOverride_chainUseRtl, 71);
        X.append(e.m.ConstraintOverride_barrierDirection, 72);
        X.append(e.m.ConstraintOverride_barrierMargin, 73);
        X.append(e.m.ConstraintOverride_constraint_referenced_ids, 74);
        X.append(e.m.ConstraintOverride_barrierAllowsGoneWidgets, 75);
        X.append(e.m.ConstraintOverride_pathMotionArc, 76);
        X.append(e.m.ConstraintOverride_layout_constraintTag, 77);
        X.append(e.m.ConstraintOverride_visibilityMode, 78);
        X.append(e.m.ConstraintOverride_layout_constrainedWidth, 80);
        X.append(e.m.ConstraintOverride_layout_constrainedHeight, 81);
        X.append(e.m.ConstraintOverride_polarRelativeTo, 82);
        X.append(e.m.ConstraintOverride_transformPivotTarget, 83);
        X.append(e.m.ConstraintOverride_quantizeMotionSteps, 84);
        X.append(e.m.ConstraintOverride_quantizeMotionPhase, 85);
        X.append(e.m.ConstraintOverride_quantizeMotionInterpolator, 86);
        X.append(e.m.ConstraintOverride_layout_wrapBehaviorInParent, 97);
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x003f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static void A0(java.lang.Object r4, android.content.res.TypedArray r5, int r6, int r7) {
        /*
            if (r4 != 0) goto L_0x0003
            return
        L_0x0003:
            android.util.TypedValue r0 = r5.peekValue(r6)
            int r0 = r0.type
            r1 = 3
            if (r0 == r1) goto L_0x006c
            r1 = 5
            r2 = 0
            if (r0 == r1) goto L_0x0026
            int r5 = r5.getInt(r6, r2)
            r6 = -4
            r0 = -2
            if (r5 == r6) goto L_0x0022
            r6 = -3
            if (r5 == r6) goto L_0x0020
            if (r5 == r0) goto L_0x002a
            r6 = -1
            if (r5 == r6) goto L_0x002a
        L_0x0020:
            r5 = r2
            goto L_0x002d
        L_0x0022:
            r2 = 1
            r5 = r2
            r2 = r0
            goto L_0x002d
        L_0x0026:
            int r5 = r5.getDimensionPixelSize(r6, r2)
        L_0x002a:
            r3 = r2
            r2 = r5
            r5 = r3
        L_0x002d:
            boolean r6 = r4 instanceof androidx.constraintlayout.widget.ConstraintLayout.b
            if (r6 == 0) goto L_0x003f
            androidx.constraintlayout.widget.ConstraintLayout$b r4 = (androidx.constraintlayout.widget.ConstraintLayout.b) r4
            if (r7 != 0) goto L_0x003a
            r4.width = r2
            r4.f7582a0 = r5
            goto L_0x006b
        L_0x003a:
            r4.height = r2
            r4.f7584b0 = r5
            goto L_0x006b
        L_0x003f:
            boolean r6 = r4 instanceof androidx.constraintlayout.widget.c.b
            if (r6 == 0) goto L_0x0051
            androidx.constraintlayout.widget.c$b r4 = (androidx.constraintlayout.widget.c.b) r4
            if (r7 != 0) goto L_0x004c
            r4.f7871d = r2
            r4.f7892n0 = r5
            goto L_0x006b
        L_0x004c:
            r4.f7873e = r2
            r4.f7894o0 = r5
            goto L_0x006b
        L_0x0051:
            boolean r6 = r4 instanceof androidx.constraintlayout.widget.c.a.C0051a
            if (r6 == 0) goto L_0x006b
            androidx.constraintlayout.widget.c$a$a r4 = (androidx.constraintlayout.widget.c.a.C0051a) r4
            if (r7 != 0) goto L_0x0061
            r6 = 23
            r4.b(r6, r2)
            r6 = 80
            goto L_0x0068
        L_0x0061:
            r6 = 21
            r4.b(r6, r2)
            r6 = 81
        L_0x0068:
            r4.d(r6, r5)
        L_0x006b:
            return
        L_0x006c:
            java.lang.String r5 = r5.getString(r6)
            B0(r4, r5, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.c.A0(java.lang.Object, android.content.res.TypedArray, int, int):void");
    }

    static void B0(Object obj, String str, int i10) {
        int i11;
        int i12;
        if (str != null) {
            int indexOf = str.indexOf(61);
            int length = str.length();
            if (indexOf > 0 && indexOf < length - 1) {
                String substring = str.substring(0, indexOf);
                String substring2 = str.substring(indexOf + 1);
                if (substring2.length() > 0) {
                    String trim = substring.trim();
                    String trim2 = substring2.trim();
                    if (U1.equalsIgnoreCase(trim)) {
                        if (obj instanceof ConstraintLayout.b) {
                            ConstraintLayout.b bVar = (ConstraintLayout.b) obj;
                            if (i10 == 0) {
                                bVar.width = 0;
                            } else {
                                bVar.height = 0;
                            }
                            C0(bVar, trim2);
                        } else if (obj instanceof b) {
                            ((b) obj).A = trim2;
                        } else if (obj instanceof a.C0051a) {
                            ((a.C0051a) obj).c(5, trim2);
                        }
                    } else if (T1.equalsIgnoreCase(trim)) {
                        try {
                            float parseFloat = Float.parseFloat(trim2);
                            if (obj instanceof ConstraintLayout.b) {
                                ConstraintLayout.b bVar2 = (ConstraintLayout.b) obj;
                                if (i10 == 0) {
                                    bVar2.width = 0;
                                    bVar2.L = parseFloat;
                                    return;
                                }
                                bVar2.height = 0;
                                bVar2.M = parseFloat;
                            } else if (obj instanceof b) {
                                b bVar3 = (b) obj;
                                if (i10 == 0) {
                                    bVar3.f7871d = 0;
                                    bVar3.W = parseFloat;
                                    return;
                                }
                                bVar3.f7873e = 0;
                                bVar3.V = parseFloat;
                            } else if (obj instanceof a.C0051a) {
                                a.C0051a aVar = (a.C0051a) obj;
                                if (i10 == 0) {
                                    aVar.b(23, 0);
                                    i12 = 39;
                                } else {
                                    aVar.b(21, 0);
                                    i12 = 40;
                                }
                                aVar.a(i12, parseFloat);
                            }
                        } catch (NumberFormatException unused) {
                        }
                    } else if (V1.equalsIgnoreCase(trim)) {
                        float max = Math.max(0.0f, Math.min(1.0f, Float.parseFloat(trim2)));
                        if (obj instanceof ConstraintLayout.b) {
                            ConstraintLayout.b bVar4 = (ConstraintLayout.b) obj;
                            if (i10 == 0) {
                                bVar4.width = 0;
                                bVar4.V = max;
                                bVar4.P = 2;
                                return;
                            }
                            bVar4.height = 0;
                            bVar4.W = max;
                            bVar4.Q = 2;
                        } else if (obj instanceof b) {
                            b bVar5 = (b) obj;
                            if (i10 == 0) {
                                bVar5.f7871d = 0;
                                bVar5.f7876f0 = max;
                                bVar5.Z = 2;
                                return;
                            }
                            bVar5.f7873e = 0;
                            bVar5.f7878g0 = max;
                            bVar5.f7866a0 = 2;
                        } else if (obj instanceof a.C0051a) {
                            a.C0051a aVar2 = (a.C0051a) obj;
                            if (i10 == 0) {
                                aVar2.b(23, 0);
                                i11 = 54;
                            } else {
                                aVar2.b(21, 0);
                                i11 = 55;
                            }
                            aVar2.b(i11, 2);
                        }
                    }
                }
            }
        }
    }

    static void C0(ConstraintLayout.b bVar, String str) {
        float f10 = Float.NaN;
        int i10 = -1;
        if (str != null) {
            int length = str.length();
            int indexOf = str.indexOf(44);
            int i11 = 0;
            if (indexOf > 0 && indexOf < length - 1) {
                String substring = str.substring(0, indexOf);
                if (substring.equalsIgnoreCase(ExifInterface.LONGITUDE_WEST)) {
                    i10 = 0;
                } else if (substring.equalsIgnoreCase("H")) {
                    i10 = 1;
                }
                i11 = indexOf + 1;
            }
            int indexOf2 = str.indexOf(58);
            if (indexOf2 < 0 || indexOf2 >= length - 1) {
                String substring2 = str.substring(i11);
                if (substring2.length() > 0) {
                    f10 = Float.parseFloat(substring2);
                }
            } else {
                String substring3 = str.substring(i11, indexOf2);
                String substring4 = str.substring(indexOf2 + 1);
                if (substring3.length() > 0 && substring4.length() > 0) {
                    try {
                        float parseFloat = Float.parseFloat(substring3);
                        float parseFloat2 = Float.parseFloat(substring4);
                        if (parseFloat > 0.0f && parseFloat2 > 0.0f) {
                            f10 = i10 == 1 ? Math.abs(parseFloat2 / parseFloat) : Math.abs(parseFloat / parseFloat2);
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        bVar.I = str;
        bVar.J = f10;
        bVar.K = i10;
    }

    private String F1(int i10) {
        switch (i10) {
            case 1:
                return "left";
            case 2:
                return "right";
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    private void G0(Context context, a aVar, TypedArray typedArray, boolean z10) {
        C0052c cVar;
        String str;
        C0052c cVar2;
        String str2;
        StringBuilder sb2;
        if (z10) {
            H0(context, aVar, typedArray);
            return;
        }
        int indexCount = typedArray.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = typedArray.getIndex(i10);
            if (!(index == e.m.Constraint_android_id || e.m.Constraint_android_layout_marginStart == index || e.m.Constraint_android_layout_marginEnd == index)) {
                aVar.f7809d.f7920a = true;
                aVar.f7810e.f7867b = true;
                aVar.f7808c.f7934a = true;
                aVar.f7811f.f7951a = true;
            }
            switch (W.get(index)) {
                case 1:
                    b bVar = aVar.f7810e;
                    bVar.f7899r = y0(typedArray, index, bVar.f7899r);
                    continue;
                case 2:
                    b bVar2 = aVar.f7810e;
                    bVar2.K = typedArray.getDimensionPixelSize(index, bVar2.K);
                    continue;
                case 3:
                    b bVar3 = aVar.f7810e;
                    bVar3.f7897q = y0(typedArray, index, bVar3.f7897q);
                    continue;
                case 4:
                    b bVar4 = aVar.f7810e;
                    bVar4.f7895p = y0(typedArray, index, bVar4.f7895p);
                    continue;
                case 5:
                    aVar.f7810e.A = typedArray.getString(index);
                    continue;
                case 6:
                    b bVar5 = aVar.f7810e;
                    bVar5.E = typedArray.getDimensionPixelOffset(index, bVar5.E);
                    continue;
                case 7:
                    b bVar6 = aVar.f7810e;
                    bVar6.F = typedArray.getDimensionPixelOffset(index, bVar6.F);
                    continue;
                case 8:
                    b bVar7 = aVar.f7810e;
                    bVar7.L = typedArray.getDimensionPixelSize(index, bVar7.L);
                    continue;
                case 9:
                    b bVar8 = aVar.f7810e;
                    bVar8.f7905x = y0(typedArray, index, bVar8.f7905x);
                    continue;
                case 10:
                    b bVar9 = aVar.f7810e;
                    bVar9.f7904w = y0(typedArray, index, bVar9.f7904w);
                    continue;
                case 11:
                    b bVar10 = aVar.f7810e;
                    bVar10.R = typedArray.getDimensionPixelSize(index, bVar10.R);
                    continue;
                case 12:
                    b bVar11 = aVar.f7810e;
                    bVar11.S = typedArray.getDimensionPixelSize(index, bVar11.S);
                    continue;
                case 13:
                    b bVar12 = aVar.f7810e;
                    bVar12.O = typedArray.getDimensionPixelSize(index, bVar12.O);
                    continue;
                case 14:
                    b bVar13 = aVar.f7810e;
                    bVar13.Q = typedArray.getDimensionPixelSize(index, bVar13.Q);
                    continue;
                case 15:
                    b bVar14 = aVar.f7810e;
                    bVar14.T = typedArray.getDimensionPixelSize(index, bVar14.T);
                    continue;
                case 16:
                    b bVar15 = aVar.f7810e;
                    bVar15.P = typedArray.getDimensionPixelSize(index, bVar15.P);
                    continue;
                case 17:
                    b bVar16 = aVar.f7810e;
                    bVar16.f7875f = typedArray.getDimensionPixelOffset(index, bVar16.f7875f);
                    continue;
                case 18:
                    b bVar17 = aVar.f7810e;
                    bVar17.f7877g = typedArray.getDimensionPixelOffset(index, bVar17.f7877g);
                    continue;
                case 19:
                    b bVar18 = aVar.f7810e;
                    bVar18.f7879h = typedArray.getFloat(index, bVar18.f7879h);
                    continue;
                case 20:
                    b bVar19 = aVar.f7810e;
                    bVar19.f7906y = typedArray.getFloat(index, bVar19.f7906y);
                    continue;
                case 21:
                    b bVar20 = aVar.f7810e;
                    bVar20.f7873e = typedArray.getLayoutDimension(index, bVar20.f7873e);
                    continue;
                case 22:
                    d dVar = aVar.f7808c;
                    dVar.f7935b = typedArray.getInt(index, dVar.f7935b);
                    d dVar2 = aVar.f7808c;
                    dVar2.f7935b = U[dVar2.f7935b];
                    continue;
                case 23:
                    b bVar21 = aVar.f7810e;
                    bVar21.f7871d = typedArray.getLayoutDimension(index, bVar21.f7871d);
                    continue;
                case 24:
                    b bVar22 = aVar.f7810e;
                    bVar22.H = typedArray.getDimensionPixelSize(index, bVar22.H);
                    continue;
                case 25:
                    b bVar23 = aVar.f7810e;
                    bVar23.f7883j = y0(typedArray, index, bVar23.f7883j);
                    continue;
                case 26:
                    b bVar24 = aVar.f7810e;
                    bVar24.f7885k = y0(typedArray, index, bVar24.f7885k);
                    continue;
                case 27:
                    b bVar25 = aVar.f7810e;
                    bVar25.G = typedArray.getInt(index, bVar25.G);
                    continue;
                case 28:
                    b bVar26 = aVar.f7810e;
                    bVar26.I = typedArray.getDimensionPixelSize(index, bVar26.I);
                    continue;
                case 29:
                    b bVar27 = aVar.f7810e;
                    bVar27.f7887l = y0(typedArray, index, bVar27.f7887l);
                    continue;
                case 30:
                    b bVar28 = aVar.f7810e;
                    bVar28.f7889m = y0(typedArray, index, bVar28.f7889m);
                    continue;
                case 31:
                    b bVar29 = aVar.f7810e;
                    bVar29.M = typedArray.getDimensionPixelSize(index, bVar29.M);
                    continue;
                case 32:
                    b bVar30 = aVar.f7810e;
                    bVar30.f7902u = y0(typedArray, index, bVar30.f7902u);
                    continue;
                case 33:
                    b bVar31 = aVar.f7810e;
                    bVar31.f7903v = y0(typedArray, index, bVar31.f7903v);
                    continue;
                case 34:
                    b bVar32 = aVar.f7810e;
                    bVar32.J = typedArray.getDimensionPixelSize(index, bVar32.J);
                    continue;
                case 35:
                    b bVar33 = aVar.f7810e;
                    bVar33.f7893o = y0(typedArray, index, bVar33.f7893o);
                    continue;
                case 36:
                    b bVar34 = aVar.f7810e;
                    bVar34.f7891n = y0(typedArray, index, bVar34.f7891n);
                    continue;
                case 37:
                    b bVar35 = aVar.f7810e;
                    bVar35.f7907z = typedArray.getFloat(index, bVar35.f7907z);
                    continue;
                case 38:
                    aVar.f7806a = typedArray.getResourceId(index, aVar.f7806a);
                    continue;
                case 39:
                    b bVar36 = aVar.f7810e;
                    bVar36.W = typedArray.getFloat(index, bVar36.W);
                    continue;
                case 40:
                    b bVar37 = aVar.f7810e;
                    bVar37.V = typedArray.getFloat(index, bVar37.V);
                    continue;
                case 41:
                    b bVar38 = aVar.f7810e;
                    bVar38.X = typedArray.getInt(index, bVar38.X);
                    continue;
                case 42:
                    b bVar39 = aVar.f7810e;
                    bVar39.Y = typedArray.getInt(index, bVar39.Y);
                    continue;
                case 43:
                    d dVar3 = aVar.f7808c;
                    dVar3.f7937d = typedArray.getFloat(index, dVar3.f7937d);
                    continue;
                case 44:
                    e eVar = aVar.f7811f;
                    eVar.f7963m = true;
                    eVar.f7964n = typedArray.getDimension(index, eVar.f7964n);
                    continue;
                case 45:
                    e eVar2 = aVar.f7811f;
                    eVar2.f7953c = typedArray.getFloat(index, eVar2.f7953c);
                    continue;
                case 46:
                    e eVar3 = aVar.f7811f;
                    eVar3.f7954d = typedArray.getFloat(index, eVar3.f7954d);
                    continue;
                case 47:
                    e eVar4 = aVar.f7811f;
                    eVar4.f7955e = typedArray.getFloat(index, eVar4.f7955e);
                    continue;
                case 48:
                    e eVar5 = aVar.f7811f;
                    eVar5.f7956f = typedArray.getFloat(index, eVar5.f7956f);
                    continue;
                case 49:
                    e eVar6 = aVar.f7811f;
                    eVar6.f7957g = typedArray.getDimension(index, eVar6.f7957g);
                    continue;
                case 50:
                    e eVar7 = aVar.f7811f;
                    eVar7.f7958h = typedArray.getDimension(index, eVar7.f7958h);
                    continue;
                case 51:
                    e eVar8 = aVar.f7811f;
                    eVar8.f7960j = typedArray.getDimension(index, eVar8.f7960j);
                    continue;
                case 52:
                    e eVar9 = aVar.f7811f;
                    eVar9.f7961k = typedArray.getDimension(index, eVar9.f7961k);
                    continue;
                case 53:
                    e eVar10 = aVar.f7811f;
                    eVar10.f7962l = typedArray.getDimension(index, eVar10.f7962l);
                    continue;
                case 54:
                    b bVar40 = aVar.f7810e;
                    bVar40.Z = typedArray.getInt(index, bVar40.Z);
                    continue;
                case 55:
                    b bVar41 = aVar.f7810e;
                    bVar41.f7866a0 = typedArray.getInt(index, bVar41.f7866a0);
                    continue;
                case 56:
                    b bVar42 = aVar.f7810e;
                    bVar42.f7868b0 = typedArray.getDimensionPixelSize(index, bVar42.f7868b0);
                    continue;
                case 57:
                    b bVar43 = aVar.f7810e;
                    bVar43.f7870c0 = typedArray.getDimensionPixelSize(index, bVar43.f7870c0);
                    continue;
                case 58:
                    b bVar44 = aVar.f7810e;
                    bVar44.f7872d0 = typedArray.getDimensionPixelSize(index, bVar44.f7872d0);
                    continue;
                case 59:
                    b bVar45 = aVar.f7810e;
                    bVar45.f7874e0 = typedArray.getDimensionPixelSize(index, bVar45.f7874e0);
                    continue;
                case 60:
                    e eVar11 = aVar.f7811f;
                    eVar11.f7952b = typedArray.getFloat(index, eVar11.f7952b);
                    continue;
                case 61:
                    b bVar46 = aVar.f7810e;
                    bVar46.B = y0(typedArray, index, bVar46.B);
                    continue;
                case 62:
                    b bVar47 = aVar.f7810e;
                    bVar47.C = typedArray.getDimensionPixelSize(index, bVar47.C);
                    continue;
                case 63:
                    b bVar48 = aVar.f7810e;
                    bVar48.D = typedArray.getFloat(index, bVar48.D);
                    continue;
                case 64:
                    C0052c cVar3 = aVar.f7809d;
                    cVar3.f7921b = y0(typedArray, index, cVar3.f7921b);
                    continue;
                case 65:
                    if (typedArray.peekValue(index).type == 3) {
                        cVar = aVar.f7809d;
                        str = typedArray.getString(index);
                    } else {
                        cVar = aVar.f7809d;
                        str = androidx.constraintlayout.core.motion.utils.d.f5923o[typedArray.getInteger(index, 0)];
                    }
                    cVar.f7923d = str;
                    continue;
                case 66:
                    aVar.f7809d.f7925f = typedArray.getInt(index, 0);
                    continue;
                case 67:
                    C0052c cVar4 = aVar.f7809d;
                    cVar4.f7928i = typedArray.getFloat(index, cVar4.f7928i);
                    continue;
                case 68:
                    d dVar4 = aVar.f7808c;
                    dVar4.f7938e = typedArray.getFloat(index, dVar4.f7938e);
                    continue;
                case 69:
                    aVar.f7810e.f7876f0 = typedArray.getFloat(index, 1.0f);
                    continue;
                case 70:
                    aVar.f7810e.f7878g0 = typedArray.getFloat(index, 1.0f);
                    continue;
                case 71:
                    Log.e(f7742h, "CURRENTLY UNSUPPORTED");
                    continue;
                case 72:
                    b bVar49 = aVar.f7810e;
                    bVar49.f7880h0 = typedArray.getInt(index, bVar49.f7880h0);
                    continue;
                case 73:
                    b bVar50 = aVar.f7810e;
                    bVar50.f7882i0 = typedArray.getDimensionPixelSize(index, bVar50.f7882i0);
                    continue;
                case 74:
                    aVar.f7810e.f7888l0 = typedArray.getString(index);
                    continue;
                case 75:
                    b bVar51 = aVar.f7810e;
                    bVar51.f7896p0 = typedArray.getBoolean(index, bVar51.f7896p0);
                    continue;
                case 76:
                    C0052c cVar5 = aVar.f7809d;
                    cVar5.f7924e = typedArray.getInt(index, cVar5.f7924e);
                    continue;
                case 77:
                    aVar.f7810e.f7890m0 = typedArray.getString(index);
                    continue;
                case 78:
                    d dVar5 = aVar.f7808c;
                    dVar5.f7936c = typedArray.getInt(index, dVar5.f7936c);
                    continue;
                case 79:
                    C0052c cVar6 = aVar.f7809d;
                    cVar6.f7926g = typedArray.getFloat(index, cVar6.f7926g);
                    continue;
                case 80:
                    b bVar52 = aVar.f7810e;
                    bVar52.f7892n0 = typedArray.getBoolean(index, bVar52.f7892n0);
                    continue;
                case 81:
                    b bVar53 = aVar.f7810e;
                    bVar53.f7894o0 = typedArray.getBoolean(index, bVar53.f7894o0);
                    continue;
                case 82:
                    C0052c cVar7 = aVar.f7809d;
                    cVar7.f7922c = typedArray.getInteger(index, cVar7.f7922c);
                    continue;
                case 83:
                    e eVar12 = aVar.f7811f;
                    eVar12.f7959i = y0(typedArray, index, eVar12.f7959i);
                    continue;
                case 84:
                    C0052c cVar8 = aVar.f7809d;
                    cVar8.f7930k = typedArray.getInteger(index, cVar8.f7930k);
                    continue;
                case 85:
                    C0052c cVar9 = aVar.f7809d;
                    cVar9.f7929j = typedArray.getFloat(index, cVar9.f7929j);
                    continue;
                case 86:
                    int i11 = typedArray.peekValue(index).type;
                    if (i11 != 1) {
                        if (i11 != 3) {
                            C0052c cVar10 = aVar.f7809d;
                            cVar10.f7932m = typedArray.getInteger(index, cVar10.f7933n);
                            break;
                        } else {
                            aVar.f7809d.f7931l = typedArray.getString(index);
                            if (aVar.f7809d.f7931l.indexOf(com.tplink.tpm5.component.more.wan.b.K) <= 0) {
                                aVar.f7809d.f7932m = -1;
                                break;
                            } else {
                                aVar.f7809d.f7933n = typedArray.getResourceId(index, -1);
                                cVar2 = aVar.f7809d;
                            }
                        }
                    } else {
                        aVar.f7809d.f7933n = typedArray.getResourceId(index, -1);
                        cVar2 = aVar.f7809d;
                        if (cVar2.f7933n == -1) {
                            continue;
                        }
                    }
                    cVar2.f7932m = -2;
                    break;
                case 87:
                    sb2 = new StringBuilder();
                    str2 = "unused attribute 0x";
                    break;
                case 91:
                    b bVar54 = aVar.f7810e;
                    bVar54.f7900s = y0(typedArray, index, bVar54.f7900s);
                    continue;
                case 92:
                    b bVar55 = aVar.f7810e;
                    bVar55.f7901t = y0(typedArray, index, bVar55.f7901t);
                    continue;
                case 93:
                    b bVar56 = aVar.f7810e;
                    bVar56.N = typedArray.getDimensionPixelSize(index, bVar56.N);
                    continue;
                case 94:
                    b bVar57 = aVar.f7810e;
                    bVar57.U = typedArray.getDimensionPixelSize(index, bVar57.U);
                    continue;
                case 95:
                    A0(aVar.f7810e, typedArray, index, 0);
                    continue;
                case 96:
                    A0(aVar.f7810e, typedArray, index, 1);
                    continue;
                case 97:
                    b bVar58 = aVar.f7810e;
                    bVar58.f7898q0 = typedArray.getInt(index, bVar58.f7898q0);
                    continue;
                default:
                    sb2 = new StringBuilder();
                    str2 = "Unknown attribute 0x";
                    break;
            }
            sb2.append(str2);
            sb2.append(Integer.toHexString(index));
            sb2.append("   ");
            sb2.append(W.get(index));
            Log.w(f7742h, sb2.toString());
        }
        b bVar59 = aVar.f7810e;
        if (bVar59.f7888l0 != null) {
            bVar59.f7886k0 = null;
        }
    }

    private static String[] G1(String str) {
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        boolean z10 = false;
        for (int i11 = 0; i11 < charArray.length; i11++) {
            char c10 = charArray[i11];
            if (c10 == ',' && !z10) {
                arrayList.add(new String(charArray, i10, i11 - i10));
                i10 = i11 + 1;
            } else if (c10 == '\"') {
                z10 = !z10;
            }
        }
        arrayList.add(new String(charArray, i10, charArray.length - i10));
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:109:0x0463, code lost:
        r0.c(r4, r13.getString(r3));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:111:0x0474, code lost:
        r0.b(r4, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:112:0x0477, code lost:
        r1 = r1 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x01b5, code lost:
        r0.d(r4, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x01e2, code lost:
        r3 = r13.getFloat(r3, 1.0f);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x003c, code lost:
        r4.append(r5);
        r4.append(java.lang.Integer.toHexString(r3));
        r4.append("   ");
        r4.append(W.get(r3));
        android.util.Log.w(f7742h, r4.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x03e4, code lost:
        r0.a(r4, r3);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void H0(android.content.Context r11, androidx.constraintlayout.widget.c.a r12, android.content.res.TypedArray r13) {
        /*
            int r11 = r13.getIndexCount()
            androidx.constraintlayout.widget.c$a$a r0 = new androidx.constraintlayout.widget.c$a$a
            r0.<init>()
            r12.f7813h = r0
            androidx.constraintlayout.widget.c$c r1 = r12.f7809d
            r2 = 0
            r1.f7920a = r2
            androidx.constraintlayout.widget.c$b r1 = r12.f7810e
            r1.f7867b = r2
            androidx.constraintlayout.widget.c$d r1 = r12.f7808c
            r1.f7934a = r2
            androidx.constraintlayout.widget.c$e r1 = r12.f7811f
            r1.f7951a = r2
            r1 = r2
        L_0x001d:
            if (r1 >= r11) goto L_0x047b
            int r3 = r13.getIndex(r1)
            android.util.SparseIntArray r4 = X
            int r4 = r4.get(r3)
            r5 = 1065353216(0x3f800000, float:1.0)
            java.lang.String r6 = "   "
            r7 = 3
            java.lang.String r8 = "ConstraintSet"
            r9 = 1
            r10 = -1
            switch(r4) {
                case 2: goto L_0x046b;
                case 3: goto L_0x0035;
                case 4: goto L_0x0035;
                case 5: goto L_0x0462;
                case 6: goto L_0x0458;
                case 7: goto L_0x044e;
                case 8: goto L_0x0443;
                case 9: goto L_0x0035;
                case 10: goto L_0x0035;
                case 11: goto L_0x0438;
                case 12: goto L_0x042d;
                case 13: goto L_0x0422;
                case 14: goto L_0x0417;
                case 15: goto L_0x040c;
                case 16: goto L_0x0401;
                case 17: goto L_0x03f5;
                case 18: goto L_0x03e9;
                case 19: goto L_0x03da;
                case 20: goto L_0x03cf;
                case 21: goto L_0x03c3;
                case 22: goto L_0x03b3;
                case 23: goto L_0x03a7;
                case 24: goto L_0x039b;
                case 25: goto L_0x0035;
                case 26: goto L_0x0035;
                case 27: goto L_0x038f;
                case 28: goto L_0x0383;
                case 29: goto L_0x0035;
                case 30: goto L_0x0035;
                case 31: goto L_0x0377;
                case 32: goto L_0x0035;
                case 33: goto L_0x0035;
                case 34: goto L_0x036b;
                case 35: goto L_0x0035;
                case 36: goto L_0x0035;
                case 37: goto L_0x035f;
                case 38: goto L_0x0353;
                case 39: goto L_0x0347;
                case 40: goto L_0x033b;
                case 41: goto L_0x032f;
                case 42: goto L_0x0323;
                case 43: goto L_0x0317;
                case 44: goto L_0x0308;
                case 45: goto L_0x02fc;
                case 46: goto L_0x02f0;
                case 47: goto L_0x02e4;
                case 48: goto L_0x02d8;
                case 49: goto L_0x02cc;
                case 50: goto L_0x02c0;
                case 51: goto L_0x02b4;
                case 52: goto L_0x02a8;
                case 53: goto L_0x029c;
                case 54: goto L_0x0290;
                case 55: goto L_0x0284;
                case 56: goto L_0x0278;
                case 57: goto L_0x026c;
                case 58: goto L_0x0260;
                case 59: goto L_0x0254;
                case 60: goto L_0x0248;
                case 61: goto L_0x0035;
                case 62: goto L_0x023c;
                case 63: goto L_0x0230;
                case 64: goto L_0x0224;
                case 65: goto L_0x0208;
                case 66: goto L_0x0200;
                case 67: goto L_0x01f4;
                case 68: goto L_0x01e8;
                case 69: goto L_0x01e0;
                case 70: goto L_0x01dd;
                case 71: goto L_0x01d6;
                case 72: goto L_0x01ca;
                case 73: goto L_0x01be;
                case 74: goto L_0x01ba;
                case 75: goto L_0x01ab;
                case 76: goto L_0x019f;
                case 77: goto L_0x019b;
                case 78: goto L_0x018f;
                case 79: goto L_0x0183;
                case 80: goto L_0x0178;
                case 81: goto L_0x016d;
                case 82: goto L_0x0161;
                case 83: goto L_0x0155;
                case 84: goto L_0x0149;
                case 85: goto L_0x013d;
                case 86: goto L_0x00c7;
                case 87: goto L_0x00be;
                case 88: goto L_0x0035;
                case 89: goto L_0x0035;
                case 90: goto L_0x0035;
                case 91: goto L_0x0035;
                case 92: goto L_0x0035;
                case 93: goto L_0x00b2;
                case 94: goto L_0x00a6;
                case 95: goto L_0x00a1;
                case 96: goto L_0x009c;
                case 97: goto L_0x0090;
                case 98: goto L_0x0067;
                case 99: goto L_0x005b;
                default: goto L_0x0035;
            }
        L_0x0035:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "Unknown attribute 0x"
        L_0x003c:
            r4.append(r5)
            java.lang.String r5 = java.lang.Integer.toHexString(r3)
            r4.append(r5)
            r4.append(r6)
            android.util.SparseIntArray r5 = W
            int r3 = r5.get(r3)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            android.util.Log.w(r8, r3)
            goto L_0x0477
        L_0x005b:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            boolean r4 = r4.f7881i
            boolean r3 = r13.getBoolean(r3, r4)
            r4 = 99
            goto L_0x01b5
        L_0x0067:
            boolean r4 = androidx.constraintlayout.motion.widget.MotionLayout.f6887be
            if (r4 == 0) goto L_0x0076
            int r4 = r12.f7806a
            int r4 = r13.getResourceId(r3, r4)
            r12.f7806a = r4
            if (r4 != r10) goto L_0x0477
            goto L_0x007e
        L_0x0076:
            android.util.TypedValue r4 = r13.peekValue(r3)
            int r4 = r4.type
            if (r4 != r7) goto L_0x0086
        L_0x007e:
            java.lang.String r3 = r13.getString(r3)
            r12.f7807b = r3
            goto L_0x0477
        L_0x0086:
            int r4 = r12.f7806a
            int r3 = r13.getResourceId(r3, r4)
            r12.f7806a = r3
            goto L_0x0477
        L_0x0090:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.f7898q0
            int r3 = r13.getInt(r3, r4)
            r4 = 97
            goto L_0x0474
        L_0x009c:
            A0(r0, r13, r3, r9)
            goto L_0x0477
        L_0x00a1:
            A0(r0, r13, r3, r2)
            goto L_0x0477
        L_0x00a6:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.U
            int r3 = r13.getDimensionPixelSize(r3, r4)
            r4 = 94
            goto L_0x0474
        L_0x00b2:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.N
            int r3 = r13.getDimensionPixelSize(r3, r4)
            r4 = 93
            goto L_0x0474
        L_0x00be:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "unused attribute 0x"
            goto L_0x003c
        L_0x00c7:
            android.util.TypedValue r4 = r13.peekValue(r3)
            int r4 = r4.type
            r5 = -2
            r6 = 89
            r8 = 88
            if (r4 != r9) goto L_0x00f0
            androidx.constraintlayout.widget.c$c r4 = r12.f7809d
            int r3 = r13.getResourceId(r3, r10)
            r4.f7933n = r3
            androidx.constraintlayout.widget.c$c r3 = r12.f7809d
            int r3 = r3.f7933n
            r0.b(r6, r3)
            androidx.constraintlayout.widget.c$c r3 = r12.f7809d
            int r4 = r3.f7933n
            if (r4 == r10) goto L_0x0477
        L_0x00e9:
            r3.f7932m = r5
            r0.b(r8, r5)
            goto L_0x0477
        L_0x00f0:
            if (r4 != r7) goto L_0x012a
            androidx.constraintlayout.widget.c$c r4 = r12.f7809d
            java.lang.String r7 = r13.getString(r3)
            r4.f7931l = r7
            androidx.constraintlayout.widget.c$c r4 = r12.f7809d
            java.lang.String r4 = r4.f7931l
            r7 = 90
            r0.c(r7, r4)
            androidx.constraintlayout.widget.c$c r4 = r12.f7809d
            java.lang.String r4 = r4.f7931l
            java.lang.String r7 = "/"
            int r4 = r4.indexOf(r7)
            if (r4 <= 0) goto L_0x0121
            androidx.constraintlayout.widget.c$c r4 = r12.f7809d
            int r3 = r13.getResourceId(r3, r10)
            r4.f7933n = r3
            androidx.constraintlayout.widget.c$c r3 = r12.f7809d
            int r3 = r3.f7933n
            r0.b(r6, r3)
            androidx.constraintlayout.widget.c$c r3 = r12.f7809d
            goto L_0x00e9
        L_0x0121:
            androidx.constraintlayout.widget.c$c r3 = r12.f7809d
            r3.f7932m = r10
            r0.b(r8, r10)
            goto L_0x0477
        L_0x012a:
            androidx.constraintlayout.widget.c$c r4 = r12.f7809d
            int r5 = r4.f7933n
            int r3 = r13.getInteger(r3, r5)
            r4.f7932m = r3
            androidx.constraintlayout.widget.c$c r3 = r12.f7809d
            int r3 = r3.f7932m
            r0.b(r8, r3)
            goto L_0x0477
        L_0x013d:
            androidx.constraintlayout.widget.c$c r4 = r12.f7809d
            float r4 = r4.f7929j
            float r3 = r13.getFloat(r3, r4)
            r4 = 85
            goto L_0x03e4
        L_0x0149:
            androidx.constraintlayout.widget.c$c r4 = r12.f7809d
            int r4 = r4.f7930k
            int r3 = r13.getInteger(r3, r4)
            r4 = 84
            goto L_0x0474
        L_0x0155:
            androidx.constraintlayout.widget.c$e r4 = r12.f7811f
            int r4 = r4.f7959i
            int r3 = y0(r13, r3, r4)
            r4 = 83
            goto L_0x0474
        L_0x0161:
            androidx.constraintlayout.widget.c$c r4 = r12.f7809d
            int r4 = r4.f7922c
            int r3 = r13.getInteger(r3, r4)
            r4 = 82
            goto L_0x0474
        L_0x016d:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            boolean r4 = r4.f7894o0
            boolean r3 = r13.getBoolean(r3, r4)
            r4 = 81
            goto L_0x01b5
        L_0x0178:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            boolean r4 = r4.f7892n0
            boolean r3 = r13.getBoolean(r3, r4)
            r4 = 80
            goto L_0x01b5
        L_0x0183:
            androidx.constraintlayout.widget.c$c r4 = r12.f7809d
            float r4 = r4.f7926g
            float r3 = r13.getFloat(r3, r4)
            r4 = 79
            goto L_0x03e4
        L_0x018f:
            androidx.constraintlayout.widget.c$d r4 = r12.f7808c
            int r4 = r4.f7936c
            int r3 = r13.getInt(r3, r4)
            r4 = 78
            goto L_0x0474
        L_0x019b:
            r4 = 77
            goto L_0x0463
        L_0x019f:
            androidx.constraintlayout.widget.c$c r4 = r12.f7809d
            int r4 = r4.f7924e
            int r3 = r13.getInt(r3, r4)
            r4 = 76
            goto L_0x0474
        L_0x01ab:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            boolean r4 = r4.f7896p0
            boolean r3 = r13.getBoolean(r3, r4)
            r4 = 75
        L_0x01b5:
            r0.d(r4, r3)
            goto L_0x0477
        L_0x01ba:
            r4 = 74
            goto L_0x0463
        L_0x01be:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.f7882i0
            int r3 = r13.getDimensionPixelSize(r3, r4)
            r4 = 73
            goto L_0x0474
        L_0x01ca:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.f7880h0
            int r3 = r13.getInt(r3, r4)
            r4 = 72
            goto L_0x0474
        L_0x01d6:
            java.lang.String r3 = "CURRENTLY UNSUPPORTED"
            android.util.Log.e(r8, r3)
            goto L_0x0477
        L_0x01dd:
            r4 = 70
            goto L_0x01e2
        L_0x01e0:
            r4 = 69
        L_0x01e2:
            float r3 = r13.getFloat(r3, r5)
            goto L_0x03e4
        L_0x01e8:
            androidx.constraintlayout.widget.c$d r4 = r12.f7808c
            float r4 = r4.f7938e
            float r3 = r13.getFloat(r3, r4)
            r4 = 68
            goto L_0x03e4
        L_0x01f4:
            androidx.constraintlayout.widget.c$c r4 = r12.f7809d
            float r4 = r4.f7928i
            float r3 = r13.getFloat(r3, r4)
            r4 = 67
            goto L_0x03e4
        L_0x0200:
            r4 = 66
            int r3 = r13.getInt(r3, r2)
            goto L_0x0474
        L_0x0208:
            android.util.TypedValue r4 = r13.peekValue(r3)
            int r4 = r4.type
            r5 = 65
            if (r4 != r7) goto L_0x0217
            java.lang.String r3 = r13.getString(r3)
            goto L_0x021f
        L_0x0217:
            java.lang.String[] r4 = androidx.constraintlayout.core.motion.utils.d.f5923o
            int r3 = r13.getInteger(r3, r2)
            r3 = r4[r3]
        L_0x021f:
            r0.c(r5, r3)
            goto L_0x0477
        L_0x0224:
            androidx.constraintlayout.widget.c$c r4 = r12.f7809d
            int r4 = r4.f7921b
            int r3 = y0(r13, r3, r4)
            r4 = 64
            goto L_0x0474
        L_0x0230:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            float r4 = r4.D
            float r3 = r13.getFloat(r3, r4)
            r4 = 63
            goto L_0x03e4
        L_0x023c:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.C
            int r3 = r13.getDimensionPixelSize(r3, r4)
            r4 = 62
            goto L_0x0474
        L_0x0248:
            androidx.constraintlayout.widget.c$e r4 = r12.f7811f
            float r4 = r4.f7952b
            float r3 = r13.getFloat(r3, r4)
            r4 = 60
            goto L_0x03e4
        L_0x0254:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.f7874e0
            int r3 = r13.getDimensionPixelSize(r3, r4)
            r4 = 59
            goto L_0x0474
        L_0x0260:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.f7872d0
            int r3 = r13.getDimensionPixelSize(r3, r4)
            r4 = 58
            goto L_0x0474
        L_0x026c:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.f7870c0
            int r3 = r13.getDimensionPixelSize(r3, r4)
            r4 = 57
            goto L_0x0474
        L_0x0278:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.f7868b0
            int r3 = r13.getDimensionPixelSize(r3, r4)
            r4 = 56
            goto L_0x0474
        L_0x0284:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.f7866a0
            int r3 = r13.getInt(r3, r4)
            r4 = 55
            goto L_0x0474
        L_0x0290:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.Z
            int r3 = r13.getInt(r3, r4)
            r4 = 54
            goto L_0x0474
        L_0x029c:
            androidx.constraintlayout.widget.c$e r4 = r12.f7811f
            float r4 = r4.f7962l
            float r3 = r13.getDimension(r3, r4)
            r4 = 53
            goto L_0x03e4
        L_0x02a8:
            androidx.constraintlayout.widget.c$e r4 = r12.f7811f
            float r4 = r4.f7961k
            float r3 = r13.getDimension(r3, r4)
            r4 = 52
            goto L_0x03e4
        L_0x02b4:
            androidx.constraintlayout.widget.c$e r4 = r12.f7811f
            float r4 = r4.f7960j
            float r3 = r13.getDimension(r3, r4)
            r4 = 51
            goto L_0x03e4
        L_0x02c0:
            androidx.constraintlayout.widget.c$e r4 = r12.f7811f
            float r4 = r4.f7958h
            float r3 = r13.getDimension(r3, r4)
            r4 = 50
            goto L_0x03e4
        L_0x02cc:
            androidx.constraintlayout.widget.c$e r4 = r12.f7811f
            float r4 = r4.f7957g
            float r3 = r13.getDimension(r3, r4)
            r4 = 49
            goto L_0x03e4
        L_0x02d8:
            androidx.constraintlayout.widget.c$e r4 = r12.f7811f
            float r4 = r4.f7956f
            float r3 = r13.getFloat(r3, r4)
            r4 = 48
            goto L_0x03e4
        L_0x02e4:
            androidx.constraintlayout.widget.c$e r4 = r12.f7811f
            float r4 = r4.f7955e
            float r3 = r13.getFloat(r3, r4)
            r4 = 47
            goto L_0x03e4
        L_0x02f0:
            androidx.constraintlayout.widget.c$e r4 = r12.f7811f
            float r4 = r4.f7954d
            float r3 = r13.getFloat(r3, r4)
            r4 = 46
            goto L_0x03e4
        L_0x02fc:
            androidx.constraintlayout.widget.c$e r4 = r12.f7811f
            float r4 = r4.f7953c
            float r3 = r13.getFloat(r3, r4)
            r4 = 45
            goto L_0x03e4
        L_0x0308:
            r4 = 44
            r0.d(r4, r9)
            androidx.constraintlayout.widget.c$e r5 = r12.f7811f
            float r5 = r5.f7964n
            float r3 = r13.getDimension(r3, r5)
            goto L_0x03e4
        L_0x0317:
            androidx.constraintlayout.widget.c$d r4 = r12.f7808c
            float r4 = r4.f7937d
            float r3 = r13.getFloat(r3, r4)
            r4 = 43
            goto L_0x03e4
        L_0x0323:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.Y
            int r3 = r13.getInt(r3, r4)
            r4 = 42
            goto L_0x0474
        L_0x032f:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.X
            int r3 = r13.getInt(r3, r4)
            r4 = 41
            goto L_0x0474
        L_0x033b:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            float r4 = r4.V
            float r3 = r13.getFloat(r3, r4)
            r4 = 40
            goto L_0x03e4
        L_0x0347:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            float r4 = r4.W
            float r3 = r13.getFloat(r3, r4)
            r4 = 39
            goto L_0x03e4
        L_0x0353:
            int r4 = r12.f7806a
            int r3 = r13.getResourceId(r3, r4)
            r12.f7806a = r3
            r4 = 38
            goto L_0x0474
        L_0x035f:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            float r4 = r4.f7907z
            float r3 = r13.getFloat(r3, r4)
            r4 = 37
            goto L_0x03e4
        L_0x036b:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.J
            int r3 = r13.getDimensionPixelSize(r3, r4)
            r4 = 34
            goto L_0x0474
        L_0x0377:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.M
            int r3 = r13.getDimensionPixelSize(r3, r4)
            r4 = 31
            goto L_0x0474
        L_0x0383:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.I
            int r3 = r13.getDimensionPixelSize(r3, r4)
            r4 = 28
            goto L_0x0474
        L_0x038f:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.G
            int r3 = r13.getInt(r3, r4)
            r4 = 27
            goto L_0x0474
        L_0x039b:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.H
            int r3 = r13.getDimensionPixelSize(r3, r4)
            r4 = 24
            goto L_0x0474
        L_0x03a7:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.f7871d
            int r3 = r13.getLayoutDimension(r3, r4)
            r4 = 23
            goto L_0x0474
        L_0x03b3:
            int[] r4 = U
            androidx.constraintlayout.widget.c$d r5 = r12.f7808c
            int r5 = r5.f7935b
            int r3 = r13.getInt(r3, r5)
            r3 = r4[r3]
            r4 = 22
            goto L_0x0474
        L_0x03c3:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.f7873e
            int r3 = r13.getLayoutDimension(r3, r4)
            r4 = 21
            goto L_0x0474
        L_0x03cf:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            float r4 = r4.f7906y
            float r3 = r13.getFloat(r3, r4)
            r4 = 20
            goto L_0x03e4
        L_0x03da:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            float r4 = r4.f7879h
            float r3 = r13.getFloat(r3, r4)
            r4 = 19
        L_0x03e4:
            r0.a(r4, r3)
            goto L_0x0477
        L_0x03e9:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.f7877g
            int r3 = r13.getDimensionPixelOffset(r3, r4)
            r4 = 18
            goto L_0x0474
        L_0x03f5:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.f7875f
            int r3 = r13.getDimensionPixelOffset(r3, r4)
            r4 = 17
            goto L_0x0474
        L_0x0401:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.P
            int r3 = r13.getDimensionPixelSize(r3, r4)
            r4 = 16
            goto L_0x0474
        L_0x040c:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.T
            int r3 = r13.getDimensionPixelSize(r3, r4)
            r4 = 15
            goto L_0x0474
        L_0x0417:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.Q
            int r3 = r13.getDimensionPixelSize(r3, r4)
            r4 = 14
            goto L_0x0474
        L_0x0422:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.O
            int r3 = r13.getDimensionPixelSize(r3, r4)
            r4 = 13
            goto L_0x0474
        L_0x042d:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.S
            int r3 = r13.getDimensionPixelSize(r3, r4)
            r4 = 12
            goto L_0x0474
        L_0x0438:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.R
            int r3 = r13.getDimensionPixelSize(r3, r4)
            r4 = 11
            goto L_0x0474
        L_0x0443:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.L
            int r3 = r13.getDimensionPixelSize(r3, r4)
            r4 = 8
            goto L_0x0474
        L_0x044e:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.F
            int r3 = r13.getDimensionPixelOffset(r3, r4)
            r4 = 7
            goto L_0x0474
        L_0x0458:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.E
            int r3 = r13.getDimensionPixelOffset(r3, r4)
            r4 = 6
            goto L_0x0474
        L_0x0462:
            r4 = 5
        L_0x0463:
            java.lang.String r3 = r13.getString(r3)
            r0.c(r4, r3)
            goto L_0x0477
        L_0x046b:
            androidx.constraintlayout.widget.c$b r4 = r12.f7810e
            int r4 = r4.K
            int r3 = r13.getDimensionPixelSize(r3, r4)
            r4 = 2
        L_0x0474:
            r0.b(r4, r3)
        L_0x0477:
            int r1 = r1 + 1
            goto L_0x001d
        L_0x047b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.c.H0(android.content.Context, androidx.constraintlayout.widget.c$a, android.content.res.TypedArray):void");
    }

    /* access modifiers changed from: private */
    public static void R0(a aVar, int i10, float f10) {
        if (i10 == 19) {
            aVar.f7810e.f7879h = f10;
        } else if (i10 == 20) {
            aVar.f7810e.f7906y = f10;
        } else if (i10 == 37) {
            aVar.f7810e.f7907z = f10;
        } else if (i10 == 60) {
            aVar.f7811f.f7952b = f10;
        } else if (i10 == 63) {
            aVar.f7810e.D = f10;
        } else if (i10 == 79) {
            aVar.f7809d.f7926g = f10;
        } else if (i10 == 85) {
            aVar.f7809d.f7929j = f10;
        } else if (i10 == 87) {
        } else {
            if (i10 == 39) {
                aVar.f7810e.W = f10;
            } else if (i10 != 40) {
                switch (i10) {
                    case 43:
                        aVar.f7808c.f7937d = f10;
                        return;
                    case 44:
                        e eVar = aVar.f7811f;
                        eVar.f7964n = f10;
                        eVar.f7963m = true;
                        return;
                    case 45:
                        aVar.f7811f.f7953c = f10;
                        return;
                    case 46:
                        aVar.f7811f.f7954d = f10;
                        return;
                    case 47:
                        aVar.f7811f.f7955e = f10;
                        return;
                    case 48:
                        aVar.f7811f.f7956f = f10;
                        return;
                    case 49:
                        aVar.f7811f.f7957g = f10;
                        return;
                    case 50:
                        aVar.f7811f.f7958h = f10;
                        return;
                    case 51:
                        aVar.f7811f.f7960j = f10;
                        return;
                    case 52:
                        aVar.f7811f.f7961k = f10;
                        return;
                    case 53:
                        aVar.f7811f.f7962l = f10;
                        return;
                    default:
                        switch (i10) {
                            case 67:
                                aVar.f7809d.f7928i = f10;
                                return;
                            case 68:
                                aVar.f7808c.f7938e = f10;
                                return;
                            case 69:
                                aVar.f7810e.f7876f0 = f10;
                                return;
                            case 70:
                                aVar.f7810e.f7878g0 = f10;
                                return;
                            default:
                                Log.w(f7742h, "Unknown attribute 0x");
                                return;
                        }
                }
            } else {
                aVar.f7810e.V = f10;
            }
        }
    }

    /* access modifiers changed from: private */
    public static void S0(a aVar, int i10, int i11) {
        if (i10 == 6) {
            aVar.f7810e.E = i11;
        } else if (i10 == 7) {
            aVar.f7810e.F = i11;
        } else if (i10 == 8) {
            aVar.f7810e.L = i11;
        } else if (i10 == 27) {
            aVar.f7810e.G = i11;
        } else if (i10 == 28) {
            aVar.f7810e.I = i11;
        } else if (i10 == 41) {
            aVar.f7810e.X = i11;
        } else if (i10 == 42) {
            aVar.f7810e.Y = i11;
        } else if (i10 == 61) {
            aVar.f7810e.B = i11;
        } else if (i10 == 62) {
            aVar.f7810e.C = i11;
        } else if (i10 == 72) {
            aVar.f7810e.f7880h0 = i11;
        } else if (i10 != 73) {
            switch (i10) {
                case 2:
                    aVar.f7810e.K = i11;
                    return;
                case 11:
                    aVar.f7810e.R = i11;
                    return;
                case 12:
                    aVar.f7810e.S = i11;
                    return;
                case 13:
                    aVar.f7810e.O = i11;
                    return;
                case 14:
                    aVar.f7810e.Q = i11;
                    return;
                case 15:
                    aVar.f7810e.T = i11;
                    return;
                case 16:
                    aVar.f7810e.P = i11;
                    return;
                case 17:
                    aVar.f7810e.f7875f = i11;
                    return;
                case 18:
                    aVar.f7810e.f7877g = i11;
                    return;
                case 31:
                    aVar.f7810e.M = i11;
                    return;
                case 34:
                    aVar.f7810e.J = i11;
                    return;
                case 38:
                    aVar.f7806a = i11;
                    return;
                case 64:
                    aVar.f7809d.f7921b = i11;
                    return;
                case 66:
                    aVar.f7809d.f7925f = i11;
                    return;
                case 76:
                    aVar.f7809d.f7924e = i11;
                    return;
                case 78:
                    aVar.f7808c.f7936c = i11;
                    return;
                case 93:
                    aVar.f7810e.N = i11;
                    return;
                case 94:
                    aVar.f7810e.U = i11;
                    return;
                case 97:
                    aVar.f7810e.f7898q0 = i11;
                    return;
                default:
                    switch (i10) {
                        case 21:
                            aVar.f7810e.f7873e = i11;
                            return;
                        case 22:
                            aVar.f7808c.f7935b = i11;
                            return;
                        case 23:
                            aVar.f7810e.f7871d = i11;
                            return;
                        case 24:
                            aVar.f7810e.H = i11;
                            return;
                        default:
                            switch (i10) {
                                case 54:
                                    aVar.f7810e.Z = i11;
                                    return;
                                case 55:
                                    aVar.f7810e.f7866a0 = i11;
                                    return;
                                case 56:
                                    aVar.f7810e.f7868b0 = i11;
                                    return;
                                case 57:
                                    aVar.f7810e.f7870c0 = i11;
                                    return;
                                case 58:
                                    aVar.f7810e.f7872d0 = i11;
                                    return;
                                case 59:
                                    aVar.f7810e.f7874e0 = i11;
                                    return;
                                default:
                                    switch (i10) {
                                        case 82:
                                            aVar.f7809d.f7922c = i11;
                                            return;
                                        case 83:
                                            aVar.f7811f.f7959i = i11;
                                            return;
                                        case 84:
                                            aVar.f7809d.f7930k = i11;
                                            return;
                                        default:
                                            switch (i10) {
                                                case 87:
                                                    return;
                                                case 88:
                                                    aVar.f7809d.f7932m = i11;
                                                    return;
                                                case 89:
                                                    aVar.f7809d.f7933n = i11;
                                                    return;
                                                default:
                                                    Log.w(f7742h, "Unknown attribute 0x");
                                                    return;
                                            }
                                    }
                            }
                    }
            }
        } else {
            aVar.f7810e.f7882i0 = i11;
        }
    }

    /* access modifiers changed from: private */
    public static void T0(a aVar, int i10, String str) {
        if (i10 == 5) {
            aVar.f7810e.A = str;
        } else if (i10 == 65) {
            aVar.f7809d.f7923d = str;
        } else if (i10 == 74) {
            b bVar = aVar.f7810e;
            bVar.f7888l0 = str;
            bVar.f7886k0 = null;
        } else if (i10 == 77) {
            aVar.f7810e.f7890m0 = str;
        } else if (i10 == 87) {
        } else {
            if (i10 != 90) {
                Log.w(f7742h, "Unknown attribute 0x");
            } else {
                aVar.f7809d.f7931l = str;
            }
        }
    }

    /* access modifiers changed from: private */
    public static void U0(a aVar, int i10, boolean z10) {
        if (i10 == 44) {
            aVar.f7811f.f7963m = z10;
        } else if (i10 == 75) {
            aVar.f7810e.f7896p0 = z10;
        } else if (i10 == 87) {
        } else {
            if (i10 == 80) {
                aVar.f7810e.f7892n0 = z10;
            } else if (i10 != 81) {
                Log.w(f7742h, "Unknown attribute 0x");
            } else {
                aVar.f7810e.f7894o0 = z10;
            }
        }
    }

    private int[] Z(View view, String str) {
        int i10;
        Object n10;
        String[] split = str.split(AppInfo.f17638o);
        Context context = view.getContext();
        int[] iArr = new int[split.length];
        int i11 = 0;
        int i12 = 0;
        while (i11 < split.length) {
            String trim = split[i11].trim();
            try {
                i10 = e.g.class.getField(trim).getInt((Object) null);
            } catch (Exception unused) {
                i10 = 0;
            }
            if (i10 == 0) {
                i10 = context.getResources().getIdentifier(trim, "id", context.getPackageName());
            }
            if (i10 == 0 && view.isInEditMode() && (view.getParent() instanceof ConstraintLayout) && (n10 = ((ConstraintLayout) view.getParent()).n(0, trim)) != null && (n10 instanceof Integer)) {
                i10 = ((Integer) n10).intValue();
            }
            iArr[i12] = i10;
            i11++;
            i12++;
        }
        return i12 != split.length ? Arrays.copyOf(iArr, i12) : iArr;
    }

    private void d0(int i10, int i11, int i12, int i13, int[] iArr, float[] fArr, int i14, int i15, int i16) {
        int[] iArr2 = iArr;
        float[] fArr2 = fArr;
        if (iArr2.length < 2) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        } else if (fArr2 == null || fArr2.length == iArr2.length) {
            if (fArr2 != null) {
                i0(iArr2[0]).f7810e.W = fArr2[0];
            }
            i0(iArr2[0]).f7810e.X = i14;
            L(iArr2[0], i15, i10, i11, -1);
            for (int i17 = 1; i17 < iArr2.length; i17++) {
                int i18 = i17 - 1;
                L(iArr2[i17], i15, iArr2[i18], i16, -1);
                L(iArr2[i18], i16, iArr2[i17], i15, -1);
                if (fArr2 != null) {
                    i0(iArr2[i17]).f7810e.W = fArr2[i17];
                }
            }
            L(iArr2[iArr2.length - 1], i16, i12, i13, -1);
        } else {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
    }

    private void h(ConstraintAttribute.AttributeType attributeType, String... strArr) {
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (this.f7803e.containsKey(strArr[i10])) {
                ConstraintAttribute constraintAttribute = this.f7803e.get(strArr[i10]);
                if (!(constraintAttribute == null || constraintAttribute.j() == attributeType)) {
                    throw new IllegalArgumentException("ConstraintAttribute is already a " + constraintAttribute.j().name());
                }
            } else {
                this.f7803e.put(strArr[i10], new ConstraintAttribute(strArr[i10], attributeType));
            }
        }
    }

    private a h0(Context context, AttributeSet attributeSet, boolean z10) {
        a aVar = new a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z10 ? e.m.ConstraintOverride : e.m.Constraint);
        G0(context, aVar, obtainStyledAttributes, z10);
        obtainStyledAttributes.recycle();
        return aVar;
    }

    private a i0(int i10) {
        if (!this.f7805g.containsKey(Integer.valueOf(i10))) {
            this.f7805g.put(Integer.valueOf(i10), new a());
        }
        return this.f7805g.get(Integer.valueOf(i10));
    }

    static String m0(int i10) {
        for (Field field : c.class.getDeclaredFields()) {
            if (field.getName().contains("_") && field.getType() == Integer.TYPE && Modifier.isStatic(field.getModifiers()) && Modifier.isFinal(field.getModifiers())) {
                try {
                    if (field.getInt((Object) null) == i10) {
                        return field.getName();
                    }
                } catch (IllegalAccessException e10) {
                    e10.printStackTrace();
                }
            }
        }
        return AntivirusInfoType.UNKNOWN;
    }

    static String p0(Context context, int i10, XmlPullParser xmlPullParser) {
        return ".(" + androidx.constraintlayout.motion.widget.c.i(context, i10) + ".xml:" + xmlPullParser.getLineNumber() + ") \"" + xmlPullParser.getName() + "\"";
    }

    public static a w(Context context, XmlPullParser xmlPullParser) {
        AttributeSet asAttributeSet = Xml.asAttributeSet(xmlPullParser);
        a aVar = new a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(asAttributeSet, e.m.ConstraintOverride);
        H0(context, aVar, obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        return aVar;
    }

    /* access modifiers changed from: private */
    public static int y0(TypedArray typedArray, int i10, int i11) {
        int resourceId = typedArray.getResourceId(i10, i11);
        return resourceId == -1 ? typedArray.getInt(i10, -1) : resourceId;
    }

    public void A(int i10, int i11) {
        float f10;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        c cVar;
        if (i11 == 0) {
            i17 = 0;
            i16 = 6;
            i15 = 0;
            i14 = 0;
            i13 = 7;
            i12 = 0;
            f10 = 0.5f;
            cVar = this;
            i18 = i10;
        } else {
            i16 = 7;
            i15 = 0;
            i13 = 6;
            i12 = 0;
            f10 = 0.5f;
            cVar = this;
            i18 = i10;
            i17 = i11;
            i14 = i11;
        }
        cVar.x(i18, i17, i16, i15, i14, i13, i12, f10);
    }

    public void A1(int i10, float f10) {
        i0(i10).f7810e.f7907z = f10;
    }

    public void B(int i10, int i11, int i12, int i13, int i14, int i15, int i16, float f10) {
        L(i10, 6, i11, i12, i13);
        L(i10, 7, i14, i15, i16);
        a aVar = this.f7805g.get(Integer.valueOf(i10));
        if (aVar != null) {
            aVar.f7810e.f7906y = f10;
        }
    }

    public void B1(int i10, int i11) {
        i0(i10).f7810e.Y = i11;
    }

    public void C(int i10, int i11) {
        float f10;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        c cVar;
        if (i11 == 0) {
            i17 = 0;
            i16 = 3;
            i15 = 0;
            i14 = 0;
            i13 = 4;
            i12 = 0;
            f10 = 0.5f;
            cVar = this;
            i18 = i10;
        } else {
            i16 = 4;
            i15 = 0;
            i13 = 3;
            i12 = 0;
            f10 = 0.5f;
            cVar = this;
            i18 = i10;
            i17 = i11;
            i14 = i11;
        }
        cVar.x(i18, i17, i16, i15, i14, i13, i12, f10);
    }

    public void C1(int i10, float f10) {
        i0(i10).f7810e.V = f10;
    }

    public void D(int i10, int i11, int i12, int i13, int i14, int i15, int i16, float f10) {
        L(i10, 3, i11, i12, i13);
        L(i10, 4, i14, i15, i16);
        a aVar = this.f7805g.get(Integer.valueOf(i10));
        if (aVar != null) {
            aVar.f7810e.f7907z = f10;
        }
    }

    public void D0(a aVar, String str) {
        String[] split = str.split(AppInfo.f17638o);
        for (int i10 = 0; i10 < split.length; i10++) {
            String[] split2 = split[i10].split("=");
            if (split2.length != 2) {
                Log.w(f7742h, " Unable to parse " + split[i10]);
            } else {
                aVar.q(split2[0], Float.parseFloat(split2[1]));
            }
        }
    }

    public void D1(int i10, int i11) {
        i0(i10).f7808c.f7935b = i11;
    }

    public void E(int i10) {
        this.f7805g.remove(Integer.valueOf(i10));
    }

    public void E0(a aVar, String str) {
        String[] split = str.split(AppInfo.f17638o);
        for (int i10 = 0; i10 < split.length; i10++) {
            String[] split2 = split[i10].split("=");
            if (split2.length != 2) {
                Log.w(f7742h, " Unable to parse " + split[i10]);
            } else {
                aVar.q(split2[0], (float) Integer.decode(split2[1]).intValue());
            }
        }
    }

    public void E1(int i10, int i11) {
        i0(i10).f7808c.f7936c = i11;
    }

    public void F(int i10, int i11) {
        a aVar;
        if (this.f7805g.containsKey(Integer.valueOf(i10)) && (aVar = this.f7805g.get(Integer.valueOf(i10))) != null) {
            switch (i11) {
                case 1:
                    b bVar = aVar.f7810e;
                    bVar.f7885k = -1;
                    bVar.f7883j = -1;
                    bVar.H = -1;
                    bVar.O = Integer.MIN_VALUE;
                    return;
                case 2:
                    b bVar2 = aVar.f7810e;
                    bVar2.f7889m = -1;
                    bVar2.f7887l = -1;
                    bVar2.I = -1;
                    bVar2.Q = Integer.MIN_VALUE;
                    return;
                case 3:
                    b bVar3 = aVar.f7810e;
                    bVar3.f7893o = -1;
                    bVar3.f7891n = -1;
                    bVar3.J = 0;
                    bVar3.P = Integer.MIN_VALUE;
                    return;
                case 4:
                    b bVar4 = aVar.f7810e;
                    bVar4.f7895p = -1;
                    bVar4.f7897q = -1;
                    bVar4.K = 0;
                    bVar4.R = Integer.MIN_VALUE;
                    return;
                case 5:
                    b bVar5 = aVar.f7810e;
                    bVar5.f7899r = -1;
                    bVar5.f7900s = -1;
                    bVar5.f7901t = -1;
                    bVar5.N = 0;
                    bVar5.U = Integer.MIN_VALUE;
                    return;
                case 6:
                    b bVar6 = aVar.f7810e;
                    bVar6.f7902u = -1;
                    bVar6.f7903v = -1;
                    bVar6.M = 0;
                    bVar6.T = Integer.MIN_VALUE;
                    return;
                case 7:
                    b bVar7 = aVar.f7810e;
                    bVar7.f7904w = -1;
                    bVar7.f7905x = -1;
                    bVar7.L = 0;
                    bVar7.S = Integer.MIN_VALUE;
                    return;
                case 8:
                    b bVar8 = aVar.f7810e;
                    bVar8.D = -1.0f;
                    bVar8.C = -1;
                    bVar8.B = -1;
                    return;
                default:
                    throw new IllegalArgumentException("unknown constraint");
            }
        }
    }

    public void F0(a aVar, String str) {
        String[] G12 = G1(str);
        for (int i10 = 0; i10 < G12.length; i10++) {
            String[] split = G12[i10].split("=");
            Log.w(f7742h, " Unable to parse " + G12[i10]);
            aVar.s(split[0], split[1]);
        }
    }

    public void G(Context context, int i10) {
        H((ConstraintLayout) LayoutInflater.from(context).inflate(i10, (ViewGroup) null));
    }

    public void H(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        this.f7805g.clear();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = constraintLayout.getChildAt(i10);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (!this.f7804f || id2 != -1) {
                if (!this.f7805g.containsKey(Integer.valueOf(id2))) {
                    this.f7805g.put(Integer.valueOf(id2), new a());
                }
                a aVar = this.f7805g.get(Integer.valueOf(id2));
                if (aVar != null) {
                    aVar.f7812g = ConstraintAttribute.d(this.f7803e, childAt);
                    aVar.k(id2, bVar);
                    aVar.f7808c.f7935b = childAt.getVisibility();
                    aVar.f7808c.f7937d = childAt.getAlpha();
                    aVar.f7811f.f7952b = childAt.getRotation();
                    aVar.f7811f.f7953c = childAt.getRotationX();
                    aVar.f7811f.f7954d = childAt.getRotationY();
                    aVar.f7811f.f7955e = childAt.getScaleX();
                    aVar.f7811f.f7956f = childAt.getScaleY();
                    float pivotX = childAt.getPivotX();
                    float pivotY = childAt.getPivotY();
                    if (!(((double) pivotX) == 0.0d && ((double) pivotY) == 0.0d)) {
                        e eVar = aVar.f7811f;
                        eVar.f7957g = pivotX;
                        eVar.f7958h = pivotY;
                    }
                    aVar.f7811f.f7960j = childAt.getTranslationX();
                    aVar.f7811f.f7961k = childAt.getTranslationY();
                    aVar.f7811f.f7962l = childAt.getTranslationZ();
                    e eVar2 = aVar.f7811f;
                    if (eVar2.f7963m) {
                        eVar2.f7964n = childAt.getElevation();
                    }
                    if (childAt instanceof Barrier) {
                        Barrier barrier = (Barrier) childAt;
                        aVar.f7810e.f7896p0 = barrier.getAllowsGoneWidget();
                        aVar.f7810e.f7886k0 = barrier.getReferencedIds();
                        aVar.f7810e.f7880h0 = barrier.getType();
                        aVar.f7810e.f7882i0 = barrier.getMargin();
                    }
                }
                i10++;
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    public void H1(Writer writer, ConstraintLayout constraintLayout, int i10) throws IOException {
        writer.write("\n---------------------------------------------\n");
        if ((i10 & 1) == 1) {
            new g(writer, constraintLayout, i10).i();
        } else {
            new f(writer, constraintLayout, i10).g();
        }
        writer.write("\n---------------------------------------------\n");
    }

    public void I(c cVar) {
        this.f7805g.clear();
        for (Integer next : cVar.f7805g.keySet()) {
            a aVar = cVar.f7805g.get(next);
            if (aVar != null) {
                this.f7805g.put(next, aVar.clone());
            }
        }
    }

    public void I0(ConstraintLayout constraintLayout) {
        int childCount = constraintLayout.getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = constraintLayout.getChildAt(i10);
            ConstraintLayout.b bVar = (ConstraintLayout.b) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (!this.f7804f || id2 != -1) {
                if (!this.f7805g.containsKey(Integer.valueOf(id2))) {
                    this.f7805g.put(Integer.valueOf(id2), new a());
                }
                a aVar = this.f7805g.get(Integer.valueOf(id2));
                if (aVar != null) {
                    if (!aVar.f7810e.f7867b) {
                        aVar.k(id2, bVar);
                        if (childAt instanceof ConstraintHelper) {
                            aVar.f7810e.f7886k0 = ((ConstraintHelper) childAt).getReferencedIds();
                            if (childAt instanceof Barrier) {
                                Barrier barrier = (Barrier) childAt;
                                aVar.f7810e.f7896p0 = barrier.getAllowsGoneWidget();
                                aVar.f7810e.f7880h0 = barrier.getType();
                                aVar.f7810e.f7882i0 = barrier.getMargin();
                            }
                        }
                        aVar.f7810e.f7867b = true;
                    }
                    d dVar = aVar.f7808c;
                    if (!dVar.f7934a) {
                        dVar.f7935b = childAt.getVisibility();
                        aVar.f7808c.f7937d = childAt.getAlpha();
                        aVar.f7808c.f7934a = true;
                    }
                    e eVar = aVar.f7811f;
                    if (!eVar.f7951a) {
                        eVar.f7951a = true;
                        eVar.f7952b = childAt.getRotation();
                        aVar.f7811f.f7953c = childAt.getRotationX();
                        aVar.f7811f.f7954d = childAt.getRotationY();
                        aVar.f7811f.f7955e = childAt.getScaleX();
                        aVar.f7811f.f7956f = childAt.getScaleY();
                        float pivotX = childAt.getPivotX();
                        float pivotY = childAt.getPivotY();
                        if (!(((double) pivotX) == 0.0d && ((double) pivotY) == 0.0d)) {
                            e eVar2 = aVar.f7811f;
                            eVar2.f7957g = pivotX;
                            eVar2.f7958h = pivotY;
                        }
                        aVar.f7811f.f7960j = childAt.getTranslationX();
                        aVar.f7811f.f7961k = childAt.getTranslationY();
                        aVar.f7811f.f7962l = childAt.getTranslationZ();
                        e eVar3 = aVar.f7811f;
                        if (eVar3.f7963m) {
                            eVar3.f7964n = childAt.getElevation();
                        }
                    }
                }
                i10++;
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    public void J(Constraints constraints) {
        int childCount = constraints.getChildCount();
        this.f7805g.clear();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = constraints.getChildAt(i10);
            Constraints.a aVar = (Constraints.a) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (!this.f7804f || id2 != -1) {
                if (!this.f7805g.containsKey(Integer.valueOf(id2))) {
                    this.f7805g.put(Integer.valueOf(id2), new a());
                }
                a aVar2 = this.f7805g.get(Integer.valueOf(id2));
                if (aVar2 != null) {
                    if (childAt instanceof ConstraintHelper) {
                        aVar2.m((ConstraintHelper) childAt, id2, aVar);
                    }
                    aVar2.l(id2, aVar);
                }
                i10++;
            } else {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
        }
    }

    public void J0(c cVar) {
        for (Integer next : cVar.f7805g.keySet()) {
            int intValue = next.intValue();
            a aVar = cVar.f7805g.get(next);
            if (!this.f7805g.containsKey(Integer.valueOf(intValue))) {
                this.f7805g.put(Integer.valueOf(intValue), new a());
            }
            a aVar2 = this.f7805g.get(Integer.valueOf(intValue));
            if (aVar2 != null) {
                b bVar = aVar2.f7810e;
                if (!bVar.f7867b) {
                    bVar.a(aVar.f7810e);
                }
                d dVar = aVar2.f7808c;
                if (!dVar.f7934a) {
                    dVar.a(aVar.f7808c);
                }
                e eVar = aVar2.f7811f;
                if (!eVar.f7951a) {
                    eVar.a(aVar.f7811f);
                }
                C0052c cVar2 = aVar2.f7809d;
                if (!cVar2.f7920a) {
                    cVar2.a(aVar.f7809d);
                }
                for (String next2 : aVar.f7812g.keySet()) {
                    if (!aVar2.f7812g.containsKey(next2)) {
                        aVar2.f7812g.put(next2, aVar.f7812g.get(next2));
                    }
                }
            }
        }
    }

    public void K(int i10, int i11, int i12, int i13) {
        b bVar;
        b bVar2;
        if (!this.f7805g.containsKey(Integer.valueOf(i10))) {
            this.f7805g.put(Integer.valueOf(i10), new a());
        }
        a aVar = this.f7805g.get(Integer.valueOf(i10));
        if (aVar != null) {
            switch (i11) {
                case 1:
                    if (i13 == 1) {
                        b bVar3 = aVar.f7810e;
                        bVar3.f7883j = i12;
                        bVar3.f7885k = -1;
                        return;
                    } else if (i13 == 2) {
                        b bVar4 = aVar.f7810e;
                        bVar4.f7885k = i12;
                        bVar4.f7883j = -1;
                        return;
                    } else {
                        throw new IllegalArgumentException("left to " + F1(i13) + " undefined");
                    }
                case 2:
                    if (i13 == 1) {
                        b bVar5 = aVar.f7810e;
                        bVar5.f7887l = i12;
                        bVar5.f7889m = -1;
                        return;
                    } else if (i13 == 2) {
                        b bVar6 = aVar.f7810e;
                        bVar6.f7889m = i12;
                        bVar6.f7887l = -1;
                        return;
                    } else {
                        throw new IllegalArgumentException("right to " + F1(i13) + " undefined");
                    }
                case 3:
                    if (i13 == 3) {
                        bVar = aVar.f7810e;
                        bVar.f7891n = i12;
                        bVar.f7893o = -1;
                        break;
                    } else if (i13 == 4) {
                        bVar = aVar.f7810e;
                        bVar.f7893o = i12;
                        bVar.f7891n = -1;
                        break;
                    } else {
                        throw new IllegalArgumentException("right to " + F1(i13) + " undefined");
                    }
                case 4:
                    if (i13 == 4) {
                        bVar = aVar.f7810e;
                        bVar.f7897q = i12;
                        bVar.f7895p = -1;
                        break;
                    } else if (i13 == 3) {
                        bVar = aVar.f7810e;
                        bVar.f7895p = i12;
                        bVar.f7897q = -1;
                        break;
                    } else {
                        throw new IllegalArgumentException("right to " + F1(i13) + " undefined");
                    }
                case 5:
                    if (i13 == 5) {
                        bVar2 = aVar.f7810e;
                        bVar2.f7899r = i12;
                    } else if (i13 == 3) {
                        bVar2 = aVar.f7810e;
                        bVar2.f7900s = i12;
                    } else if (i13 == 4) {
                        bVar2 = aVar.f7810e;
                        bVar2.f7901t = i12;
                    } else {
                        throw new IllegalArgumentException("right to " + F1(i13) + " undefined");
                    }
                    bVar2.f7897q = -1;
                    bVar2.f7895p = -1;
                    bVar2.f7891n = -1;
                    bVar2.f7893o = -1;
                    return;
                case 6:
                    if (i13 == 6) {
                        b bVar7 = aVar.f7810e;
                        bVar7.f7903v = i12;
                        bVar7.f7902u = -1;
                        return;
                    } else if (i13 == 7) {
                        b bVar8 = aVar.f7810e;
                        bVar8.f7902u = i12;
                        bVar8.f7903v = -1;
                        return;
                    } else {
                        throw new IllegalArgumentException("right to " + F1(i13) + " undefined");
                    }
                case 7:
                    if (i13 == 7) {
                        b bVar9 = aVar.f7810e;
                        bVar9.f7905x = i12;
                        bVar9.f7904w = -1;
                        return;
                    } else if (i13 == 6) {
                        b bVar10 = aVar.f7810e;
                        bVar10.f7904w = i12;
                        bVar10.f7905x = -1;
                        return;
                    } else {
                        throw new IllegalArgumentException("right to " + F1(i13) + " undefined");
                    }
                default:
                    throw new IllegalArgumentException(F1(i11) + " to " + F1(i13) + " unknown");
            }
            bVar.f7899r = -1;
            bVar.f7900s = -1;
            bVar.f7901t = -1;
        }
    }

    public void K0(String str) {
        this.f7803e.remove(str);
    }

    public void L(int i10, int i11, int i12, int i13, int i14) {
        b bVar;
        b bVar2;
        b bVar3;
        if (!this.f7805g.containsKey(Integer.valueOf(i10))) {
            this.f7805g.put(Integer.valueOf(i10), new a());
        }
        a aVar = this.f7805g.get(Integer.valueOf(i10));
        if (aVar != null) {
            switch (i11) {
                case 1:
                    if (i13 == 1) {
                        b bVar4 = aVar.f7810e;
                        bVar4.f7883j = i12;
                        bVar4.f7885k = -1;
                    } else if (i13 == 2) {
                        b bVar5 = aVar.f7810e;
                        bVar5.f7885k = i12;
                        bVar5.f7883j = -1;
                    } else {
                        throw new IllegalArgumentException("Left to " + F1(i13) + " undefined");
                    }
                    aVar.f7810e.H = i14;
                    return;
                case 2:
                    if (i13 == 1) {
                        b bVar6 = aVar.f7810e;
                        bVar6.f7887l = i12;
                        bVar6.f7889m = -1;
                    } else if (i13 == 2) {
                        b bVar7 = aVar.f7810e;
                        bVar7.f7889m = i12;
                        bVar7.f7887l = -1;
                    } else {
                        throw new IllegalArgumentException("right to " + F1(i13) + " undefined");
                    }
                    aVar.f7810e.I = i14;
                    return;
                case 3:
                    if (i13 == 3) {
                        bVar = aVar.f7810e;
                        bVar.f7891n = i12;
                        bVar.f7893o = -1;
                    } else if (i13 == 4) {
                        bVar = aVar.f7810e;
                        bVar.f7893o = i12;
                        bVar.f7891n = -1;
                    } else {
                        throw new IllegalArgumentException("right to " + F1(i13) + " undefined");
                    }
                    bVar.f7899r = -1;
                    bVar.f7900s = -1;
                    bVar.f7901t = -1;
                    aVar.f7810e.J = i14;
                    return;
                case 4:
                    if (i13 == 4) {
                        bVar2 = aVar.f7810e;
                        bVar2.f7897q = i12;
                        bVar2.f7895p = -1;
                    } else if (i13 == 3) {
                        bVar2 = aVar.f7810e;
                        bVar2.f7895p = i12;
                        bVar2.f7897q = -1;
                    } else {
                        throw new IllegalArgumentException("right to " + F1(i13) + " undefined");
                    }
                    bVar2.f7899r = -1;
                    bVar2.f7900s = -1;
                    bVar2.f7901t = -1;
                    aVar.f7810e.K = i14;
                    return;
                case 5:
                    if (i13 == 5) {
                        bVar3 = aVar.f7810e;
                        bVar3.f7899r = i12;
                    } else if (i13 == 3) {
                        bVar3 = aVar.f7810e;
                        bVar3.f7900s = i12;
                    } else if (i13 == 4) {
                        bVar3 = aVar.f7810e;
                        bVar3.f7901t = i12;
                    } else {
                        throw new IllegalArgumentException("right to " + F1(i13) + " undefined");
                    }
                    bVar3.f7897q = -1;
                    bVar3.f7895p = -1;
                    bVar3.f7891n = -1;
                    bVar3.f7893o = -1;
                    return;
                case 6:
                    if (i13 == 6) {
                        b bVar8 = aVar.f7810e;
                        bVar8.f7903v = i12;
                        bVar8.f7902u = -1;
                    } else if (i13 == 7) {
                        b bVar9 = aVar.f7810e;
                        bVar9.f7902u = i12;
                        bVar9.f7903v = -1;
                    } else {
                        throw new IllegalArgumentException("right to " + F1(i13) + " undefined");
                    }
                    aVar.f7810e.M = i14;
                    return;
                case 7:
                    if (i13 == 7) {
                        b bVar10 = aVar.f7810e;
                        bVar10.f7905x = i12;
                        bVar10.f7904w = -1;
                    } else if (i13 == 6) {
                        b bVar11 = aVar.f7810e;
                        bVar11.f7904w = i12;
                        bVar11.f7905x = -1;
                    } else {
                        throw new IllegalArgumentException("right to " + F1(i13) + " undefined");
                    }
                    aVar.f7810e.L = i14;
                    return;
                default:
                    throw new IllegalArgumentException(F1(i11) + " to " + F1(i13) + " unknown");
            }
        }
    }

    public void L0(int i10) {
        a aVar;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        c cVar;
        int i17;
        int i18;
        int i19;
        int i20;
        c cVar2;
        int i21;
        if (this.f7805g.containsKey(Integer.valueOf(i10)) && (aVar = this.f7805g.get(Integer.valueOf(i10))) != null) {
            b bVar = aVar.f7810e;
            int i22 = bVar.f7885k;
            int i23 = bVar.f7887l;
            if (i22 == -1 && i23 == -1) {
                int i24 = bVar.f7902u;
                int i25 = bVar.f7904w;
                if (!(i24 == -1 && i25 == -1)) {
                    if (i24 != -1 && i25 != -1) {
                        i20 = 0;
                        cVar2 = this;
                        cVar2.L(i24, 7, i25, 6, 0);
                        i18 = 6;
                        i19 = 7;
                        i21 = i25;
                        i17 = i22;
                    } else if (i25 != -1) {
                        i17 = bVar.f7889m;
                        if (i17 != -1) {
                            i18 = 7;
                            i19 = 7;
                            i20 = 0;
                            cVar2 = this;
                            i21 = i22;
                        } else {
                            i17 = bVar.f7883j;
                            if (i17 != -1) {
                                i18 = 6;
                                i19 = 6;
                                i20 = 0;
                                cVar2 = this;
                                i21 = i25;
                            }
                        }
                    }
                    cVar2.L(i21, i18, i17, i19, i20);
                }
                F(i10, 6);
                i11 = 7;
            } else {
                if (i22 == -1 || i23 == -1) {
                    i14 = bVar.f7889m;
                    if (i14 != -1) {
                        i15 = 2;
                        i13 = 2;
                        i12 = 0;
                        cVar = this;
                        i16 = i22;
                    } else {
                        i14 = bVar.f7883j;
                        if (i14 != -1) {
                            i15 = 1;
                            i13 = 1;
                            i12 = 0;
                            cVar = this;
                            i16 = i23;
                        }
                        F(i10, 1);
                        i11 = 2;
                    }
                } else {
                    i12 = 0;
                    cVar = this;
                    cVar.L(i22, 2, i23, 1, 0);
                    i15 = 1;
                    i13 = 2;
                    i16 = i23;
                    i14 = i22;
                }
                cVar.L(i16, i15, i14, i13, i12);
                F(i10, 1);
                i11 = 2;
            }
            F(i10, i11);
        }
    }

    public void M(int i10, int i11, int i12, float f10) {
        b bVar = i0(i10).f7810e;
        bVar.B = i11;
        bVar.C = i12;
        bVar.D = f10;
    }

    public void M0(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        c cVar;
        if (this.f7805g.containsKey(Integer.valueOf(i10))) {
            a aVar = this.f7805g.get(Integer.valueOf(i10));
            if (aVar != null) {
                b bVar = aVar.f7810e;
                int i16 = bVar.f7893o;
                int i17 = bVar.f7895p;
                if (!(i16 == -1 && i17 == -1)) {
                    if (i16 == -1 || i17 == -1) {
                        i13 = bVar.f7897q;
                        if (i13 != -1) {
                            i14 = 4;
                            i12 = 4;
                            i11 = 0;
                            cVar = this;
                            i15 = i16;
                        } else {
                            i13 = bVar.f7891n;
                            if (i13 != -1) {
                                i14 = 3;
                                i12 = 3;
                                i11 = 0;
                                cVar = this;
                                i15 = i17;
                            }
                        }
                    } else {
                        i11 = 0;
                        cVar = this;
                        cVar.L(i16, 4, i17, 3, 0);
                        i14 = 3;
                        i12 = 4;
                        i15 = i17;
                        i13 = i16;
                    }
                    cVar.L(i15, i14, i13, i12, i11);
                }
            } else {
                return;
            }
        }
        F(i10, 3);
        F(i10, 4);
    }

    public void N(int i10, int i11) {
        i0(i10).f7810e.f7866a0 = i11;
    }

    public void N0(int i10, float f10) {
        i0(i10).f7808c.f7937d = f10;
    }

    public void O(int i10, int i11) {
        i0(i10).f7810e.Z = i11;
    }

    public void O0(int i10, boolean z10) {
        i0(i10).f7811f.f7963m = z10;
    }

    public void P(int i10, int i11) {
        i0(i10).f7810e.f7873e = i11;
    }

    public void P0(int i10, int i11) {
        i0(i10).f7810e.f7884j0 = i11;
    }

    public void Q(int i10, int i11) {
        i0(i10).f7810e.f7870c0 = i11;
    }

    public void Q0(int i10, String str, int i11) {
        i0(i10).p(str, i11);
    }

    public void R(int i10, int i11) {
        i0(i10).f7810e.f7868b0 = i11;
    }

    public void S(int i10, int i11) {
        i0(i10).f7810e.f7874e0 = i11;
    }

    public void T(int i10, int i11) {
        i0(i10).f7810e.f7872d0 = i11;
    }

    public void U(int i10, float f10) {
        i0(i10).f7810e.f7878g0 = f10;
    }

    public void V(int i10, float f10) {
        i0(i10).f7810e.f7876f0 = f10;
    }

    public void V0(int i10, String str) {
        i0(i10).f7810e.A = str;
    }

    public void W(int i10, int i11) {
        i0(i10).f7810e.f7871d = i11;
    }

    public void W0(int i10, int i11) {
        i0(i10).f7810e.E = i11;
    }

    public void X(int i10, boolean z10) {
        i0(i10).f7810e.f7894o0 = z10;
    }

    public void X0(int i10, int i11) {
        i0(i10).f7810e.F = i11;
    }

    public void Y(int i10, boolean z10) {
        i0(i10).f7810e.f7892n0 = z10;
    }

    public void Y0(int i10, float f10) {
        i0(i10).f7811f.f7964n = f10;
        i0(i10).f7811f.f7963m = true;
    }

    public void Z0(int i10, String str, float f10) {
        i0(i10).q(str, f10);
    }

    public void a0(int i10, int i11) {
        b bVar = i0(i10).f7810e;
        bVar.f7865a = true;
        bVar.G = i11;
    }

    public void a1(boolean z10) {
        this.f7804f = z10;
    }

    public void b0(int i10, int i11, int i12, int... iArr) {
        b bVar = i0(i10).f7810e;
        bVar.f7884j0 = 1;
        bVar.f7880h0 = i11;
        bVar.f7882i0 = i12;
        bVar.f7865a = false;
        bVar.f7886k0 = iArr;
    }

    public void b1(int i10, int i11, int i12) {
        a i02 = i0(i10);
        switch (i11) {
            case 1:
                i02.f7810e.O = i12;
                return;
            case 2:
                i02.f7810e.Q = i12;
                return;
            case 3:
                i02.f7810e.P = i12;
                return;
            case 4:
                i02.f7810e.R = i12;
                return;
            case 5:
                i02.f7810e.U = i12;
                return;
            case 6:
                i02.f7810e.T = i12;
                return;
            case 7:
                i02.f7810e.S = i12;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void c0(int i10, int i11, int i12, int i13, int[] iArr, float[] fArr, int i14) {
        d0(i10, i11, i12, i13, iArr, fArr, i14, 1, 2);
    }

    public void c1(int i10, int i11) {
        i0(i10).f7810e.f7875f = i11;
        i0(i10).f7810e.f7877g = -1;
        i0(i10).f7810e.f7879h = -1.0f;
    }

    public void d1(int i10, int i11) {
        i0(i10).f7810e.f7877g = i11;
        i0(i10).f7810e.f7875f = -1;
        i0(i10).f7810e.f7879h = -1.0f;
    }

    public void e0(int i10, int i11, int i12, int i13, int[] iArr, float[] fArr, int i14) {
        d0(i10, i11, i12, i13, iArr, fArr, i14, 6, 7);
    }

    public void e1(int i10, float f10) {
        i0(i10).f7810e.f7879h = f10;
        i0(i10).f7810e.f7877g = -1;
        i0(i10).f7810e.f7875f = -1;
    }

    public void f0(int i10, int i11, int i12, int i13, int[] iArr, float[] fArr, int i14) {
        int[] iArr2 = iArr;
        float[] fArr2 = fArr;
        if (iArr2.length < 2) {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        } else if (fArr2 == null || fArr2.length == iArr2.length) {
            if (fArr2 != null) {
                i0(iArr2[0]).f7810e.V = fArr2[0];
            }
            i0(iArr2[0]).f7810e.Y = i14;
            L(iArr2[0], 3, i10, i11, 0);
            for (int i15 = 1; i15 < iArr2.length; i15++) {
                int i16 = i15 - 1;
                L(iArr2[i15], 3, iArr2[i16], 4, 0);
                L(iArr2[i16], 4, iArr2[i15], 3, 0);
                if (fArr2 != null) {
                    i0(iArr2[i15]).f7810e.V = fArr2[i15];
                }
            }
            L(iArr2[iArr2.length - 1], 4, i12, i13, 0);
        } else {
            throw new IllegalArgumentException("must have 2 or more widgets in a chain");
        }
    }

    public void f1(int i10, float f10) {
        i0(i10).f7810e.f7906y = f10;
    }

    public void g0(s sVar, int... iArr) {
        HashSet hashSet;
        Set<Integer> keySet = this.f7805g.keySet();
        if (iArr.length != 0) {
            hashSet = new HashSet();
            for (int valueOf : iArr) {
                hashSet.add(Integer.valueOf(valueOf));
            }
        } else {
            hashSet = new HashSet(keySet);
        }
        System.out.println(hashSet.size() + " constraints");
        StringBuilder sb2 = new StringBuilder();
        for (Integer num : (Integer[]) hashSet.toArray(new Integer[0])) {
            a aVar = this.f7805g.get(num);
            if (aVar != null) {
                sb2.append("<Constraint id=");
                sb2.append(num);
                sb2.append(" \n");
                aVar.f7810e.b(sVar, sb2);
                sb2.append("/>\n");
            }
        }
        System.out.println(sb2.toString());
    }

    public void g1(int i10, int i11) {
        i0(i10).f7810e.X = i11;
    }

    public void h1(int i10, float f10) {
        i0(i10).f7810e.W = f10;
    }

    public void i(String... strArr) {
        h(ConstraintAttribute.AttributeType.COLOR_TYPE, strArr);
    }

    public void i1(int i10, String str, int i11) {
        i0(i10).r(str, i11);
    }

    public void j(String... strArr) {
        h(ConstraintAttribute.AttributeType.FLOAT_TYPE, strArr);
    }

    public boolean j0(int i10) {
        return i0(i10).f7811f.f7963m;
    }

    public void j1(int i10, int i11) {
        if (i11 >= 0 && i11 <= 3) {
            i0(i10).f7810e.f7898q0 = i11;
        }
    }

    public void k(String... strArr) {
        h(ConstraintAttribute.AttributeType.INT_TYPE, strArr);
    }

    public a k0(int i10) {
        if (this.f7805g.containsKey(Integer.valueOf(i10))) {
            return this.f7805g.get(Integer.valueOf(i10));
        }
        return null;
    }

    public void k1(int i10, int i11, int i12) {
        a i02 = i0(i10);
        switch (i11) {
            case 1:
                i02.f7810e.H = i12;
                return;
            case 2:
                i02.f7810e.I = i12;
                return;
            case 3:
                i02.f7810e.J = i12;
                return;
            case 4:
                i02.f7810e.K = i12;
                return;
            case 5:
                i02.f7810e.N = i12;
                return;
            case 6:
                i02.f7810e.M = i12;
                return;
            case 7:
                i02.f7810e.L = i12;
                return;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public void l(String... strArr) {
        h(ConstraintAttribute.AttributeType.STRING_TYPE, strArr);
    }

    public HashMap<String, ConstraintAttribute> l0() {
        return this.f7803e;
    }

    public void l1(int i10, int... iArr) {
        i0(i10).f7810e.f7886k0 = iArr;
    }

    public void m(int i10, int i11, int i12) {
        L(i10, 1, i11, i11 == 0 ? 1 : 2, 0);
        L(i10, 2, i12, i12 == 0 ? 2 : 1, 0);
        if (i11 != 0) {
            L(i11, 2, i10, 1, 0);
        }
        if (i12 != 0) {
            L(i12, 1, i10, 2, 0);
        }
    }

    public void m1(int i10, float f10) {
        i0(i10).f7811f.f7952b = f10;
    }

    public void n(int i10, int i11, int i12) {
        L(i10, 6, i11, i11 == 0 ? 6 : 7, 0);
        L(i10, 7, i12, i12 == 0 ? 7 : 6, 0);
        if (i11 != 0) {
            L(i11, 7, i10, 6, 0);
        }
        if (i12 != 0) {
            L(i12, 6, i10, 7, 0);
        }
    }

    public int n0(int i10) {
        return i0(i10).f7810e.f7873e;
    }

    public void n1(int i10, float f10) {
        i0(i10).f7811f.f7953c = f10;
    }

    public void o(int i10, int i11, int i12) {
        L(i10, 3, i11, i11 == 0 ? 3 : 4, 0);
        L(i10, 4, i12, i12 == 0 ? 4 : 3, 0);
        if (i11 != 0) {
            L(i11, 4, i10, 3, 0);
        }
        if (i12 != 0) {
            L(i12, 3, i10, 4, 0);
        }
    }

    public int[] o0() {
        Integer[] numArr = (Integer[]) this.f7805g.keySet().toArray(new Integer[0]);
        int length = numArr.length;
        int[] iArr = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr[i10] = numArr[i10].intValue();
        }
        return iArr;
    }

    public void o1(int i10, float f10) {
        i0(i10).f7811f.f7954d = f10;
    }

    public void p(ConstraintLayout constraintLayout) {
        a aVar;
        int childCount = constraintLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id2 = childAt.getId();
            if (!this.f7805g.containsKey(Integer.valueOf(id2))) {
                Log.w(f7742h, "id unknown " + androidx.constraintlayout.motion.widget.c.k(childAt));
            } else if (this.f7804f && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            } else if (this.f7805g.containsKey(Integer.valueOf(id2)) && (aVar = this.f7805g.get(Integer.valueOf(id2))) != null) {
                ConstraintAttribute.r(childAt, aVar.f7812g);
            }
        }
    }

    public void p1(int i10, float f10) {
        i0(i10).f7811f.f7955e = f10;
    }

    public void q(c cVar) {
        for (a next : cVar.f7805g.values()) {
            if (next.f7813h != null) {
                if (next.f7807b != null) {
                    for (Integer intValue : this.f7805g.keySet()) {
                        a k02 = k0(intValue.intValue());
                        String str = k02.f7810e.f7890m0;
                        if (str != null && next.f7807b.matches(str)) {
                            next.f7813h.e(k02);
                            k02.f7812g.putAll((HashMap) next.f7812g.clone());
                        }
                    }
                } else {
                    next.f7813h.e(k0(next.f7806a));
                }
            }
        }
    }

    public a q0(int i10) {
        return i0(i10);
    }

    public void q1(int i10, float f10) {
        i0(i10).f7811f.f7956f = f10;
    }

    public void r(ConstraintLayout constraintLayout) {
        t(constraintLayout, true);
        constraintLayout.setConstraintSet((c) null);
        constraintLayout.requestLayout();
    }

    public int[] r0(int i10) {
        int[] iArr = i0(i10).f7810e.f7886k0;
        return iArr == null ? new int[0] : Arrays.copyOf(iArr, iArr.length);
    }

    public void r1(int i10, String str, String str2) {
        i0(i10).s(str, str2);
    }

    public void s(ConstraintHelper constraintHelper, ConstraintWidget constraintWidget, ConstraintLayout.b bVar, SparseArray<ConstraintWidget> sparseArray) {
        a aVar;
        int id2 = constraintHelper.getId();
        if (this.f7805g.containsKey(Integer.valueOf(id2)) && (aVar = this.f7805g.get(Integer.valueOf(id2))) != null && (constraintWidget instanceof h)) {
            constraintHelper.z(aVar, (h) constraintWidget, bVar, sparseArray);
        }
    }

    public int s0(int i10) {
        return i0(i10).f7808c.f7935b;
    }

    public void s1(int i10, float f10, float f11) {
        e eVar = i0(i10).f7811f;
        eVar.f7958h = f11;
        eVar.f7957g = f10;
    }

    /* access modifiers changed from: package-private */
    public void t(ConstraintLayout constraintLayout, boolean z10) {
        int childCount = constraintLayout.getChildCount();
        HashSet hashSet = new HashSet(this.f7805g.keySet());
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = constraintLayout.getChildAt(i10);
            int id2 = childAt.getId();
            if (!this.f7805g.containsKey(Integer.valueOf(id2))) {
                Log.w(f7742h, "id unknown " + androidx.constraintlayout.motion.widget.c.k(childAt));
            } else if (this.f7804f && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            } else if (id2 != -1) {
                if (this.f7805g.containsKey(Integer.valueOf(id2))) {
                    hashSet.remove(Integer.valueOf(id2));
                    a aVar = this.f7805g.get(Integer.valueOf(id2));
                    if (aVar != null) {
                        if (childAt instanceof Barrier) {
                            aVar.f7810e.f7884j0 = 1;
                            Barrier barrier = (Barrier) childAt;
                            barrier.setId(id2);
                            barrier.setType(aVar.f7810e.f7880h0);
                            barrier.setMargin(aVar.f7810e.f7882i0);
                            barrier.setAllowsGoneWidget(aVar.f7810e.f7896p0);
                            b bVar = aVar.f7810e;
                            int[] iArr = bVar.f7886k0;
                            if (iArr != null) {
                                barrier.setReferencedIds(iArr);
                            } else {
                                String str = bVar.f7888l0;
                                if (str != null) {
                                    bVar.f7886k0 = Z(barrier, str);
                                    barrier.setReferencedIds(aVar.f7810e.f7886k0);
                                }
                            }
                        }
                        ConstraintLayout.b bVar2 = (ConstraintLayout.b) childAt.getLayoutParams();
                        bVar2.e();
                        aVar.i(bVar2);
                        if (z10) {
                            ConstraintAttribute.r(childAt, aVar.f7812g);
                        }
                        childAt.setLayoutParams(bVar2);
                        d dVar = aVar.f7808c;
                        if (dVar.f7936c == 0) {
                            childAt.setVisibility(dVar.f7935b);
                        }
                        childAt.setAlpha(aVar.f7808c.f7937d);
                        childAt.setRotation(aVar.f7811f.f7952b);
                        childAt.setRotationX(aVar.f7811f.f7953c);
                        childAt.setRotationY(aVar.f7811f.f7954d);
                        childAt.setScaleX(aVar.f7811f.f7955e);
                        childAt.setScaleY(aVar.f7811f.f7956f);
                        e eVar = aVar.f7811f;
                        if (eVar.f7959i != -1) {
                            View findViewById = ((View) childAt.getParent()).findViewById(aVar.f7811f.f7959i);
                            if (findViewById != null) {
                                float top = ((float) (findViewById.getTop() + findViewById.getBottom())) / 2.0f;
                                float left = ((float) (findViewById.getLeft() + findViewById.getRight())) / 2.0f;
                                if (childAt.getRight() - childAt.getLeft() > 0 && childAt.getBottom() - childAt.getTop() > 0) {
                                    childAt.setPivotX(left - ((float) childAt.getLeft()));
                                    childAt.setPivotY(top - ((float) childAt.getTop()));
                                }
                            }
                        } else {
                            if (!Float.isNaN(eVar.f7957g)) {
                                childAt.setPivotX(aVar.f7811f.f7957g);
                            }
                            if (!Float.isNaN(aVar.f7811f.f7958h)) {
                                childAt.setPivotY(aVar.f7811f.f7958h);
                            }
                        }
                        childAt.setTranslationX(aVar.f7811f.f7960j);
                        childAt.setTranslationY(aVar.f7811f.f7961k);
                        childAt.setTranslationZ(aVar.f7811f.f7962l);
                        e eVar2 = aVar.f7811f;
                        if (eVar2.f7963m) {
                            childAt.setElevation(eVar2.f7964n);
                        }
                    }
                } else {
                    Log.v(f7742h, "WARNING NO CONSTRAINTS for view " + id2);
                }
            }
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            Integer num = (Integer) it2.next();
            a aVar2 = this.f7805g.get(num);
            if (aVar2 != null) {
                if (aVar2.f7810e.f7884j0 == 1) {
                    Barrier barrier2 = new Barrier(constraintLayout.getContext());
                    barrier2.setId(num.intValue());
                    b bVar3 = aVar2.f7810e;
                    int[] iArr2 = bVar3.f7886k0;
                    if (iArr2 != null) {
                        barrier2.setReferencedIds(iArr2);
                    } else {
                        String str2 = bVar3.f7888l0;
                        if (str2 != null) {
                            bVar3.f7886k0 = Z(barrier2, str2);
                            barrier2.setReferencedIds(aVar2.f7810e.f7886k0);
                        }
                    }
                    barrier2.setType(aVar2.f7810e.f7880h0);
                    barrier2.setMargin(aVar2.f7810e.f7882i0);
                    ConstraintLayout.b l10 = constraintLayout.generateDefaultLayoutParams();
                    barrier2.I();
                    aVar2.i(l10);
                    constraintLayout.addView(barrier2, l10);
                }
                if (aVar2.f7810e.f7865a) {
                    Guideline guideline = new Guideline(constraintLayout.getContext());
                    guideline.setId(num.intValue());
                    ConstraintLayout.b l11 = constraintLayout.generateDefaultLayoutParams();
                    aVar2.i(l11);
                    constraintLayout.addView(guideline, l11);
                }
            }
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = constraintLayout.getChildAt(i11);
            if (childAt2 instanceof ConstraintHelper) {
                ((ConstraintHelper) childAt2).r(constraintLayout);
            }
        }
    }

    public int t0(int i10) {
        return i0(i10).f7808c.f7936c;
    }

    public void t1(int i10, float f10) {
        i0(i10).f7811f.f7957g = f10;
    }

    public void u(int i10, ConstraintLayout.b bVar) {
        a aVar;
        if (this.f7805g.containsKey(Integer.valueOf(i10)) && (aVar = this.f7805g.get(Integer.valueOf(i10))) != null) {
            aVar.i(bVar);
        }
    }

    public int u0(int i10) {
        return i0(i10).f7810e.f7871d;
    }

    public void u1(int i10, float f10) {
        i0(i10).f7811f.f7958h = f10;
    }

    public void v(ConstraintLayout constraintLayout) {
        t(constraintLayout, false);
        constraintLayout.setConstraintSet((c) null);
    }

    public boolean v0() {
        return this.f7804f;
    }

    public void v1(int i10, float f10, float f11) {
        e eVar = i0(i10).f7811f;
        eVar.f7960j = f10;
        eVar.f7961k = f11;
    }

    public void w0(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    a h02 = h0(context, Xml.asAttributeSet(xml), false);
                    if (name.equalsIgnoreCase("Guideline")) {
                        h02.f7810e.f7865a = true;
                    }
                    this.f7805g.put(Integer.valueOf(h02.f7806a), h02);
                }
            }
        } catch (XmlPullParserException e10) {
            e10.printStackTrace();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }

    public void w1(int i10, float f10) {
        i0(i10).f7811f.f7960j = f10;
    }

    public void x(int i10, int i11, int i12, int i13, int i14, int i15, int i16, float f10) {
        a aVar;
        int i17 = i12;
        float f11 = f10;
        if (i13 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        } else if (i16 < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        } else if (f11 <= 0.0f || f11 > 1.0f) {
            throw new IllegalArgumentException("bias must be between 0 and 1 inclusive");
        } else {
            if (i17 == 1 || i17 == 2) {
                int i18 = i10;
                L(i18, 1, i11, i12, i13);
                L(i18, 2, i14, i15, i16);
                aVar = this.f7805g.get(Integer.valueOf(i10));
                if (aVar == null) {
                    return;
                }
            } else if (i17 == 6 || i17 == 7) {
                int i19 = i10;
                L(i19, 6, i11, i12, i13);
                L(i19, 7, i14, i15, i16);
                aVar = this.f7805g.get(Integer.valueOf(i10));
                if (aVar == null) {
                    return;
                }
            } else {
                int i20 = i10;
                L(i20, 3, i11, i12, i13);
                L(i20, 4, i14, i15, i16);
                a aVar2 = this.f7805g.get(Integer.valueOf(i10));
                if (aVar2 != null) {
                    aVar2.f7810e.f7907z = f11;
                    return;
                }
                return;
            }
            aVar.f7810e.f7906y = f11;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:115:0x01cb, code lost:
        continue;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void x0(android.content.Context r10, org.xmlpull.v1.XmlPullParser r11) {
        /*
            r9 = this;
            int r0 = r11.getEventType()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1 = 0
            r2 = r1
        L_0x0006:
            r3 = 1
            if (r0 == r3) goto L_0x01da
            if (r0 == 0) goto L_0x01c8
            r4 = -1
            r5 = 3
            r6 = 2
            r7 = 0
            if (r0 == r6) goto L_0x0067
            if (r0 == r5) goto L_0x0015
            goto L_0x01cb
        L_0x0015:
            java.lang.String r0 = r11.getName()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            java.util.Locale r8 = java.util.Locale.ROOT     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            java.lang.String r0 = r0.toLowerCase(r8)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            int r8 = r0.hashCode()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            switch(r8) {
                case -2075718416: goto L_0x0045;
                case -190376483: goto L_0x003b;
                case 426575017: goto L_0x0031;
                case 2146106725: goto L_0x0027;
                default: goto L_0x0026;
            }     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
        L_0x0026:
            goto L_0x004e
        L_0x0027:
            java.lang.String r8 = "constraintset"
            boolean r0 = r0.equals(r8)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x004e
            r4 = r7
            goto L_0x004e
        L_0x0031:
            java.lang.String r7 = "constraintoverride"
            boolean r0 = r0.equals(r7)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x004e
            r4 = r6
            goto L_0x004e
        L_0x003b:
            java.lang.String r7 = "constraint"
            boolean r0 = r0.equals(r7)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x004e
            r4 = r3
            goto L_0x004e
        L_0x0045:
            java.lang.String r7 = "guideline"
            boolean r0 = r0.equals(r7)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x004e
            r4 = r5
        L_0x004e:
            if (r4 == 0) goto L_0x0066
            if (r4 == r3) goto L_0x0058
            if (r4 == r6) goto L_0x0058
            if (r4 == r5) goto L_0x0058
            goto L_0x01cb
        L_0x0058:
            java.util.HashMap<java.lang.Integer, androidx.constraintlayout.widget.c$a> r0 = r9.f7805g     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            int r3 = r2.f7806a     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r0.put(r3, r2)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r2 = r1
            goto L_0x01cb
        L_0x0066:
            return
        L_0x0067:
            java.lang.String r0 = r11.getName()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            int r8 = r0.hashCode()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            switch(r8) {
                case -2025855158: goto L_0x00d0;
                case -1984451626: goto L_0x00c6;
                case -1962203927: goto L_0x00bc;
                case -1269513683: goto L_0x00b2;
                case -1238332596: goto L_0x00a8;
                case -71750448: goto L_0x009e;
                case 366511058: goto L_0x0093;
                case 1331510167: goto L_0x0089;
                case 1791837707: goto L_0x007e;
                case 1803088381: goto L_0x0074;
                default: goto L_0x0072;
            }     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
        L_0x0072:
            goto L_0x00d9
        L_0x0074:
            java.lang.String r5 = "Constraint"
            boolean r0 = r0.equals(r5)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x00d9
            r4 = r7
            goto L_0x00d9
        L_0x007e:
            java.lang.String r5 = "CustomAttribute"
            boolean r0 = r0.equals(r5)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x00d9
            r4 = 8
            goto L_0x00d9
        L_0x0089:
            java.lang.String r6 = "Barrier"
            boolean r0 = r0.equals(r6)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x00d9
            r4 = r5
            goto L_0x00d9
        L_0x0093:
            java.lang.String r5 = "CustomMethod"
            boolean r0 = r0.equals(r5)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x00d9
            r4 = 9
            goto L_0x00d9
        L_0x009e:
            java.lang.String r5 = "Guideline"
            boolean r0 = r0.equals(r5)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x00d9
            r4 = r6
            goto L_0x00d9
        L_0x00a8:
            java.lang.String r5 = "Transform"
            boolean r0 = r0.equals(r5)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x00d9
            r4 = 5
            goto L_0x00d9
        L_0x00b2:
            java.lang.String r5 = "PropertySet"
            boolean r0 = r0.equals(r5)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x00d9
            r4 = 4
            goto L_0x00d9
        L_0x00bc:
            java.lang.String r5 = "ConstraintOverride"
            boolean r0 = r0.equals(r5)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x00d9
            r4 = r3
            goto L_0x00d9
        L_0x00c6:
            java.lang.String r5 = "Motion"
            boolean r0 = r0.equals(r5)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x00d9
            r4 = 7
            goto L_0x00d9
        L_0x00d0:
            java.lang.String r5 = "Layout"
            boolean r0 = r0.equals(r5)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            if (r0 == 0) goto L_0x00d9
            r4 = 6
        L_0x00d9:
            java.lang.String r0 = "XML parser error must be within a Constraint "
            switch(r4) {
                case 0: goto L_0x01be;
                case 1: goto L_0x01b5;
                case 2: goto L_0x01a6;
                case 3: goto L_0x0199;
                case 4: goto L_0x0174;
                case 5: goto L_0x014e;
                case 6: goto L_0x0128;
                case 7: goto L_0x0102;
                case 8: goto L_0x00e0;
                case 9: goto L_0x00e0;
                default: goto L_0x00de;
            }
        L_0x00de:
            goto L_0x01cb
        L_0x00e0:
            if (r2 == 0) goto L_0x00e9
            java.util.HashMap<java.lang.String, androidx.constraintlayout.widget.ConstraintAttribute> r0 = r2.f7812g     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            androidx.constraintlayout.widget.ConstraintAttribute.q(r10, r11, r0)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            goto L_0x01cb
        L_0x00e9:
            java.lang.RuntimeException r10 = new java.lang.RuntimeException     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.<init>()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.append(r0)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            int r11 = r11.getLineNumber()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.append(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            java.lang.String r11 = r1.toString()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r10.<init>(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            throw r10     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
        L_0x0102:
            if (r2 == 0) goto L_0x010f
            androidx.constraintlayout.widget.c$c r0 = r2.f7809d     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            android.util.AttributeSet r3 = android.util.Xml.asAttributeSet(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r0.b(r10, r3)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            goto L_0x01cb
        L_0x010f:
            java.lang.RuntimeException r10 = new java.lang.RuntimeException     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.<init>()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.append(r0)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            int r11 = r11.getLineNumber()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.append(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            java.lang.String r11 = r1.toString()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r10.<init>(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            throw r10     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
        L_0x0128:
            if (r2 == 0) goto L_0x0135
            androidx.constraintlayout.widget.c$b r0 = r2.f7810e     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            android.util.AttributeSet r3 = android.util.Xml.asAttributeSet(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r0.c(r10, r3)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            goto L_0x01cb
        L_0x0135:
            java.lang.RuntimeException r10 = new java.lang.RuntimeException     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.<init>()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.append(r0)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            int r11 = r11.getLineNumber()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.append(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            java.lang.String r11 = r1.toString()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r10.<init>(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            throw r10     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
        L_0x014e:
            if (r2 == 0) goto L_0x015b
            androidx.constraintlayout.widget.c$e r0 = r2.f7811f     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            android.util.AttributeSet r3 = android.util.Xml.asAttributeSet(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r0.b(r10, r3)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            goto L_0x01cb
        L_0x015b:
            java.lang.RuntimeException r10 = new java.lang.RuntimeException     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.<init>()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.append(r0)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            int r11 = r11.getLineNumber()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.append(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            java.lang.String r11 = r1.toString()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r10.<init>(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            throw r10     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
        L_0x0174:
            if (r2 == 0) goto L_0x0180
            androidx.constraintlayout.widget.c$d r0 = r2.f7808c     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            android.util.AttributeSet r3 = android.util.Xml.asAttributeSet(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r0.b(r10, r3)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            goto L_0x01cb
        L_0x0180:
            java.lang.RuntimeException r10 = new java.lang.RuntimeException     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.<init>()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.append(r0)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            int r11 = r11.getLineNumber()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r1.append(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            java.lang.String r11 = r1.toString()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r10.<init>(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            throw r10     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
        L_0x0199:
            android.util.AttributeSet r0 = android.util.Xml.asAttributeSet(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            androidx.constraintlayout.widget.c$a r0 = r9.h0(r10, r0, r7)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            androidx.constraintlayout.widget.c$b r2 = r0.f7810e     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r2.f7884j0 = r3     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            goto L_0x01c6
        L_0x01a6:
            android.util.AttributeSet r0 = android.util.Xml.asAttributeSet(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            androidx.constraintlayout.widget.c$a r0 = r9.h0(r10, r0, r7)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            androidx.constraintlayout.widget.c$b r2 = r0.f7810e     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r2.f7865a = r3     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            r2.f7867b = r3     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            goto L_0x01c6
        L_0x01b5:
            android.util.AttributeSet r0 = android.util.Xml.asAttributeSet(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            androidx.constraintlayout.widget.c$a r0 = r9.h0(r10, r0, r3)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            goto L_0x01c6
        L_0x01be:
            android.util.AttributeSet r0 = android.util.Xml.asAttributeSet(r11)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            androidx.constraintlayout.widget.c$a r0 = r9.h0(r10, r0, r7)     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
        L_0x01c6:
            r2 = r0
            goto L_0x01cb
        L_0x01c8:
            r11.getName()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
        L_0x01cb:
            int r0 = r11.next()     // Catch:{ XmlPullParserException -> 0x01d6, IOException -> 0x01d1 }
            goto L_0x0006
        L_0x01d1:
            r10 = move-exception
            r10.printStackTrace()
            goto L_0x01da
        L_0x01d6:
            r10 = move-exception
            r10.printStackTrace()
        L_0x01da:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.widget.c.x0(android.content.Context, org.xmlpull.v1.XmlPullParser):void");
    }

    public void x1(int i10, float f10) {
        i0(i10).f7811f.f7961k = f10;
    }

    public void y(int i10, int i11) {
        float f10;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        c cVar;
        if (i11 == 0) {
            i17 = 0;
            i16 = 1;
            i15 = 0;
            i14 = 0;
            i13 = 2;
            i12 = 0;
            f10 = 0.5f;
            cVar = this;
            i18 = i10;
        } else {
            i16 = 2;
            i15 = 0;
            i13 = 1;
            i12 = 0;
            f10 = 0.5f;
            cVar = this;
            i18 = i10;
            i17 = i11;
            i14 = i11;
        }
        cVar.x(i18, i17, i16, i15, i14, i13, i12, f10);
    }

    public void y1(int i10, float f10) {
        i0(i10).f7811f.f7962l = f10;
    }

    public void z(int i10, int i11, int i12, int i13, int i14, int i15, int i16, float f10) {
        L(i10, 1, i11, i12, i13);
        L(i10, 2, i14, i15, i16);
        a aVar = this.f7805g.get(Integer.valueOf(i10));
        if (aVar != null) {
            aVar.f7810e.f7906y = f10;
        }
    }

    public void z0(a aVar, String str) {
        String[] split = str.split(AppInfo.f17638o);
        for (int i10 = 0; i10 < split.length; i10++) {
            String[] split2 = split[i10].split("=");
            if (split2.length != 2) {
                Log.w(f7742h, " Unable to parse " + split[i10]);
            } else {
                aVar.p(split2[0], Color.parseColor(split2[1]));
            }
        }
    }

    public void z1(boolean z10) {
        this.f7799a = z10;
    }
}
