package org.jsoup.nodes;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.jsoup.SerializationException;
import org.jsoup.helper.c;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;
import org.jsoup.select.NodeFilter;
import org.jsoup.select.d;
import org.jsoup.select.e;

public abstract class k implements Cloneable {

    /* renamed from: c  reason: collision with root package name */
    static final String f103035c = "";

    /* renamed from: a  reason: collision with root package name */
    k f103036a;

    /* renamed from: b  reason: collision with root package name */
    int f103037b;

    class a implements e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ String f103038a;

        a(String str) {
            this.f103038a = str;
        }

        public void a(k kVar, int i10) {
        }

        public void b(k kVar, int i10) {
            kVar.w(this.f103038a);
        }
    }

    private static class b implements e {

        /* renamed from: a  reason: collision with root package name */
        private Appendable f103040a;

        /* renamed from: b  reason: collision with root package name */
        private Document.OutputSettings f103041b;

        b(Appendable appendable, Document.OutputSettings outputSettings) {
            this.f103040a = appendable;
            this.f103041b = outputSettings;
            outputSettings.n();
        }

        public void a(k kVar, int i10) {
            if (!kVar.H().equals("#text")) {
                try {
                    kVar.M(this.f103040a, i10, this.f103041b);
                } catch (IOException e10) {
                    throw new SerializationException((Throwable) e10);
                }
            }
        }

        public void b(k kVar, int i10) {
            try {
                kVar.L(this.f103040a, i10, this.f103041b);
            } catch (IOException e10) {
                throw new SerializationException((Throwable) e10);
            }
        }
    }

    protected k() {
    }

    private void R(int i10) {
        List<k> x10 = x();
        while (i10 < x10.size()) {
            x10.get(i10).c0(i10);
            i10++;
        }
    }

    private void e(int i10, String str) {
        c.j(str);
        c.j(this.f103036a);
        this.f103036a.b(i10, (k[]) l.b(this).j(str, O() instanceof Element ? (Element) O() : null, k()).toArray(new k[0]));
    }

    private Element z(Element element) {
        Elements E0 = element.E0();
        return E0.size() > 0 ? z((Element) E0.get(0)) : element;
    }

    public boolean A(String str) {
        c.j(str);
        if (str.startsWith("abs:")) {
            String substring = str.substring(4);
            if (j().H(substring) && !a(substring).equals("")) {
                return true;
            }
        }
        return j().H(str);
    }

    /* access modifiers changed from: protected */
    public abstract boolean B();

    public boolean C() {
        return this.f103036a != null;
    }

    public boolean D(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return J().equals(((k) obj).J());
    }

    public <T extends Appendable> T E(T t10) {
        K(t10);
        return t10;
    }

    /* access modifiers changed from: protected */
    public void F(Appendable appendable, int i10, Document.OutputSettings outputSettings) throws IOException {
        appendable.append(10).append(org.jsoup.internal.c.n(i10 * outputSettings.i()));
    }

    public k G() {
        k kVar = this.f103036a;
        if (kVar == null) {
            return null;
        }
        List<k> x10 = kVar.x();
        int i10 = this.f103037b + 1;
        if (x10.size() > i10) {
            return x10.get(i10);
        }
        return null;
    }

    public abstract String H();

    /* access modifiers changed from: package-private */
    public void I() {
    }

    public String J() {
        StringBuilder b10 = org.jsoup.internal.c.b();
        K(b10);
        return org.jsoup.internal.c.o(b10);
    }

    /* access modifiers changed from: protected */
    public void K(Appendable appendable) {
        d.d(new b(appendable, l.a(this)), this);
    }

    /* access modifiers changed from: package-private */
    public abstract void L(Appendable appendable, int i10, Document.OutputSettings outputSettings) throws IOException;

    /* access modifiers changed from: package-private */
    public abstract void M(Appendable appendable, int i10, Document.OutputSettings outputSettings) throws IOException;

    public Document N() {
        k Y = Y();
        if (Y instanceof Document) {
            return (Document) Y;
        }
        return null;
    }

    public k O() {
        return this.f103036a;
    }

    public final k P() {
        return this.f103036a;
    }

    public k Q() {
        k kVar = this.f103036a;
        if (kVar != null && this.f103037b > 0) {
            return kVar.x().get(this.f103037b - 1);
        }
        return null;
    }

    public void S() {
        c.j(this.f103036a);
        this.f103036a.U(this);
    }

    public k T(String str) {
        c.j(str);
        j().a0(str);
        return this;
    }

    /* access modifiers changed from: protected */
    public void U(k kVar) {
        c.d(kVar.f103036a == this);
        int i10 = kVar.f103037b;
        x().remove(i10);
        R(i10);
        kVar.f103036a = null;
    }

    /* access modifiers changed from: protected */
    public void V(k kVar) {
        kVar.a0(this);
    }

    /* access modifiers changed from: protected */
    public void W(k kVar, k kVar2) {
        c.d(kVar.f103036a == this);
        c.j(kVar2);
        k kVar3 = kVar2.f103036a;
        if (kVar3 != null) {
            kVar3.U(kVar2);
        }
        int i10 = kVar.f103037b;
        x().set(i10, kVar2);
        kVar2.f103036a = this;
        kVar2.c0(i10);
        kVar.f103036a = null;
    }

    public void X(k kVar) {
        c.j(kVar);
        c.j(this.f103036a);
        this.f103036a.W(this, kVar);
    }

    public k Y() {
        k kVar = this;
        while (true) {
            k kVar2 = kVar.f103036a;
            if (kVar2 == null) {
                return kVar;
            }
            kVar = kVar2;
        }
    }

    public void Z(String str) {
        c.j(str);
        h0(new a(str));
    }

    public String a(String str) {
        c.h(str);
        return !A(str) ? "" : org.jsoup.internal.c.p(k(), h(str));
    }

    /* access modifiers changed from: protected */
    public void a0(k kVar) {
        c.j(kVar);
        k kVar2 = this.f103036a;
        if (kVar2 != null) {
            kVar2.U(this);
        }
        this.f103036a = kVar;
    }

    /* access modifiers changed from: protected */
    public void b(int i10, k... kVarArr) {
        c.f(kVarArr);
        List<k> x10 = x();
        for (k V : kVarArr) {
            V(V);
        }
        x10.addAll(i10, Arrays.asList(kVarArr));
        R(i10);
    }

    /* access modifiers changed from: protected */
    public void c0(int i10) {
        this.f103037b = i10;
    }

    /* access modifiers changed from: protected */
    public void d(k... kVarArr) {
        List<k> x10 = x();
        for (k kVar : kVarArr) {
            V(kVar);
            x10.add(kVar);
            kVar.c0(x10.size() - 1);
        }
    }

    public k e0() {
        return v((k) null);
    }

    public boolean equals(Object obj) {
        return this == obj;
    }

    public k f(String str) {
        e(this.f103037b + 1, str);
        return this;
    }

    public int f0() {
        return this.f103037b;
    }

    public k g(k kVar) {
        c.j(kVar);
        c.j(this.f103036a);
        this.f103036a.b(this.f103037b + 1, kVar);
        return this;
    }

    public List<k> g0() {
        k kVar = this.f103036a;
        if (kVar == null) {
            return Collections.emptyList();
        }
        List<k> x10 = kVar.x();
        ArrayList arrayList = new ArrayList(x10.size() - 1);
        for (k next : x10) {
            if (next != this) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public String h(String str) {
        c.j(str);
        if (!B()) {
            return "";
        }
        String E = j().E(str);
        return E.length() > 0 ? E : str.startsWith("abs:") ? a(str.substring(4)) : "";
    }

    public k h0(e eVar) {
        c.j(eVar);
        d.d(eVar, this);
        return this;
    }

    public k i(String str, String str2) {
        j().X(l.b(this).p().a(str), str2);
        return this;
    }

    public k i0() {
        c.j(this.f103036a);
        List<k> x10 = x();
        k kVar = x10.size() > 0 ? x10.get(0) : null;
        this.f103036a.b(this.f103037b, r());
        S();
        return kVar;
    }

    public abstract b j();

    public k j0(String str) {
        c.h(str);
        List<k> j10 = l.b(this).j(str, O() instanceof Element ? (Element) O() : null, k());
        k kVar = j10.get(0);
        if (!(kVar instanceof Element)) {
            return null;
        }
        Element element = (Element) kVar;
        Element z10 = z(element);
        this.f103036a.W(this, element);
        z10.d(this);
        if (j10.size() > 0) {
            for (int i10 = 0; i10 < j10.size(); i10++) {
                k kVar2 = j10.get(i10);
                kVar2.f103036a.U(kVar2);
                element.r0(kVar2);
            }
        }
        return this;
    }

    public abstract String k();

    public k l(String str) {
        e(this.f103037b, str);
        return this;
    }

    public k n(k kVar) {
        c.j(kVar);
        c.j(this.f103036a);
        this.f103036a.b(this.f103037b, kVar);
        return this;
    }

    public k o(int i10) {
        return x().get(i10);
    }

    public abstract int p();

    public List<k> q() {
        return Collections.unmodifiableList(x());
    }

    /* access modifiers changed from: protected */
    public k[] r() {
        return (k[]) x().toArray(new k[0]);
    }

    public List<k> s() {
        List<k> x10 = x();
        ArrayList arrayList = new ArrayList(x10.size());
        for (k u10 : x10) {
            arrayList.add(u10.clone());
        }
        return arrayList;
    }

    public k t() {
        Iterator<a> it2 = j().iterator();
        while (it2.hasNext()) {
            it2.next();
            it2.remove();
        }
        return this;
    }

    public String toString() {
        return J();
    }

    /* renamed from: u */
    public k clone() {
        k v10 = v((k) null);
        LinkedList linkedList = new LinkedList();
        linkedList.add(v10);
        while (!linkedList.isEmpty()) {
            k kVar = (k) linkedList.remove();
            int p10 = kVar.p();
            for (int i10 = 0; i10 < p10; i10++) {
                List<k> x10 = kVar.x();
                k v11 = x10.get(i10).v(kVar);
                x10.set(i10, v11);
                linkedList.add(v11);
            }
        }
        return v10;
    }

    /* access modifiers changed from: protected */
    public k v(k kVar) {
        try {
            k kVar2 = (k) super.clone();
            kVar2.f103036a = kVar;
            kVar2.f103037b = kVar == null ? 0 : this.f103037b;
            return kVar2;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* access modifiers changed from: protected */
    public abstract void w(String str);

    /* access modifiers changed from: protected */
    public abstract List<k> x();

    public k y(NodeFilter nodeFilter) {
        c.j(nodeFilter);
        d.a(nodeFilter, this);
        return this;
    }
}
