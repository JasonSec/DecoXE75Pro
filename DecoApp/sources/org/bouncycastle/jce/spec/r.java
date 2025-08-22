package org.bouncycastle.jce.spec;

import java.security.spec.AlgorithmParameterSpec;
import org.bouncycastle.util.a;

public class r implements AlgorithmParameterSpec {

    /* renamed from: a  reason: collision with root package name */
    private byte[] f99816a;

    /* renamed from: b  reason: collision with root package name */
    private byte[] f99817b;

    /* renamed from: c  reason: collision with root package name */
    private int f99818c;

    /* renamed from: d  reason: collision with root package name */
    private int f99819d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f99820e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f99821f;

    public r(byte[] bArr, byte[] bArr2, int i10) {
        this(bArr, bArr2, i10, -1, (byte[]) null, false);
    }

    public r(byte[] bArr, byte[] bArr2, int i10, int i11, byte[] bArr3) {
        this(bArr, bArr2, i10, i11, bArr3, false);
    }

    public r(byte[] bArr, byte[] bArr2, int i10, int i11, byte[] bArr3, boolean z10) {
        if (bArr != null) {
            byte[] bArr4 = new byte[bArr.length];
            this.f99816a = bArr4;
            System.arraycopy(bArr, 0, bArr4, 0, bArr.length);
        } else {
            this.f99816a = null;
        }
        if (bArr2 != null) {
            byte[] bArr5 = new byte[bArr2.length];
            this.f99817b = bArr5;
            System.arraycopy(bArr2, 0, bArr5, 0, bArr2.length);
        } else {
            this.f99817b = null;
        }
        this.f99818c = i10;
        this.f99819d = i11;
        this.f99820e = a.p(bArr3);
        this.f99821f = z10;
    }

    public int a() {
        return this.f99819d;
    }

    public byte[] b() {
        return a.p(this.f99816a);
    }

    public byte[] c() {
        return a.p(this.f99817b);
    }

    public int d() {
        return this.f99818c;
    }

    public byte[] e() {
        return a.p(this.f99820e);
    }

    public boolean f() {
        return this.f99821f;
    }

    public void g(boolean z10) {
        this.f99821f = z10;
    }
}
