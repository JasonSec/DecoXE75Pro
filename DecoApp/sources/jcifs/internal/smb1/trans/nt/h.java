package jcifs.internal.smb1.trans.nt;

import jcifs.internal.smb1.trans.b;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.g;
import wl.a;

public abstract class h extends b {
    private static final Logger S1 = LoggerFactory.getLogger((Class<?>) h.class);

    protected h(g gVar) {
        super(gVar);
    }

    /* access modifiers changed from: protected */
    public int M0(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        bArr[i10] = 0;
        int i12 = i11 + 1;
        bArr[i11] = 0;
        int i13 = i12 + 1;
        bArr[i12] = 0;
        int b10 = a.b(bArr, i13);
        this.f91215x1 = b10;
        if (this.G1 == 0) {
            this.G1 = b10;
        }
        int i14 = i13 + 4;
        this.f91216y1 = a.b(bArr, i14);
        int i15 = i14 + 4;
        this.f91217z1 = a.b(bArr, i15);
        int i16 = i15 + 4;
        this.A1 = a.b(bArr, i16);
        int i17 = i16 + 4;
        this.B1 = a.b(bArr, i17);
        int i18 = i17 + 4;
        q1(a.b(bArr, i18));
        int i19 = i18 + 4;
        this.C1 = a.b(bArr, i19);
        int i20 = i19 + 4;
        this.D1 = a.b(bArr, i20);
        int i21 = i20 + 4;
        byte b11 = bArr[i21] & 255;
        this.E1 = b11;
        int i22 = i21 + 2;
        if (b11 != 0) {
            Logger logger = S1;
            if (logger.isDebugEnabled()) {
                logger.debug("setupCount is not zero: " + this.E1);
            }
        }
        return i22 - i10;
    }
}
