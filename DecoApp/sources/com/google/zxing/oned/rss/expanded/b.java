package com.google.zxing.oned.rss.expanded;

import com.google.zxing.oned.rss.c;

final class b {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f27304a;

    /* renamed from: b  reason: collision with root package name */
    private final com.google.zxing.oned.rss.b f27305b;

    /* renamed from: c  reason: collision with root package name */
    private final com.google.zxing.oned.rss.b f27306c;

    /* renamed from: d  reason: collision with root package name */
    private final c f27307d;

    b(com.google.zxing.oned.rss.b bVar, com.google.zxing.oned.rss.b bVar2, c cVar, boolean z10) {
        this.f27305b = bVar;
        this.f27306c = bVar2;
        this.f27307d = cVar;
        this.f27304a = z10;
    }

    private static boolean a(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    private static int e(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* access modifiers changed from: package-private */
    public c b() {
        return this.f27307d;
    }

    /* access modifiers changed from: package-private */
    public com.google.zxing.oned.rss.b c() {
        return this.f27305b;
    }

    /* access modifiers changed from: package-private */
    public com.google.zxing.oned.rss.b d() {
        return this.f27306c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return a(this.f27305b, bVar.f27305b) && a(this.f27306c, bVar.f27306c) && a(this.f27307d, bVar.f27307d);
    }

    /* access modifiers changed from: package-private */
    public boolean f() {
        return this.f27304a;
    }

    public boolean g() {
        return this.f27306c == null;
    }

    public int hashCode() {
        return (e(this.f27305b) ^ e(this.f27306c)) ^ e(this.f27307d);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("[ ");
        sb2.append(this.f27305b);
        sb2.append(" , ");
        sb2.append(this.f27306c);
        sb2.append(" : ");
        c cVar = this.f27307d;
        sb2.append(cVar == null ? "null" : Integer.valueOf(cVar.c()));
        sb2.append(" ]");
        return sb2.toString();
    }
}
