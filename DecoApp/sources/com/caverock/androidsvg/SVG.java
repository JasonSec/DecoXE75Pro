package com.caverock.androidsvg;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Picture;
import android.graphics.RectF;
import android.util.Log;
import com.caverock.androidsvg.CSSParser;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.apps.feature.smart.onboarding.bean.IoTOnboardingDeviceModel;
import com.tplink.tpm5.component.more.wireless.repository.bo.CaptivePortalBean;
import com.tplink.tpm5.component.more.wireless.repository.bo.WirelessPswRequisiteBean;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class SVG {
    static final long A = 16384;
    static final long B = 32768;
    static final long C = 65536;
    static final long D = 131072;
    static final long E = 262144;
    static final long F = 524288;
    static final long G = 1048576;
    static final long H = 2097152;
    static final long I = 4194304;
    static final long J = 8388608;
    static final long K = 16777216;
    static final long L = 33554432;
    static final long M = 67108864;
    static final long N = 134217728;
    static final long O = 268435456;
    static final long P = 536870912;
    static final long Q = 1073741824;
    static final long R = 2147483648L;
    static final long S = 4294967296L;
    static final long T = 8589934592L;
    static final long U = 17179869184L;
    static final long V = 34359738368L;
    static final long W = 68719476736L;
    static final long X = 137438953472L;
    private static final long Y = -1;

    /* renamed from: g  reason: collision with root package name */
    private static final String f19916g = "1.4";

    /* renamed from: h  reason: collision with root package name */
    private static final int f19917h = 512;

    /* renamed from: i  reason: collision with root package name */
    private static final int f19918i = 512;

    /* renamed from: j  reason: collision with root package name */
    private static final double f19919j = 1.414213562373095d;

    /* renamed from: k  reason: collision with root package name */
    private static i f19920k = null;

    /* renamed from: l  reason: collision with root package name */
    private static boolean f19921l = true;

    /* renamed from: m  reason: collision with root package name */
    static final long f19922m = 1;

    /* renamed from: n  reason: collision with root package name */
    static final long f19923n = 2;

    /* renamed from: o  reason: collision with root package name */
    static final long f19924o = 4;

    /* renamed from: p  reason: collision with root package name */
    static final long f19925p = 8;

    /* renamed from: q  reason: collision with root package name */
    static final long f19926q = 16;

    /* renamed from: r  reason: collision with root package name */
    static final long f19927r = 32;

    /* renamed from: s  reason: collision with root package name */
    static final long f19928s = 64;

    /* renamed from: t  reason: collision with root package name */
    static final long f19929t = 128;

    /* renamed from: u  reason: collision with root package name */
    static final long f19930u = 256;

    /* renamed from: v  reason: collision with root package name */
    static final long f19931v = 512;

    /* renamed from: w  reason: collision with root package name */
    static final long f19932w = 1024;

    /* renamed from: x  reason: collision with root package name */
    static final long f19933x = 2048;

    /* renamed from: y  reason: collision with root package name */
    static final long f19934y = 4096;

    /* renamed from: z  reason: collision with root package name */
    static final long f19935z = 8192;

    /* renamed from: a  reason: collision with root package name */
    private d0 f19936a = null;

    /* renamed from: b  reason: collision with root package name */
    private String f19937b = "";

    /* renamed from: c  reason: collision with root package name */
    private String f19938c = "";

    /* renamed from: d  reason: collision with root package name */
    private float f19939d = 96.0f;

    /* renamed from: e  reason: collision with root package name */
    private CSSParser.n f19940e = new CSSParser.n();

    /* renamed from: f  reason: collision with root package name */
    private Map<String, j0> f19941f = new HashMap();

    enum GradientSpread {
        pad,
        reflect,
        repeat
    }

    static class Style implements Cloneable {
        static final int P = 400;
        static final int Q = 700;
        static final int S = -1;
        static final int W = 1;
        Boolean A;
        Boolean B;
        m0 C;
        Float D;
        String E;
        FillRule F;
        String G;
        m0 H;
        Float I;
        m0 J;
        Float K;
        VectorEffect L;
        RenderQuality M;

        /* renamed from: a  reason: collision with root package name */
        long f19942a = 0;

        /* renamed from: b  reason: collision with root package name */
        m0 f19943b;

        /* renamed from: c  reason: collision with root package name */
        FillRule f19944c;

        /* renamed from: d  reason: collision with root package name */
        Float f19945d;

        /* renamed from: e  reason: collision with root package name */
        m0 f19946e;

        /* renamed from: f  reason: collision with root package name */
        Float f19947f;

        /* renamed from: g  reason: collision with root package name */
        o f19948g;

        /* renamed from: h  reason: collision with root package name */
        LineCap f19949h;

        /* renamed from: i  reason: collision with root package name */
        LineJoin f19950i;

        /* renamed from: j  reason: collision with root package name */
        Float f19951j;

        /* renamed from: k  reason: collision with root package name */
        o[] f19952k;

        /* renamed from: l  reason: collision with root package name */
        o f19953l;

        /* renamed from: m  reason: collision with root package name */
        Float f19954m;

        /* renamed from: n  reason: collision with root package name */
        f f19955n;

        /* renamed from: o  reason: collision with root package name */
        List<String> f19956o;

        /* renamed from: p  reason: collision with root package name */
        o f19957p;

        /* renamed from: q  reason: collision with root package name */
        Integer f19958q;

        /* renamed from: r  reason: collision with root package name */
        FontStyle f19959r;

        /* renamed from: s  reason: collision with root package name */
        TextDecoration f19960s;

        /* renamed from: t  reason: collision with root package name */
        TextDirection f19961t;

        /* renamed from: u  reason: collision with root package name */
        TextAnchor f19962u;

        /* renamed from: v  reason: collision with root package name */
        Boolean f19963v;

        /* renamed from: w  reason: collision with root package name */
        c f19964w;

        /* renamed from: x  reason: collision with root package name */
        String f19965x;

        /* renamed from: y  reason: collision with root package name */
        String f19966y;

        /* renamed from: z  reason: collision with root package name */
        String f19967z;

        public enum FillRule {
            NonZero,
            EvenOdd
        }

        public enum FontStyle {
            Normal,
            Italic,
            Oblique
        }

        public enum LineCap {
            Butt,
            Round,
            Square
        }

        public enum LineJoin {
            Miter,
            Round,
            Bevel
        }

        public enum RenderQuality {
            auto,
            optimizeQuality,
            optimizeSpeed
        }

        public enum TextAnchor {
            Start,
            Middle,
            End
        }

        public enum TextDecoration {
            None,
            Underline,
            Overline,
            LineThrough,
            Blink
        }

        public enum TextDirection {
            LTR,
            RTL
        }

        public enum VectorEffect {
            None,
            NonScalingStroke
        }

        Style() {
        }

        static Style a() {
            Style style = new Style();
            style.f19942a = -1;
            f fVar = f.f20006b;
            style.f19943b = fVar;
            FillRule fillRule = FillRule.NonZero;
            style.f19944c = fillRule;
            Float valueOf = Float.valueOf(1.0f);
            style.f19945d = valueOf;
            style.f19946e = null;
            style.f19947f = valueOf;
            style.f19948g = new o(1.0f);
            style.f19949h = LineCap.Butt;
            style.f19950i = LineJoin.Miter;
            style.f19951j = Float.valueOf(4.0f);
            style.f19952k = null;
            style.f19953l = new o(0.0f);
            style.f19954m = valueOf;
            style.f19955n = fVar;
            style.f19956o = null;
            style.f19957p = new o(12.0f, Unit.pt);
            style.f19958q = 400;
            style.f19959r = FontStyle.Normal;
            style.f19960s = TextDecoration.None;
            style.f19961t = TextDirection.LTR;
            style.f19962u = TextAnchor.Start;
            Boolean bool = Boolean.TRUE;
            style.f19963v = bool;
            style.f19964w = null;
            style.f19965x = null;
            style.f19966y = null;
            style.f19967z = null;
            style.A = bool;
            style.B = bool;
            style.C = fVar;
            style.D = valueOf;
            style.E = null;
            style.F = fillRule;
            style.G = null;
            style.H = null;
            style.I = valueOf;
            style.J = null;
            style.K = valueOf;
            style.L = VectorEffect.None;
            style.M = RenderQuality.auto;
            return style;
        }

        /* access modifiers changed from: package-private */
        public void b(boolean z10) {
            Boolean bool = Boolean.TRUE;
            this.A = bool;
            if (!z10) {
                bool = Boolean.FALSE;
            }
            this.f19963v = bool;
            this.f19964w = null;
            this.E = null;
            this.f19954m = Float.valueOf(1.0f);
            this.C = f.f20006b;
            this.D = Float.valueOf(1.0f);
            this.G = null;
            this.H = null;
            this.I = Float.valueOf(1.0f);
            this.J = null;
            this.K = Float.valueOf(1.0f);
            this.L = VectorEffect.None;
        }

        /* access modifiers changed from: protected */
        public Object clone() throws CloneNotSupportedException {
            Style style = (Style) super.clone();
            o[] oVarArr = this.f19952k;
            if (oVarArr != null) {
                style.f19952k = (o[]) oVarArr.clone();
            }
            return style;
        }
    }

    enum Unit {
        px,
        em,
        ex,
        in,
        cm,
        mm,
        pt,
        pc,
        percent
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f19973a;

        /* JADX WARNING: Can't wrap try/catch for region: R(18:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|(3:17|18|20)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.caverock.androidsvg.SVG$Unit[] r0 = com.caverock.androidsvg.SVG.Unit.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f19973a = r0
                com.caverock.androidsvg.SVG$Unit r1 = com.caverock.androidsvg.SVG.Unit.px     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f19973a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.caverock.androidsvg.SVG$Unit r1 = com.caverock.androidsvg.SVG.Unit.em     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f19973a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.caverock.androidsvg.SVG$Unit r1 = com.caverock.androidsvg.SVG.Unit.ex     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f19973a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.caverock.androidsvg.SVG$Unit r1 = com.caverock.androidsvg.SVG.Unit.in     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f19973a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.caverock.androidsvg.SVG$Unit r1 = com.caverock.androidsvg.SVG.Unit.cm     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f19973a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.caverock.androidsvg.SVG$Unit r1 = com.caverock.androidsvg.SVG.Unit.mm     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f19973a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.caverock.androidsvg.SVG$Unit r1 = com.caverock.androidsvg.SVG.Unit.pt     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f19973a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.caverock.androidsvg.SVG$Unit r1 = com.caverock.androidsvg.SVG.Unit.pc     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f19973a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.caverock.androidsvg.SVG$Unit r1 = com.caverock.androidsvg.SVG.Unit.percent     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.caverock.androidsvg.SVG.a.<clinit>():void");
        }
    }

    static class a0 extends k {

        /* renamed from: o  reason: collision with root package name */
        o f19974o;

        /* renamed from: p  reason: collision with root package name */
        o f19975p;

        /* renamed from: q  reason: collision with root package name */
        o f19976q;

        /* renamed from: r  reason: collision with root package name */
        o f19977r;

        /* renamed from: s  reason: collision with root package name */
        o f19978s;

        /* renamed from: t  reason: collision with root package name */
        o f19979t;

        a0() {
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return "rect";
        }
    }

    static class a1 extends l0 implements v0 {

        /* renamed from: c  reason: collision with root package name */
        String f19980c;

        /* renamed from: d  reason: collision with root package name */
        private z0 f19981d;

        a1(String str) {
            this.f19980c = str;
        }

        public z0 d() {
            return this.f19981d;
        }

        public void j(z0 z0Var) {
            this.f19981d = z0Var;
        }

        public String toString() {
            return "TextChild: '" + this.f19980c + "'";
        }
    }

    static class b {

        /* renamed from: a  reason: collision with root package name */
        float f19982a;

        /* renamed from: b  reason: collision with root package name */
        float f19983b;

        /* renamed from: c  reason: collision with root package name */
        float f19984c;

        /* renamed from: d  reason: collision with root package name */
        float f19985d;

        b(float f10, float f11, float f12, float f13) {
            this.f19982a = f10;
            this.f19983b = f11;
            this.f19984c = f12;
            this.f19985d = f13;
        }

        b(b bVar) {
            this.f19982a = bVar.f19982a;
            this.f19983b = bVar.f19983b;
            this.f19984c = bVar.f19984c;
            this.f19985d = bVar.f19985d;
        }

        static b a(float f10, float f11, float f12, float f13) {
            return new b(f10, f11, f12 - f10, f13 - f11);
        }

        /* access modifiers changed from: package-private */
        public float b() {
            return this.f19982a + this.f19984c;
        }

        /* access modifiers changed from: package-private */
        public float c() {
            return this.f19983b + this.f19985d;
        }

        /* access modifiers changed from: package-private */
        public RectF d() {
            return new RectF(this.f19982a, this.f19983b, b(), c());
        }

        /* access modifiers changed from: package-private */
        public void e(b bVar) {
            float f10 = bVar.f19982a;
            if (f10 < this.f19982a) {
                this.f19982a = f10;
            }
            float f11 = bVar.f19983b;
            if (f11 < this.f19983b) {
                this.f19983b = f11;
            }
            if (bVar.b() > b()) {
                this.f19984c = bVar.b() - this.f19982a;
            }
            if (bVar.c() > c()) {
                this.f19985d = bVar.c() - this.f19983b;
            }
        }

        public String toString() {
            return "[" + this.f19982a + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f19983b + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f19984c + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f19985d + "]";
        }
    }

    static class b0 extends j0 implements h0 {
        b0() {
        }

        public void g(l0 l0Var) {
        }

        public List<l0> getChildren() {
            return Collections.emptyList();
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return "solidColor";
        }
    }

    static class b1 extends l {

        /* renamed from: p  reason: collision with root package name */
        String f19986p;

        /* renamed from: q  reason: collision with root package name */
        o f19987q;

        /* renamed from: r  reason: collision with root package name */
        o f19988r;

        /* renamed from: s  reason: collision with root package name */
        o f19989s;

        /* renamed from: t  reason: collision with root package name */
        o f19990t;

        b1() {
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return "use";
        }
    }

    static class c {

        /* renamed from: a  reason: collision with root package name */
        o f19991a;

        /* renamed from: b  reason: collision with root package name */
        o f19992b;

        /* renamed from: c  reason: collision with root package name */
        o f19993c;

        /* renamed from: d  reason: collision with root package name */
        o f19994d;

        c(o oVar, o oVar2, o oVar3, o oVar4) {
            this.f19991a = oVar;
            this.f19992b = oVar2;
            this.f19993c = oVar3;
            this.f19994d = oVar4;
        }
    }

    static class c0 extends j0 implements h0 {

        /* renamed from: h  reason: collision with root package name */
        Float f19995h;

        c0() {
        }

        public void g(l0 l0Var) {
        }

        public List<l0> getChildren() {
            return Collections.emptyList();
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return "stop";
        }
    }

    static class c1 extends p0 implements s {

        /* renamed from: q  reason: collision with root package name */
        static final String f19996q = "view";

        c1() {
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return f19996q;
        }
    }

    static class d extends k {

        /* renamed from: o  reason: collision with root package name */
        o f19997o;

        /* renamed from: p  reason: collision with root package name */
        o f19998p;

        /* renamed from: q  reason: collision with root package name */
        o f19999q;

        d() {
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return "circle";
        }
    }

    static class d0 extends p0 {

        /* renamed from: q  reason: collision with root package name */
        o f20000q;

        /* renamed from: r  reason: collision with root package name */
        o f20001r;

        /* renamed from: s  reason: collision with root package name */
        o f20002s;

        /* renamed from: t  reason: collision with root package name */
        o f20003t;

        /* renamed from: u  reason: collision with root package name */
        public String f20004u;

        d0() {
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return "svg";
        }
    }

    static class e extends l implements s {

        /* renamed from: p  reason: collision with root package name */
        Boolean f20005p;

        e() {
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return "clipPath";
        }
    }

    interface e0 {
        Set<String> a();

        String b();

        void c(Set<String> set);

        void e(Set<String> set);

        void f(Set<String> set);

        Set<String> getRequiredFeatures();

        void h(Set<String> set);

        void i(String str);

        Set<String> l();

        Set<String> m();
    }

    static class f extends m0 {

        /* renamed from: b  reason: collision with root package name */
        static final f f20006b = new f(-16777216);

        /* renamed from: c  reason: collision with root package name */
        static final f f20007c = new f(0);

        /* renamed from: a  reason: collision with root package name */
        int f20008a;

        f(int i10) {
            this.f20008a = i10;
        }

        public String toString() {
            return String.format("#%08x", new Object[]{Integer.valueOf(this.f20008a)});
        }
    }

    static abstract class f0 extends i0 implements h0, e0 {

        /* renamed from: i  reason: collision with root package name */
        List<l0> f20009i = new ArrayList();

        /* renamed from: j  reason: collision with root package name */
        Set<String> f20010j = null;

        /* renamed from: k  reason: collision with root package name */
        String f20011k = null;

        /* renamed from: l  reason: collision with root package name */
        Set<String> f20012l = null;

        /* renamed from: m  reason: collision with root package name */
        Set<String> f20013m = null;

        /* renamed from: n  reason: collision with root package name */
        Set<String> f20014n = null;

        f0() {
        }

        public Set<String> a() {
            return null;
        }

        public String b() {
            return this.f20011k;
        }

        public void c(Set<String> set) {
            this.f20014n = set;
        }

        public void e(Set<String> set) {
            this.f20010j = set;
        }

        public void f(Set<String> set) {
            this.f20012l = set;
        }

        public void g(l0 l0Var) throws SVGParseException {
            this.f20009i.add(l0Var);
        }

        public List<l0> getChildren() {
            return this.f20009i;
        }

        public Set<String> getRequiredFeatures() {
            return this.f20010j;
        }

        public void h(Set<String> set) {
            this.f20013m = set;
        }

        public void i(String str) {
            this.f20011k = str;
        }

        public Set<String> l() {
            return this.f20013m;
        }

        public Set<String> m() {
            return this.f20014n;
        }
    }

    static class g extends m0 {

        /* renamed from: a  reason: collision with root package name */
        private static g f20015a = new g();

        private g() {
        }

        static g a() {
            return f20015a;
        }
    }

    static abstract class g0 extends i0 implements e0 {

        /* renamed from: i  reason: collision with root package name */
        Set<String> f20016i = null;

        /* renamed from: j  reason: collision with root package name */
        String f20017j = null;

        /* renamed from: k  reason: collision with root package name */
        Set<String> f20018k = null;

        /* renamed from: l  reason: collision with root package name */
        Set<String> f20019l = null;

        /* renamed from: m  reason: collision with root package name */
        Set<String> f20020m = null;

        g0() {
        }

        public Set<String> a() {
            return this.f20018k;
        }

        public String b() {
            return this.f20017j;
        }

        public void c(Set<String> set) {
            this.f20020m = set;
        }

        public void e(Set<String> set) {
            this.f20016i = set;
        }

        public void f(Set<String> set) {
            this.f20018k = set;
        }

        public Set<String> getRequiredFeatures() {
            return this.f20016i;
        }

        public void h(Set<String> set) {
            this.f20019l = set;
        }

        public void i(String str) {
            this.f20017j = str;
        }

        public Set<String> l() {
            return this.f20019l;
        }

        public Set<String> m() {
            return this.f20020m;
        }
    }

    static class h extends l implements s {
        h() {
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return "defs";
        }
    }

    interface h0 {
        void g(l0 l0Var) throws SVGParseException;

        List<l0> getChildren();
    }

    static class i extends k {

        /* renamed from: o  reason: collision with root package name */
        o f20021o;

        /* renamed from: p  reason: collision with root package name */
        o f20022p;

        /* renamed from: q  reason: collision with root package name */
        o f20023q;

        /* renamed from: r  reason: collision with root package name */
        o f20024r;

        i() {
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return "ellipse";
        }
    }

    static abstract class i0 extends j0 {

        /* renamed from: h  reason: collision with root package name */
        b f20025h = null;

        i0() {
        }
    }

    static abstract class j extends j0 implements h0 {

        /* renamed from: h  reason: collision with root package name */
        List<l0> f20026h = new ArrayList();

        /* renamed from: i  reason: collision with root package name */
        Boolean f20027i;

        /* renamed from: j  reason: collision with root package name */
        Matrix f20028j;

        /* renamed from: k  reason: collision with root package name */
        GradientSpread f20029k;

        /* renamed from: l  reason: collision with root package name */
        String f20030l;

        j() {
        }

        public void g(l0 l0Var) throws SVGParseException {
            if (l0Var instanceof c0) {
                this.f20026h.add(l0Var);
                return;
            }
            throw new SVGParseException("Gradient elements cannot contain " + l0Var + " elements.");
        }

        public List<l0> getChildren() {
            return this.f20026h;
        }
    }

    static abstract class j0 extends l0 {

        /* renamed from: c  reason: collision with root package name */
        String f20031c = null;

        /* renamed from: d  reason: collision with root package name */
        Boolean f20032d = null;

        /* renamed from: e  reason: collision with root package name */
        Style f20033e = null;

        /* renamed from: f  reason: collision with root package name */
        Style f20034f = null;

        /* renamed from: g  reason: collision with root package name */
        List<String> f20035g = null;

        j0() {
        }

        public String toString() {
            return n();
        }
    }

    static abstract class k extends g0 implements m {

        /* renamed from: n  reason: collision with root package name */
        Matrix f20036n;

        k() {
        }

        public void k(Matrix matrix) {
            this.f20036n = matrix;
        }
    }

    static class k0 extends j {

        /* renamed from: m  reason: collision with root package name */
        o f20037m;

        /* renamed from: n  reason: collision with root package name */
        o f20038n;

        /* renamed from: o  reason: collision with root package name */
        o f20039o;

        /* renamed from: p  reason: collision with root package name */
        o f20040p;

        k0() {
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return "linearGradient";
        }
    }

    static class l extends f0 implements m {

        /* renamed from: o  reason: collision with root package name */
        Matrix f20041o;

        l() {
        }

        public void k(Matrix matrix) {
            this.f20041o = matrix;
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return "group";
        }
    }

    static class l0 {

        /* renamed from: a  reason: collision with root package name */
        SVG f20042a;

        /* renamed from: b  reason: collision with root package name */
        h0 f20043b;

        l0() {
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return "";
        }
    }

    interface m {
        void k(Matrix matrix);
    }

    static abstract class m0 implements Cloneable {
        m0() {
        }
    }

    static class n extends n0 implements m {

        /* renamed from: p  reason: collision with root package name */
        String f20044p;

        /* renamed from: q  reason: collision with root package name */
        o f20045q;

        /* renamed from: r  reason: collision with root package name */
        o f20046r;

        /* renamed from: s  reason: collision with root package name */
        o f20047s;

        /* renamed from: t  reason: collision with root package name */
        o f20048t;

        /* renamed from: u  reason: collision with root package name */
        Matrix f20049u;

        n() {
        }

        public void k(Matrix matrix) {
            this.f20049u = matrix;
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return CaptivePortalBean.BackgroundType.IMAGE;
        }
    }

    static abstract class n0 extends f0 {

        /* renamed from: o  reason: collision with root package name */
        PreserveAspectRatio f20050o = null;

        n0() {
        }
    }

    static class o implements Cloneable {

        /* renamed from: a  reason: collision with root package name */
        float f20051a;

        /* renamed from: b  reason: collision with root package name */
        Unit f20052b;

        o(float f10) {
            this.f20051a = f10;
            this.f20052b = Unit.px;
        }

        o(float f10, Unit unit) {
            this.f20051a = f10;
            this.f20052b = unit;
        }

        /* access modifiers changed from: package-private */
        public float a() {
            return this.f20051a;
        }

        /* access modifiers changed from: package-private */
        public float b(float f10) {
            int i10 = a.f19973a[this.f20052b.ordinal()];
            if (i10 == 1) {
                return this.f20051a;
            }
            switch (i10) {
                case 4:
                    return this.f20051a * f10;
                case 5:
                    return (this.f20051a * f10) / 2.54f;
                case 6:
                    return (this.f20051a * f10) / 25.4f;
                case 7:
                    return (this.f20051a * f10) / 72.0f;
                case 8:
                    return (this.f20051a * f10) / 6.0f;
                default:
                    return this.f20051a;
            }
        }

        /* access modifiers changed from: package-private */
        public float d(h hVar) {
            if (this.f20052b != Unit.percent) {
                return f(hVar);
            }
            b a02 = hVar.a0();
            if (a02 == null) {
                return this.f20051a;
            }
            float f10 = a02.f19984c;
            float f11 = a02.f19985d;
            if (f10 == f11) {
                return (this.f20051a * f10) / 100.0f;
            }
            return (this.f20051a * ((float) (Math.sqrt((double) ((f10 * f10) + (f11 * f11))) / SVG.f19919j))) / 100.0f;
        }

        /* access modifiers changed from: package-private */
        public float e(h hVar, float f10) {
            return this.f20052b == Unit.percent ? (this.f20051a * f10) / 100.0f : f(hVar);
        }

        /* access modifiers changed from: package-private */
        public float f(h hVar) {
            switch (a.f19973a[this.f20052b.ordinal()]) {
                case 1:
                    return this.f20051a;
                case 2:
                    return this.f20051a * hVar.Y();
                case 3:
                    return this.f20051a * hVar.Z();
                case 4:
                    return this.f20051a * hVar.b0();
                case 5:
                    return (this.f20051a * hVar.b0()) / 2.54f;
                case 6:
                    return (this.f20051a * hVar.b0()) / 25.4f;
                case 7:
                    return (this.f20051a * hVar.b0()) / 72.0f;
                case 8:
                    return (this.f20051a * hVar.b0()) / 6.0f;
                case 9:
                    b a02 = hVar.a0();
                    return a02 == null ? this.f20051a : (this.f20051a * a02.f19984c) / 100.0f;
                default:
                    return this.f20051a;
            }
        }

        /* access modifiers changed from: package-private */
        public float g(h hVar) {
            if (this.f20052b != Unit.percent) {
                return f(hVar);
            }
            b a02 = hVar.a0();
            return a02 == null ? this.f20051a : (this.f20051a * a02.f19985d) / 100.0f;
        }

        /* access modifiers changed from: package-private */
        public boolean h() {
            return this.f20051a < 0.0f;
        }

        /* access modifiers changed from: package-private */
        public boolean i() {
            return this.f20051a == 0.0f;
        }

        public String toString() {
            return String.valueOf(this.f20051a) + this.f20052b;
        }
    }

    static class o0 extends j {

        /* renamed from: m  reason: collision with root package name */
        o f20053m;

        /* renamed from: n  reason: collision with root package name */
        o f20054n;

        /* renamed from: o  reason: collision with root package name */
        o f20055o;

        /* renamed from: p  reason: collision with root package name */
        o f20056p;

        /* renamed from: q  reason: collision with root package name */
        o f20057q;

        o0() {
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return "radialGradient";
        }
    }

    static class p extends k {

        /* renamed from: o  reason: collision with root package name */
        o f20058o;

        /* renamed from: p  reason: collision with root package name */
        o f20059p;

        /* renamed from: q  reason: collision with root package name */
        o f20060q;

        /* renamed from: r  reason: collision with root package name */
        o f20061r;

        p() {
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return "line";
        }
    }

    static abstract class p0 extends n0 {

        /* renamed from: p  reason: collision with root package name */
        b f20062p;

        p0() {
        }
    }

    static class q extends p0 implements s {

        /* renamed from: q  reason: collision with root package name */
        boolean f20063q;

        /* renamed from: r  reason: collision with root package name */
        o f20064r;

        /* renamed from: s  reason: collision with root package name */
        o f20065s;

        /* renamed from: t  reason: collision with root package name */
        o f20066t;

        /* renamed from: u  reason: collision with root package name */
        o f20067u;

        /* renamed from: v  reason: collision with root package name */
        Float f20068v;

        q() {
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return "marker";
        }
    }

    static class q0 extends l {
        q0() {
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return IoTOnboardingDeviceModel.IotCategory.SWITCH;
        }
    }

    static class r extends f0 implements s {

        /* renamed from: o  reason: collision with root package name */
        Boolean f20069o;

        /* renamed from: p  reason: collision with root package name */
        Boolean f20070p;

        /* renamed from: q  reason: collision with root package name */
        o f20071q;

        /* renamed from: r  reason: collision with root package name */
        o f20072r;

        /* renamed from: s  reason: collision with root package name */
        o f20073s;

        /* renamed from: t  reason: collision with root package name */
        o f20074t;

        r() {
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return "mask";
        }
    }

    static class r0 extends p0 implements s {
        r0() {
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return WirelessPswRequisiteBean.PswCharSetType.SYMBOL;
        }
    }

    interface s {
    }

    static class s0 extends w0 implements v0 {

        /* renamed from: o  reason: collision with root package name */
        String f20075o;

        /* renamed from: p  reason: collision with root package name */
        private z0 f20076p;

        s0() {
        }

        public z0 d() {
            return this.f20076p;
        }

        public void j(z0 z0Var) {
            this.f20076p = z0Var;
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return "tref";
        }
    }

    static class t extends m0 {

        /* renamed from: a  reason: collision with root package name */
        String f20077a;

        /* renamed from: b  reason: collision with root package name */
        m0 f20078b;

        t(String str, m0 m0Var) {
            this.f20077a = str;
            this.f20078b = m0Var;
        }

        public String toString() {
            return this.f20077a + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + this.f20078b;
        }
    }

    static class t0 extends y0 implements v0 {

        /* renamed from: s  reason: collision with root package name */
        private z0 f20079s;

        t0() {
        }

        public z0 d() {
            return this.f20079s;
        }

        public void j(z0 z0Var) {
            this.f20079s = z0Var;
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return "tspan";
        }
    }

    static class u extends k {

        /* renamed from: o  reason: collision with root package name */
        v f20080o;

        /* renamed from: p  reason: collision with root package name */
        Float f20081p;

        u() {
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return "path";
        }
    }

    static class u0 extends y0 implements z0, m {

        /* renamed from: s  reason: collision with root package name */
        Matrix f20082s;

        u0() {
        }

        public void k(Matrix matrix) {
            this.f20082s = matrix;
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return org.bouncycastle.i18n.e.f16351i;
        }
    }

    static class v implements w {

        /* renamed from: e  reason: collision with root package name */
        private static final byte f20083e = 0;

        /* renamed from: f  reason: collision with root package name */
        private static final byte f20084f = 1;

        /* renamed from: g  reason: collision with root package name */
        private static final byte f20085g = 2;

        /* renamed from: h  reason: collision with root package name */
        private static final byte f20086h = 3;

        /* renamed from: i  reason: collision with root package name */
        private static final byte f20087i = 4;

        /* renamed from: j  reason: collision with root package name */
        private static final byte f20088j = 8;

        /* renamed from: a  reason: collision with root package name */
        private byte[] f20089a = new byte[8];

        /* renamed from: b  reason: collision with root package name */
        private int f20090b = 0;

        /* renamed from: c  reason: collision with root package name */
        private float[] f20091c = new float[16];

        /* renamed from: d  reason: collision with root package name */
        private int f20092d = 0;

        v() {
        }

        private void f(byte b10) {
            int i10 = this.f20090b;
            byte[] bArr = this.f20089a;
            if (i10 == bArr.length) {
                byte[] bArr2 = new byte[(bArr.length * 2)];
                System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                this.f20089a = bArr2;
            }
            byte[] bArr3 = this.f20089a;
            int i11 = this.f20090b;
            this.f20090b = i11 + 1;
            bArr3[i11] = b10;
        }

        private void g(int i10) {
            float[] fArr = this.f20091c;
            if (fArr.length < this.f20092d + i10) {
                float[] fArr2 = new float[(fArr.length * 2)];
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                this.f20091c = fArr2;
            }
        }

        public void a(float f10, float f11, float f12, float f13) {
            f((byte) 3);
            g(4);
            float[] fArr = this.f20091c;
            int i10 = this.f20092d;
            int i11 = i10 + 1;
            fArr[i10] = f10;
            int i12 = i11 + 1;
            fArr[i11] = f11;
            int i13 = i12 + 1;
            fArr[i12] = f12;
            this.f20092d = i13 + 1;
            fArr[i13] = f13;
        }

        public void b(float f10, float f11) {
            f((byte) 0);
            g(2);
            float[] fArr = this.f20091c;
            int i10 = this.f20092d;
            int i11 = i10 + 1;
            fArr[i10] = f10;
            this.f20092d = i11 + 1;
            fArr[i11] = f11;
        }

        public void c(float f10, float f11, float f12, float f13, float f14, float f15) {
            f((byte) 2);
            g(6);
            float[] fArr = this.f20091c;
            int i10 = this.f20092d;
            int i11 = i10 + 1;
            fArr[i10] = f10;
            int i12 = i11 + 1;
            fArr[i11] = f11;
            int i13 = i12 + 1;
            fArr[i12] = f12;
            int i14 = i13 + 1;
            fArr[i13] = f13;
            int i15 = i14 + 1;
            fArr[i14] = f14;
            this.f20092d = i15 + 1;
            fArr[i15] = f15;
        }

        public void close() {
            f((byte) 8);
        }

        public void d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
            f(((z10 ? (char) 2 : 0) | true) | z11 ? (byte) 1 : 0);
            g(5);
            float[] fArr = this.f20091c;
            int i10 = this.f20092d;
            int i11 = i10 + 1;
            fArr[i10] = f10;
            int i12 = i11 + 1;
            fArr[i11] = f11;
            int i13 = i12 + 1;
            fArr[i12] = f12;
            int i14 = i13 + 1;
            fArr[i13] = f13;
            this.f20092d = i14 + 1;
            fArr[i14] = f14;
        }

        public void e(float f10, float f11) {
            f((byte) 1);
            g(2);
            float[] fArr = this.f20091c;
            int i10 = this.f20092d;
            int i11 = i10 + 1;
            fArr[i10] = f10;
            this.f20092d = i11 + 1;
            fArr[i11] = f11;
        }

        /* access modifiers changed from: package-private */
        public void h(w wVar) {
            int i10;
            int i11 = 0;
            for (int i12 = 0; i12 < this.f20090b; i12++) {
                byte b10 = this.f20089a[i12];
                if (b10 == 0) {
                    float[] fArr = this.f20091c;
                    int i13 = i11 + 1;
                    i10 = i13 + 1;
                    wVar.b(fArr[i11], fArr[i13]);
                } else if (b10 != 1) {
                    if (b10 == 2) {
                        float[] fArr2 = this.f20091c;
                        int i14 = i11 + 1;
                        float f10 = fArr2[i11];
                        int i15 = i14 + 1;
                        float f11 = fArr2[i14];
                        int i16 = i15 + 1;
                        float f12 = fArr2[i15];
                        int i17 = i16 + 1;
                        float f13 = fArr2[i16];
                        int i18 = i17 + 1;
                        float f14 = fArr2[i17];
                        i11 = i18 + 1;
                        wVar.c(f10, f11, f12, f13, f14, fArr2[i18]);
                    } else if (b10 == 3) {
                        float[] fArr3 = this.f20091c;
                        int i19 = i11 + 1;
                        int i20 = i19 + 1;
                        int i21 = i20 + 1;
                        wVar.a(fArr3[i11], fArr3[i19], fArr3[i20], fArr3[i21]);
                        i11 = i21 + 1;
                    } else if (b10 != 8) {
                        boolean z10 = (b10 & 2) != 0;
                        boolean z11 = (b10 & 1) != 0;
                        float[] fArr4 = this.f20091c;
                        int i22 = i11 + 1;
                        float f15 = fArr4[i11];
                        int i23 = i22 + 1;
                        float f16 = fArr4[i22];
                        int i24 = i23 + 1;
                        float f17 = fArr4[i23];
                        int i25 = i24 + 1;
                        wVar.d(f15, f16, f17, z10, z11, fArr4[i24], fArr4[i25]);
                        i11 = i25 + 1;
                    } else {
                        wVar.close();
                    }
                } else {
                    float[] fArr5 = this.f20091c;
                    int i26 = i11 + 1;
                    i10 = i26 + 1;
                    wVar.e(fArr5[i11], fArr5[i26]);
                }
                i11 = i10;
            }
        }

        /* access modifiers changed from: package-private */
        public boolean i() {
            return this.f20090b == 0;
        }
    }

    interface v0 {
        z0 d();

        void j(z0 z0Var);
    }

    interface w {
        void a(float f10, float f11, float f12, float f13);

        void b(float f10, float f11);

        void c(float f10, float f11, float f12, float f13, float f14, float f15);

        void close();

        void d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14);

        void e(float f10, float f11);
    }

    static abstract class w0 extends f0 {
        w0() {
        }

        public void g(l0 l0Var) throws SVGParseException {
            if (l0Var instanceof v0) {
                this.f20009i.add(l0Var);
                return;
            }
            throw new SVGParseException("Text content elements cannot contain " + l0Var + " elements.");
        }
    }

    static class x extends p0 implements s {

        /* renamed from: q  reason: collision with root package name */
        Boolean f20093q;

        /* renamed from: r  reason: collision with root package name */
        Boolean f20094r;

        /* renamed from: s  reason: collision with root package name */
        Matrix f20095s;

        /* renamed from: t  reason: collision with root package name */
        o f20096t;

        /* renamed from: u  reason: collision with root package name */
        o f20097u;

        /* renamed from: v  reason: collision with root package name */
        o f20098v;

        /* renamed from: w  reason: collision with root package name */
        o f20099w;

        /* renamed from: x  reason: collision with root package name */
        String f20100x;

        x() {
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return "pattern";
        }
    }

    static class x0 extends w0 implements v0 {

        /* renamed from: o  reason: collision with root package name */
        String f20101o;

        /* renamed from: p  reason: collision with root package name */
        o f20102p;

        /* renamed from: q  reason: collision with root package name */
        private z0 f20103q;

        x0() {
        }

        public z0 d() {
            return this.f20103q;
        }

        public void j(z0 z0Var) {
            this.f20103q = z0Var;
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return "textPath";
        }
    }

    static class y extends k {

        /* renamed from: o  reason: collision with root package name */
        float[] f20104o;

        y() {
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return "polyline";
        }
    }

    static abstract class y0 extends w0 {

        /* renamed from: o  reason: collision with root package name */
        List<o> f20105o;

        /* renamed from: p  reason: collision with root package name */
        List<o> f20106p;

        /* renamed from: q  reason: collision with root package name */
        List<o> f20107q;

        /* renamed from: r  reason: collision with root package name */
        List<o> f20108r;

        y0() {
        }
    }

    static class z extends y {
        z() {
        }

        /* access modifiers changed from: package-private */
        public String n() {
            return "polygon";
        }
    }

    interface z0 {
    }

    SVG() {
    }

    public static String A() {
        return f19916g;
    }

    public static boolean D() {
        return f19921l;
    }

    public static void E(i iVar) {
        f19920k = iVar;
    }

    public static void X(boolean z10) {
        f19921l = z10;
    }

    private String c(String str) {
        String substring;
        String str2;
        String str3 = "\"";
        if (!str.startsWith(str3) || !str.endsWith(str3)) {
            str3 = "'";
            if (str.startsWith(str3) && str.endsWith(str3)) {
                substring = str.substring(1, str.length() - 1);
                str2 = "\\'";
            }
            return str.replace("\\\n", "").replace("\\A", "\n");
        }
        substring = str.substring(1, str.length() - 1);
        str2 = "\\\"";
        str = substring.replace(str2, str3);
        return str.replace("\\\n", "").replace("\\A", "\n");
    }

    public static void d() {
        f19920k = null;
    }

    private b h(float f10) {
        Unit unit;
        Unit unit2;
        Unit unit3;
        Unit unit4;
        float f11;
        Unit unit5;
        d0 d0Var = this.f19936a;
        o oVar = d0Var.f20002s;
        o oVar2 = d0Var.f20003t;
        if (oVar == null || oVar.i() || (unit = oVar.f20052b) == (unit2 = Unit.percent) || unit == (unit3 = Unit.em) || unit == (unit4 = Unit.ex)) {
            return new b(-1.0f, -1.0f, -1.0f, -1.0f);
        }
        float b10 = oVar.b(f10);
        if (oVar2 == null) {
            b bVar = this.f19936a.f20062p;
            f11 = bVar != null ? (bVar.f19985d * b10) / bVar.f19984c : b10;
        } else if (oVar2.i() || (unit5 = oVar2.f20052b) == unit2 || unit5 == unit3 || unit5 == unit4) {
            return new b(-1.0f, -1.0f, -1.0f, -1.0f);
        } else {
            f11 = oVar2.b(f10);
        }
        return new b(0.0f, 0.0f, b10, f11);
    }

    private j0 o(h0 h0Var, String str) {
        j0 o10;
        j0 j0Var = (j0) h0Var;
        if (str.equals(j0Var.f20031c)) {
            return j0Var;
        }
        for (l0 next : h0Var.getChildren()) {
            if (next instanceof j0) {
                j0 j0Var2 = (j0) next;
                if (str.equals(j0Var2.f20031c)) {
                    return j0Var2;
                }
                if ((next instanceof h0) && (o10 = o((h0) next, str)) != null) {
                    return o10;
                }
            }
        }
        return null;
    }

    private List<l0> q(String str) {
        ArrayList arrayList = new ArrayList();
        r(arrayList, this.f19936a, str);
        return arrayList;
    }

    private void r(List<l0> list, l0 l0Var, String str) {
        if (l0Var.n().equals(str)) {
            list.add(l0Var);
        }
        if (l0Var instanceof h0) {
            for (l0 r10 : ((h0) l0Var).getChildren()) {
                r(list, r10, str);
            }
        }
    }

    static i s() {
        return f19920k;
    }

    public static SVG t(AssetManager assetManager, String str) throws SVGParseException, IOException {
        SVGParser sVGParser = new SVGParser();
        InputStream open = assetManager.open(str);
        try {
            return sVGParser.A(open, f19921l);
        } finally {
            try {
                open.close();
            } catch (IOException unused) {
            }
        }
    }

    public static SVG u(InputStream inputStream) throws SVGParseException {
        return new SVGParser().A(inputStream, f19921l);
    }

    public static SVG v(Context context, int i10) throws SVGParseException {
        return w(context.getResources(), i10);
    }

    public static SVG w(Resources resources, int i10) throws SVGParseException {
        SVGParser sVGParser = new SVGParser();
        InputStream openRawResource = resources.openRawResource(i10);
        try {
            return sVGParser.A(openRawResource, f19921l);
        } finally {
            try {
                openRawResource.close();
            } catch (IOException unused) {
            }
        }
    }

    public static SVG x(String str) throws SVGParseException {
        return new SVGParser().A(new ByteArrayInputStream(str.getBytes()), f19921l);
    }

    public Set<String> B() {
        if (this.f19936a != null) {
            List<l0> q10 = q("view");
            HashSet hashSet = new HashSet(q10.size());
            Iterator<l0> it2 = q10.iterator();
            while (it2.hasNext()) {
                String str = ((c1) it2.next()).f20031c;
                if (str != null) {
                    hashSet.add(str);
                } else {
                    Log.w("AndroidSVG", "getViewList(): found a <view> without an id attribute");
                }
            }
            return hashSet;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    /* access modifiers changed from: package-private */
    public boolean C() {
        return !this.f19940e.d();
    }

    public void F(Canvas canvas) {
        H(canvas, (g) null);
    }

    public void G(Canvas canvas, RectF rectF) {
        g gVar = new g();
        if (rectF != null) {
            gVar.m(rectF.left, rectF.top, rectF.width(), rectF.height());
        } else {
            gVar.m(0.0f, 0.0f, (float) canvas.getWidth(), (float) canvas.getHeight());
        }
        new h(canvas, this.f19939d).O0(this, gVar);
    }

    public void H(Canvas canvas, g gVar) {
        if (gVar == null) {
            gVar = new g();
        }
        if (!gVar.h()) {
            gVar.m(0.0f, 0.0f, (float) canvas.getWidth(), (float) canvas.getHeight());
        }
        new h(canvas, this.f19939d).O0(this, gVar);
    }

    public Picture I() {
        return L((g) null);
    }

    public Picture J(int i10, int i11) {
        return K(i10, i11, (g) null);
    }

    public Picture K(int i10, int i11, g gVar) {
        Picture picture = new Picture();
        Canvas beginRecording = picture.beginRecording(i10, i11);
        if (gVar == null || gVar.f20185f == null) {
            gVar = gVar == null ? new g() : new g(gVar);
            gVar.m(0.0f, 0.0f, (float) i10, (float) i11);
        }
        new h(beginRecording, this.f19939d).O0(this, gVar);
        picture.endRecording();
        return picture;
    }

    public Picture L(g gVar) {
        Unit unit;
        o oVar;
        b bVar = (gVar == null || !gVar.g()) ? this.f19936a.f20062p : gVar.f20183d;
        if (gVar == null || !gVar.h()) {
            d0 d0Var = this.f19936a;
            o oVar2 = d0Var.f20002s;
            if (oVar2 != null && oVar2.f20052b != (unit = Unit.percent) && (oVar = d0Var.f20003t) != null && oVar.f20052b != unit) {
                return K((int) Math.ceil((double) oVar2.b(this.f19939d)), (int) Math.ceil((double) this.f19936a.f20003t.b(this.f19939d)), gVar);
            } else if (oVar2 == null || bVar == null) {
                o oVar3 = d0Var.f20003t;
                if (oVar3 == null || bVar == null) {
                    return K(512, 512, gVar);
                }
                float b10 = oVar3.b(this.f19939d);
                return K((int) Math.ceil((double) ((bVar.f19984c * b10) / bVar.f19985d)), (int) Math.ceil((double) b10), gVar);
            } else {
                float b11 = oVar2.b(this.f19939d);
                return K((int) Math.ceil((double) b11), (int) Math.ceil((double) ((bVar.f19985d * b11) / bVar.f19984c)), gVar);
            }
        } else {
            return K((int) Math.ceil((double) gVar.f20185f.b()), (int) Math.ceil((double) gVar.f20185f.c()), gVar);
        }
    }

    public void M(String str, Canvas canvas) {
        H(canvas, g.a().k(str));
    }

    public void N(String str, Canvas canvas, RectF rectF) {
        g k10 = g.a().k(str);
        if (rectF != null) {
            k10.m(rectF.left, rectF.top, rectF.width(), rectF.height());
        }
        H(canvas, k10);
    }

    public Picture O(String str, int i10, int i11) {
        g gVar = new g();
        gVar.k(str).m(0.0f, 0.0f, (float) i10, (float) i11);
        Picture picture = new Picture();
        new h(picture.beginRecording(i10, i11), this.f19939d).O0(this, gVar);
        picture.endRecording();
        return picture;
    }

    /* access modifiers changed from: package-private */
    public l0 P(String str) {
        if (str == null) {
            return null;
        }
        String c10 = c(str);
        if (c10.length() <= 1 || !c10.startsWith("#")) {
            return null;
        }
        return p(c10.substring(1));
    }

    /* access modifiers changed from: package-private */
    public void Q(String str) {
        this.f19938c = str;
    }

    public void R(float f10) {
        d0 d0Var = this.f19936a;
        if (d0Var != null) {
            d0Var.f20003t = new o(f10);
            return;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    public void S(String str) throws SVGParseException {
        d0 d0Var = this.f19936a;
        if (d0Var != null) {
            d0Var.f20003t = SVGParser.p0(str);
            return;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    public void T(PreserveAspectRatio preserveAspectRatio) {
        d0 d0Var = this.f19936a;
        if (d0Var != null) {
            d0Var.f20050o = preserveAspectRatio;
            return;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    public void U(float f10, float f11, float f12, float f13) {
        d0 d0Var = this.f19936a;
        if (d0Var != null) {
            d0Var.f20062p = new b(f10, f11, f12, f13);
            return;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    public void V(float f10) {
        d0 d0Var = this.f19936a;
        if (d0Var != null) {
            d0Var.f20002s = new o(f10);
            return;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    public void W(String str) throws SVGParseException {
        d0 d0Var = this.f19936a;
        if (d0Var != null) {
            d0Var.f20002s = SVGParser.p0(str);
            return;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    public void Y(float f10) {
        this.f19939d = f10;
    }

    /* access modifiers changed from: package-private */
    public void Z(d0 d0Var) {
        this.f19936a = d0Var;
    }

    /* access modifiers changed from: package-private */
    public void a(CSSParser.n nVar) {
        this.f19940e.b(nVar);
    }

    /* access modifiers changed from: package-private */
    public void a0(String str) {
        this.f19937b = str;
    }

    /* access modifiers changed from: package-private */
    public void b() {
        this.f19940e.e(CSSParser.Source.RenderOptions);
    }

    /* access modifiers changed from: package-private */
    public List<CSSParser.l> e() {
        return this.f19940e.c();
    }

    public float f() {
        Unit unit;
        d0 d0Var = this.f19936a;
        if (d0Var != null) {
            o oVar = d0Var.f20002s;
            o oVar2 = d0Var.f20003t;
            if (oVar == null || oVar2 == null || oVar.f20052b == (unit = Unit.percent) || oVar2.f20052b == unit) {
                b bVar = d0Var.f20062p;
                if (bVar != null) {
                    float f10 = bVar.f19984c;
                    if (f10 != 0.0f) {
                        float f11 = bVar.f19985d;
                        if (f11 != 0.0f) {
                            return f10 / f11;
                        }
                    }
                }
                return -1.0f;
            } else if (oVar.i() || oVar2.i()) {
                return -1.0f;
            } else {
                return oVar.b(this.f19939d) / oVar2.b(this.f19939d);
            }
        } else {
            throw new IllegalArgumentException("SVG document is empty");
        }
    }

    public String g() {
        if (this.f19936a != null) {
            return this.f19938c;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    public float i() {
        if (this.f19936a != null) {
            return h(this.f19939d).f19985d;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    public PreserveAspectRatio j() {
        d0 d0Var = this.f19936a;
        if (d0Var != null) {
            PreserveAspectRatio preserveAspectRatio = d0Var.f20050o;
            if (preserveAspectRatio == null) {
                return null;
            }
            return preserveAspectRatio;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    public String k() {
        d0 d0Var = this.f19936a;
        if (d0Var != null) {
            return d0Var.f20004u;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    public String l() {
        if (this.f19936a != null) {
            return this.f19937b;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    public RectF m() {
        d0 d0Var = this.f19936a;
        if (d0Var != null) {
            b bVar = d0Var.f20062p;
            if (bVar == null) {
                return null;
            }
            return bVar.d();
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    public float n() {
        if (this.f19936a != null) {
            return h(this.f19939d).f19984c;
        }
        throw new IllegalArgumentException("SVG document is empty");
    }

    /* access modifiers changed from: package-private */
    public j0 p(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.equals(this.f19936a.f20031c)) {
            return this.f19936a;
        }
        if (this.f19941f.containsKey(str)) {
            return this.f19941f.get(str);
        }
        j0 o10 = o(this.f19936a, str);
        this.f19941f.put(str, o10);
        return o10;
    }

    public float y() {
        return this.f19939d;
    }

    /* access modifiers changed from: package-private */
    public d0 z() {
        return this.f19936a;
    }
}
