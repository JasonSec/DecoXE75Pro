package org.bouncycastle.jce.interfaces;

import java.math.BigInteger;
import java.security.PrivateKey;
import to.e;

public interface GOST3410PrivateKey extends e, PrivateKey {
    BigInteger getX();
}
