package go;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.params.q;
import org.bouncycastle.crypto.params.s;
import org.bouncycastle.crypto.z;

public class a implements z {

    /* renamed from: a  reason: collision with root package name */
    private q f47836a;

    public a(q qVar) {
        this.f47836a = qVar;
    }

    public c a(InputStream inputStream) throws IOException {
        int bitLength = (this.f47836a.f().bitLength() + 7) / 8;
        byte[] bArr = new byte[bitLength];
        dp.c.h(inputStream, bArr, 0, bitLength);
        return new s(new BigInteger(1, bArr), this.f47836a);
    }
}
