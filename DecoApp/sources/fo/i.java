package fo;

import java.lang.reflect.Array;

public class i implements d {

    /* renamed from: a  reason: collision with root package name */
    private long[][] f47106a;

    public void a(long[] jArr) {
        long[][] jArr2 = this.f47106a;
        if (jArr2 == null) {
            this.f47106a = (long[][]) Array.newInstance(Long.TYPE, new int[]{256, 2});
        } else if (e.c(jArr, jArr2[1])) {
            return;
        }
        e.b(jArr, this.f47106a[1]);
        for (int i10 = 2; i10 < 256; i10 += 2) {
            long[][] jArr3 = this.f47106a;
            e.e(jArr3[i10 >> 1], jArr3[i10]);
            long[][] jArr4 = this.f47106a;
            e.a(jArr4[i10], jArr4[1], jArr4[i10 + 1]);
        }
    }

    public void b(long[] jArr) {
        long[] jArr2 = new long[2];
        e.b(this.f47106a[((int) (jArr[1] >>> 56)) & 255], jArr2);
        for (int i10 = 14; i10 >= 0; i10--) {
            e.f(jArr2, jArr2);
            e.a(this.f47106a[((int) (jArr[i10 >>> 3] >>> ((i10 & 7) << 3))) & 255], jArr2, jArr2);
        }
        e.b(jArr2, jArr);
    }
}
