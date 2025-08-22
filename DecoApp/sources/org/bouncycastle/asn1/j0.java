package org.bouncycastle.asn1;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public class j0 {

    /* renamed from: a  reason: collision with root package name */
    private final InputStream f96490a;

    /* renamed from: b  reason: collision with root package name */
    private final int f96491b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[][] f96492c;

    public j0(InputStream inputStream) {
        this(inputStream, n3.a(inputStream));
    }

    public j0(InputStream inputStream, int i10) {
        this(inputStream, i10, new byte[11][]);
    }

    j0(InputStream inputStream, int i10, byte[][] bArr) {
        this.f96490a = inputStream;
        this.f96491b = i10;
        this.f96492c = bArr;
    }

    public j0(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), bArr.length);
    }

    private void l(boolean z10) {
        InputStream inputStream = this.f96490a;
        if (inputStream instanceof i3) {
            ((i3) inputStream).g(z10);
        }
    }

    /* access modifiers changed from: package-private */
    public h a(int i10) throws IOException {
        boolean z10 = false;
        l(false);
        int x10 = s.x(this.f96490a, i10);
        int q10 = s.q(this.f96490a, this.f96491b, x10 == 3 || x10 == 4 || x10 == 16 || x10 == 17 || x10 == 8);
        if (q10 >= 0) {
            g3 g3Var = new g3(this.f96490a, q10, this.f96491b);
            if ((i10 & p1.f96724s4) == 0) {
                return g(x10, g3Var);
            }
            j0 j0Var = new j0(g3Var, g3Var.a(), this.f96492c);
            int i11 = i10 & 192;
            if (i11 == 0) {
                return j0Var.d(x10);
            }
            if ((i10 & 32) != 0) {
                z10 = true;
            }
            return 64 == i11 ? (t2) j0Var.b(i11, x10, z10) : new e3(i11, x10, z10, j0Var);
        } else if ((i10 & 32) != 0) {
            j0 j0Var2 = new j0(new i3(this.f96490a, this.f96491b), this.f96491b, this.f96492c);
            int i12 = i10 & 192;
            return i12 != 0 ? 64 == i12 ? new z0(x10, j0Var2) : new o1(i12, x10, j0Var2) : j0Var2.e(x10);
        } else {
            throw new IOException("indefinite-length primitive encoding encountered");
        }
    }

    /* access modifiers changed from: package-private */
    public c0 b(int i10, int i11, boolean z10) throws IOException {
        return !z10 ? n0.b0(i10, i11, ((g3) this.f96490a).h()) : n0.Z(i10, i11, k());
    }

    /* access modifiers changed from: package-private */
    public c0 c(int i10, int i11) throws IOException {
        return n0.a0(i10, i11, k());
    }

    /* access modifiers changed from: package-private */
    public h d(int i10) throws IOException {
        if (i10 == 3) {
            return new b1(this);
        }
        if (i10 == 4) {
            return new g1(this);
        }
        if (i10 == 8) {
            return new w1(this);
        }
        if (i10 == 16) {
            return new a3(this);
        }
        if (i10 == 17) {
            return new c3(this);
        }
        throw new ASN1Exception("unknown DL object encountered: 0x" + Integer.toHexString(i10));
    }

    /* access modifiers changed from: package-private */
    public h e(int i10) throws IOException {
        if (i10 == 3) {
            return new b1(this);
        }
        if (i10 == 4) {
            return new g1(this);
        }
        if (i10 == 8) {
            return new w1(this);
        }
        if (i10 == 16) {
            return new k1(this);
        }
        if (i10 == 17) {
            return new m1(this);
        }
        throw new ASN1Exception("unknown BER object encountered: 0x" + Integer.toHexString(i10));
    }

    /* access modifiers changed from: package-private */
    public h f(int i10) throws IOException {
        return g(i10, (g3) this.f96490a);
    }

    /* access modifiers changed from: package-private */
    public h g(int i10, g3 g3Var) throws IOException {
        if (i10 == 3) {
            return new v2(g3Var);
        }
        if (i10 == 4) {
            return new g2(g3Var);
        }
        if (i10 == 8) {
            throw new ASN1Exception("externals must use constructed encoding (see X.690 8.18)");
        } else if (i10 == 16) {
            throw new ASN1Exception("sets must use constructed encoding (see X.690 8.11.1/8.12.1)");
        } else if (i10 != 17) {
            try {
                return s.g(i10, g3Var, this.f96492c);
            } catch (IllegalArgumentException e10) {
                throw new ASN1Exception("corrupted stream detected", e10);
            }
        } else {
            throw new ASN1Exception("sequences must use constructed encoding (see X.690 8.9.1/8.10.1)");
        }
    }

    /* access modifiers changed from: package-private */
    public h h(int i10) throws IOException {
        if (i10 < 0 || i10 > 30) {
            throw new IllegalArgumentException("invalid universal tag number: " + i10);
        }
        int read = this.f96490a.read();
        if (read < 0) {
            return null;
        }
        if ((read & -33) == i10) {
            return a(read);
        }
        throw new IOException("unexpected identifier encountered: " + read);
    }

    /* access modifiers changed from: package-private */
    public o0 i() throws IOException {
        int read = this.f96490a.read();
        if (read < 0) {
            return null;
        }
        if ((read & 192) != 0) {
            return (o0) a(read);
        }
        throw new ASN1Exception("no tagged object found");
    }

    public h j() throws IOException {
        int read = this.f96490a.read();
        if (read < 0) {
            return null;
        }
        return a(read);
    }

    /* access modifiers changed from: package-private */
    public i k() throws IOException {
        int read = this.f96490a.read();
        if (read < 0) {
            return new i(0);
        }
        i iVar = new i();
        do {
            h a10 = a(read);
            iVar.a(a10 instanceof h3 ? ((h3) a10).k() : a10.o());
            read = this.f96490a.read();
        } while (read >= 0);
        return iVar;
    }
}
