package org.jsoup.nodes;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import org.jsoup.helper.c;
import org.jsoup.nodes.Entities;
import org.jsoup.parser.d;
import org.jsoup.parser.e;
import org.jsoup.parser.f;
import org.jsoup.select.Elements;

public class Document extends Element {

    /* renamed from: k  reason: collision with root package name */
    private OutputSettings f102971k = new OutputSettings();

    /* renamed from: l  reason: collision with root package name */
    private e f102972l;

    /* renamed from: m  reason: collision with root package name */
    private QuirksMode f102973m = QuirksMode.noQuirks;

    /* renamed from: n  reason: collision with root package name */
    private String f102974n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f102975o = false;

    public static class OutputSettings implements Cloneable {

        /* renamed from: a  reason: collision with root package name */
        private Entities.EscapeMode f102976a = Entities.EscapeMode.base;

        /* renamed from: b  reason: collision with root package name */
        private Charset f102977b;

        /* renamed from: c  reason: collision with root package name */
        private ThreadLocal<CharsetEncoder> f102978c = new ThreadLocal<>();

        /* renamed from: d  reason: collision with root package name */
        Entities.CoreCharset f102979d;

        /* renamed from: e  reason: collision with root package name */
        private boolean f102980e = true;

        /* renamed from: f  reason: collision with root package name */
        private boolean f102981f = false;

        /* renamed from: g  reason: collision with root package name */
        private int f102982g = 1;

        /* renamed from: h  reason: collision with root package name */
        private Syntax f102983h = Syntax.html;

        public enum Syntax {
            html,
            xml
        }

        public OutputSettings() {
            d(Charset.forName("UTF8"));
        }

        public Charset a() {
            return this.f102977b;
        }

        public OutputSettings b(String str) {
            d(Charset.forName(str));
            return this;
        }

        public OutputSettings d(Charset charset) {
            this.f102977b = charset;
            return this;
        }

        /* renamed from: e */
        public OutputSettings clone() {
            try {
                OutputSettings outputSettings = (OutputSettings) super.clone();
                outputSettings.b(this.f102977b.name());
                outputSettings.f102976a = Entities.EscapeMode.valueOf(this.f102976a.name());
                return outputSettings;
            } catch (CloneNotSupportedException e10) {
                throw new RuntimeException(e10);
            }
        }

        /* access modifiers changed from: package-private */
        public CharsetEncoder f() {
            CharsetEncoder charsetEncoder = this.f102978c.get();
            return charsetEncoder != null ? charsetEncoder : n();
        }

        public OutputSettings g(Entities.EscapeMode escapeMode) {
            this.f102976a = escapeMode;
            return this;
        }

        public Entities.EscapeMode h() {
            return this.f102976a;
        }

        public int i() {
            return this.f102982g;
        }

        public OutputSettings j(int i10) {
            c.d(i10 >= 0);
            this.f102982g = i10;
            return this;
        }

        public OutputSettings k(boolean z10) {
            this.f102981f = z10;
            return this;
        }

        public boolean l() {
            return this.f102981f;
        }

        /* access modifiers changed from: package-private */
        public CharsetEncoder n() {
            CharsetEncoder newEncoder = this.f102977b.newEncoder();
            this.f102978c.set(newEncoder);
            this.f102979d = Entities.CoreCharset.a(newEncoder.charset().name());
            return newEncoder;
        }

        public OutputSettings o(boolean z10) {
            this.f102980e = z10;
            return this;
        }

        public boolean p() {
            return this.f102980e;
        }

        public Syntax q() {
            return this.f102983h;
        }

        public OutputSettings r(Syntax syntax) {
            this.f102983h = syntax;
            return this;
        }
    }

    public enum QuirksMode {
        noQuirks,
        quirks,
        limitedQuirks
    }

    public Document(String str) {
        super(f.r("#root", d.f103123c), str);
        this.f102974n = str;
    }

    public static Document p2(String str) {
        c.j(str);
        Document document = new Document(str);
        document.f102972l = document.C2();
        Element s02 = document.s0("html");
        s02.s0("head");
        s02.s0("body");
        return document;
    }

    private void q2() {
        o oVar;
        if (this.f102975o) {
            OutputSettings.Syntax q10 = z2().q();
            if (q10 == OutputSettings.Syntax.html) {
                Element first = T1("meta[charset]").first();
                if (first == null) {
                    Element s22 = s2();
                    if (s22 != null) {
                        first = s22.s0("meta");
                    }
                    T1("meta[name=charset]").remove();
                }
                first.i("charset", l2().displayName());
                T1("meta[name=charset]").remove();
            } else if (q10 == OutputSettings.Syntax.xml) {
                k kVar = q().get(0);
                if (kVar instanceof o) {
                    o oVar2 = (o) kVar;
                    if (oVar2.p0().equals("xml")) {
                        oVar2.i("encoding", l2().displayName());
                        if (oVar2.h("version") != null) {
                            oVar2.i("version", "1.0");
                            return;
                        }
                        return;
                    }
                    oVar = new o("xml", false);
                } else {
                    oVar = new o("xml", false);
                }
                oVar.i("version", "1.0");
                oVar.i("encoding", l2().displayName());
                M1(oVar);
            }
        }
    }

    private Element r2(String str, k kVar) {
        if (kVar.H().equals(str)) {
            return (Element) kVar;
        }
        int p10 = kVar.p();
        for (int i10 = 0; i10 < p10; i10++) {
            Element r22 = r2(str, kVar.o(i10));
            if (r22 != null) {
                return r22;
            }
        }
        return null;
    }

    private void x2(String str, Element element) {
        Elements h12 = h1(str);
        Element first = h12.first();
        if (h12.size() > 1) {
            ArrayList<k> arrayList = new ArrayList<>();
            for (int i10 = 1; i10 < h12.size(); i10++) {
                k kVar = (k) h12.get(i10);
                arrayList.addAll(kVar.x());
                kVar.S();
            }
            for (k r02 : arrayList) {
                first.r0(r02);
            }
        }
        if (!first.O().equals(element)) {
            element.r0(first);
        }
    }

    private void y2(Element element) {
        ArrayList arrayList = new ArrayList();
        for (k next : element.f102988f) {
            if (next instanceof n) {
                n nVar = (n) next;
                if (!nVar.q0()) {
                    arrayList.add(nVar);
                }
            }
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            k kVar = (k) arrayList.get(size);
            element.U(kVar);
            k2().M1(new n(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR));
            k2().M1(kVar);
        }
    }

    public Document A2(OutputSettings outputSettings) {
        c.j(outputSettings);
        this.f102971k = outputSettings;
        return this;
    }

    public Document B2(e eVar) {
        this.f102972l = eVar;
        return this;
    }

    public e C2() {
        return this.f102972l;
    }

    public QuirksMode D2() {
        return this.f102973m;
    }

    public Document E2(QuirksMode quirksMode) {
        this.f102973m = quirksMode;
        return this;
    }

    public String F2() {
        Element first = h1("title").first();
        return first != null ? org.jsoup.internal.c.m(first.b2()).trim() : "";
    }

    public void G2(String str) {
        c.j(str);
        Element first = h1("title").first();
        if (first == null) {
            s2().s0("title").c2(str);
        } else {
            first.c2(str);
        }
    }

    public String H() {
        return "#document";
    }

    public void H2(boolean z10) {
        this.f102975o = z10;
    }

    public boolean I2() {
        return this.f102975o;
    }

    public String J() {
        return super.r1();
    }

    public Element c2(String str) {
        k2().c2(str);
        return this;
    }

    public Element k2() {
        return r2("body", this);
    }

    public Charset l2() {
        return this.f102971k.a();
    }

    public void m2(Charset charset) {
        H2(true);
        this.f102971k.d(charset);
        q2();
    }

    /* renamed from: n2 */
    public Document u() {
        Document document = (Document) super.u();
        document.f102971k = this.f102971k.clone();
        return document;
    }

    public Element o2(String str) {
        return new Element(f.r(str, d.f103124d), k());
    }

    public Element s2() {
        return r2("head", this);
    }

    public String t2() {
        return this.f102974n;
    }

    public Document v2() {
        Element r22 = r2("html", this);
        if (r22 == null) {
            r22 = s0("html");
        }
        if (s2() == null) {
            r22.N1("head");
        }
        if (k2() == null) {
            r22.s0("body");
        }
        y2(s2());
        y2(r22);
        y2(this);
        x2("head", r22);
        x2("body", r22);
        q2();
        return this;
    }

    public OutputSettings z2() {
        return this.f102971k;
    }
}
