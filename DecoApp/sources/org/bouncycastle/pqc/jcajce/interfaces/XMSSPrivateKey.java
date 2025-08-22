package org.bouncycastle.pqc.jcajce.interfaces;

import bp.c;
import java.security.PrivateKey;

public interface XMSSPrivateKey extends c, PrivateKey {
    XMSSPrivateKey extractKeyShard(int i10);

    long getIndex();

    long getUsagesRemaining();
}
