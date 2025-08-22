package org.bouncycastle.jcajce.spec;

import javax.crypto.spec.IvParameterSpec;

public class a extends IvParameterSpec {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f99442a;

    /* renamed from: b  reason: collision with root package name */
    private final int f99443b;

    public a(byte[] bArr, int i10) {
        this(bArr, i10, (byte[]) null);
    }

    public a(byte[] bArr, int i10, byte[] bArr2) {
        super(bArr);
        this.f99443b = i10;
        this.f99442a = org.bouncycastle.util.a.p(bArr2);
    }

    public byte[] a() {
        return org.bouncycastle.util.a.p(this.f99442a);
    }

    public int b() {
        return this.f99443b;
    }

    public byte[] c() {
        return getIV();
    }
}
