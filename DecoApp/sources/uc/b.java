package uc;

import xc.d;

public class b extends a {

    /* renamed from: d  reason: collision with root package name */
    private static d f68097d;

    private b(long j10, long j11) {
        super(j10, j11);
    }

    public static d n() {
        if (f68097d == null) {
            synchronized (b.class) {
                if (f68097d == null) {
                    f68097d = new b(3600000, 1000);
                }
            }
        }
        return f68097d;
    }
}
