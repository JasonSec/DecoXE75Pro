package bo;

import java.security.SecureRandom;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.l;
import org.bouncycastle.crypto.m;
import org.bouncycastle.crypto.s;
import org.bouncycastle.crypto.v;

public class a implements m {

    /* renamed from: a  reason: collision with root package name */
    private final s f22436a;

    /* renamed from: b  reason: collision with root package name */
    private final int f22437b;

    /* renamed from: c  reason: collision with root package name */
    private final SecureRandom f22438c;

    public a(v vVar, SecureRandom secureRandom) {
        this.f22436a = vVar;
        this.f22437b = vVar.h();
        this.f22438c = secureRandom;
    }

    private byte[] c(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[this.f22436a.e()];
        this.f22436a.update(bArr, 0, bArr.length);
        this.f22436a.update(bArr2, 0, bArr2.length);
        this.f22436a.update((byte) (bArr2.length >>> 8));
        this.f22436a.update((byte) bArr2.length);
        this.f22436a.doFinal(bArr3, 0);
        return bArr3;
    }

    public boolean a(l lVar, byte[] bArr) {
        if (bArr.length + lVar.b().length == this.f22437b) {
            return org.bouncycastle.util.a.I(lVar.a(), c(lVar.b(), bArr));
        }
        throw new DataLengthException("Message and witness secret lengths do not match.");
    }

    public l b(byte[] bArr) {
        int length = bArr.length;
        int i10 = this.f22437b;
        if (length <= i10 / 2) {
            byte[] bArr2 = new byte[(i10 - bArr.length)];
            this.f22438c.nextBytes(bArr2);
            return new l(bArr2, c(bArr2, bArr));
        }
        throw new DataLengthException("Message to be committed to too large for digest.");
    }
}
