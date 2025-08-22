package org.jsoup.select;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import org.jsoup.internal.c;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.i;

public class Elements extends ArrayList<Element> {
    public Elements() {
    }

    public Elements(int i10) {
        super(i10);
    }

    public Elements(Collection<Element> collection) {
        super(collection);
    }

    public Elements(List<Element> list) {
        super(list);
    }

    public Elements(Element... elementArr) {
        super(Arrays.asList(elementArr));
    }

    private Elements siblings(String str, boolean z10, boolean z11) {
        Elements elements = new Elements();
        c t10 = str != null ? f.t(str) : null;
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            Element element = (Element) it2.next();
            do {
                element = z10 ? element.C1() : element.Q1();
                if (element == null) {
                    break;
                } else if (t10 == null || element.z1(t10)) {
                    elements.add(element);
                    continue;
                }
            } while (z11);
        }
        return elements;
    }

    public Elements addClass(String str) {
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            ((Element) it2.next()).n0(str);
        }
        return this;
    }

    public Elements after(String str) {
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            ((Element) it2.next()).f(str);
        }
        return this;
    }

    public Elements append(String str) {
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            ((Element) it2.next()).q0(str);
        }
        return this;
    }

    public String attr(String str) {
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            Element element = (Element) it2.next();
            if (element.A(str)) {
                return element.h(str);
            }
        }
        return "";
    }

    public Elements attr(String str, String str2) {
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            ((Element) it2.next()).i(str, str2);
        }
        return this;
    }

    public Elements before(String str) {
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            ((Element) it2.next()).l(str);
        }
        return this;
    }

    public Elements clone() {
        Elements elements = new Elements(size());
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            elements.add(((Element) it2.next()).u());
        }
        return elements;
    }

    public List<String> eachAttr(String str) {
        ArrayList arrayList = new ArrayList(size());
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            Element element = (Element) it2.next();
            if (element.A(str)) {
                arrayList.add(element.h(str));
            }
        }
        return arrayList;
    }

    public List<String> eachText() {
        ArrayList arrayList = new ArrayList(size());
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            Element element = (Element) it2.next();
            if (element.q1()) {
                arrayList.add(element.b2());
            }
        }
        return arrayList;
    }

    public Elements empty() {
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            ((Element) it2.next()).P0();
        }
        return this;
    }

    public Elements eq(int i10) {
        if (size() <= i10) {
            return new Elements();
        }
        return new Elements((Element) get(i10));
    }

    public Elements filter(NodeFilter nodeFilter) {
        d.b(nodeFilter, this);
        return this;
    }

    public Element first() {
        if (isEmpty()) {
            return null;
        }
        return (Element) get(0);
    }

    public List<i> forms() {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            Element element = (Element) it2.next();
            if (element instanceof i) {
                arrayList.add((i) element);
            }
        }
        return arrayList;
    }

    public boolean hasAttr(String str) {
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            if (((Element) it2.next()).A(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean hasClass(String str) {
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            if (((Element) it2.next()).p1(str)) {
                return true;
            }
        }
        return false;
    }

    public boolean hasText() {
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            if (((Element) it2.next()).q1()) {
                return true;
            }
        }
        return false;
    }

    public String html() {
        StringBuilder b10 = c.b();
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            Element element = (Element) it2.next();
            if (b10.length() != 0) {
                b10.append("\n");
            }
            b10.append(element.r1());
        }
        return c.o(b10);
    }

    public Elements html(String str) {
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            ((Element) it2.next()).s1(str);
        }
        return this;
    }

    public boolean is(String str) {
        c t10 = f.t(str);
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            if (((Element) it2.next()).z1(t10)) {
                return true;
            }
        }
        return false;
    }

    public Element last() {
        if (isEmpty()) {
            return null;
        }
        return (Element) get(size() - 1);
    }

    public Elements next() {
        return siblings((String) null, true, false);
    }

    public Elements next(String str) {
        return siblings(str, true, false);
    }

    public Elements nextAll() {
        return siblings((String) null, true, true);
    }

    public Elements nextAll(String str) {
        return siblings(str, true, true);
    }

    public Elements not(String str) {
        return Selector.a(this, Selector.b(str, this));
    }

    public String outerHtml() {
        StringBuilder b10 = c.b();
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            Element element = (Element) it2.next();
            if (b10.length() != 0) {
                b10.append("\n");
            }
            b10.append(element.J());
        }
        return c.o(b10);
    }

    public Elements parents() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            linkedHashSet.addAll(((Element) it2.next()).J1());
        }
        return new Elements((Collection<Element>) linkedHashSet);
    }

    public Elements prepend(String str) {
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            ((Element) it2.next()).K1(str);
        }
        return this;
    }

    public Elements prev() {
        return siblings((String) null, false, false);
    }

    public Elements prev(String str) {
        return siblings(str, false, false);
    }

    public Elements prevAll() {
        return siblings((String) null, false, true);
    }

    public Elements prevAll(String str) {
        return siblings(str, false, true);
    }

    public Elements remove() {
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            ((Element) it2.next()).S();
        }
        return this;
    }

    public Elements removeAttr(String str) {
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            ((Element) it2.next()).T(str);
        }
        return this;
    }

    public Elements removeClass(String str) {
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            ((Element) it2.next()).S1(str);
        }
        return this;
    }

    public Elements select(String str) {
        return Selector.b(str, this);
    }

    public Elements tagName(String str) {
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            ((Element) it2.next()).a2(str);
        }
        return this;
    }

    public String text() {
        StringBuilder b10 = c.b();
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            Element element = (Element) it2.next();
            if (b10.length() != 0) {
                b10.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
            }
            b10.append(element.b2());
        }
        return c.o(b10);
    }

    public String toString() {
        return outerHtml();
    }

    public Elements toggleClass(String str) {
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            ((Element) it2.next()).e2(str);
        }
        return this;
    }

    public Elements traverse(e eVar) {
        d.e(eVar, this);
        return this;
    }

    public Elements unwrap() {
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            ((Element) it2.next()).i0();
        }
        return this;
    }

    public String val() {
        return size() > 0 ? first().f2() : "";
    }

    public Elements val(String str) {
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            ((Element) it2.next()).g2(str);
        }
        return this;
    }

    public Elements wrap(String str) {
        org.jsoup.helper.c.h(str);
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            ((Element) it2.next()).j0(str);
        }
        return this;
    }
}
