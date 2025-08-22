package org.jsoup.select;

import java.util.Iterator;
import java.util.regex.Pattern;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

public abstract class c {

    public static final class a extends c {
        public boolean a(Element element, Element element2) {
            return true;
        }

        public String toString() {
            return "*";
        }
    }

    public static final class a0 extends o {
        public a0(int i10, int i11) {
            super(i10, i11);
        }

        /* access modifiers changed from: protected */
        public int b(Element element, Element element2) {
            return element2.O().E0().size() - element2.O0();
        }

        /* access modifiers changed from: protected */
        public String c() {
            return "nth-last-child";
        }
    }

    public static final class b extends c {

        /* renamed from: a  reason: collision with root package name */
        private String f103204a;

        public b(String str) {
            this.f103204a = str;
        }

        public boolean a(Element element, Element element2) {
            return element2.A(this.f103204a);
        }

        public String toString() {
            return String.format("[%s]", new Object[]{this.f103204a});
        }
    }

    public static class b0 extends o {
        public b0(int i10, int i11) {
            super(i10, i11);
        }

        /* access modifiers changed from: protected */
        public int b(Element element, Element element2) {
            Elements E0 = element2.O().E0();
            int i10 = 0;
            for (int O0 = element2.O0(); O0 < E0.size(); O0++) {
                if (((Element) E0.get(O0)).Y1().equals(element2.Y1())) {
                    i10++;
                }
            }
            return i10;
        }

        /* access modifiers changed from: protected */
        public String c() {
            return "nth-last-of-type";
        }
    }

    /* renamed from: org.jsoup.select.c$c  reason: collision with other inner class name */
    public static abstract class C0710c extends c {

        /* renamed from: a  reason: collision with root package name */
        String f103205a;

        /* renamed from: b  reason: collision with root package name */
        String f103206b;

        public C0710c(String str, String str2) {
            org.jsoup.helper.c.h(str);
            org.jsoup.helper.c.h(str2);
            this.f103205a = org.jsoup.internal.b.b(str);
            if ((str2.startsWith("\"") && str2.endsWith("\"")) || (str2.startsWith("'") && str2.endsWith("'"))) {
                str2 = str2.substring(1, str2.length() - 1);
            }
            this.f103206b = org.jsoup.internal.b.b(str2);
        }
    }

    public static class c0 extends o {
        public c0(int i10, int i11) {
            super(i10, i11);
        }

        /* access modifiers changed from: protected */
        public int b(Element element, Element element2) {
            Iterator it2 = element2.O().E0().iterator();
            int i10 = 0;
            while (it2.hasNext()) {
                Element element3 = (Element) it2.next();
                if (element3.Y1().equals(element2.Y1())) {
                    i10++;
                    continue;
                }
                if (element3 == element2) {
                    break;
                }
            }
            return i10;
        }

        /* access modifiers changed from: protected */
        public String c() {
            return "nth-of-type";
        }
    }

    public static final class d extends c {

        /* renamed from: a  reason: collision with root package name */
        private String f103207a;

        public d(String str) {
            org.jsoup.helper.c.h(str);
            this.f103207a = org.jsoup.internal.b.a(str);
        }

        public boolean a(Element element, Element element2) {
            for (org.jsoup.nodes.a d10 : element2.j().n()) {
                if (org.jsoup.internal.b.a(d10.getKey()).startsWith(this.f103207a)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return String.format("[^%s]", new Object[]{this.f103207a});
        }
    }

    public static final class d0 extends c {
        public boolean a(Element element, Element element2) {
            Element I1 = element2.O();
            return I1 != null && !(I1 instanceof Document) && element2.W1().size() == 0;
        }

        public String toString() {
            return ":only-child";
        }
    }

    public static final class e extends C0710c {
        public e(String str, String str2) {
            super(str, str2);
        }

        public boolean a(Element element, Element element2) {
            return element2.A(this.f103205a) && this.f103206b.equalsIgnoreCase(element2.h(this.f103205a).trim());
        }

        public String toString() {
            return String.format("[%s=%s]", new Object[]{this.f103205a, this.f103206b});
        }
    }

    public static final class e0 extends c {
        public boolean a(Element element, Element element2) {
            Element I1 = element2.O();
            if (I1 == null || (I1 instanceof Document)) {
                return false;
            }
            Iterator it2 = I1.E0().iterator();
            int i10 = 0;
            while (it2.hasNext()) {
                if (((Element) it2.next()).Y1().equals(element2.Y1())) {
                    i10++;
                }
            }
            return i10 == 1;
        }

        public String toString() {
            return ":only-of-type";
        }
    }

    public static final class f extends C0710c {
        public f(String str, String str2) {
            super(str, str2);
        }

        public boolean a(Element element, Element element2) {
            return element2.A(this.f103205a) && org.jsoup.internal.b.a(element2.h(this.f103205a)).contains(this.f103206b);
        }

        public String toString() {
            return String.format("[%s*=%s]", new Object[]{this.f103205a, this.f103206b});
        }
    }

    public static final class f0 extends c {
        public boolean a(Element element, Element element2) {
            if (element instanceof Document) {
                element = element.C0(0);
            }
            return element2 == element;
        }

        public String toString() {
            return ":root";
        }
    }

    public static final class g extends C0710c {
        public g(String str, String str2) {
            super(str, str2);
        }

        public boolean a(Element element, Element element2) {
            return element2.A(this.f103205a) && org.jsoup.internal.b.a(element2.h(this.f103205a)).endsWith(this.f103206b);
        }

        public String toString() {
            return String.format("[%s$=%s]", new Object[]{this.f103205a, this.f103206b});
        }
    }

    public static final class g0 extends c {
        public boolean a(Element element, Element element2) {
            if (element2 instanceof org.jsoup.nodes.m) {
                return true;
            }
            for (org.jsoup.nodes.n next : element2.d2()) {
                org.jsoup.nodes.m mVar = new org.jsoup.nodes.m(org.jsoup.parser.f.q(element2.Z1()), element2.k(), element2.j());
                next.X(mVar);
                mVar.r0(next);
            }
            return false;
        }

        public String toString() {
            return ":matchText";
        }
    }

    public static final class h extends c {

        /* renamed from: a  reason: collision with root package name */
        String f103208a;

        /* renamed from: b  reason: collision with root package name */
        Pattern f103209b;

        public h(String str, Pattern pattern) {
            this.f103208a = org.jsoup.internal.b.b(str);
            this.f103209b = pattern;
        }

        public boolean a(Element element, Element element2) {
            return element2.A(this.f103208a) && this.f103209b.matcher(element2.h(this.f103208a)).find();
        }

        public String toString() {
            return String.format("[%s~=%s]", new Object[]{this.f103208a, this.f103209b.toString()});
        }
    }

    public static final class h0 extends c {

        /* renamed from: a  reason: collision with root package name */
        private Pattern f103210a;

        public h0(Pattern pattern) {
            this.f103210a = pattern;
        }

        public boolean a(Element element, Element element2) {
            return this.f103210a.matcher(element2.b2()).find();
        }

        public String toString() {
            return String.format(":matches(%s)", new Object[]{this.f103210a});
        }
    }

    public static final class i extends C0710c {
        public i(String str, String str2) {
            super(str, str2);
        }

        public boolean a(Element element, Element element2) {
            return !this.f103206b.equalsIgnoreCase(element2.h(this.f103205a));
        }

        public String toString() {
            return String.format("[%s!=%s]", new Object[]{this.f103205a, this.f103206b});
        }
    }

    public static final class i0 extends c {

        /* renamed from: a  reason: collision with root package name */
        private Pattern f103211a;

        public i0(Pattern pattern) {
            this.f103211a = pattern;
        }

        public boolean a(Element element, Element element2) {
            return this.f103211a.matcher(element2.G1()).find();
        }

        public String toString() {
            return String.format(":matchesOwn(%s)", new Object[]{this.f103211a});
        }
    }

    public static final class j extends C0710c {
        public j(String str, String str2) {
            super(str, str2);
        }

        public boolean a(Element element, Element element2) {
            return element2.A(this.f103205a) && org.jsoup.internal.b.a(element2.h(this.f103205a)).startsWith(this.f103206b);
        }

        public String toString() {
            return String.format("[%s^=%s]", new Object[]{this.f103205a, this.f103206b});
        }
    }

    public static final class j0 extends c {

        /* renamed from: a  reason: collision with root package name */
        private String f103212a;

        public j0(String str) {
            this.f103212a = str;
        }

        public boolean a(Element element, Element element2) {
            return element2.Z1().equalsIgnoreCase(this.f103212a);
        }

        public String toString() {
            return String.format("%s", new Object[]{this.f103212a});
        }
    }

    public static final class k extends c {

        /* renamed from: a  reason: collision with root package name */
        private String f103213a;

        public k(String str) {
            this.f103213a = str;
        }

        public boolean a(Element element, Element element2) {
            return element2.p1(this.f103213a);
        }

        public String toString() {
            return String.format(".%s", new Object[]{this.f103213a});
        }
    }

    public static final class k0 extends c {

        /* renamed from: a  reason: collision with root package name */
        private String f103214a;

        public k0(String str) {
            this.f103214a = str;
        }

        public boolean a(Element element, Element element2) {
            return element2.Z1().endsWith(this.f103214a);
        }

        public String toString() {
            return String.format("%s", new Object[]{this.f103214a});
        }
    }

    public static final class l extends c {

        /* renamed from: a  reason: collision with root package name */
        private String f103215a;

        public l(String str) {
            this.f103215a = org.jsoup.internal.b.a(str);
        }

        public boolean a(Element element, Element element2) {
            return org.jsoup.internal.b.a(element2.K0()).contains(this.f103215a);
        }

        public String toString() {
            return String.format(":containsData(%s)", new Object[]{this.f103215a});
        }
    }

    public static final class m extends c {

        /* renamed from: a  reason: collision with root package name */
        private String f103216a;

        public m(String str) {
            this.f103216a = org.jsoup.internal.b.a(str);
        }

        public boolean a(Element element, Element element2) {
            return org.jsoup.internal.b.a(element2.G1()).contains(this.f103216a);
        }

        public String toString() {
            return String.format(":containsOwn(%s)", new Object[]{this.f103216a});
        }
    }

    public static final class n extends c {

        /* renamed from: a  reason: collision with root package name */
        private String f103217a;

        public n(String str) {
            this.f103217a = org.jsoup.internal.b.a(str);
        }

        public boolean a(Element element, Element element2) {
            return org.jsoup.internal.b.a(element2.b2()).contains(this.f103217a);
        }

        public String toString() {
            return String.format(":contains(%s)", new Object[]{this.f103217a});
        }
    }

    public static abstract class o extends c {

        /* renamed from: a  reason: collision with root package name */
        protected final int f103218a;

        /* renamed from: b  reason: collision with root package name */
        protected final int f103219b;

        public o(int i10) {
            this(0, i10);
        }

        public o(int i10, int i11) {
            this.f103218a = i10;
            this.f103219b = i11;
        }

        public boolean a(Element element, Element element2) {
            Element I1 = element2.O();
            if (I1 == null || (I1 instanceof Document)) {
                return false;
            }
            int b10 = b(element, element2);
            int i10 = this.f103218a;
            if (i10 == 0) {
                return b10 == this.f103219b;
            }
            int i11 = this.f103219b;
            return (b10 - i11) * i10 >= 0 && (b10 - i11) % i10 == 0;
        }

        /* access modifiers changed from: protected */
        public abstract int b(Element element, Element element2);

        /* access modifiers changed from: protected */
        public abstract String c();

        public String toString() {
            if (this.f103218a == 0) {
                return String.format(":%s(%d)", new Object[]{c(), Integer.valueOf(this.f103219b)});
            } else if (this.f103219b == 0) {
                return String.format(":%s(%dn)", new Object[]{c(), Integer.valueOf(this.f103218a)});
            } else {
                return String.format(":%s(%dn%+d)", new Object[]{c(), Integer.valueOf(this.f103218a), Integer.valueOf(this.f103219b)});
            }
        }
    }

    public static final class p extends c {

        /* renamed from: a  reason: collision with root package name */
        private String f103220a;

        public p(String str) {
            this.f103220a = str;
        }

        public boolean a(Element element, Element element2) {
            return this.f103220a.equals(element2.t1());
        }

        public String toString() {
            return String.format("#%s", new Object[]{this.f103220a});
        }
    }

    public static final class q extends r {
        public q(int i10) {
            super(i10);
        }

        public boolean a(Element element, Element element2) {
            return element2.O0() == this.f103221a;
        }

        public String toString() {
            return String.format(":eq(%d)", new Object[]{Integer.valueOf(this.f103221a)});
        }
    }

    public static abstract class r extends c {

        /* renamed from: a  reason: collision with root package name */
        int f103221a;

        public r(int i10) {
            this.f103221a = i10;
        }
    }

    public static final class s extends r {
        public s(int i10) {
            super(i10);
        }

        public boolean a(Element element, Element element2) {
            return element2.O0() > this.f103221a;
        }

        public String toString() {
            return String.format(":gt(%d)", new Object[]{Integer.valueOf(this.f103221a)});
        }
    }

    public static final class t extends r {
        public t(int i10) {
            super(i10);
        }

        public boolean a(Element element, Element element2) {
            return element != element2 && element2.O0() < this.f103221a;
        }

        public String toString() {
            return String.format(":lt(%d)", new Object[]{Integer.valueOf(this.f103221a)});
        }
    }

    public static final class u extends c {
        public boolean a(Element element, Element element2) {
            for (org.jsoup.nodes.k next : element2.q()) {
                if (!(next instanceof org.jsoup.nodes.e) && !(next instanceof org.jsoup.nodes.o) && !(next instanceof org.jsoup.nodes.g)) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return ":empty";
        }
    }

    public static final class v extends c {
        public boolean a(Element element, Element element2) {
            Element I1 = element2.O();
            return I1 != null && !(I1 instanceof Document) && element2.O0() == 0;
        }

        public String toString() {
            return ":first-child";
        }
    }

    public static final class w extends c0 {
        public w() {
            super(0, 1);
        }

        public String toString() {
            return ":first-of-type";
        }
    }

    public static final class x extends c {
        public boolean a(Element element, Element element2) {
            Element I1 = element2.O();
            return I1 != null && !(I1 instanceof Document) && element2.O0() == I1.E0().size() - 1;
        }

        public String toString() {
            return ":last-child";
        }
    }

    public static final class y extends b0 {
        public y() {
            super(0, 1);
        }

        public String toString() {
            return ":last-of-type";
        }
    }

    public static final class z extends o {
        public z(int i10, int i11) {
            super(i10, i11);
        }

        /* access modifiers changed from: protected */
        public int b(Element element, Element element2) {
            return element2.O0() + 1;
        }

        /* access modifiers changed from: protected */
        public String c() {
            return "nth-child";
        }
    }

    protected c() {
    }

    public abstract boolean a(Element element, Element element2);
}
