package org.bouncycastle.jcajce.spec;

import java.security.spec.EncodedKeySpec;

public class o extends EncodedKeySpec {

    /* renamed from: a  reason: collision with root package name */
    private final String f99489a;

    public o(byte[] bArr) {
        super(bArr);
        String str;
        byte b10 = bArr[0];
        if (b10 == 48) {
            str = "ASN.1";
        } else if (b10 == 111) {
            str = "OpenSSH";
        } else {
            throw new IllegalArgumentException("unknown byte encoding");
        }
        this.f99489a = str;
    }

    public String getFormat() {
        return this.f99489a;
    }
}
