package org.jsoup.nodes;

import java.io.IOException;
import java.util.Iterator;
import org.jsoup.SerializationException;
import org.jsoup.helper.c;
import org.jsoup.nodes.Document;

public class o extends j {

    /* renamed from: f  reason: collision with root package name */
    private final boolean f103042f;

    public o(String str, String str2, boolean z10) {
        this(str, z10);
    }

    public o(String str, boolean z10) {
        c.j(str);
        this.f103034d = str;
        this.f103042f = z10;
    }

    private void o0(Appendable appendable, Document.OutputSettings outputSettings) throws IOException {
        Iterator<a> it2 = j().iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (!next.getKey().equals(H())) {
                appendable.append(' ');
                next.g(appendable, outputSettings);
            }
        }
    }

    public /* bridge */ /* synthetic */ boolean A(String str) {
        return super.A(str);
    }

    public String H() {
        return "#declaration";
    }

    /* access modifiers changed from: package-private */
    public void L(Appendable appendable, int i10, Document.OutputSettings outputSettings) throws IOException {
        String str = "!";
        appendable.append("<").append(this.f103042f ? str : "?").append(k0());
        o0(appendable, outputSettings);
        if (!this.f103042f) {
            str = "?";
        }
        appendable.append(str).append(">");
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

    public String n0() {
        StringBuilder b10 = org.jsoup.internal.c.b();
        try {
            o0(b10, new Document.OutputSettings());
            return org.jsoup.internal.c.o(b10).trim();
        } catch (IOException e10) {
            throw new SerializationException((Throwable) e10);
        }
    }

    public /* bridge */ /* synthetic */ int p() {
        return super.p();
    }

    public String p0() {
        return k0();
    }

    public String toString() {
        return J();
    }
}
