package org.jsoup.nodes;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.io.IOException;
import kotlin.text.y;
import org.jsoup.helper.c;
import org.jsoup.nodes.Document;

public class g extends j {

    /* renamed from: f  reason: collision with root package name */
    public static final String f103023f = "PUBLIC";

    /* renamed from: g  reason: collision with root package name */
    public static final String f103024g = "SYSTEM";

    /* renamed from: h  reason: collision with root package name */
    private static final String f103025h = "name";

    /* renamed from: i  reason: collision with root package name */
    private static final String f103026i = "pubSysKey";

    /* renamed from: j  reason: collision with root package name */
    private static final String f103027j = "publicId";

    /* renamed from: k  reason: collision with root package name */
    private static final String f103028k = "systemId";

    public g(String str, String str2, String str3) {
        c.j(str);
        c.j(str2);
        c.j(str3);
        i(f103025h, str);
        i(f103027j, str2);
        if (n0(f103027j)) {
            i(f103026i, f103023f);
        }
        i(f103028k, str3);
    }

    public g(String str, String str2, String str3, String str4) {
        i(f103025h, str);
        i(f103027j, str2);
        if (n0(f103027j)) {
            i(f103026i, f103023f);
        }
        i(f103028k, str3);
    }

    public g(String str, String str2, String str3, String str4, String str5) {
        i(f103025h, str);
        if (str2 != null) {
            i(f103026i, str2);
        }
        i(f103027j, str3);
        i(f103028k, str4);
    }

    private boolean n0(String str) {
        return !org.jsoup.internal.c.f(h(str));
    }

    public /* bridge */ /* synthetic */ boolean A(String str) {
        return super.A(str);
    }

    public String H() {
        return "#doctype";
    }

    /* access modifiers changed from: package-private */
    public void L(Appendable appendable, int i10, Document.OutputSettings outputSettings) throws IOException {
        appendable.append((outputSettings.q() != Document.OutputSettings.Syntax.html || n0(f103027j) || n0(f103028k)) ? "<!DOCTYPE" : "<!doctype");
        if (n0(f103025h)) {
            appendable.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(h(f103025h));
        }
        if (n0(f103026i)) {
            appendable.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR).append(h(f103026i));
        }
        if (n0(f103027j)) {
            appendable.append(" \"").append(h(f103027j)).append('\"');
        }
        if (n0(f103028k)) {
            appendable.append(" \"").append(h(f103028k)).append('\"');
        }
        appendable.append(y.f92899f);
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

    public void o0(String str) {
        if (str != null) {
            i(f103026i, str);
        }
    }

    public /* bridge */ /* synthetic */ int p() {
        return super.p();
    }
}
