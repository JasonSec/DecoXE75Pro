package org.jsoup.select;

import com.amazon.identity.auth.device.dataobject.AppInfo;
import com.amazon.identity.auth.device.datastore.a;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jsoup.parser.g;
import org.jsoup.select.Selector;
import org.jsoup.select.b;
import org.jsoup.select.c;
import org.jsoup.select.g;
import org.slf4j.Marker;

public class f {

    /* renamed from: d  reason: collision with root package name */
    private static final String[] f103223d = {AppInfo.f17638o, ">", Marker.ANY_NON_NULL_MARKER, "~", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR};

    /* renamed from: e  reason: collision with root package name */
    private static final String[] f103224e = {"=", "!=", "^=", "$=", "*=", "~="};

    /* renamed from: f  reason: collision with root package name */
    private static final Pattern f103225f = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);

    /* renamed from: g  reason: collision with root package name */
    private static final Pattern f103226g = Pattern.compile("([+-])?(\\d+)");

    /* renamed from: a  reason: collision with root package name */
    private g f103227a;

    /* renamed from: b  reason: collision with root package name */
    private String f103228b;

    /* renamed from: c  reason: collision with root package name */
    private List<c> f103229c = new ArrayList();

    private f(String str) {
        this.f103228b = str;
        this.f103227a = new g(str);
    }

    private void a() {
        this.f103229c.add(new c.a());
    }

    private void b() {
        List<c> list;
        Object hVar;
        Object obj;
        List<c> list2;
        g gVar = new g(this.f103227a.d('[', ']'));
        String n10 = gVar.n(f103224e);
        org.jsoup.helper.c.h(n10);
        gVar.p();
        if (gVar.r()) {
            if (n10.startsWith("^")) {
                list2 = this.f103229c;
                obj = new c.d(n10.substring(1));
            } else {
                list2 = this.f103229c;
                obj = new c.b(n10);
            }
            list2.add(obj);
            return;
        }
        if (gVar.s("=")) {
            list = this.f103229c;
            hVar = new c.e(n10, gVar.B());
        } else if (gVar.s("!=")) {
            list = this.f103229c;
            hVar = new c.i(n10, gVar.B());
        } else if (gVar.s("^=")) {
            list = this.f103229c;
            hVar = new c.j(n10, gVar.B());
        } else if (gVar.s("$=")) {
            list = this.f103229c;
            hVar = new c.g(n10, gVar.B());
        } else if (gVar.s("*=")) {
            list = this.f103229c;
            hVar = new c.f(n10, gVar.B());
        } else if (gVar.s("~=")) {
            list = this.f103229c;
            hVar = new c.h(n10, Pattern.compile(gVar.B()));
        } else {
            throw new Selector.SelectorParseException("Could not parse attribute query '%s': unexpected token at '%s'", this.f103228b, gVar.B());
        }
        list.add(hVar);
    }

    private void c() {
        String j10 = this.f103227a.j();
        org.jsoup.helper.c.h(j10);
        this.f103229c.add(new c.k(j10.trim()));
    }

    private void d() {
        String j10 = this.f103227a.j();
        org.jsoup.helper.c.h(j10);
        this.f103229c.add(new c.p(j10));
    }

    private void e() {
        String k10 = this.f103227a.k();
        org.jsoup.helper.c.h(k10);
        if (k10.startsWith("*|")) {
            this.f103229c.add(new b.C0709b(new c.j0(org.jsoup.internal.b.b(k10)), new c.k0(org.jsoup.internal.b.b(k10.replace("*|", ":")))));
            return;
        }
        if (k10.contains(a.f17691i)) {
            k10 = k10.replace(a.f17691i, ":");
        }
        this.f103229c.add(new c.j0(k10.trim()));
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00b0  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00b7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void f(char r11) {
        /*
            r10 = this;
            org.jsoup.parser.g r0 = r10.f103227a
            r0.p()
            java.lang.String r0 = r10.h()
            org.jsoup.select.c r0 = t(r0)
            java.util.List<org.jsoup.select.c> r1 = r10.f103229c
            int r1 = r1.size()
            r2 = 44
            r3 = 0
            r4 = 1
            if (r1 != r4) goto L_0x0033
            java.util.List<org.jsoup.select.c> r1 = r10.f103229c
            java.lang.Object r1 = r1.get(r3)
            org.jsoup.select.c r1 = (org.jsoup.select.c) r1
            boolean r5 = r1 instanceof org.jsoup.select.b.C0709b
            if (r5 == 0) goto L_0x003a
            if (r11 == r2) goto L_0x003a
            r5 = r1
            org.jsoup.select.b$b r5 = (org.jsoup.select.b.C0709b) r5
            org.jsoup.select.c r5 = r5.c()
            r6 = r4
            r9 = r5
            r5 = r1
            r1 = r9
            goto L_0x003c
        L_0x0033:
            org.jsoup.select.b$a r1 = new org.jsoup.select.b$a
            java.util.List<org.jsoup.select.c> r5 = r10.f103229c
            r1.<init>((java.util.Collection<org.jsoup.select.c>) r5)
        L_0x003a:
            r5 = r1
            r6 = r3
        L_0x003c:
            java.util.List<org.jsoup.select.c> r7 = r10.f103229c
            r7.clear()
            r7 = 62
            r8 = 2
            if (r11 != r7) goto L_0x0057
            org.jsoup.select.b$a r11 = new org.jsoup.select.b$a
            org.jsoup.select.c[] r2 = new org.jsoup.select.c[r8]
            r2[r3] = r0
            org.jsoup.select.g$b r0 = new org.jsoup.select.g$b
            r0.<init>(r1)
            r2[r4] = r0
            r11.<init>((org.jsoup.select.c[]) r2)
            goto L_0x00ae
        L_0x0057:
            r7 = 32
            if (r11 != r7) goto L_0x006c
            org.jsoup.select.b$a r11 = new org.jsoup.select.b$a
            org.jsoup.select.c[] r2 = new org.jsoup.select.c[r8]
            r2[r3] = r0
            org.jsoup.select.g$e r0 = new org.jsoup.select.g$e
            r0.<init>(r1)
            r2[r4] = r0
            r11.<init>((org.jsoup.select.c[]) r2)
            goto L_0x00ae
        L_0x006c:
            r7 = 43
            if (r11 != r7) goto L_0x0081
            org.jsoup.select.b$a r11 = new org.jsoup.select.b$a
            org.jsoup.select.c[] r2 = new org.jsoup.select.c[r8]
            r2[r3] = r0
            org.jsoup.select.g$c r0 = new org.jsoup.select.g$c
            r0.<init>(r1)
            r2[r4] = r0
            r11.<init>((org.jsoup.select.c[]) r2)
            goto L_0x00ae
        L_0x0081:
            r7 = 126(0x7e, float:1.77E-43)
            if (r11 != r7) goto L_0x0096
            org.jsoup.select.b$a r11 = new org.jsoup.select.b$a
            org.jsoup.select.c[] r2 = new org.jsoup.select.c[r8]
            r2[r3] = r0
            org.jsoup.select.g$f r0 = new org.jsoup.select.g$f
            r0.<init>(r1)
            r2[r4] = r0
            r11.<init>((org.jsoup.select.c[]) r2)
            goto L_0x00ae
        L_0x0096:
            if (r11 != r2) goto L_0x00be
            boolean r11 = r1 instanceof org.jsoup.select.b.C0709b
            if (r11 == 0) goto L_0x00a3
            org.jsoup.select.b$b r1 = (org.jsoup.select.b.C0709b) r1
            r1.e(r0)
            r11 = r1
            goto L_0x00ae
        L_0x00a3:
            org.jsoup.select.b$b r11 = new org.jsoup.select.b$b
            r11.<init>()
            r11.e(r1)
            r11.e(r0)
        L_0x00ae:
            if (r6 == 0) goto L_0x00b7
            r0 = r5
            org.jsoup.select.b$b r0 = (org.jsoup.select.b.C0709b) r0
            r0.b(r11)
            goto L_0x00b8
        L_0x00b7:
            r5 = r11
        L_0x00b8:
            java.util.List<org.jsoup.select.c> r11 = r10.f103229c
            r11.add(r5)
            return
        L_0x00be:
            org.jsoup.select.Selector$SelectorParseException r0 = new org.jsoup.select.Selector$SelectorParseException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Unknown combinator: "
            r1.append(r2)
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            java.lang.Object[] r1 = new java.lang.Object[r3]
            r0.<init>(r11, r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.select.f.f(char):void");
    }

    private int g() {
        String trim = this.f103227a.e(")").trim();
        org.jsoup.helper.c.e(org.jsoup.internal.c.h(trim), "Index must be numeric");
        return Integer.parseInt(trim);
    }

    private String h() {
        String str;
        StringBuilder b10 = org.jsoup.internal.c.b();
        while (!this.f103227a.r()) {
            if (this.f103227a.t("(")) {
                b10.append("(");
                b10.append(this.f103227a.d('(', ')'));
                str = ")";
            } else if (this.f103227a.t("[")) {
                b10.append("[");
                b10.append(this.f103227a.d('[', ']'));
                str = "]";
            } else if (this.f103227a.v(f103223d)) {
                break;
            } else {
                b10.append(this.f103227a.g());
            }
            b10.append(str);
        }
        return org.jsoup.internal.c.o(b10);
    }

    private void i(boolean z10) {
        List<c> list;
        Object obj;
        this.f103227a.h(z10 ? ":containsOwn" : ":contains");
        String D = g.D(this.f103227a.d('(', ')'));
        org.jsoup.helper.c.i(D, ":contains(text) query must not be empty");
        if (z10) {
            list = this.f103229c;
            obj = new c.m(D);
        } else {
            list = this.f103229c;
            obj = new c.n(D);
        }
        list.add(obj);
    }

    private void j() {
        this.f103227a.h(":containsData");
        String D = g.D(this.f103227a.d('(', ')'));
        org.jsoup.helper.c.i(D, ":containsData(text) query must not be empty");
        this.f103229c.add(new c.l(D));
    }

    private void k(boolean z10, boolean z11) {
        Object obj;
        List<c> list;
        String b10 = org.jsoup.internal.b.b(this.f103227a.e(")"));
        Matcher matcher = f103225f.matcher(b10);
        Matcher matcher2 = f103226g.matcher(b10);
        int i10 = 2;
        int i11 = 1;
        if (!"odd".equals(b10)) {
            if ("even".equals(b10)) {
                i11 = 0;
            } else if (matcher.matches()) {
                int parseInt = matcher.group(3) != null ? Integer.parseInt(matcher.group(1).replaceFirst("^\\+", "")) : 1;
                i11 = matcher.group(4) != null ? Integer.parseInt(matcher.group(4).replaceFirst("^\\+", "")) : 0;
                i10 = parseInt;
            } else if (matcher2.matches()) {
                i11 = Integer.parseInt(matcher2.group().replaceFirst("^\\+", ""));
                i10 = 0;
            } else {
                throw new Selector.SelectorParseException("Could not parse nth-index '%s': unexpected format", b10);
            }
        }
        if (z11) {
            if (z10) {
                list = this.f103229c;
                obj = new c.b0(i10, i11);
            } else {
                list = this.f103229c;
                obj = new c.c0(i10, i11);
            }
        } else if (z10) {
            list = this.f103229c;
            obj = new c.a0(i10, i11);
        } else {
            list = this.f103229c;
            obj = new c.z(i10, i11);
        }
        list.add(obj);
    }

    private void l() {
        List<c> list;
        Object g0Var;
        if (this.f103227a.s("#")) {
            d();
        } else if (this.f103227a.s(com.alibaba.android.arouter.utils.b.f17338h)) {
            c();
        } else if (this.f103227a.z() || this.f103227a.t("*|")) {
            e();
        } else if (this.f103227a.t("[")) {
            b();
        } else if (this.f103227a.s("*")) {
            a();
        } else if (this.f103227a.s(":lt(")) {
            p();
        } else if (this.f103227a.s(":gt(")) {
            o();
        } else if (this.f103227a.s(":eq(")) {
            n();
        } else if (this.f103227a.t(":has(")) {
            m();
        } else if (this.f103227a.t(":contains(")) {
            i(false);
        } else if (this.f103227a.t(":containsOwn(")) {
            i(true);
        } else if (this.f103227a.t(":containsData(")) {
            j();
        } else if (this.f103227a.t(":matches(")) {
            q(false);
        } else if (this.f103227a.t(":matchesOwn(")) {
            q(true);
        } else if (this.f103227a.t(":not(")) {
            r();
        } else if (this.f103227a.s(":nth-child(")) {
            k(false, false);
        } else if (this.f103227a.s(":nth-last-child(")) {
            k(true, false);
        } else if (this.f103227a.s(":nth-of-type(")) {
            k(false, true);
        } else if (this.f103227a.s(":nth-last-of-type(")) {
            k(true, true);
        } else {
            if (this.f103227a.s(":first-child")) {
                list = this.f103229c;
                g0Var = new c.v();
            } else if (this.f103227a.s(":last-child")) {
                list = this.f103229c;
                g0Var = new c.x();
            } else if (this.f103227a.s(":first-of-type")) {
                list = this.f103229c;
                g0Var = new c.w();
            } else if (this.f103227a.s(":last-of-type")) {
                list = this.f103229c;
                g0Var = new c.y();
            } else if (this.f103227a.s(":only-child")) {
                list = this.f103229c;
                g0Var = new c.d0();
            } else if (this.f103227a.s(":only-of-type")) {
                list = this.f103229c;
                g0Var = new c.e0();
            } else if (this.f103227a.s(":empty")) {
                list = this.f103229c;
                g0Var = new c.u();
            } else if (this.f103227a.s(":root")) {
                list = this.f103229c;
                g0Var = new c.f0();
            } else if (this.f103227a.s(":matchText")) {
                list = this.f103229c;
                g0Var = new c.g0();
            } else {
                throw new Selector.SelectorParseException("Could not parse query '%s': unexpected token at '%s'", this.f103228b, this.f103227a.B());
            }
            list.add(g0Var);
        }
    }

    private void m() {
        this.f103227a.h(":has");
        String d10 = this.f103227a.d('(', ')');
        org.jsoup.helper.c.i(d10, ":has(el) subselect must not be empty");
        this.f103229c.add(new g.a(t(d10)));
    }

    private void n() {
        this.f103229c.add(new c.q(g()));
    }

    private void o() {
        this.f103229c.add(new c.s(g()));
    }

    private void p() {
        this.f103229c.add(new c.t(g()));
    }

    private void q(boolean z10) {
        List<c> list;
        Object obj;
        this.f103227a.h(z10 ? ":matchesOwn" : ":matches");
        String d10 = this.f103227a.d('(', ')');
        org.jsoup.helper.c.i(d10, ":matches(regex) query must not be empty");
        if (z10) {
            list = this.f103229c;
            obj = new c.i0(Pattern.compile(d10));
        } else {
            list = this.f103229c;
            obj = new c.h0(Pattern.compile(d10));
        }
        list.add(obj);
    }

    private void r() {
        this.f103227a.h(":not");
        String d10 = this.f103227a.d('(', ')');
        org.jsoup.helper.c.i(d10, ":not(selector) subselect must not be empty");
        this.f103229c.add(new g.d(t(d10)));
    }

    public static c t(String str) {
        try {
            return new f(str).s();
        } catch (IllegalArgumentException e10) {
            throw new Selector.SelectorParseException(e10.getMessage(), new Object[0]);
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004d  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x002e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public org.jsoup.select.c s() {
        /*
            r3 = this;
            org.jsoup.parser.g r0 = r3.f103227a
            r0.p()
            org.jsoup.parser.g r0 = r3.f103227a
            java.lang.String[] r1 = f103223d
            boolean r0 = r0.v(r1)
            if (r0 == 0) goto L_0x0023
            java.util.List<org.jsoup.select.c> r0 = r3.f103229c
            org.jsoup.select.g$g r1 = new org.jsoup.select.g$g
            r1.<init>()
            r0.add(r1)
        L_0x0019:
            org.jsoup.parser.g r0 = r3.f103227a
            char r0 = r0.g()
        L_0x001f:
            r3.f(r0)
            goto L_0x0026
        L_0x0023:
            r3.l()
        L_0x0026:
            org.jsoup.parser.g r0 = r3.f103227a
            boolean r0 = r0.r()
            if (r0 != 0) goto L_0x0044
            org.jsoup.parser.g r0 = r3.f103227a
            boolean r0 = r0.p()
            org.jsoup.parser.g r1 = r3.f103227a
            java.lang.String[] r2 = f103223d
            boolean r1 = r1.v(r2)
            if (r1 == 0) goto L_0x003f
            goto L_0x0019
        L_0x003f:
            if (r0 == 0) goto L_0x0023
            r0 = 32
            goto L_0x001f
        L_0x0044:
            java.util.List<org.jsoup.select.c> r0 = r3.f103229c
            int r0 = r0.size()
            r1 = 1
            if (r0 != r1) goto L_0x0057
            java.util.List<org.jsoup.select.c> r0 = r3.f103229c
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            org.jsoup.select.c r0 = (org.jsoup.select.c) r0
            return r0
        L_0x0057:
            org.jsoup.select.b$a r0 = new org.jsoup.select.b$a
            java.util.List<org.jsoup.select.c> r1 = r3.f103229c
            r0.<init>((java.util.Collection<org.jsoup.select.c>) r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.select.f.s():org.jsoup.select.c");
    }
}
