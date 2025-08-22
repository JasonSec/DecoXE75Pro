package org.bouncycastle.pqc.crypto.xmss;

import java.io.IOException;
import org.bouncycastle.util.g;
import org.bouncycastle.util.o;

public final class f0 extends r implements j0, g {

    /* renamed from: g  reason: collision with root package name */
    private final d0 f101983g;

    /* renamed from: h  reason: collision with root package name */
    private final int f101984h;

    /* renamed from: i  reason: collision with root package name */
    private final byte[] f101985i;

    /* renamed from: j  reason: collision with root package name */
    private final byte[] f101986j;

    public static class b {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final d0 f101987a;
        /* access modifiers changed from: private */

        /* renamed from: b  reason: collision with root package name */
        public byte[] f101988b = null;
        /* access modifiers changed from: private */

        /* renamed from: c  reason: collision with root package name */
        public byte[] f101989c = null;
        /* access modifiers changed from: private */

        /* renamed from: d  reason: collision with root package name */
        public byte[] f101990d = null;

        public b(d0 d0Var) {
            this.f101987a = d0Var;
        }

        public f0 e() {
            return new f0(this);
        }

        public b f(byte[] bArr) {
            this.f101990d = k0.d(bArr);
            return this;
        }

        public b g(byte[] bArr) {
            this.f101989c = k0.d(bArr);
            return this;
        }

        public b h(byte[] bArr) {
            this.f101988b = k0.d(bArr);
            return this;
        }
    }

    private f0(b bVar) {
        super(false, bVar.f101987a.f());
        d0 a10 = bVar.f101987a;
        this.f101983g = a10;
        if (a10 != null) {
            int h10 = a10.h();
            byte[] b10 = bVar.f101990d;
            if (b10 == null) {
                if (a10.e() != null) {
                    this.f101984h = a10.e().a();
                } else {
                    this.f101984h = 0;
                }
                byte[] c10 = bVar.f101988b;
                if (c10 == null) {
                    this.f101985i = new byte[h10];
                } else if (c10.length == h10) {
                    this.f101985i = c10;
                } else {
                    throw new IllegalArgumentException("length of root must be equal to length of digest");
                }
                byte[] d10 = bVar.f101989c;
                if (d10 == null) {
                    this.f101986j = new byte[h10];
                } else if (d10.length == h10) {
                    this.f101986j = d10;
                } else {
                    throw new IllegalArgumentException("length of publicSeed must be equal to length of digest");
                }
            } else if (b10.length == h10 + h10) {
                this.f101984h = 0;
                this.f101985i = k0.i(b10, 0, h10);
                this.f101986j = k0.i(b10, h10 + 0, h10);
            } else if (b10.length == h10 + 4 + h10) {
                this.f101984h = o.a(b10, 0);
                this.f101985i = k0.i(b10, 4, h10);
                this.f101986j = k0.i(b10, 4 + h10, h10);
            } else {
                throw new IllegalArgumentException("public key has wrong size");
            }
        } else {
            throw new NullPointerException("params == null");
        }
    }

    public d0 g() {
        return this.f101983g;
    }

    public byte[] getEncoded() throws IOException {
        return r();
    }

    public byte[] h() {
        return k0.d(this.f101986j);
    }

    public byte[] i() {
        return k0.d(this.f101985i);
    }

    public byte[] r() {
        byte[] bArr;
        int h10 = this.f101983g.h();
        int i10 = this.f101984h;
        int i11 = 0;
        if (i10 != 0) {
            bArr = new byte[(h10 + 4 + h10)];
            o.h(i10, bArr, 0);
            i11 = 4;
        } else {
            bArr = new byte[(h10 + h10)];
        }
        k0.f(bArr, this.f101985i, i11);
        k0.f(bArr, this.f101986j, i11 + h10);
        return bArr;
    }
}
