package com.google.zxing.oned.rss;

public class b {

    /* renamed from: a  reason: collision with root package name */
    private final int f27288a;

    /* renamed from: b  reason: collision with root package name */
    private final int f27289b;

    public b(int i10, int i11) {
        this.f27288a = i10;
        this.f27289b = i11;
    }

    public final int a() {
        return this.f27289b;
    }

    public final int b() {
        return this.f27288a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f27288a == bVar.f27288a && this.f27289b == bVar.f27289b;
    }

    public final int hashCode() {
        return this.f27288a ^ this.f27289b;
    }

    public final String toString() {
        return this.f27288a + "(" + this.f27289b + ')';
    }
}
