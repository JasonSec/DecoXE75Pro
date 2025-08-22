package eo;

public class a implements c {

    /* renamed from: a  reason: collision with root package name */
    private long[] f47077a;

    public void a(long j10, byte[] bArr) {
        long[] G = e.G();
        if (j10 > 0) {
            long[] jArr = new long[2];
            e.n(this.f47077a, jArr);
            do {
                if ((1 & j10) != 0) {
                    e.s(G, jArr);
                }
                e.I(jArr, jArr);
                j10 >>>= 1;
            } while (j10 > 0);
        }
        e.e(G, bArr);
    }

    public void init(byte[] bArr) {
        this.f47077a = e.k(bArr);
    }
}
