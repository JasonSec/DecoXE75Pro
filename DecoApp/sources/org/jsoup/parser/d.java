package org.jsoup.parser;

import org.jsoup.internal.b;

public class d {

    /* renamed from: c  reason: collision with root package name */
    public static final d f103123c = new d(false, false);

    /* renamed from: d  reason: collision with root package name */
    public static final d f103124d = new d(true, true);

    /* renamed from: a  reason: collision with root package name */
    private final boolean f103125a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f103126b;

    public d(boolean z10, boolean z11) {
        this.f103125a = z10;
        this.f103126b = z11;
    }

    public String a(String str) {
        String trim = str.trim();
        return !this.f103126b ? b.a(trim) : trim;
    }

    /* access modifiers changed from: package-private */
    public org.jsoup.nodes.b b(org.jsoup.nodes.b bVar) {
        if (!this.f103126b) {
            bVar.S();
        }
        return bVar;
    }

    public String c(String str) {
        String trim = str.trim();
        return !this.f103125a ? b.a(trim) : trim;
    }
}
