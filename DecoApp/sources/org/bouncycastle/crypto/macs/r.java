package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.util.o;

public class r extends s {
    public r() {
    }

    public r(int i10, int i11) {
        super(i10, i11);
    }

    public String b() {
        return "SipHash128-" + this.f50617a + "-" + this.f50618b;
    }

    public int c() {
        return 16;
    }

    public int doFinal(byte[] bArr, int i10) throws DataLengthException, IllegalStateException {
        long j10 = this.f50625i;
        int i11 = this.f50626j;
        this.f50625i = ((j10 >>> ((7 - i11) << 3)) >>> 8) | ((((long) ((this.f50627k << 3) + i11)) & 255) << 56);
        f();
        this.f50623g ^= 238;
        d(this.f50618b);
        long j11 = this.f50621e;
        long j12 = this.f50622f;
        long j13 = ((j11 ^ j12) ^ this.f50623g) ^ this.f50624h;
        this.f50622f = j12 ^ 221;
        d(this.f50618b);
        reset();
        o.F(j13, bArr, i10);
        o.F(((this.f50621e ^ this.f50622f) ^ this.f50623g) ^ this.f50624h, bArr, i10 + 8);
        return 16;
    }

    public long e() throws DataLengthException, IllegalStateException {
        throw new UnsupportedOperationException("doFinal() is not supported");
    }

    public void reset() {
        super.reset();
        this.f50622f ^= 238;
    }
}
