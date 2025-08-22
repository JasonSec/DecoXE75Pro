package org.bouncycastle.jcajce;

import org.bouncycastle.crypto.i;

public class PBKDF1Key implements PBKDFKey {
    private final i converter;
    private final char[] password;

    public PBKDF1Key(char[] cArr, i iVar) {
        char[] cArr2 = new char[cArr.length];
        this.password = cArr2;
        this.converter = iVar;
        System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
    }

    public String getAlgorithm() {
        return "PBKDF1";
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
