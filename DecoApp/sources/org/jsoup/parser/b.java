package org.jsoup.parser;

import androidx.constraintlayout.core.motion.utils.v;
import com.tplink.tpm5.component.more.dslsetting.view.DSLSettingDialogFragment;
import com.tplink.tpm5.component.more.voip.voicemail.view.VoiceSettingInputFragment;
import com.tplink.tpm5.component.more.wireless.viewmodel.a0;
import io.netty.handler.ssl.ApplicationProtocolNames;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.bouncycastle.i18n.a;
import org.jsoup.internal.c;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.d;
import org.jsoup.nodes.e;
import org.jsoup.nodes.f;
import org.jsoup.nodes.i;
import org.jsoup.nodes.k;
import org.jsoup.nodes.n;
import org.jsoup.parser.Token;
import org.jsoup.select.Elements;

public class b extends i {
    static final String[] A = {"html", "table"};
    static final String[] B = {"optgroup", "option"};
    static final String[] C = {"dd", "dt", "li", "optgroup", "option", "p", "rp", "rt"};
    static final String[] D = {"address", "applet", "area", "article", "aside", "base", "basefont", "bgsound", "blockquote", "body", "br", a0.B, "caption", "center", "col", "colgroup", "command", "dd", a.f16331l, "dir", "div", "dl", "dt", "embed", "fieldset", "figcaption", "figure", "footer", "form", v.a.L, "frameset", "h1", ApplicationProtocolNames.HTTP_2, "h3", "h4", "h5", "h6", "head", "header", "hgroup", "hr", "html", "iframe", "img", VoiceSettingInputFragment.f69184y2, "isindex", "li", "link", "listing", "marquee", "menu", "meta", "nav", "noembed", "noframes", "noscript", "object", "ol", "p", "param", "plaintext", "pre", "script", "section", DSLSettingDialogFragment.f62628y2, "style", a.f16330k, "table", "tbody", "td", "textarea", "tfoot", "th", "thead", "title", "tr", "ul", "wbr", "xmp"};
    public static final int E = 100;
    static final /* synthetic */ boolean F = false;

    /* renamed from: x  reason: collision with root package name */
    static final String[] f103105x = {"applet", "caption", "html", "marquee", "object", "table", "td", "th"};

    /* renamed from: y  reason: collision with root package name */
    static final String[] f103106y = {"ol", "ul"};

    /* renamed from: z  reason: collision with root package name */
    static final String[] f103107z = {a0.B};

    /* renamed from: k  reason: collision with root package name */
    private HtmlTreeBuilderState f103108k;

    /* renamed from: l  reason: collision with root package name */
    private HtmlTreeBuilderState f103109l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f103110m;

    /* renamed from: n  reason: collision with root package name */
    private Element f103111n;

    /* renamed from: o  reason: collision with root package name */
    private i f103112o;

    /* renamed from: p  reason: collision with root package name */
    private Element f103113p;

    /* renamed from: q  reason: collision with root package name */
    private ArrayList<Element> f103114q;

    /* renamed from: r  reason: collision with root package name */
    private List<String> f103115r;

    /* renamed from: s  reason: collision with root package name */
    private Token.g f103116s;

    /* renamed from: t  reason: collision with root package name */
    private boolean f103117t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f103118u;

    /* renamed from: v  reason: collision with root package name */
    private boolean f103119v;

    /* renamed from: w  reason: collision with root package name */
    private String[] f103120w = {null};

    private boolean J(String str, String[] strArr, String[] strArr2) {
        String[] strArr3 = this.f103120w;
        strArr3[0] = str;
        return K(strArr3, strArr, strArr2);
    }

    private boolean K(String[] strArr, String[] strArr2, String[] strArr3) {
        int size = this.f103176e.size() - 1;
        int i10 = size > 100 ? size - 100 : 0;
        while (size >= i10) {
            String F1 = this.f103176e.get(size).F1();
            if (c.d(F1, strArr)) {
                return true;
            }
            if (c.d(F1, strArr2)) {
                return false;
            }
            if (strArr3 != null && c.d(F1, strArr3)) {
                return false;
            }
            size--;
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARNING: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void U(org.jsoup.nodes.k r2) {
        /*
            r1 = this;
            java.util.ArrayList<org.jsoup.nodes.Element> r0 = r1.f103176e
            int r0 = r0.size()
            if (r0 != 0) goto L_0x000e
            org.jsoup.nodes.Document r0 = r1.f103175d
        L_0x000a:
            r0.r0(r2)
            goto L_0x001d
        L_0x000e:
            boolean r0 = r1.Y()
            if (r0 == 0) goto L_0x0018
            r1.S(r2)
            goto L_0x001d
        L_0x0018:
            org.jsoup.nodes.Element r0 = r1.a()
            goto L_0x000a
        L_0x001d:
            boolean r0 = r2 instanceof org.jsoup.nodes.Element
            if (r0 == 0) goto L_0x0034
            org.jsoup.nodes.Element r2 = (org.jsoup.nodes.Element) r2
            org.jsoup.parser.f r0 = r2.Y1()
            boolean r0 = r0.g()
            if (r0 == 0) goto L_0x0034
            org.jsoup.nodes.i r0 = r1.f103112o
            if (r0 == 0) goto L_0x0034
            r0.k2(r2)
        L_0x0034:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.b.U(org.jsoup.nodes.k):void");
    }

    private boolean X(ArrayList<Element> arrayList, Element element) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == element) {
                return true;
            }
        }
        return false;
    }

    private boolean b0(Element element, Element element2) {
        return element.F1().equals(element2.F1()) && element.j().equals(element2.j());
    }

    private void m(String... strArr) {
        int size = this.f103176e.size() - 1;
        while (size >= 0) {
            Element element = this.f103176e.get(size);
            if (!c.c(element.F1(), strArr) && !element.F1().equals("html")) {
                this.f103176e.remove(size);
                size--;
            } else {
                return;
            }
        }
    }

    private void v0(ArrayList<Element> arrayList, Element element, Element element2) {
        int lastIndexOf = arrayList.lastIndexOf(element);
        org.jsoup.helper.c.d(lastIndexOf != -1);
        arrayList.set(lastIndexOf, element2);
    }

    /* access modifiers changed from: package-private */
    public Element A() {
        return this.f103111n;
    }

    /* access modifiers changed from: package-private */
    public void A0(Element element) {
        this.f103111n = element;
    }

    /* access modifiers changed from: package-private */
    public List<String> B() {
        return this.f103115r;
    }

    /* access modifiers changed from: package-private */
    public HtmlTreeBuilderState B0() {
        return this.f103108k;
    }

    /* access modifiers changed from: package-private */
    public ArrayList<Element> C() {
        return this.f103176e;
    }

    /* access modifiers changed from: package-private */
    public void C0(HtmlTreeBuilderState htmlTreeBuilderState) {
        this.f103108k = htmlTreeBuilderState;
    }

    /* access modifiers changed from: package-private */
    public boolean D(String str) {
        return G(str, f103107z);
    }

    /* access modifiers changed from: package-private */
    public boolean E(String str) {
        return G(str, f103106y);
    }

    /* access modifiers changed from: package-private */
    public boolean F(String str) {
        return G(str, (String[]) null);
    }

    /* access modifiers changed from: package-private */
    public boolean G(String str, String[] strArr) {
        return J(str, f103105x, strArr);
    }

    /* access modifiers changed from: package-private */
    public boolean H(String[] strArr) {
        return K(strArr, f103105x, (String[]) null);
    }

    /* access modifiers changed from: package-private */
    public boolean I(String str) {
        for (int size = this.f103176e.size() - 1; size >= 0; size--) {
            String F1 = this.f103176e.get(size).F1();
            if (F1.equals(str)) {
                return true;
            }
            if (!c.d(F1, B)) {
                return false;
            }
        }
        org.jsoup.helper.c.a("Should not be reachable");
        return false;
    }

    /* access modifiers changed from: package-private */
    public boolean L(String str) {
        return J(str, A, (String[]) null);
    }

    /* access modifiers changed from: package-private */
    public Element M(Token.h hVar) {
        if (hVar.A()) {
            Element Q = Q(hVar);
            this.f103176e.add(Q);
            this.f103174c.x(TokeniserState.Data);
            this.f103174c.l(this.f103116s.m().C(Q.Z1()));
            return Q;
        }
        Element element = new Element(f.r(hVar.B(), this.f103179h), this.f103177f, this.f103179h.b(hVar.f103083j));
        N(element);
        return element;
    }

    /* access modifiers changed from: package-private */
    public void N(Element element) {
        U(element);
        this.f103176e.add(element);
    }

    /* access modifiers changed from: package-private */
    public void O(Token.c cVar) {
        Element a10 = a();
        String Z1 = a10.Z1();
        String q10 = cVar.q();
        a10.r0(cVar.f() ? new d(q10) : (Z1.equals("script") || Z1.equals("style")) ? new f(q10) : new n(q10));
    }

    /* access modifiers changed from: package-private */
    public void P(Token.d dVar) {
        U(new e(dVar.p()));
    }

    /* access modifiers changed from: package-private */
    public Element Q(Token.h hVar) {
        f r10 = f.r(hVar.B(), this.f103179h);
        Element element = new Element(r10, this.f103177f, hVar.f103083j);
        U(element);
        if (hVar.A()) {
            if (!r10.j()) {
                r10.p();
            } else if (!r10.f()) {
                this.f103174c.s("Tag cannot be self closing; not a void tag");
            }
        }
        return element;
    }

    /* access modifiers changed from: package-private */
    public i R(Token.h hVar, boolean z10) {
        i iVar = new i(f.r(hVar.B(), this.f103179h), this.f103177f, hVar.f103083j);
        y0(iVar);
        U(iVar);
        if (z10) {
            this.f103176e.add(iVar);
        }
        return iVar;
    }

    /* access modifiers changed from: package-private */
    public void S(k kVar) {
        Element element;
        Element z10 = z("table");
        boolean z11 = false;
        if (z10 == null) {
            element = this.f103176e.get(0);
        } else if (z10.O() != null) {
            element = z10.O();
            z11 = true;
        } else {
            element = k(z10);
        }
        if (z11) {
            org.jsoup.helper.c.j(z10);
            z10.n(kVar);
            return;
        }
        element.r0(kVar);
    }

    /* access modifiers changed from: package-private */
    public void T() {
        this.f103114q.add((Object) null);
    }

    /* access modifiers changed from: package-private */
    public void V(Element element, Element element2) {
        int lastIndexOf = this.f103176e.lastIndexOf(element);
        org.jsoup.helper.c.d(lastIndexOf != -1);
        this.f103176e.add(lastIndexOf + 1, element2);
    }

    /* access modifiers changed from: package-private */
    public Element W(String str) {
        Element element = new Element(f.r(str, this.f103179h), this.f103177f);
        N(element);
        return element;
    }

    /* access modifiers changed from: package-private */
    public boolean Y() {
        return this.f103118u;
    }

    /* access modifiers changed from: package-private */
    public boolean Z() {
        return this.f103119v;
    }

    /* access modifiers changed from: package-private */
    public boolean a0(Element element) {
        return X(this.f103114q, element);
    }

    /* access modifiers changed from: package-private */
    public d b() {
        return d.f103123c;
    }

    /* access modifiers changed from: protected */
    public void c(Reader reader, String str, e eVar) {
        super.c(reader, str, eVar);
        this.f103108k = HtmlTreeBuilderState.Initial;
        this.f103109l = null;
        this.f103110m = false;
        this.f103111n = null;
        this.f103112o = null;
        this.f103113p = null;
        this.f103114q = new ArrayList<>();
        this.f103115r = new ArrayList();
        this.f103116s = new Token.g();
        this.f103117t = true;
        this.f103118u = false;
        this.f103119v = false;
    }

    /* access modifiers changed from: package-private */
    public boolean c0(Element element) {
        return c.d(element.F1(), D);
    }

    /* access modifiers changed from: package-private */
    public Element d0() {
        if (this.f103114q.size() <= 0) {
            return null;
        }
        ArrayList<Element> arrayList = this.f103114q;
        return arrayList.get(arrayList.size() - 1);
    }

    /* access modifiers changed from: package-private */
    public List<k> e(String str, Element element, String str2, e eVar) {
        Element element2;
        h hVar;
        TokeniserState tokeniserState;
        this.f103108k = HtmlTreeBuilderState.Initial;
        c(new StringReader(str), str2, eVar);
        this.f103113p = element;
        this.f103119v = true;
        if (element != null) {
            if (element.N() != null) {
                this.f103175d.E2(element.N().D2());
            }
            String Z1 = element.Z1();
            if (c.c(Z1, "title", "textarea")) {
                hVar = this.f103174c;
                tokeniserState = TokeniserState.Rcdata;
            } else if (c.c(Z1, "iframe", "noembed", "noframes", "style", "xmp")) {
                hVar = this.f103174c;
                tokeniserState = TokeniserState.Rawtext;
            } else if (Z1.equals("script")) {
                hVar = this.f103174c;
                tokeniserState = TokeniserState.ScriptData;
            } else {
                if (!Z1.equals("noscript")) {
                    boolean equals = Z1.equals("plaintext");
                }
                hVar = this.f103174c;
                tokeniserState = TokeniserState.Data;
            }
            hVar.x(tokeniserState);
            element2 = new Element(f.r("html", this.f103179h), str2);
            this.f103175d.r0(element2);
            this.f103176e.add(element2);
            x0();
            Elements J1 = element.J1();
            J1.add(0, element);
            Iterator it2 = J1.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Element element3 = (Element) it2.next();
                if (element3 instanceof i) {
                    this.f103112o = (i) element3;
                    break;
                }
            }
        } else {
            element2 = null;
        }
        j();
        return element != null ? element2.q() : this.f103175d.q();
    }

    /* access modifiers changed from: package-private */
    public void e0() {
        this.f103109l = this.f103108k;
    }

    /* access modifiers changed from: protected */
    public boolean f(Token token) {
        this.f103178g = token;
        return this.f103108k.p(token, this);
    }

    /* access modifiers changed from: package-private */
    public void f0(Element element) {
        if (!this.f103110m) {
            String a10 = element.a(SVGParser.f20123q);
            if (a10.length() != 0) {
                this.f103177f = a10;
                this.f103110m = true;
                this.f103175d.Z(a10);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void g0() {
        this.f103115r = new ArrayList();
    }

    /* access modifiers changed from: package-private */
    public boolean h0(Element element) {
        return X(this.f103176e, element);
    }

    public /* bridge */ /* synthetic */ boolean i(String str, org.jsoup.nodes.b bVar) {
        return super.i(str, bVar);
    }

    /* access modifiers changed from: package-private */
    public HtmlTreeBuilderState i0() {
        return this.f103109l;
    }

    /* access modifiers changed from: package-private */
    public Element j0() {
        return this.f103176e.remove(this.f103176e.size() - 1);
    }

    /* access modifiers changed from: package-private */
    public Element k(Element element) {
        for (int size = this.f103176e.size() - 1; size >= 0; size--) {
            if (this.f103176e.get(size) == element) {
                return this.f103176e.get(size - 1);
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public void k0(String str) {
        int size = this.f103176e.size() - 1;
        while (size >= 0 && !this.f103176e.get(size).F1().equals(str)) {
            this.f103176e.remove(size);
            size--;
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP:0: B:0:0x0000->B:3:0x000c, LOOP_START, MTH_ENTER_BLOCK] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void l() {
        /*
            r1 = this;
        L_0x0000:
            java.util.ArrayList<org.jsoup.nodes.Element> r0 = r1.f103114q
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L_0x000e
            org.jsoup.nodes.Element r0 = r1.t0()
            if (r0 != 0) goto L_0x0000
        L_0x000e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.b.l():void");
    }

    /* access modifiers changed from: package-private */
    public void l0(String str) {
        int size = this.f103176e.size() - 1;
        while (size >= 0) {
            this.f103176e.remove(size);
            if (!this.f103176e.get(size).F1().equals(str)) {
                size--;
            } else {
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void m0(String... strArr) {
        int size = this.f103176e.size() - 1;
        while (size >= 0) {
            this.f103176e.remove(size);
            if (!c.d(this.f103176e.get(size).F1(), strArr)) {
                size--;
            } else {
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void n() {
        m("tbody", "tfoot", "thead", "template");
    }

    /* access modifiers changed from: package-private */
    public boolean n0(Token token, HtmlTreeBuilderState htmlTreeBuilderState) {
        this.f103178g = token;
        return htmlTreeBuilderState.p(token, this);
    }

    /* access modifiers changed from: package-private */
    public void o() {
        m("table");
    }

    /* access modifiers changed from: package-private */
    public void o0(Element element) {
        this.f103176e.add(element);
    }

    /* access modifiers changed from: package-private */
    public void p() {
        m("tr", "template");
    }

    /* access modifiers changed from: package-private */
    public void p0(Element element) {
        int size = this.f103114q.size() - 1;
        int i10 = 0;
        while (true) {
            if (size >= 0) {
                Element element2 = this.f103114q.get(size);
                if (element2 == null) {
                    break;
                }
                if (b0(element, element2)) {
                    i10++;
                }
                if (i10 == 3) {
                    this.f103114q.remove(size);
                    break;
                }
                size--;
            } else {
                break;
            }
        }
        this.f103114q.add(element);
    }

    /* access modifiers changed from: package-private */
    public void q(HtmlTreeBuilderState htmlTreeBuilderState) {
        if (this.f103172a.a().canAddError()) {
            this.f103172a.a().add(new c(this.f103173b.G(), "Unexpected token [%s] when in state [%s]", this.f103178g.o(), htmlTreeBuilderState));
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    void q0() {
        /*
            r7 = this;
            org.jsoup.nodes.Element r0 = r7.d0()
            if (r0 == 0) goto L_0x0056
            boolean r1 = r7.h0(r0)
            if (r1 == 0) goto L_0x000d
            goto L_0x0056
        L_0x000d:
            java.util.ArrayList<org.jsoup.nodes.Element> r1 = r7.f103114q
            int r1 = r1.size()
            r2 = 1
            int r1 = r1 - r2
            r3 = r1
        L_0x0016:
            r4 = 0
            if (r3 != 0) goto L_0x001a
            goto L_0x002d
        L_0x001a:
            java.util.ArrayList<org.jsoup.nodes.Element> r0 = r7.f103114q
            int r3 = r3 + -1
            java.lang.Object r0 = r0.get(r3)
            org.jsoup.nodes.Element r0 = (org.jsoup.nodes.Element) r0
            if (r0 == 0) goto L_0x002c
            boolean r5 = r7.h0(r0)
            if (r5 == 0) goto L_0x0016
        L_0x002c:
            r2 = r4
        L_0x002d:
            if (r2 != 0) goto L_0x0039
            java.util.ArrayList<org.jsoup.nodes.Element> r0 = r7.f103114q
            int r3 = r3 + 1
            java.lang.Object r0 = r0.get(r3)
            org.jsoup.nodes.Element r0 = (org.jsoup.nodes.Element) r0
        L_0x0039:
            org.jsoup.helper.c.j(r0)
            java.lang.String r2 = r0.F1()
            org.jsoup.nodes.Element r2 = r7.W(r2)
            org.jsoup.nodes.b r5 = r2.j()
            org.jsoup.nodes.b r6 = r0.j()
            r5.k(r6)
            java.util.ArrayList<org.jsoup.nodes.Element> r5 = r7.f103114q
            r5.set(r3, r2)
            if (r3 != r1) goto L_0x002c
        L_0x0056:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.parser.b.q0():void");
    }

    /* access modifiers changed from: package-private */
    public void r(boolean z10) {
        this.f103117t = z10;
    }

    /* access modifiers changed from: package-private */
    public void r0(Element element) {
        for (int size = this.f103114q.size() - 1; size >= 0; size--) {
            if (this.f103114q.get(size) == element) {
                this.f103114q.remove(size);
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public boolean s() {
        return this.f103117t;
    }

    /* access modifiers changed from: package-private */
    public boolean s0(Element element) {
        for (int size = this.f103176e.size() - 1; size >= 0; size--) {
            if (this.f103176e.get(size) == element) {
                this.f103176e.remove(size);
                return true;
            }
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public void t() {
        u((String) null);
    }

    /* access modifiers changed from: package-private */
    public Element t0() {
        int size = this.f103114q.size();
        if (size > 0) {
            return this.f103114q.remove(size - 1);
        }
        return null;
    }

    public String toString() {
        return "TreeBuilder{currentToken=" + this.f103178g + ", state=" + this.f103108k + ", currentElement=" + a() + '}';
    }

    /* access modifiers changed from: package-private */
    public void u(String str) {
        while (str != null && !a().F1().equals(str) && c.d(a().F1(), C)) {
            j0();
        }
    }

    /* access modifiers changed from: package-private */
    public void u0(Element element, Element element2) {
        v0(this.f103114q, element, element2);
    }

    /* access modifiers changed from: package-private */
    public Element v(String str) {
        for (int size = this.f103114q.size() - 1; size >= 0; size--) {
            Element element = this.f103114q.get(size);
            if (element == null) {
                return null;
            }
            if (element.F1().equals(str)) {
                return element;
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public String w() {
        return this.f103177f;
    }

    /* access modifiers changed from: package-private */
    public void w0(Element element, Element element2) {
        v0(this.f103176e, element, element2);
    }

    /* access modifiers changed from: package-private */
    public Document x() {
        return this.f103175d;
    }

    /* access modifiers changed from: package-private */
    public void x0() {
        HtmlTreeBuilderState htmlTreeBuilderState;
        int size = this.f103176e.size() - 1;
        boolean z10 = false;
        while (size >= 0) {
            Element element = this.f103176e.get(size);
            if (size == 0) {
                element = this.f103113p;
                z10 = true;
            }
            String F1 = element.F1();
            if (DSLSettingDialogFragment.f62628y2.equals(F1)) {
                htmlTreeBuilderState = HtmlTreeBuilderState.InSelect;
            } else if ("td".equals(F1) || ("th".equals(F1) && !z10)) {
                htmlTreeBuilderState = HtmlTreeBuilderState.InCell;
            } else if ("tr".equals(F1)) {
                htmlTreeBuilderState = HtmlTreeBuilderState.InRow;
            } else if ("tbody".equals(F1) || "thead".equals(F1) || "tfoot".equals(F1)) {
                htmlTreeBuilderState = HtmlTreeBuilderState.InTableBody;
            } else if ("caption".equals(F1)) {
                htmlTreeBuilderState = HtmlTreeBuilderState.InCaption;
            } else if ("colgroup".equals(F1)) {
                htmlTreeBuilderState = HtmlTreeBuilderState.InColumnGroup;
            } else if ("table".equals(F1)) {
                htmlTreeBuilderState = HtmlTreeBuilderState.InTable;
            } else {
                if (!"head".equals(F1) && !"body".equals(F1)) {
                    if ("frameset".equals(F1)) {
                        htmlTreeBuilderState = HtmlTreeBuilderState.InFrameset;
                    } else if ("html".equals(F1)) {
                        htmlTreeBuilderState = HtmlTreeBuilderState.BeforeHead;
                    } else if (!z10) {
                        size--;
                    }
                }
                htmlTreeBuilderState = HtmlTreeBuilderState.InBody;
            }
            C0(htmlTreeBuilderState);
            return;
        }
    }

    /* access modifiers changed from: package-private */
    public i y() {
        return this.f103112o;
    }

    /* access modifiers changed from: package-private */
    public void y0(i iVar) {
        this.f103112o = iVar;
    }

    /* access modifiers changed from: package-private */
    public Element z(String str) {
        for (int size = this.f103176e.size() - 1; size >= 0; size--) {
            Element element = this.f103176e.get(size);
            if (element.F1().equals(str)) {
                return element;
            }
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    public void z0(boolean z10) {
        this.f103118u = z10;
    }
}
