package com.google.zxing.oned.rss.expanded;

import java.util.ArrayList;
import java.util.List;

final class c {

    /* renamed from: a  reason: collision with root package name */
    private final List<b> f27308a;

    /* renamed from: b  reason: collision with root package name */
    private final int f27309b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f27310c;

    c(List<b> list, int i10, boolean z10) {
        this.f27308a = new ArrayList(list);
        this.f27309b = i10;
        this.f27310c = z10;
    }

    /* access modifiers changed from: package-private */
    public List<b> a() {
        return this.f27308a;
    }

    /* access modifiers changed from: package-private */
    public int b() {
        return this.f27309b;
    }

    /* access modifiers changed from: package-private */
    public boolean c(List<b> list) {
        return this.f27308a.equals(list);
    }

    /* access modifiers changed from: package-private */
    public boolean d() {
        return this.f27310c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f27308a.equals(cVar.a()) && this.f27310c == cVar.f27310c;
    }

    public int hashCode() {
        return this.f27308a.hashCode() ^ Boolean.valueOf(this.f27310c).hashCode();
    }

    public String toString() {
        return "{ " + this.f27308a + " }";
    }
}
