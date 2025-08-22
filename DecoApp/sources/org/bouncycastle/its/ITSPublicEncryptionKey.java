package org.bouncycastle.its;

import org.bouncycastle.oer.its.a2;
import org.bouncycastle.oer.its.d1;

public class ITSPublicEncryptionKey {

    /* renamed from: a  reason: collision with root package name */
    protected final d1 f16354a;

    public enum symmAlgorithm {
        aes128Ccm(a2.f100578e.e0());
        
        private final int tagValue;

        private symmAlgorithm(int i10) {
            this.tagValue = i10;
        }
    }

    public ITSPublicEncryptionKey(d1 d1Var) {
        this.f16354a = d1Var;
    }

    public d1 a() {
        return this.f16354a;
    }
}
