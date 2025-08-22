package org.jsoup.nodes;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import kotlin.text.y;
import org.jsoup.helper.ChangeNotifyingArrayList;
import org.jsoup.helper.c;
import org.jsoup.nodes.Document;
import org.jsoup.parser.f;
import org.jsoup.select.Elements;
import org.jsoup.select.Selector;
import org.jsoup.select.c;
import org.jsoup.select.d;
import org.jsoup.select.e;

public class Element extends k {

    /* renamed from: i  reason: collision with root package name */
    private static final List<k> f102984i = Collections.emptyList();

    /* renamed from: j  reason: collision with root package name */
    private static final Pattern f102985j = Pattern.compile("\\s+");
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public f f102986d;

    /* renamed from: e  reason: collision with root package name */
    private WeakReference<List<Element>> f102987e;

    /* renamed from: f  reason: collision with root package name */
    List<k> f102988f;

    /* renamed from: g  reason: collision with root package name */
    private b f102989g;

    /* renamed from: h  reason: collision with root package name */
    private String f102990h;

    private static final class NodeList extends ChangeNotifyingArrayList<k> {
        private final Element owner;

        NodeList(Element element, int i10) {
            super(i10);
            this.owner = element;
        }

        public void onContentsChanged() {
            this.owner.I();
        }
    }

    class a implements e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ StringBuilder f102991a;

        a(StringBuilder sb2) {
            this.f102991a = sb2;
        }

        public void a(k kVar, int i10) {
            if ((kVar instanceof Element) && ((Element) kVar).A1() && (kVar.G() instanceof n) && !n.r0(this.f102991a)) {
                this.f102991a.append(' ');
            }
        }

        public void b(k kVar, int i10) {
            if (kVar instanceof n) {
                Element.t0(this.f102991a, (n) kVar);
            } else if (kVar instanceof Element) {
                Element element = (Element) kVar;
                if (this.f102991a.length() <= 0) {
                    return;
                }
                if ((element.A1() || element.f102986d.c().equals("br")) && !n.r0(this.f102991a)) {
                    this.f102991a.append(' ');
                }
            }
        }
    }

    class b implements e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ StringBuilder f102993a;

        b(StringBuilder sb2) {
            this.f102993a = sb2;
        }

        public void a(k kVar, int i10) {
        }

        public void b(k kVar, int i10) {
            if (kVar instanceof n) {
                this.f102993a.append(((n) kVar).p0());
            }
        }
    }

    public Element(String str) {
        this(f.q(str), "", new b());
    }

    public Element(f fVar, String str) {
        this(fVar, str, (b) null);
    }

    public Element(f fVar, String str, b bVar) {
        c.j(fVar);
        c.j(str);
        this.f102988f = f102984i;
        this.f102990h = str;
        this.f102989g = bVar;
        this.f102986d = fVar;
    }

    private List<Element> D0() {
        List<Element> list;
        WeakReference<List<Element>> weakReference = this.f102987e;
        if (weakReference != null && (list = weakReference.get()) != null) {
            return list;
        }
        int size = this.f102988f.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i10 = 0; i10 < size; i10++) {
            k kVar = this.f102988f.get(i10);
            if (kVar instanceof Element) {
                arrayList.add((Element) kVar);
            }
        }
        this.f102987e = new WeakReference<>(arrayList);
        return arrayList;
    }

    private Elements E1(boolean z10) {
        Elements elements = new Elements();
        if (this.f103036a == null) {
            return elements;
        }
        elements.add(this);
        return z10 ? elements.nextAll() : elements.prevAll();
    }

    private void H1(StringBuilder sb2) {
        for (k next : this.f102988f) {
            if (next instanceof n) {
                t0(sb2, (n) next);
            } else if (next instanceof Element) {
                w0((Element) next, sb2);
            }
        }
    }

    static boolean P1(k kVar) {
        if (kVar instanceof Element) {
            Element element = (Element) kVar;
            int i10 = 0;
            while (!element.f102986d.n()) {
                element = element.O();
                i10++;
                if (i10 < 6) {
                    if (element == null) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    private static void m0(Element element, Elements elements) {
        Element I1 = element.O();
        if (I1 != null && !I1.Z1().equals("#root")) {
            elements.add(I1);
            m0(I1, elements);
        }
    }

    /* access modifiers changed from: private */
    public static void t0(StringBuilder sb2, n nVar) {
        String p02 = nVar.p0();
        if (P1(nVar.f103036a) || (nVar instanceof d)) {
            sb2.append(p02);
        } else {
            org.jsoup.internal.c.a(sb2, p02, n.r0(sb2));
        }
    }

    private static <E extends Element> int u1(Element element, List<E> list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (list.get(i10) == element) {
                return i10;
            }
        }
        return 0;
    }

    private static void w0(Element element, StringBuilder sb2) {
        if (element.f102986d.c().equals("br") && !n.r0(sb2)) {
            sb2.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        }
    }

    /* renamed from: A0 */
    public Element l(String str) {
        return (Element) super.l(str);
    }

    public boolean A1() {
        return this.f102986d.d();
    }

    /* access modifiers changed from: protected */
    public boolean B() {
        return this.f102989g != null;
    }

    /* renamed from: B0 */
    public Element n(k kVar) {
        return (Element) super.n(kVar);
    }

    public Element B1() {
        List<Element> D0 = O().D0();
        if (D0.size() > 1) {
            return D0.get(D0.size() - 1);
        }
        return null;
    }

    public Element C0(int i10) {
        return D0().get(i10);
    }

    public Element C1() {
        if (this.f103036a == null) {
            return null;
        }
        List<Element> D0 = O().D0();
        Integer valueOf = Integer.valueOf(u1(this, D0));
        c.j(valueOf);
        if (D0.size() > valueOf.intValue() + 1) {
            return D0.get(valueOf.intValue() + 1);
        }
        return null;
    }

    public Elements D1() {
        return E1(true);
    }

    public <T extends Appendable> T E(T t10) {
        int size = this.f102988f.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f102988f.get(i10).K(t10);
        }
        return t10;
    }

    public Elements E0() {
        return new Elements(D0());
    }

    public String F0() {
        return h("class").trim();
    }

    public String F1() {
        return this.f102986d.m();
    }

    public Set<String> G0() {
        LinkedHashSet linkedHashSet = new LinkedHashSet(Arrays.asList(f102985j.split(F0())));
        linkedHashSet.remove("");
        return linkedHashSet;
    }

    public String G1() {
        StringBuilder b10 = org.jsoup.internal.c.b();
        H1(b10);
        return org.jsoup.internal.c.o(b10).trim();
    }

    public String H() {
        return this.f102986d.c();
    }

    public Element H0(Set<String> set) {
        c.j(set);
        if (set.isEmpty()) {
            j().Z("class");
        } else {
            j().T("class", org.jsoup.internal.c.j(set, MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR));
        }
        return this;
    }

    /* access modifiers changed from: package-private */
    public void I() {
        super.I();
        this.f102987e = null;
    }

    /* renamed from: I0 */
    public Element u() {
        return (Element) super.clone();
    }

    /* renamed from: I1 */
    public final Element O() {
        return (Element) this.f103036a;
    }

    public String J0() {
        StringBuilder sb2;
        String sb3;
        if (t1().length() > 0) {
            sb2 = new StringBuilder();
            sb2.append("#");
            sb3 = t1();
        } else {
            StringBuilder sb4 = new StringBuilder(Z1().replace(':', '|'));
            String j10 = org.jsoup.internal.c.j(G0(), com.alibaba.android.arouter.utils.b.f17338h);
            if (j10.length() > 0) {
                sb4.append('.');
                sb4.append(j10);
            }
            if (O() == null || (O() instanceof Document)) {
                return sb4.toString();
            }
            sb4.insert(0, " > ");
            if (O().T1(sb4.toString()).size() > 1) {
                sb4.append(String.format(":nth-child(%d)", new Object[]{Integer.valueOf(O0() + 1)}));
            }
            sb2 = new StringBuilder();
            sb2.append(O().J0());
            sb3 = sb4.toString();
        }
        sb2.append(sb3);
        return sb2.toString();
    }

    public Elements J1() {
        Elements elements = new Elements();
        m0(this, elements);
        return elements;
    }

    public String K0() {
        String p02;
        StringBuilder b10 = org.jsoup.internal.c.b();
        for (k next : this.f102988f) {
            if (next instanceof f) {
                p02 = ((f) next).o0();
            } else if (next instanceof e) {
                p02 = ((e) next).o0();
            } else if (next instanceof Element) {
                p02 = ((Element) next).K0();
            } else if (next instanceof d) {
                p02 = ((d) next).p0();
            }
            b10.append(p02);
        }
        return org.jsoup.internal.c.o(b10);
    }

    public Element K1(String str) {
        c.j(str);
        b(0, (k[]) l.b(this).j(str, this, k()).toArray(new k[0]));
        return this;
    }

    /* access modifiers changed from: package-private */
    public void L(Appendable appendable, int i10, Document.OutputSettings outputSettings) throws IOException {
        if (outputSettings.p() && ((this.f102986d.b() || ((O() != null && O().Y1().b()) || outputSettings.l())) && (!(appendable instanceof StringBuilder) || ((StringBuilder) appendable).length() > 0))) {
            F(appendable, i10, outputSettings);
        }
        appendable.append(y.f92898e).append(Z1());
        b bVar = this.f102989g;
        if (bVar != null) {
            bVar.K(appendable, outputSettings);
        }
        if (!this.f102988f.isEmpty() || !this.f102986d.l() || (outputSettings.q() == Document.OutputSettings.Syntax.html && this.f102986d.f())) {
            appendable.append(y.f92899f);
        } else {
            appendable.append(" />");
        }
    }

    public List<f> L0() {
        ArrayList arrayList = new ArrayList();
        for (k next : this.f102988f) {
            if (next instanceof f) {
                arrayList.add((f) next);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* access modifiers changed from: package-private */
    public void M(Appendable appendable, int i10, Document.OutputSettings outputSettings) throws IOException {
        if (!this.f102988f.isEmpty() || !this.f102986d.l()) {
            if (outputSettings.p() && !this.f102988f.isEmpty() && (this.f102986d.b() || (outputSettings.l() && (this.f102988f.size() > 1 || (this.f102988f.size() == 1 && !(this.f102988f.get(0) instanceof n)))))) {
                F(appendable, i10, outputSettings);
            }
            appendable.append("</").append(Z1()).append(y.f92899f);
        }
    }

    public Map<String, String> M0() {
        return j().v();
    }

    public Element M1(k kVar) {
        c.j(kVar);
        b(0, kVar);
        return this;
    }

    /* access modifiers changed from: protected */
    /* renamed from: N0 */
    public Element v(k kVar) {
        Element element = (Element) super.v(kVar);
        b bVar = this.f102989g;
        element.f102989g = bVar != null ? bVar.clone() : null;
        element.f102990h = this.f102990h;
        NodeList nodeList = new NodeList(element, this.f102988f.size());
        element.f102988f = nodeList;
        nodeList.addAll(this.f102988f);
        return element;
    }

    public Element N1(String str) {
        Element element = new Element(f.r(str, l.b(this).p()), k());
        M1(element);
        return element;
    }

    public int O0() {
        if (O() == null) {
            return 0;
        }
        return u1(this, O().D0());
    }

    public Element O1(String str) {
        c.j(str);
        M1(new n(str));
        return this;
    }

    public Element P0() {
        this.f102988f.clear();
        return this;
    }

    public Element Q0() {
        List<Element> D0 = O().D0();
        if (D0.size() > 1) {
            return D0.get(0);
        }
        return null;
    }

    public Element Q1() {
        if (this.f103036a == null) {
            return null;
        }
        List<Element> D0 = O().D0();
        Integer valueOf = Integer.valueOf(u1(this, D0));
        c.j(valueOf);
        if (valueOf.intValue() > 0) {
            return D0.get(valueOf.intValue() - 1);
        }
        return null;
    }

    public Elements R0() {
        return org.jsoup.select.a.a(new c.a(), this);
    }

    public Elements R1() {
        return E1(false);
    }

    public Element S0(String str) {
        org.jsoup.helper.c.h(str);
        Elements a10 = org.jsoup.select.a.a(new c.p(str), this);
        if (a10.size() > 0) {
            return (Element) a10.get(0);
        }
        return null;
    }

    public Element S1(String str) {
        org.jsoup.helper.c.j(str);
        Set<String> G0 = G0();
        G0.remove(str);
        H0(G0);
        return this;
    }

    public Elements T0(String str) {
        org.jsoup.helper.c.h(str);
        return org.jsoup.select.a.a(new c.b(str.trim()), this);
    }

    public Elements T1(String str) {
        return Selector.c(str, this);
    }

    public Elements U0(String str) {
        org.jsoup.helper.c.h(str);
        return org.jsoup.select.a.a(new c.d(str.trim()), this);
    }

    public Element U1(String str) {
        return Selector.e(str, this);
    }

    public Elements V0(String str, String str2) {
        return org.jsoup.select.a.a(new c.e(str, str2), this);
    }

    /* renamed from: V1 */
    public Element e0() {
        f fVar = this.f102986d;
        String str = this.f102990h;
        b bVar = this.f102989g;
        return new Element(fVar, str, bVar == null ? null : bVar.clone());
    }

    public Elements W0(String str, String str2) {
        return org.jsoup.select.a.a(new c.f(str, str2), this);
    }

    public Elements W1() {
        if (this.f103036a == null) {
            return new Elements(0);
        }
        List<Element> D0 = O().D0();
        Elements elements = new Elements(D0.size() - 1);
        for (Element next : D0) {
            if (next != this) {
                elements.add(next);
            }
        }
        return elements;
    }

    public Elements X0(String str, String str2) {
        return org.jsoup.select.a.a(new c.g(str, str2), this);
    }

    public Elements Y0(String str, String str2) {
        try {
            return Z0(str, Pattern.compile(str2));
        } catch (PatternSyntaxException e10) {
            throw new IllegalArgumentException("Pattern syntax error: " + str2, e10);
        }
    }

    public f Y1() {
        return this.f102986d;
    }

    public Elements Z0(String str, Pattern pattern) {
        return org.jsoup.select.a.a(new c.h(str, pattern), this);
    }

    public String Z1() {
        return this.f102986d.c();
    }

    public Elements a1(String str, String str2) {
        return org.jsoup.select.a.a(new c.i(str, str2), this);
    }

    public Element a2(String str) {
        org.jsoup.helper.c.i(str, "Tag name must not be empty.");
        this.f102986d = f.r(str, l.b(this).p());
        return this;
    }

    public Elements b1(String str, String str2) {
        return org.jsoup.select.a.a(new c.j(str, str2), this);
    }

    public String b2() {
        StringBuilder b10 = org.jsoup.internal.c.b();
        d.d(new a(b10), this);
        return org.jsoup.internal.c.o(b10).trim();
    }

    public Elements c1(String str) {
        org.jsoup.helper.c.h(str);
        return org.jsoup.select.a.a(new c.k(str), this);
    }

    public Element c2(String str) {
        org.jsoup.helper.c.j(str);
        P0();
        r0(new n(str));
        return this;
    }

    public Elements d1(int i10) {
        return org.jsoup.select.a.a(new c.q(i10), this);
    }

    public List<n> d2() {
        ArrayList arrayList = new ArrayList();
        for (k next : this.f102988f) {
            if (next instanceof n) {
                arrayList.add((n) next);
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public Elements e1(int i10) {
        return org.jsoup.select.a.a(new c.s(i10), this);
    }

    public Element e2(String str) {
        org.jsoup.helper.c.j(str);
        Set<String> G0 = G0();
        if (G0.contains(str)) {
            G0.remove(str);
        } else {
            G0.add(str);
        }
        H0(G0);
        return this;
    }

    public Elements f1(int i10) {
        return org.jsoup.select.a.a(new c.t(i10), this);
    }

    public String f2() {
        return Z1().equals("textarea") ? b2() : h("value");
    }

    public Element g2(String str) {
        if (Z1().equals("textarea")) {
            c2(str);
        } else {
            i("value", str);
        }
        return this;
    }

    public Elements h1(String str) {
        org.jsoup.helper.c.h(str);
        return org.jsoup.select.a.a(new c.j0(org.jsoup.internal.b.b(str)), this);
    }

    public String h2() {
        StringBuilder b10 = org.jsoup.internal.c.b();
        d.d(new b(b10), this);
        return org.jsoup.internal.c.o(b10);
    }

    public Elements i1(String str) {
        return org.jsoup.select.a.a(new c.m(str), this);
    }

    /* renamed from: i2 */
    public Element j0(String str) {
        return (Element) super.j0(str);
    }

    public b j() {
        if (!B()) {
            this.f102989g = new b();
        }
        return this.f102989g;
    }

    public Elements j1(String str) {
        return org.jsoup.select.a.a(new c.n(str), this);
    }

    public String k() {
        return this.f102990h;
    }

    public Elements k1(String str) {
        try {
            return m1(Pattern.compile(str));
        } catch (PatternSyntaxException e10) {
            throw new IllegalArgumentException("Pattern syntax error: " + str, e10);
        }
    }

    public Elements m1(Pattern pattern) {
        return org.jsoup.select.a.a(new c.i0(pattern), this);
    }

    public Element n0(String str) {
        org.jsoup.helper.c.j(str);
        Set<String> G0 = G0();
        G0.add(str);
        H0(G0);
        return this;
    }

    public Elements n1(String str) {
        try {
            return o1(Pattern.compile(str));
        } catch (PatternSyntaxException e10) {
            throw new IllegalArgumentException("Pattern syntax error: " + str, e10);
        }
    }

    /* renamed from: o0 */
    public Element f(String str) {
        return (Element) super.f(str);
    }

    public Elements o1(Pattern pattern) {
        return org.jsoup.select.a.a(new c.h0(pattern), this);
    }

    public int p() {
        return this.f102988f.size();
    }

    /* renamed from: p0 */
    public Element g(k kVar) {
        return (Element) super.g(kVar);
    }

    public boolean p1(String str) {
        String E = j().E("class");
        int length = E.length();
        int length2 = str.length();
        if (length != 0 && length >= length2) {
            if (length == length2) {
                return str.equalsIgnoreCase(E);
            }
            boolean z10 = false;
            int i10 = 0;
            for (int i11 = 0; i11 < length; i11++) {
                if (Character.isWhitespace(E.charAt(i11))) {
                    if (!z10) {
                        continue;
                    } else if (i11 - i10 == length2 && E.regionMatches(true, i10, str, 0, length2)) {
                        return true;
                    } else {
                        z10 = false;
                    }
                } else if (!z10) {
                    i10 = i11;
                    z10 = true;
                }
            }
            if (z10 && length - i10 == length2) {
                return E.regionMatches(true, i10, str, 0, length2);
            }
        }
        return false;
    }

    public Element q0(String str) {
        org.jsoup.helper.c.j(str);
        d((k[]) l.b(this).j(str, this, k()).toArray(new k[0]));
        return this;
    }

    public boolean q1() {
        for (k next : this.f102988f) {
            if (next instanceof n) {
                if (!((n) next).q0()) {
                    return true;
                }
            } else if ((next instanceof Element) && ((Element) next).q1()) {
                return true;
            }
        }
        return false;
    }

    public Element r0(k kVar) {
        org.jsoup.helper.c.j(kVar);
        V(kVar);
        x();
        this.f102988f.add(kVar);
        kVar.c0(this.f102988f.size() - 1);
        return this;
    }

    public String r1() {
        StringBuilder b10 = org.jsoup.internal.c.b();
        E(b10);
        String o10 = org.jsoup.internal.c.o(b10);
        return l.a(this).p() ? o10.trim() : o10;
    }

    public Element s0(String str) {
        Element element = new Element(f.r(str, l.b(this).p()), k());
        r0(element);
        return element;
    }

    public Element s1(String str) {
        P0();
        q0(str);
        return this;
    }

    public String t1() {
        return j().E("id");
    }

    public Element u0(String str) {
        org.jsoup.helper.c.j(str);
        r0(new n(str));
        return this;
    }

    public Element v0(Element element) {
        org.jsoup.helper.c.j(element);
        element.r0(this);
        return this;
    }

    /* access modifiers changed from: protected */
    public void w(String str) {
        this.f102990h = str;
    }

    public Element w1(int i10, Collection<? extends k> collection) {
        org.jsoup.helper.c.k(collection, "Children collection to be inserted must not be null.");
        int p10 = p();
        if (i10 < 0) {
            i10 += p10 + 1;
        }
        org.jsoup.helper.c.e(i10 >= 0 && i10 <= p10, "Insert position out of bounds.");
        b(i10, (k[]) new ArrayList(collection).toArray(new k[0]));
        return this;
    }

    /* access modifiers changed from: protected */
    public List<k> x() {
        if (this.f102988f == f102984i) {
            this.f102988f = new NodeList(this, 4);
        }
        return this.f102988f;
    }

    public Element x1(int i10, k... kVarArr) {
        org.jsoup.helper.c.k(kVarArr, "Children collection to be inserted must not be null.");
        int p10 = p();
        if (i10 < 0) {
            i10 += p10 + 1;
        }
        org.jsoup.helper.c.e(i10 >= 0 && i10 <= p10, "Insert position out of bounds.");
        b(i10, kVarArr);
        return this;
    }

    /* renamed from: y0 */
    public Element i(String str, String str2) {
        super.i(str, str2);
        return this;
    }

    public boolean y1(String str) {
        return z1(org.jsoup.select.f.t(str));
    }

    public Element z0(String str, boolean z10) {
        j().V(str, z10);
        return this;
    }

    public boolean z1(org.jsoup.select.c cVar) {
        return cVar.a((Element) Y(), this);
    }
}
