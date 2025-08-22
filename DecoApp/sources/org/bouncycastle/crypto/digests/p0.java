package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.m0;
import org.bouncycastle.crypto.s;
import org.bouncycastle.util.Strings;

public class p0 implements m0, s {

    /* renamed from: e  reason: collision with root package name */
    private static final byte[] f34476e = Strings.i("TupleHash");

    /* renamed from: a  reason: collision with root package name */
    private final e f34477a;

    /* renamed from: b  reason: collision with root package name */
    private final int f34478b;

    /* renamed from: c  reason: collision with root package name */
    private final int f34479c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f34480d;

    public p0(int i10, byte[] bArr) {
        this(i10, bArr, i10 * 2);
    }

    public p0(int i10, byte[] bArr, int i11) {
        this.f34477a = new e(i10, f34476e, bArr);
        this.f34478b = i10;
        this.f34479c = (i11 + 7) / 8;
        reset();
    }

    public p0(p0 p0Var) {
        e eVar = new e(p0Var.f34477a);
        this.f34477a = eVar;
        int i10 = eVar.f34486e;
        this.f34478b = i10;
        this.f34479c = (i10 * 2) / 8;
        this.f34480d = p0Var.f34480d;
    }

    private void a(int i10) {
        byte[] d10 = r0.d(((long) i10) * 8);
        this.f34477a.update(d10, 0, d10.length);
        this.f34480d = false;
    }

    public String b() {
        return "TupleHash" + this.f34477a.b().substring(6);
    }

    public int doFinal(byte[] bArr, int i10) throws DataLengthException, IllegalStateException {
        if (this.f34480d) {
            a(e());
        }
        int g10 = this.f34477a.g(bArr, i10, e());
        reset();
        return g10;
    }

    public int e() {
        return this.f34479c;
    }

    public int f(byte[] bArr, int i10, int i11) {
        if (this.f34480d) {
            a(0);
        }
        return this.f34477a.f(bArr, i10, i11);
    }

    public int g(byte[] bArr, int i10, int i11) {
        if (this.f34480d) {
            a(e());
        }
        int g10 = this.f34477a.g(bArr, i10, i11);
        reset();
        return g10;
    }

    public int h() {
        return this.f34477a.h();
    }

    public void reset() {
        this.f34477a.reset();
        this.f34480d = true;
    }

    public void update(byte b10) throws IllegalStateException {
        byte[] a10 = r0.a(b10);
        this.f34477a.update(a10, 0, a10.length);
    }

    public void update(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalStateException {
        byte[] b10 = r0.b(bArr, i10, i11);
        this.f34477a.update(b10, 0, b10.length);
    }
}
