package org.bouncycastle.pqc.crypto.lms;

import java.io.ByteArrayOutputStream;
import org.bouncycastle.util.g;

public class a {

    /* renamed from: a  reason: collision with root package name */
    private final ByteArrayOutputStream f101446a = new ByteArrayOutputStream();

    private a() {
    }

    public static a i() {
        return new a();
    }

    public a a(boolean z10) {
        this.f101446a.write(z10 ? 1 : 0);
        return this;
    }

    public byte[] b() {
        return this.f101446a.toByteArray();
    }

    public a c(g gVar) {
        try {
            this.f101446a.write(gVar.getEncoded());
            return this;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    public a d(byte[] bArr) {
        try {
            this.f101446a.write(bArr);
            return this;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    public a e(byte[] bArr, int i10, int i11) {
        try {
            this.f101446a.write(bArr, i10, i11);
            return this;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    public a f(g[] gVarArr) {
        try {
            for (g encoded : gVarArr) {
                this.f101446a.write(encoded.getEncoded());
            }
            return this;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    public a g(byte[][] bArr) {
        try {
            for (byte[] write : bArr) {
                this.f101446a.write(write);
            }
            return this;
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    public a h(byte[][] bArr, int i10, int i11) {
        while (i10 != i11) {
            try {
                this.f101446a.write(bArr[i10]);
                i10++;
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage(), e10);
            }
        }
        return this;
    }

    public a j(int i10, int i11) {
        while (i11 >= 0) {
            try {
                this.f101446a.write(i10);
                i11--;
            } catch (Exception e10) {
                throw new RuntimeException(e10.getMessage(), e10);
            }
        }
        return this;
    }

    public a k(int i10, int i11) {
        while (this.f101446a.size() < i11) {
            this.f101446a.write(i10);
        }
        return this;
    }

    public a l(int i10) {
        int i11 = i10 & 65535;
        this.f101446a.write((byte) (i11 >>> 8));
        this.f101446a.write((byte) i11);
        return this;
    }

    public a m(int i10) {
        this.f101446a.write((byte) (i10 >>> 24));
        this.f101446a.write((byte) (i10 >>> 16));
        this.f101446a.write((byte) (i10 >>> 8));
        this.f101446a.write((byte) i10);
        return this;
    }

    public a n(long j10) {
        m((int) (j10 >>> 32));
        m((int) j10);
        return this;
    }
}
