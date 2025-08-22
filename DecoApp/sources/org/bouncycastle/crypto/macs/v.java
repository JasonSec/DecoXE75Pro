package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.engines.s1;
import org.bouncycastle.crypto.k;

public final class v implements a0 {

    /* renamed from: g  reason: collision with root package name */
    private static final int f50643g = 128;

    /* renamed from: a  reason: collision with root package name */
    private final b f50644a = new b();

    /* renamed from: b  reason: collision with root package name */
    private int f50645b;

    /* renamed from: c  reason: collision with root package name */
    private final int[] f50646c = new int[2];

    /* renamed from: d  reason: collision with root package name */
    private s1 f50647d;

    /* renamed from: e  reason: collision with root package name */
    private int f50648e;

    /* renamed from: f  reason: collision with root package name */
    private int f50649f;

    private static class b extends s1 {
        private b() {
        }

        /* access modifiers changed from: package-private */
        public int x() {
            return super.u();
        }
    }

    private int d() {
        if (this.f50649f != 0) {
            return this.f50644a.x();
        }
        int[] iArr = this.f50646c;
        int length = (this.f50648e + 1) % iArr.length;
        this.f50648e = length;
        return iArr[length];
    }

    private int e(int i10) {
        int[] iArr = this.f50646c;
        int i11 = this.f50648e;
        int i12 = iArr[i11];
        if (i10 == 0) {
            return i12;
        }
        int i13 = iArr[(i11 + 1) % iArr.length];
        return (i13 >>> (32 - i10)) | (i12 << i10);
    }

    private void f() {
        int i10 = 0;
        this.f50645b = 0;
        while (true) {
            int[] iArr = this.f50646c;
            if (i10 < iArr.length - 1) {
                iArr[i10] = this.f50644a.x();
                i10++;
            } else {
                this.f50648e = iArr.length - 1;
                this.f50649f = 3;
                return;
            }
        }
    }

    private void g() {
        int i10 = (this.f50649f + 1) % 4;
        this.f50649f = i10;
        if (i10 == 0) {
            this.f50646c[this.f50648e] = this.f50644a.x();
            this.f50648e = (this.f50648e + 1) % this.f50646c.length;
        }
    }

    private void h(int i10) {
        this.f50645b = e(i10) ^ this.f50645b;
    }

    public void a(k kVar) {
        this.f50644a.a(true, kVar);
        this.f50647d = (s1) this.f50644a.copy();
        f();
    }

    public String b() {
        return "Zuc128Mac";
    }

    public int c() {
        return 4;
    }

    public int doFinal(byte[] bArr, int i10) {
        g();
        int e10 = this.f50645b ^ e(this.f50649f * 8);
        this.f50645b = e10;
        int d10 = e10 ^ d();
        this.f50645b = d10;
        s1.r(d10, bArr, i10);
        reset();
        return c();
    }

    public void reset() {
        s1 s1Var = this.f50647d;
        if (s1Var != null) {
            this.f50644a.i(s1Var);
        }
        f();
    }

    public void update(byte b10) {
        g();
        int i10 = this.f50649f * 8;
        int i11 = 128;
        int i12 = 0;
        while (i11 > 0) {
            if ((b10 & i11) != 0) {
                h(i10 + i12);
            }
            i11 >>= 1;
            i12++;
        }
    }

    public void update(byte[] bArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            update(bArr[i10 + i12]);
        }
    }
}
