package org.bouncycastle.jcajce.spec;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.security.spec.EncodedKeySpec;
import org.bouncycastle.util.Strings;
import org.bouncycastle.util.a;

public class p extends EncodedKeySpec {

    /* renamed from: b  reason: collision with root package name */
    private static final String[] f99490b = {"ssh-rsa", "ssh-ed25519", "ssh-dss"};

    /* renamed from: a  reason: collision with root package name */
    private final String f99491a;

    public p(byte[] bArr) {
        super(bArr);
        int i10 = 0;
        int i11 = (((bArr[0] & 255) << BinaryMemcacheOpcodes.FLUSHQ) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) + 4;
        if (i11 < bArr.length) {
            String c10 = Strings.c(a.W(bArr, 4, i11));
            this.f99491a = c10;
            if (!c10.startsWith("ecdsa")) {
                while (true) {
                    String[] strArr = f99490b;
                    if (i10 >= strArr.length) {
                        throw new IllegalArgumentException("unrecognised public key type " + this.f99491a);
                    } else if (!strArr[i10].equals(this.f99491a)) {
                        i10++;
                    } else {
                        return;
                    }
                }
            }
        } else {
            throw new IllegalArgumentException("invalid public key blob: type field longer than blob");
        }
    }

    public String a() {
        return this.f99491a;
    }

    public String getFormat() {
        return "OpenSSH";
    }
}
