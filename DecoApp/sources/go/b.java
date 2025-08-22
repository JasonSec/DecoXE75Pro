package go;

import java.io.IOException;
import java.io.InputStream;
import org.bouncycastle.crypto.params.c;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.crypto.z;

public class b implements z {

    /* renamed from: a  reason: collision with root package name */
    private g0 f47837a;

    public b(g0 g0Var) {
        this.f47837a = g0Var;
    }

    public c a(InputStream inputStream) throws IOException {
        byte[] bArr;
        int read = inputStream.read();
        if (read != 0) {
            if (read == 2 || read == 3) {
                bArr = new byte[(((this.f47837a.a().v() + 7) / 8) + 1)];
            } else if (read == 4 || read == 6 || read == 7) {
                bArr = new byte[((((this.f47837a.a().v() + 7) / 8) * 2) + 1)];
            } else {
                throw new IOException("Sender's public key has invalid point encoding 0x" + Integer.toString(read, 16));
            }
            bArr[0] = (byte) read;
            dp.c.h(inputStream, bArr, 1, bArr.length - 1);
            return new m0(this.f47837a.a().k(bArr), this.f47837a);
        }
        throw new IOException("Sender's public key invalid.");
    }
}
