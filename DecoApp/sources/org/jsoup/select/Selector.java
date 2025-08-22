package org.jsoup.select;

import java.util.ArrayList;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import org.jsoup.helper.c;
import org.jsoup.nodes.Element;

public class Selector {

    public static class SelectorParseException extends IllegalStateException {
        public SelectorParseException(String str, Object... objArr) {
            super(String.format(str, objArr));
        }
    }

    private Selector() {
    }

    static Elements a(Collection<Element> collection, Collection<Element> collection2) {
        boolean z10;
        Elements elements = new Elements();
        for (Element next : collection) {
            Iterator<Element> it2 = collection2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    if (next.equals(it2.next())) {
                        z10 = true;
                        break;
                    }
                } else {
                    z10 = false;
                    break;
                }
            }
            if (!z10) {
                elements.add(next);
            }
        }
        return elements;
    }

    public static Elements b(String str, Iterable<Element> iterable) {
        c.h(str);
        c.j(iterable);
        c t10 = f.t(str);
        ArrayList arrayList = new ArrayList();
        IdentityHashMap identityHashMap = new IdentityHashMap();
        for (Element d10 : iterable) {
            Iterator it2 = d(t10, d10).iterator();
            while (it2.hasNext()) {
                Element element = (Element) it2.next();
                if (!identityHashMap.containsKey(element)) {
                    arrayList.add(element);
                    identityHashMap.put(element, Boolean.TRUE);
                }
            }
        }
        return new Elements((List<Element>) arrayList);
    }

    public static Elements c(String str, Element element) {
        c.h(str);
        return d(f.t(str), element);
    }

    public static Elements d(c cVar, Element element) {
        c.j(cVar);
        c.j(element);
        return a.a(cVar, element);
    }

    public static Element e(String str, Element element) {
        c.h(str);
        return a.b(f.t(str), element);
    }
}
