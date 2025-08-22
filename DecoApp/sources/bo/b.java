package bo;

import java.security.SecureRandom;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.l;
import org.bouncycastle.crypto.m;
import org.bouncycastle.crypto.s;
import org.bouncycastle.crypto.v;
import org.bouncycastle.util.a;

public class b implements m {

    /* renamed from: a  reason: collision with root package name */
    private final s f22439a;

    /* renamed from: b  reason: collision with root package name */
    private final int f22440b;

    /* renamed from: c  reason: collision with root package name */
    private final SecureRandom f22441c;

    public b(v vVar, SecureRandom secureRandom) {
        this.f22439a = vVar;
        this.f22440b = vVar.h();
        this.f22441c = secureRandom;
    }

    private byte[] c(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[this.f22439a.e()];
        this.f22439a.update(bArr, 0, bArr.length);
        this.f22439a.update(bArr2, 0, bArr2.length);
        this.f22439a.doFinal(bArr3, 0);
        return bArr3;
    }

    public boolean a(l lVar, byte[] bArr) {
        if (bArr.length + lVar.b().length == this.f22440b) {
            return a.I(lVar.a(), c(lVar.b(), bArr));
        }
        throw new DataLengthException("Message and witness secret lengths do not match.");
    }

    public l b(byte[] bArr) {
        int length = bArr.length;
        int i10 = this.f22440b;
        if (length <= i10 / 2) {
            byte[] bArr2 = new byte[(i10 - bArr.length)];
            this.f22441c.nextBytes(bArr2);
            return new l(bArr2, c(bArr2, bArr));
        }
        throw new DataLengthException("Message to be committed to too large for digest.");
    }
}
