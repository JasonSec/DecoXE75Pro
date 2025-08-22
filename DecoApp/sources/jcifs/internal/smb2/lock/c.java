package jcifs.internal.smb2.lock;

import jcifs.internal.SMBProtocolDecodingException;
import jcifs.internal.smb2.d;
import tl.g;
import wl.a;

public class c extends d {
    public c(g gVar) {
        super(gVar);
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) throws SMBProtocolDecodingException {
        if (a.a(bArr, i10) == 4) {
            return 4;
        }
        throw new SMBProtocolDecodingException("Expected structureSize = 4");
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        return 0;
    }
}
