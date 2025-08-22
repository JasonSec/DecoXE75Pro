package xl;

import wl.a;

public class g extends c {
    public g(long j10) {
        this(c(j10));
    }

    public g(byte[] bArr) {
        super(7, bArr);
    }

    private static byte[] c(long j10) {
        byte[] bArr = new byte[8];
        a.h(j10, bArr, 0);
        return bArr;
    }

    public long d() {
        return a.c(a(), 0);
    }
}
