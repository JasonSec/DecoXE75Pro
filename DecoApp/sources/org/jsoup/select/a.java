package org.jsoup.select;

import org.jsoup.nodes.Element;
import org.jsoup.nodes.k;
import org.jsoup.select.NodeFilter;

public class a {

    /* renamed from: org.jsoup.select.a$a  reason: collision with other inner class name */
    private static class C0708a implements e {

        /* renamed from: a  reason: collision with root package name */
        private final Element f103196a;

        /* renamed from: b  reason: collision with root package name */
        private final Elements f103197b;

        /* renamed from: c  reason: collision with root package name */
        private final c f103198c;

        C0708a(Element element, Elements elements, c cVar) {
            this.f103196a = element;
            this.f103197b = elements;
            this.f103198c = cVar;
        }

        public void a(k kVar, int i10) {
        }

        public void b(k kVar, int i10) {
            if (kVar instanceof Element) {
                Element element = (Element) kVar;
                if (this.f103198c.a(this.f103196a, element)) {
                    this.f103197b.add(element);
                }
            }
        }
    }

    private static class b implements NodeFilter {

        /* renamed from: a  reason: collision with root package name */
        private final Element f103199a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public Element f103200b = null;

        /* renamed from: c  reason: collision with root package name */
        private final c f103201c;

        b(Element element, c cVar) {
            this.f103199a = element;
            this.f103201c = cVar;
        }

        public NodeFilter.FilterResult a(k kVar, int i10) {
            return NodeFilter.FilterResult.CONTINUE;
        }

        public NodeFilter.FilterResult b(k kVar, int i10) {
            if (kVar instanceof Element) {
                Element element = (Element) kVar;
                if (this.f103201c.a(this.f103199a, element)) {
                    this.f103200b = element;
                    return NodeFilter.FilterResult.STOP;
                }
            }
            return NodeFilter.FilterResult.CONTINUE;
        }
    }

    private a() {
    }

    public static Elements a(c cVar, Element element) {
        Elements elements = new Elements();
        d.d(new C0708a(element, elements, cVar), element);
        return elements;
    }

    public static Element b(c cVar, Element element) {
        b bVar = new b(element, cVar);
        d.a(bVar, element);
        return bVar.f103200b;
    }
}
