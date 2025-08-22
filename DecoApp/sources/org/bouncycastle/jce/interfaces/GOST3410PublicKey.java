package org.bouncycastle.jce.interfaces;

import java.math.BigInteger;
import java.security.PublicKey;
import to.e;

public interface GOST3410PublicKey extends e, PublicKey {
    BigInteger getY();
}
