package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.digests.e;
import org.bouncycastle.crypto.digests.r0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.m0;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.a;
import org.xbill.DNS.WKSRecord;

public class n implements a0, m0 {

    /* renamed from: g  reason: collision with root package name */
    private static final byte[] f50575g = new byte[100];

    /* renamed from: a  reason: collision with root package name */
    private final e f50576a;

    /* renamed from: b  reason: collision with root package name */
    private final int f50577b;

    /* renamed from: c  reason: collision with root package name */
    private final int f50578c;

    /* renamed from: d  reason: collision with root package name */
    private byte[] f50579d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f50580e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f50581f;

    public n(int i10, byte[] bArr) {
        this.f50576a = new e(i10, Strings.i("KMAC"), bArr);
        this.f50577b = i10;
        this.f50578c = (i10 * 2) / 8;
    }

    private void d(byte[] bArr, int i10) {
        byte[] c10 = r0.c((long) i10);
        update(c10, 0, c10.length);
        byte[] i11 = i(bArr);
        update(i11, 0, i11.length);
        int length = i10 - ((c10.length + i11.length) % i10);
        if (length > 0 && length != i10) {
            while (true) {
                byte[] bArr2 = f50575g;
                if (length > bArr2.length) {
                    update(bArr2, 0, bArr2.length);
                    length -= bArr2.length;
                } else {
                    update(bArr2, 0, length);
                    return;
                }
            }
        }
    }

    private static byte[] i(byte[] bArr) {
        return a.B(r0.c((long) (bArr.length * 8)), bArr);
    }

    public void a(k kVar) throws IllegalArgumentException {
        this.f50579d = a.p(((n1) kVar).a());
        this.f50580e = true;
        reset();
    }

    public String b() {
        return "KMAC" + this.f50576a.b().substring(6);
    }

    public int c() {
        return this.f50578c;
    }

    public int doFinal(byte[] bArr, int i10) throws DataLengthException, IllegalStateException {
        if (this.f50581f) {
            if (this.f50580e) {
                byte[] d10 = r0.d((long) (c() * 8));
                this.f50576a.update(d10, 0, d10.length);
            } else {
                throw new IllegalStateException("KMAC not initialized");
            }
        }
        int g10 = this.f50576a.g(bArr, i10, c());
        reset();
        return g10;
    }

    public int e() {
        return this.f50578c;
    }

    public int f(byte[] bArr, int i10, int i11) {
        if (this.f50581f) {
            if (this.f50580e) {
                byte[] d10 = r0.d(0);
                this.f50576a.update(d10, 0, d10.length);
                this.f50581f = false;
            } else {
                throw new IllegalStateException("KMAC not initialized");
            }
        }
        return this.f50576a.f(bArr, i10, i11);
    }

    public int g(byte[] bArr, int i10, int i11) {
        if (this.f50581f) {
            if (this.f50580e) {
                byte[] d10 = r0.d((long) (i11 * 8));
                this.f50576a.update(d10, 0, d10.length);
            } else {
                throw new IllegalStateException("KMAC not initialized");
            }
        }
        int g10 = this.f50576a.g(bArr, i10, i11);
        reset();
        return g10;
    }

    public int h() {
        return this.f50576a.h();
    }

    public void reset() {
        this.f50576a.reset();
        byte[] bArr = this.f50579d;
        if (bArr != null) {
            d(bArr, this.f50577b == 128 ? 168 : WKSRecord.Service.PROFILE);
        }
        this.f50581f = true;
    }

    public void update(byte b10) throws IllegalStateException {
        if (this.f50580e) {
            this.f50576a.update(b10);
            return;
        }
        throw new IllegalStateException("KMAC not initialized");
    }

    public void update(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalStateException {
        if (this.f50580e) {
            this.f50576a.update(bArr, i10, i11);
            return;
        }
        throw new IllegalStateException("KMAC not initialized");
    }
}
