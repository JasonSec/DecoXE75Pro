package xl;

import wl.a;

public class b extends c {
    public b(int i10) {
        this(c(i10));
    }

    public b(byte[] bArr) {
        super(6, bArr);
    }

    private static byte[] c(int i10) {
        byte[] bArr = new byte[4];
        a.g((long) i10, bArr, 0);
        return bArr;
    }

    public int d() {
        return a.b(a(), 0);
    }
}
