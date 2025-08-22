package vl;

import jcifs.internal.SMBProtocolDecodingException;
import tl.m;
import wl.a;

public class d implements g, m {

    /* renamed from: j0  reason: collision with root package name */
    private long f98397j0;

    public d() {
    }

    public d(long j10) {
        this.f98397j0 = j10;
    }

    public byte e() {
        return 20;
    }

    public int f(byte[] bArr, int i10, int i11) throws SMBProtocolDecodingException {
        this.f98397j0 = a.c(bArr, i10);
        return 8;
    }

    public int p(byte[] bArr, int i10) {
        a.h(this.f98397j0, bArr, i10);
        return 8;
    }

    public int size() {
        return 8;
    }

    public String toString() {
        return new String("EndOfFileInformation[endOfFile=" + this.f98397j0 + "]");
    }
}
