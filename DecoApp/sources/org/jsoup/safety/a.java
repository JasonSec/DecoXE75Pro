package org.jsoup.safety;

import java.util.Iterator;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.f;
import org.jsoup.nodes.k;
import org.jsoup.nodes.n;
import org.jsoup.parser.ParseErrorList;
import org.jsoup.select.d;
import org.jsoup.select.e;

public class a {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public b f103183a;

    private final class b implements e {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public int f103184a;

        /* renamed from: b  reason: collision with root package name */
        private final Element f103185b;

        /* renamed from: c  reason: collision with root package name */
        private Element f103186c;

        private b(Element element, Element element2) {
            this.f103184a = 0;
            this.f103185b = element;
            this.f103186c = element2;
        }

        public void a(k kVar, int i10) {
            if ((kVar instanceof Element) && a.this.f103183a.i(kVar.H())) {
                this.f103186c = this.f103186c.O();
            }
        }

        public void b(k kVar, int i10) {
            k fVar;
            if (kVar instanceof Element) {
                Element element = (Element) kVar;
                if (a.this.f103183a.i(element.Z1())) {
                    c b10 = a.this.e(element);
                    Element element2 = b10.f103188a;
                    this.f103186c.r0(element2);
                    this.f103184a += b10.f103189b;
                    this.f103186c = element2;
                    return;
                } else if (kVar == this.f103185b) {
                    return;
                }
            } else {
                if (kVar instanceof n) {
                    fVar = new n(((n) kVar).p0());
                } else if ((kVar instanceof f) && a.this.f103183a.i(kVar.O().H())) {
                    fVar = new f(((f) kVar).o0());
                }
                this.f103186c.r0(fVar);
                return;
            }
            this.f103184a++;
        }
    }

    private static class c {

        /* renamed from: a  reason: collision with root package name */
        Element f103188a;

        /* renamed from: b  reason: collision with root package name */
        int f103189b;

        c(Element element, int i10) {
            this.f103188a = element;
            this.f103189b = i10;
        }
    }

    public a(b bVar) {
        org.jsoup.helper.c.j(bVar);
        this.f103183a = bVar;
    }

    private int d(Element element, Element element2) {
        b bVar = new b(element, element2);
        d.d(bVar, element);
        return bVar.f103184a;
    }

    /* access modifiers changed from: private */
    public c e(Element element) {
        String Z1 = element.Z1();
        org.jsoup.nodes.b bVar = new org.jsoup.nodes.b();
        Element element2 = new Element(org.jsoup.parser.f.q(Z1), element.k(), bVar);
        Iterator<org.jsoup.nodes.a> it2 = element.j().iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            org.jsoup.nodes.a next = it2.next();
            if (this.f103183a.h(Z1, element, next)) {
                bVar.W(next);
            } else {
                i10++;
            }
        }
        bVar.k(this.f103183a.g(Z1));
        return new c(element2, i10);
    }

    public Document c(Document document) {
        org.jsoup.helper.c.j(document);
        Document p22 = Document.p2(document.k());
        if (document.k2() != null) {
            d(document.k2(), p22.k2());
        }
        return p22;
    }

    public boolean f(Document document) {
        org.jsoup.helper.c.j(document);
        return d(document.k2(), Document.p2(document.k()).k2()) == 0 && document.s2().q().size() == 0;
    }

    public boolean g(String str) {
        Document p22 = Document.p2("");
        Document p23 = Document.p2("");
        ParseErrorList tracking = ParseErrorList.tracking(1);
        p23.k2().w1(0, org.jsoup.parser.e.i(str, p23.k2(), "", tracking));
        return d(p23.k2(), p22.k2()) == 0 && tracking.size() == 0;
    }
}
