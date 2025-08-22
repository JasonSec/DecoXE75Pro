package org.bouncycastle.pqc.jcajce.interfaces;

import bp.d;
import java.security.PrivateKey;

public interface XMSSMTPrivateKey extends d, PrivateKey {
    XMSSMTPrivateKey extractKeyShard(int i10);

    long getIndex();

    long getUsagesRemaining();
}
