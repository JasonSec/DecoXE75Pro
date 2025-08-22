package org.bouncycastle.jce.interfaces;

import java.math.BigInteger;
import java.security.PrivateKey;
import to.b;

public interface ECPrivateKey extends b, PrivateKey {
    BigInteger getD();
}
