package org.bouncycastle.jcajce.provider.symmetric.util;

import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.interfaces.PBEKey;
import javax.crypto.spec.PBEKeySpec;
import javax.security.auth.Destroyable;
import org.bouncycastle.asn1.y;
import org.bouncycastle.crypto.c0;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.util.a;

public class BCPBEKey implements PBEKey, Destroyable {
    String algorithm;
    int digest;
    private final AtomicBoolean hasBeenDestroyed = new AtomicBoolean(false);
    private final int iterationCount;
    int ivSize;
    int keySize;
    y oid;
    private final k param;
    private final char[] password;
    private final byte[] salt;
    boolean tryWrong = false;
    int type;

    public BCPBEKey(String str, y yVar, int i10, int i11, int i12, int i13, PBEKeySpec pBEKeySpec, k kVar) {
        this.algorithm = str;
        this.oid = yVar;
        this.type = i10;
        this.digest = i11;
        this.keySize = i12;
        this.ivSize = i13;
        this.password = pBEKeySpec.getPassword();
        this.iterationCount = pBEKeySpec.getIterationCount();
        this.salt = pBEKeySpec.getSalt();
        this.param = kVar;
    }

    public BCPBEKey(String str, k kVar) {
        this.algorithm = str;
        this.param = kVar;
        this.password = null;
        this.iterationCount = -1;
        this.salt = null;
    }

    static void checkDestroyed(Destroyable destroyable) {
        if (destroyable.isDestroyed()) {
            throw new IllegalStateException("key has been destroyed");
        }
    }

    public void destroy() {
        if (!this.hasBeenDestroyed.getAndSet(true)) {
            char[] cArr = this.password;
            if (cArr != null) {
                a.f0(cArr, 0);
            }
            byte[] bArr = this.salt;
            if (bArr != null) {
                a.d0(bArr, (byte) 0);
            }
        }
    }

    public String getAlgorithm() {
        checkDestroyed(this);
        return this.algorithm;
    }

    /* access modifiers changed from: package-private */
    public int getDigest() {
        checkDestroyed(this);
        return this.digest;
    }

    public byte[] getEncoded() {
        checkDestroyed(this);
        k kVar = this.param;
        if (kVar != null) {
            if (kVar instanceof v1) {
                kVar = ((v1) kVar).b();
            }
            return ((n1) kVar).a();
        }
        int i10 = this.type;
        return i10 == 2 ? c0.a(this.password) : i10 == 5 ? c0.c(this.password) : c0.b(this.password);
    }

    public String getFormat() {
        return "RAW";
    }

    public int getIterationCount() {
        checkDestroyed(this);
        return this.iterationCount;
    }

    public int getIvSize() {
        checkDestroyed(this);
        return this.ivSize;
    }

    /* access modifiers changed from: package-private */
    public int getKeySize() {
        checkDestroyed(this);
        return this.keySize;
    }

    public y getOID() {
        checkDestroyed(this);
        return this.oid;
    }

    public k getParam() {
        checkDestroyed(this);
        return this.param;
    }

    public char[] getPassword() {
        checkDestroyed(this);
        char[] cArr = this.password;
        if (cArr != null) {
            return a.r(cArr);
        }
        throw new IllegalStateException("no password available");
    }

    public byte[] getSalt() {
        checkDestroyed(this);
        return a.p(this.salt);
    }

    /* access modifiers changed from: package-private */
    public int getType() {
        checkDestroyed(this);
        return this.type;
    }

    public boolean isDestroyed() {
        return this.hasBeenDestroyed.get();
    }

    public void setTryWrongPKCS12Zero(boolean z10) {
        this.tryWrong = z10;
    }

    /* access modifiers changed from: package-private */
    public boolean shouldTryWrongPKCS12() {
        return this.tryWrong;
    }
}
