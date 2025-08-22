package org.bouncycastle.crypto.digests;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.m0;
import org.bouncycastle.crypto.s;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.a;

public class x implements m0, s {

    /* renamed from: k  reason: collision with root package name */
    private static final byte[] f34579k = Strings.i("ParallelHash");

    /* renamed from: a  reason: collision with root package name */
    private final e f34580a;

    /* renamed from: b  reason: collision with root package name */
    private final e f34581b;

    /* renamed from: c  reason: collision with root package name */
    private final int f34582c;

    /* renamed from: d  reason: collision with root package name */
    private final int f34583d;

    /* renamed from: e  reason: collision with root package name */
    private final int f34584e;

    /* renamed from: f  reason: collision with root package name */
    private final byte[] f34585f;

    /* renamed from: g  reason: collision with root package name */
    private final byte[] f34586g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f34587h;

    /* renamed from: i  reason: collision with root package name */
    private int f34588i;

    /* renamed from: j  reason: collision with root package name */
    private int f34589j;

    public x(int i10, byte[] bArr, int i11) {
        this(i10, bArr, i11, i10 * 2);
    }

    public x(int i10, byte[] bArr, int i11, int i12) {
        this.f34580a = new e(i10, f34579k, bArr);
        this.f34581b = new e(i10, new byte[0], new byte[0]);
        this.f34582c = i10;
        this.f34584e = i11;
        this.f34583d = (i12 + 7) / 8;
        this.f34585f = new byte[i11];
        this.f34586g = new byte[((i10 * 2) / 8)];
        reset();
    }

    public x(x xVar) {
        this.f34580a = new e(xVar.f34580a);
        this.f34581b = new e(xVar.f34581b);
        this.f34582c = xVar.f34582c;
        this.f34584e = xVar.f34584e;
        this.f34583d = xVar.f34583d;
        this.f34585f = a.p(xVar.f34585f);
        this.f34586g = a.p(xVar.f34586g);
    }

    private void a() {
        c(this.f34585f, 0, this.f34589j);
        this.f34589j = 0;
    }

    private void c(byte[] bArr, int i10, int i11) {
        this.f34581b.update(bArr, i10, i11);
        e eVar = this.f34581b;
        byte[] bArr2 = this.f34586g;
        eVar.g(bArr2, 0, bArr2.length);
        e eVar2 = this.f34580a;
        byte[] bArr3 = this.f34586g;
        eVar2.update(bArr3, 0, bArr3.length);
        this.f34588i++;
    }

    private void d(int i10) {
        if (this.f34589j != 0) {
            a();
        }
        byte[] d10 = r0.d((long) this.f34588i);
        byte[] d11 = r0.d((long) (i10 * 8));
        this.f34580a.update(d10, 0, d10.length);
        this.f34580a.update(d11, 0, d11.length);
        this.f34587h = false;
    }

    public String b() {
        return "ParallelHash" + this.f34580a.b().substring(6);
    }

    public int doFinal(byte[] bArr, int i10) throws DataLengthException, IllegalStateException {
        if (this.f34587h) {
            d(this.f34583d);
        }
        int g10 = this.f34580a.g(bArr, i10, e());
        reset();
        return g10;
    }

    public int e() {
        return this.f34583d;
    }

    public int f(byte[] bArr, int i10, int i11) {
        if (this.f34587h) {
            d(0);
        }
        return this.f34580a.f(bArr, i10, i11);
    }

    public int g(byte[] bArr, int i10, int i11) {
        if (this.f34587h) {
            d(this.f34583d);
        }
        int g10 = this.f34580a.g(bArr, i10, i11);
        reset();
        return g10;
    }

    public int h() {
        return this.f34580a.h();
    }

    public void reset() {
        this.f34580a.reset();
        a.n(this.f34585f);
        byte[] c10 = r0.c((long) this.f34584e);
        this.f34580a.update(c10, 0, c10.length);
        this.f34588i = 0;
        this.f34589j = 0;
        this.f34587h = true;
    }

    public void update(byte b10) throws IllegalStateException {
        byte[] bArr = this.f34585f;
        int i10 = this.f34589j;
        int i11 = i10 + 1;
        this.f34589j = i11;
        bArr[i10] = b10;
        if (i11 == bArr.length) {
            a();
        }
    }

    public void update(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalStateException {
        int i12 = 0;
        int max = Math.max(0, i11);
        if (this.f34589j != 0) {
            while (i12 < max) {
                int i13 = this.f34589j;
                byte[] bArr2 = this.f34585f;
                if (i13 == bArr2.length) {
                    break;
                }
                this.f34589j = i13 + 1;
                bArr2[i13] = bArr[i12 + i10];
                i12++;
            }
            if (this.f34589j == this.f34585f.length) {
                a();
            }
        }
        if (i12 < max) {
            while (true) {
                int i14 = max - i12;
                int i15 = this.f34584e;
                if (i14 <= i15) {
                    break;
                }
                c(bArr, i10 + i12, i15);
                i12 += this.f34584e;
            }
        }
        while (i12 < max) {
            update(bArr[i12 + i10]);
            i12++;
        }
    }
}
