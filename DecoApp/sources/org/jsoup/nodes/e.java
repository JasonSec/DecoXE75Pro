package org.jsoup.nodes;

import ip.a;
import java.io.IOException;
import org.jsoup.nodes.Document;

public class e extends j {

    /* renamed from: f  reason: collision with root package name */
    private static final String f103022f = "comment";

    public e(String str) {
        this.f103034d = str;
    }

    public e(String str, String str2) {
        this(str);
    }

    public /* bridge */ /* synthetic */ boolean A(String str) {
        return super.A(str);
    }

    public String H() {
        return "#comment";
    }

    /* access modifiers changed from: package-private */
    public void L(Appendable appendable, int i10, Document.OutputSettings outputSettings) throws IOException {
        if (outputSettings.p()) {
            F(appendable, i10, outputSettings);
        }
        appendable.append("<!--").append(o0()).append("-->");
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

    public o n0() {
        String o02 = o0();
        Document l10 = a.l("<" + o02.substring(1, o02.length() - 1) + ">", k(), org.jsoup.parser.e.s());
        if (l10.E0().size() <= 0) {
            return null;
        }
        Element C0 = l10.C0(0);
        o oVar = new o(l.b(l10).p().c(C0.Z1()), o02.startsWith("!"));
        oVar.j().k(C0.j());
        return oVar;
    }

    public String o0() {
        return k0();
    }

    public /* bridge */ /* synthetic */ int p() {
        return super.p();
    }

    public boolean p0() {
        String o02 = o0();
        return o02.length() > 1 && (o02.startsWith("!") || o02.startsWith("?"));
    }

    public String toString() {
        return J();
    }
}
