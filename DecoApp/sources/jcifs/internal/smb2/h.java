package jcifs.internal.smb2;

import jcifs.internal.SMBProtocolDecodingException;
import tl.g;
import wl.a;

public class h extends d {
    public h(g gVar) {
        super(gVar);
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) throws SMBProtocolDecodingException {
        if (a.a(bArr, i10) == 4) {
            return i10 - i10;
        }
        throw new SMBProtocolDecodingException("Expected structureSize = 4");
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        return 0;
    }
}
