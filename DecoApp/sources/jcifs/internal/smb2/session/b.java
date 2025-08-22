package jcifs.internal.smb2.session;

import jcifs.internal.SMBProtocolDecodingException;
import jcifs.internal.smb2.d;
import tl.g;
import wl.a;

public class b extends d {
    public b(g gVar) {
        super(gVar);
    }

    /* access modifiers changed from: protected */
    public int T0(byte[] bArr, int i10) throws SMBProtocolDecodingException {
        if (a.a(bArr, i10) == 4) {
            return 4;
        }
        throw new SMBProtocolDecodingException("Structure size is not 4");
    }

    /* access modifiers changed from: protected */
    public int d1(byte[] bArr, int i10) {
        return 0;
    }
}
