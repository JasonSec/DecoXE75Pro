package org.bouncycastle.crypto.params;

import org.bouncycastle.crypto.k;

public class a implements k {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f50934a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f50935b;

    /* renamed from: c  reason: collision with root package name */
    private n1 f50936c;

    /* renamed from: d  reason: collision with root package name */
    private int f50937d;

    public a(n1 n1Var, int i10, byte[] bArr) {
        this(n1Var, i10, bArr, (byte[]) null);
    }

    public a(n1 n1Var, int i10, byte[] bArr, byte[] bArr2) {
        this.f50936c = n1Var;
        this.f50935b = org.bouncycastle.util.a.p(bArr);
        this.f50937d = i10;
        this.f50934a = org.bouncycastle.util.a.p(bArr2);
    }

    public byte[] a() {
        return org.bouncycastle.util.a.p(this.f50934a);
    }

    public n1 b() {
        return this.f50936c;
    }

    public int c() {
        return this.f50937d;
    }

    public byte[] d() {
        return org.bouncycastle.util.a.p(this.f50935b);
    }
}
