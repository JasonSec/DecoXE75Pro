package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;
import org.bouncycastle.util.g;
import org.bouncycastle.util.o;

public final class y extends v implements j0, g {

    /* renamed from: c  reason: collision with root package name */
    private final w f102091c;

    /* renamed from: d  reason: collision with root package name */
    private final int f102092d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f102093e;

    /* renamed from: f  reason: collision with root package name */
    private final byte[] f102094f;

    public static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final w f102095a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public byte[] f102096b = null;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public byte[] f102097c = null;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public byte[] f102098d = null;

        public b(w wVar) {
            this.f102095a = wVar;
        }

        public y e() {
            return new y(this);
        }

        public b f(byte[] bArr) {
            this.f102098d = k0.d(bArr);
            return this;
        }

        public b g(byte[] bArr) {
            this.f102097c = k0.d(bArr);
            return this;
        }

        public b h(byte[] bArr) {
            this.f102096b = k0.d(bArr);
            return this;
        }
    }

    private y(b bVar) {
        super(false, bVar.f102095a.e());
        w a10 = bVar.f102095a;
        this.f102091c = a10;
        if (a10 != null) {
            int g10 = a10.g();
            byte[] b10 = bVar.f102098d;
            if (b10 == null) {
                if (a10.d() != null) {
                    this.f102092d = a10.d().a();
                } else {
                    this.f102092d = 0;
                }
                byte[] c10 = bVar.f102096b;
                if (c10 == null) {
                    this.f102093e = new byte[g10];
                } else if (c10.length == g10) {
                    this.f102093e = c10;
                } else {
                    throw new IllegalArgumentException("length of root must be equal to length of digest");
                }
                byte[] d10 = bVar.f102097c;
                if (d10 == null) {
                    this.f102094f = new byte[g10];
                } else if (d10.length == g10) {
                    this.f102094f = d10;
                } else {
                    throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
                }
            } else if (b10.length == g10 + g10) {
                this.f102092d = 0;
                this.f102093e = k0.i(b10, 0, g10);
                this.f102094f = k0.i(b10, g10 + 0, g10);
            } else if (b10.length == g10 + 4 + g10) {
                this.f102092d = o.a(b10, 0);
                this.f102093e = k0.i(b10, 4, g10);
                this.f102094f = k0.i(b10, 4 + g10, g10);
            } else {
                throw new IllegalArgumentException("public key has wrong size");
            }
        } else {
            throw new NullPointerException("params == null");
        }
    }

    public w g() {
        return this.f102091c;
    }

    public byte[] getEncoded() throws IOException {
        return r();
    }

    public byte[] h() {
        return k0.d(this.f102094f);
    }

    public byte[] i() {
        return k0.d(this.f102093e);
    }

    public byte[] r() {
        byte[] bArr;
        int g10 = this.f102091c.g();
        int i10 = this.f102092d;
        int i11 = 0;
        if (i10 != 0) {
            bArr = new byte[(g10 + 4 + g10)];
            o.h(i10, bArr, 0);
            i11 = 4;
        } else {
            bArr = new byte[(g10 + g10)];
        }
        k0.f(bArr, this.f102093e, i11);
        k0.f(bArr, this.f102094f, i11 + g10);
        return bArr;
    }
}
