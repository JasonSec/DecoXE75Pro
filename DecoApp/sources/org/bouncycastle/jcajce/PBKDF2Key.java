package org.bouncycastle.jcajce;

import org.bouncycastle.crypto.i;
import org.bouncycastle.util.a;

public class PBKDF2Key implements PBKDFKey {
    private final i converter;
    private final char[] password;

    public PBKDF2Key(char[] cArr, i iVar) {
        this.password = a.r(cArr);
        this.converter = iVar;
    }

    public String getAlgorithm() {
        return "PBKDF2";
    }

    public byte[] getEncoded() {
        return this.converter.convert(this.password);
    }

    public String getFormat() {
        return this.converter.getType();
    }

    public char[] getPassword() {
        return this.password;
    }
}
