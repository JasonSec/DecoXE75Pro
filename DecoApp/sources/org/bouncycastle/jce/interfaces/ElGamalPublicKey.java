package org.bouncycastle.jce.interfaces;

import java.math.BigInteger;
import javax.crypto.interfaces.DHPublicKey;
import to.d;

public interface ElGamalPublicKey extends d, DHPublicKey {
    BigInteger getY();
}
