package xl;

import tl.g;
import wl.a;

public class e extends c {
    public e(g gVar) {
        this(new byte[8], gVar.A());
    }

    public e(byte[] bArr) {
        super(8, bArr);
    }

    public e(byte[] bArr, byte[] bArr2) {
        this(c(bArr, bArr2));
    }

    private static byte[] c(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[48];
        a.g((long) 48, bArr3, 0);
        a.g(0, bArr3, 4);
        System.arraycopy(bArr, 0, bArr3, 8, 8);
        System.arraycopy(bArr2, 0, bArr3, 16, 32);
        return bArr3;
    }
}
