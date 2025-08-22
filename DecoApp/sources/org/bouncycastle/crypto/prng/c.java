package org.bouncycastle.crypto.prng;

import org.bouncycastle.crypto.s;
import org.bouncycastle.util.a;

public class c implements g {

    /* renamed from: f  reason: collision with root package name */
    private static long f51200f = 10;

    /* renamed from: a  reason: collision with root package name */
    private long f51201a;

    /* renamed from: b  reason: collision with root package name */
    private long f51202b = 1;

    /* renamed from: c  reason: collision with root package name */
    private s f51203c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f51204d;

    /* renamed from: e  reason: collision with root package name */
    private byte[] f51205e;

    public c(s sVar) {
        this.f51203c = sVar;
        this.f51205e = new byte[sVar.e()];
        this.f51204d = new byte[sVar.e()];
        this.f51201a = 1;
    }

    private void e() {
        h(this.f51205e);
        long j10 = this.f51202b;
        this.f51202b = 1 + j10;
        f(j10);
        g(this.f51205e);
    }

    private void f(long j10) {
        for (int i10 = 0; i10 != 8; i10++) {
            this.f51203c.update((byte) ((int) j10));
            j10 >>>= 8;
        }
    }

    private void g(byte[] bArr) {
        this.f51203c.doFinal(bArr, 0);
    }

    private void h(byte[] bArr) {
        this.f51203c.update(bArr, 0, bArr.length);
    }

    private void i() {
        long j10 = this.f51201a;
        this.f51201a = 1 + j10;
        f(j10);
        h(this.f51204d);
        h(this.f51205e);
        g(this.f51204d);
        if (this.f51201a % f51200f == 0) {
            e();
        }
    }

    public void a(byte[] bArr) {
        synchronized (this) {
            if (!a.F0(bArr)) {
                h(bArr);
            }
            h(this.f51205e);
            g(this.f51205e);
        }
    }

    public void b(byte[] bArr) {
        c(bArr, 0, bArr.length);
    }

    public void c(byte[] bArr, int i10, int i11) {
        synchronized (this) {
            i();
            int i12 = i11 + i10;
            int i13 = 0;
            while (i10 != i12) {
                if (i13 == this.f51204d.length) {
                    i();
                    i13 = 0;
                }
                bArr[i10] = this.f51204d[i13];
                i10++;
                i13++;
            }
        }
    }

    public void d(long j10) {
        synchronized (this) {
            f(j10);
            h(this.f51205e);
            g(this.f51205e);
        }
    }
}
