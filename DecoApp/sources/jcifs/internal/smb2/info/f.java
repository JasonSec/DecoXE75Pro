package jcifs.internal.smb2.info;

import jcifs.internal.SMBProtocolDecodingException;
import jcifs.internal.smb2.d;
import tl.g;
import wl.a;

public class f extends d {
    public f(g gVar) {
        super(gVar);
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) throws SMBProtocolDecodingException {
        if (a.a(bArr, i10) == 2) {
            return 2;
        }
        throw new SMBProtocolDecodingException("Expected structureSize = 2");
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        return 0;
    }
}
