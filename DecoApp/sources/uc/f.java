package uc;

import xc.d;

public class f extends a {

    /* renamed from: d  reason: collision with root package name */
    private static d f68101d;

    private f(long j10, long j11) {
        super(j10, j11);
    }

    public static d n() {
        if (f68101d == null) {
            synchronized (f.class) {
                if (f68101d == null) {
                    f68101d = new f(600000, 1000);
                }
            }
        }
        return f68101d;
    }
}
