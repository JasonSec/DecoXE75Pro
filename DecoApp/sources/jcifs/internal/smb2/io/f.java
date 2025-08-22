package jcifs.internal.smb2.io;

import jcifs.internal.SMBProtocolDecodingException;
import jcifs.internal.smb2.d;
import tl.g;
import wl.a;

public class f extends d {

    /* renamed from: n1  reason: collision with root package name */
    private int f91454n1;

    /* renamed from: o1  reason: collision with root package name */
    private int f91455o1;

    public f(g gVar) {
        super(gVar);
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) throws SMBProtocolDecodingException {
        if (a.a(bArr, i10) == 17) {
            int i11 = i10 + 4;
            this.f91454n1 = a.b(bArr, i11);
            int i12 = i11 + 4;
            this.f91455o1 = a.b(bArr, i12);
            return ((i12 + 4) + 4) - i10;
        }
        throw new SMBProtocolDecodingException("Expected structureSize = 17");
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        return 0;
    }

    public final int i1() {
        return this.f91454n1;
    }

    public final int j1() {
        return this.f91455o1;
    }
}
