package org.bouncycastle.jcajce.provider.digest;

import java.security.DigestException;
import java.security.MessageDigest;
import org.bouncycastle.crypto.s;

public class a extends MessageDigest {

    /* renamed from: a  reason: collision with root package name */
    protected s f99122a;

    /* renamed from: b  reason: collision with root package name */
    protected int f99123b;

    protected a(s sVar) {
        super(sVar.b());
        this.f99122a = sVar;
        this.f99123b = sVar.e();
    }

    public int engineDigest(byte[] bArr, int i10, int i11) throws DigestException {
        int i12 = this.f99123b;
        if (i11 < i12) {
            throw new DigestException("partial digests not returned");
        } else if (bArr.length - i10 >= i12) {
            this.f99122a.doFinal(bArr, i10);
            return this.f99123b;
        } else {
            throw new DigestException("insufficient space in the output buffer to store the digest");
        }
    }

    public byte[] engineDigest() {
        byte[] bArr = new byte[this.f99123b];
        this.f99122a.doFinal(bArr, 0);
        return bArr;
    }

    public int engineGetDigestLength() {
        return this.f99123b;
    }

    public void engineReset() {
        this.f99122a.reset();
    }

    public void engineUpdate(byte b10) {
        this.f99122a.update(b10);
    }

    public void engineUpdate(byte[] bArr, int i10, int i11) {
        this.f99122a.update(bArr, i10, i11);
    }
}
