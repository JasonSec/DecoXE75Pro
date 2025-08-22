package org.jsoup.safety;

import androidx.webkit.ProxyConfig;
import com.tplink.libtpnetwork.mesh.repository.bo.device.DeviceTopologyBean;
import io.netty.handler.ssl.ApplicationProtocolNames;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.jsoup.nodes.Element;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private Set<d> f103190a = new HashSet();

    /* renamed from: b  reason: collision with root package name */
    private Map<d, Set<a>> f103191b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    private Map<d, Map<a, C0707b>> f103192c = new HashMap();

    /* renamed from: d  reason: collision with root package name */
    private Map<d, Map<a, Set<c>>> f103193d = new HashMap();

    /* renamed from: e  reason: collision with root package name */
    private boolean f103194e = false;

    static class a extends e {
        a(String str) {
            super(str);
        }

        static a a(String str) {
            return new a(str);
        }
    }

    /* renamed from: org.jsoup.safety.b$b  reason: collision with other inner class name */
    static class C0707b extends e {
        C0707b(String str) {
            super(str);
        }

        static C0707b a(String str) {
            return new C0707b(str);
        }
    }

    static class c extends e {
        c(String str) {
            super(str);
        }

        static c a(String str) {
            return new c(str);
        }
    }

    static class d extends e {
        d(String str) {
            super(str);
        }

        static d a(String str) {
            return new d(str);
        }
    }

    static abstract class e {

        /* renamed from: a  reason: collision with root package name */
        private String f103195a;

        e(String str) {
            org.jsoup.helper.c.j(str);
            this.f103195a = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            String str = this.f103195a;
            String str2 = ((e) obj).f103195a;
            return str == null ? str2 == null : str.equals(str2);
        }

        public int hashCode() {
            String str = this.f103195a;
            return 31 + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return this.f103195a;
        }
    }

    public static b e() {
        return new b().d("a", "b", "blockquote", "br", "cite", e.f17505f, "dd", "dl", "dt", "em", "i", "li", "ol", "p", "pre", "q", "small", "span", "strike", DeviceTopologyBean.PlcSignal.STRONG, "sub", "sup", "u", "ul").a("a", SVGParser.f20123q).a("blockquote", "cite").a("q", "cite").c("a", SVGParser.f20123q, "ftp", ProxyConfig.f15134c, "https", "mailto").c("blockquote", "cite", ProxyConfig.f15134c, "https").c("cite", "cite", ProxyConfig.f15134c, "https").b("a", "rel", "nofollow");
    }

    public static b f() {
        return e().d("img").a("img", "align", "alt", "height", "src", "title", "width").c("img", "src", ProxyConfig.f15134c, "https");
    }

    private boolean j(String str) {
        return str.startsWith("#") && !str.matches(".*\\s.*");
    }

    public static b k() {
        return new b();
    }

    public static b m() {
        return new b().d("a", "b", "blockquote", "br", "caption", "cite", e.f17505f, "col", "colgroup", "dd", "div", "dl", "dt", "em", "h1", ApplicationProtocolNames.HTTP_2, "h3", "h4", "h5", "h6", "i", "img", "li", "ol", "p", "pre", "q", "small", "span", "strike", DeviceTopologyBean.PlcSignal.STRONG, "sub", "sup", "table", "tbody", "td", "tfoot", "th", "thead", "tr", "u", "ul").a("a", SVGParser.f20123q, "title").a("blockquote", "cite").a("col", "span", "width").a("colgroup", "span", "width").a("img", "align", "alt", "height", "src", "title", "width").a("ol", "start", "type").a("q", "cite").a("table", org.bouncycastle.i18n.a.f16330k, "width").a("td", "abbr", "axis", "colspan", "rowspan", "width").a("th", "abbr", "axis", "colspan", "rowspan", e.f17504e, "width").a("ul", "type").c("a", SVGParser.f20123q, "ftp", ProxyConfig.f15134c, "https", "mailto").c("blockquote", "cite", ProxyConfig.f15134c, "https").c("cite", "cite", ProxyConfig.f15134c, "https").c("img", "src", ProxyConfig.f15134c, "https").c("q", "cite", ProxyConfig.f15134c, "https");
    }

    public static b r() {
        return new b().d("b", "em", "i", DeviceTopologyBean.PlcSignal.STRONG, "u");
    }

    private boolean s(Element element, org.jsoup.nodes.a aVar, Set<c> set) {
        String a10 = element.a(aVar.getKey());
        if (a10.length() == 0) {
            a10 = aVar.getValue();
        }
        if (!this.f103194e) {
            aVar.setValue(a10);
        }
        for (c eVar : set) {
            String eVar2 = eVar.toString();
            if (!eVar2.equals("#")) {
                if (org.jsoup.internal.b.a(a10).startsWith(eVar2 + ":")) {
                    return true;
                }
            } else if (j(a10)) {
                return true;
            }
        }
        return false;
    }

    public b a(String str, String... strArr) {
        org.jsoup.helper.c.h(str);
        org.jsoup.helper.c.j(strArr);
        org.jsoup.helper.c.e(strArr.length > 0, "No attribute names supplied.");
        d a10 = d.a(str);
        this.f103190a.add(a10);
        HashSet hashSet = new HashSet();
        for (String str2 : strArr) {
            org.jsoup.helper.c.h(str2);
            hashSet.add(a.a(str2));
        }
        if (this.f103191b.containsKey(a10)) {
            this.f103191b.get(a10).addAll(hashSet);
        } else {
            this.f103191b.put(a10, hashSet);
        }
        return this;
    }

    public b b(String str, String str2, String str3) {
        org.jsoup.helper.c.h(str);
        org.jsoup.helper.c.h(str2);
        org.jsoup.helper.c.h(str3);
        d a10 = d.a(str);
        this.f103190a.add(a10);
        a a11 = a.a(str2);
        C0707b a12 = C0707b.a(str3);
        if (this.f103192c.containsKey(a10)) {
            this.f103192c.get(a10).put(a11, a12);
        } else {
            HashMap hashMap = new HashMap();
            hashMap.put(a11, a12);
            this.f103192c.put(a10, hashMap);
        }
        return this;
    }

    public b c(String str, String str2, String... strArr) {
        Map map;
        Set set;
        org.jsoup.helper.c.h(str);
        org.jsoup.helper.c.h(str2);
        org.jsoup.helper.c.j(strArr);
        d a10 = d.a(str);
        a a11 = a.a(str2);
        if (this.f103193d.containsKey(a10)) {
            map = this.f103193d.get(a10);
        } else {
            HashMap hashMap = new HashMap();
            this.f103193d.put(a10, hashMap);
            map = hashMap;
        }
        if (map.containsKey(a11)) {
            set = (Set) map.get(a11);
        } else {
            HashSet hashSet = new HashSet();
            map.put(a11, hashSet);
            set = hashSet;
        }
        for (String str3 : strArr) {
            org.jsoup.helper.c.h(str3);
            set.add(c.a(str3));
        }
        return this;
    }

    public b d(String... strArr) {
        org.jsoup.helper.c.j(strArr);
        for (String str : strArr) {
            org.jsoup.helper.c.h(str);
            this.f103190a.add(d.a(str));
        }
        return this;
    }

    /* access modifiers changed from: package-private */
    public org.jsoup.nodes.b g(String str) {
        org.jsoup.nodes.b bVar = new org.jsoup.nodes.b();
        d a10 = d.a(str);
        if (this.f103192c.containsKey(a10)) {
            for (Map.Entry entry : this.f103192c.get(a10).entrySet()) {
                bVar.T(((a) entry.getKey()).toString(), ((C0707b) entry.getValue()).toString());
            }
        }
        return bVar;
    }

    /* access modifiers changed from: protected */
    public boolean h(String str, Element element, org.jsoup.nodes.a aVar) {
        d a10 = d.a(str);
        a a11 = a.a(aVar.getKey());
        Set set = this.f103191b.get(a10);
        if (set == null || !set.contains(a11)) {
            if (this.f103192c.get(a10) != null) {
                org.jsoup.nodes.b g10 = g(str);
                String d10 = aVar.getKey();
                if (g10.H(d10)) {
                    return g10.E(d10).equals(aVar.getValue());
                }
            }
            return !str.equals(":all") && h(":all", element, aVar);
        } else if (!this.f103193d.containsKey(a10)) {
            return true;
        } else {
            Map map = this.f103193d.get(a10);
            return !map.containsKey(a11) || s(element, aVar, (Set) map.get(a11));
        }
    }

    /* access modifiers changed from: protected */
    public boolean i(String str) {
        return this.f103190a.contains(d.a(str));
    }

    public b l(boolean z10) {
        this.f103194e = z10;
        return this;
    }

    public b n(String str, String... strArr) {
        org.jsoup.helper.c.h(str);
        org.jsoup.helper.c.j(strArr);
        org.jsoup.helper.c.e(strArr.length > 0, "No attribute names supplied.");
        d a10 = d.a(str);
        HashSet hashSet = new HashSet();
        for (String str2 : strArr) {
            org.jsoup.helper.c.h(str2);
            hashSet.add(a.a(str2));
        }
        if (this.f103190a.contains(a10) && this.f103191b.containsKey(a10)) {
            Set set = this.f103191b.get(a10);
            set.removeAll(hashSet);
            if (set.isEmpty()) {
                this.f103191b.remove(a10);
            }
        }
        if (str.equals(":all")) {
            for (d next : this.f103191b.keySet()) {
                Set set2 = this.f103191b.get(next);
                set2.removeAll(hashSet);
                if (set2.isEmpty()) {
                    this.f103191b.remove(next);
                }
            }
        }
        return this;
    }

    public b o(String str, String str2) {
        org.jsoup.helper.c.h(str);
        org.jsoup.helper.c.h(str2);
        d a10 = d.a(str);
        if (this.f103190a.contains(a10) && this.f103192c.containsKey(a10)) {
            a a11 = a.a(str2);
            Map map = this.f103192c.get(a10);
            map.remove(a11);
            if (map.isEmpty()) {
                this.f103192c.remove(a10);
            }
        }
        return this;
    }

    public b p(String str, String str2, String... strArr) {
        org.jsoup.helper.c.h(str);
        org.jsoup.helper.c.h(str2);
        org.jsoup.helper.c.j(strArr);
        d a10 = d.a(str);
        a a11 = a.a(str2);
        org.jsoup.helper.c.e(this.f103193d.containsKey(a10), "Cannot remove a protocol that is not set.");
        Map map = this.f103193d.get(a10);
        org.jsoup.helper.c.e(map.containsKey(a11), "Cannot remove a protocol that is not set.");
        Set set = (Set) map.get(a11);
        for (String str3 : strArr) {
            org.jsoup.helper.c.h(str3);
            set.remove(c.a(str3));
        }
        if (set.isEmpty()) {
            map.remove(a11);
            if (map.isEmpty()) {
                this.f103193d.remove(a10);
            }
        }
        return this;
    }

    public b q(String... strArr) {
        org.jsoup.helper.c.j(strArr);
        for (String str : strArr) {
            org.jsoup.helper.c.h(str);
            d a10 = d.a(str);
            if (this.f103190a.remove(a10)) {
                this.f103191b.remove(a10);
                this.f103192c.remove(a10);
                this.f103193d.remove(a10);
            }
        }
        return this;
    }
}
