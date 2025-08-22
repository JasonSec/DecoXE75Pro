package org.bouncycastle.jce.interfaces;

import java.math.BigInteger;
import javax.crypto.interfaces.DHPrivateKey;
import to.d;

public interface ElGamalPrivateKey extends d, DHPrivateKey {
    BigInteger getX();
}
