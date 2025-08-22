package com.google.zxing;

public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final int f26877a;

    /* renamed from: b  reason: collision with root package name */
    private final int f26878b;

    public c(int i10, int i11) {
        if (i10 < 0 || i11 < 0) {
            throw new IllegalArgumentException();
        }
        this.f26877a = i10;
        this.f26878b = i11;
    }

    public int a() {
        return this.f26878b;
    }

    public int b() {
        return this.f26877a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof c) {
            c cVar = (c) obj;
            return this.f26877a == cVar.f26877a && this.f26878b == cVar.f26878b;
        }
    }

    public int hashCode() {
        return (this.f26877a * 32713) + this.f26878b;
    }

    public String toString() {
        return this.f26877a + "x" + this.f26878b;
    }
}
