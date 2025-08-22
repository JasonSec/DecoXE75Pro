package jcifs.internal.smb1.com;

import jcifs.internal.SMBProtocolDecodingException;
import jcifs.internal.smb1.c;
import tl.g;
import wl.a;

public class w extends c {

    /* renamed from: t1  reason: collision with root package name */
    private long f91172t1;

    public w(g gVar) {
        super(gVar);
    }

    /* access modifiers changed from: protected */
    public int K0(byte[] bArr, int i10) throws SMBProtocolDecodingException {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int M0(byte[] bArr, int i10) {
        this.f91172t1 = (long) a.b(bArr, i10);
        return 4;
    }

    /* access modifiers changed from: protected */
    public int a1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int c1(byte[] bArr, int i10) {
        return 0;
    }

    public long f1() {
        return this.f91172t1;
    }
}
