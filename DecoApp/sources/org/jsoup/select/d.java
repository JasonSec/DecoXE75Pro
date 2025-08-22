package org.jsoup.select;

import java.util.Iterator;
import org.jsoup.helper.c;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.k;
import org.jsoup.select.NodeFilter;

public class d {

    /* renamed from: a  reason: collision with root package name */
    private e f103222a;

    public d(e eVar) {
        this.f103222a = eVar;
    }

    public static NodeFilter.FilterResult a(NodeFilter nodeFilter, k kVar) {
        k kVar2 = kVar;
        int i10 = 0;
        while (kVar2 != null) {
            NodeFilter.FilterResult b10 = nodeFilter.b(kVar2, i10);
            if (b10 == NodeFilter.FilterResult.STOP) {
                return b10;
            }
            if (b10 != NodeFilter.FilterResult.CONTINUE || kVar2.p() <= 0) {
                while (kVar2.G() == null && i10 > 0) {
                    NodeFilter.FilterResult filterResult = NodeFilter.FilterResult.CONTINUE;
                    if ((b10 == filterResult || b10 == NodeFilter.FilterResult.SKIP_CHILDREN) && (b10 = nodeFilter.a(kVar2, i10)) == NodeFilter.FilterResult.STOP) {
                        return b10;
                    }
                    k P = kVar2.P();
                    i10--;
                    if (b10 == NodeFilter.FilterResult.REMOVE) {
                        kVar2.S();
                    }
                    b10 = filterResult;
                    kVar2 = P;
                }
                if ((b10 == NodeFilter.FilterResult.CONTINUE || b10 == NodeFilter.FilterResult.SKIP_CHILDREN) && (b10 = nodeFilter.a(kVar2, i10)) == NodeFilter.FilterResult.STOP) {
                    return b10;
                }
                if (kVar2 == kVar) {
                    return b10;
                }
                k G = kVar2.G();
                if (b10 == NodeFilter.FilterResult.REMOVE) {
                    kVar2.S();
                }
                kVar2 = G;
            } else {
                kVar2 = kVar2.o(0);
                i10++;
            }
        }
        return NodeFilter.FilterResult.CONTINUE;
    }

    /* JADX WARNING: Removed duplicated region for block: B:1:0x000a A[LOOP:0: B:1:0x000a->B:4:0x001c, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void b(org.jsoup.select.NodeFilter r2, org.jsoup.select.Elements r3) {
        /*
            org.jsoup.helper.c.j(r2)
            org.jsoup.helper.c.j(r3)
            java.util.Iterator r3 = r3.iterator()
        L_0x000a:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L_0x001e
            java.lang.Object r0 = r3.next()
            org.jsoup.nodes.Element r0 = (org.jsoup.nodes.Element) r0
            org.jsoup.select.NodeFilter$FilterResult r0 = a(r2, r0)
            org.jsoup.select.NodeFilter$FilterResult r1 = org.jsoup.select.NodeFilter.FilterResult.STOP
            if (r0 != r1) goto L_0x000a
        L_0x001e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.select.d.b(org.jsoup.select.NodeFilter, org.jsoup.select.Elements):void");
    }

    public static void d(e eVar, k kVar) {
        k kVar2 = kVar;
        int i10 = 0;
        while (kVar2 != null) {
            eVar.b(kVar2, i10);
            if (kVar2.p() > 0) {
                kVar2 = kVar2.o(0);
                i10++;
            } else {
                while (kVar2.G() == null && i10 > 0) {
                    eVar.a(kVar2, i10);
                    kVar2 = kVar2.P();
                    i10--;
                }
                eVar.a(kVar2, i10);
                if (kVar2 != kVar) {
                    kVar2 = kVar2.G();
                } else {
                    return;
                }
            }
        }
    }

    public static void e(e eVar, Elements elements) {
        c.j(eVar);
        c.j(elements);
        Iterator it2 = elements.iterator();
        while (it2.hasNext()) {
            d(eVar, (Element) it2.next());
        }
    }

    public void c(k kVar) {
        d(this.f103222a, kVar);
    }
}
