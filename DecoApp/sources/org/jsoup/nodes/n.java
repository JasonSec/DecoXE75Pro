package org.jsoup.nodes;

import org.jsoup.internal.c;
import org.jsoup.nodes.Document;

public class n extends j {
    public n(String str) {
        this.f103034d = str;
    }

    public n(String str, String str2) {
        this(str);
    }

    public static n n0(String str) {
        return new n(Entities.m(str));
    }

    public static n o0(String str, String str2) {
        return new n(Entities.m(str));
    }

    static boolean r0(StringBuilder sb2) {
        return sb2.length() != 0 && sb2.charAt(sb2.length() - 1) == ' ';
    }

    static String s0(String str) {
        return c.m(str);
    }

    static String u0(String str) {
        return str.replaceFirst("^\\s+", "");
    }

    public /* bridge */ /* synthetic */ boolean A(String str) {
        return super.A(str);
    }

    public String H() {
        return "#text";
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0038, code lost:
        if (q0() == false) goto L_0x003a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x003a, code lost:
        F(r7, r8, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0022, code lost:
        if (q0() == false) goto L_0x003a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void L(java.lang.Appendable r7, int r8, org.jsoup.nodes.Document.OutputSettings r9) throws java.io.IOException {
        /*
            r6 = this;
            boolean r0 = r9.p()
            if (r0 == 0) goto L_0x003d
            int r0 = r6.f0()
            if (r0 != 0) goto L_0x0024
            org.jsoup.nodes.k r0 = r6.f103036a
            boolean r1 = r0 instanceof org.jsoup.nodes.Element
            if (r1 == 0) goto L_0x0024
            org.jsoup.nodes.Element r0 = (org.jsoup.nodes.Element) r0
            org.jsoup.parser.f r0 = r0.Y1()
            boolean r0 = r0.b()
            if (r0 == 0) goto L_0x0024
            boolean r0 = r6.q0()
            if (r0 == 0) goto L_0x003a
        L_0x0024:
            boolean r0 = r9.l()
            if (r0 == 0) goto L_0x003d
            java.util.List r0 = r6.g0()
            int r0 = r0.size()
            if (r0 <= 0) goto L_0x003d
            boolean r0 = r6.q0()
            if (r0 != 0) goto L_0x003d
        L_0x003a:
            r6.F(r7, r8, r9)
        L_0x003d:
            boolean r8 = r9.p()
            if (r8 == 0) goto L_0x0057
            org.jsoup.nodes.k r8 = r6.O()
            boolean r8 = r8 instanceof org.jsoup.nodes.Element
            if (r8 == 0) goto L_0x0057
            org.jsoup.nodes.k r8 = r6.O()
            boolean r8 = org.jsoup.nodes.Element.P1(r8)
            if (r8 != 0) goto L_0x0057
            r8 = 1
            goto L_0x0058
        L_0x0057:
            r8 = 0
        L_0x0058:
            r4 = r8
            java.lang.String r1 = r6.k0()
            r3 = 0
            r5 = 0
            r0 = r7
            r2 = r9
            org.jsoup.nodes.Entities.g(r0, r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.jsoup.nodes.n.L(java.lang.Appendable, int, org.jsoup.nodes.Document$OutputSettings):void");
    }

    /* access modifiers changed from: package-private */
    public void M(Appendable appendable, int i10, Document.OutputSettings outputSettings) {
    }

    public /* bridge */ /* synthetic */ k T(String str) {
        return super.T(str);
    }

    public /* bridge */ /* synthetic */ String a(String str) {
        return super.a(str);
    }

    public /* bridge */ /* synthetic */ String h(String str) {
        return super.h(str);
    }

    public /* bridge */ /* synthetic */ k i(String str, String str2) {
        return super.i(str, str2);
    }

    public /* bridge */ /* synthetic */ String k() {
        return super.k();
    }

    public /* bridge */ /* synthetic */ int p() {
        return super.p();
    }

    public String p0() {
        return k0();
    }

    public boolean q0() {
        return c.f(k0());
    }

    public n t0(int i10) {
        String k02 = k0();
        org.jsoup.helper.c.e(i10 >= 0, "Split offset must be not be negative");
        org.jsoup.helper.c.e(i10 < k02.length(), "Split offset must not be greater than current text length");
        String substring = k02.substring(0, i10);
        String substring2 = k02.substring(i10);
        w0(substring);
        n nVar = new n(substring2);
        if (O() != null) {
            O().b(f0() + 1, nVar);
        }
        return nVar;
    }

    public String toString() {
        return J();
    }

    public String v0() {
        return c.m(p0());
    }

    public n w0(String str) {
        l0(str);
        return this;
    }
}
