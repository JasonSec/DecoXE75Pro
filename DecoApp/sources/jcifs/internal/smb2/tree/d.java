package jcifs.internal.smb2.tree;

import jcifs.internal.SMBProtocolDecodingException;
import tl.g;
import wl.a;

public class d extends jcifs.internal.smb2.d {
    public d(g gVar) {
        super(gVar);
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) throws SMBProtocolDecodingException {
        if (a.a(bArr, i10) == 4) {
            return 4;
        }
        throw new SMBProtocolDecodingException("Structure size != 4");
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        return 0;
    }
}
