package vl;

import jcifs.internal.SMBProtocolDecodingException;
import wl.a;

public class h implements g {

    /* renamed from: j0  reason: collision with root package name */
    private long f98411j0;

    public long a() {
        return this.f98411j0;
    }

    public byte e() {
        return 6;
    }

    public int f(byte[] bArr, int i10, int i11) throws SMBProtocolDecodingException {
        this.f98411j0 = a.c(bArr, i10);
        return 8;
    }

    public int p(byte[] bArr, int i10) {
        a.h(this.f98411j0, bArr, i10);
        return 8;
    }

    public int size() {
        return 8;
    }

    public String toString() {
        return new String("SmbQueryFileInternalInfo[indexNumber=" + this.f98411j0 + "]");
    }
}
