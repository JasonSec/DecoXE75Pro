package eo;

import java.util.Vector;

public class f implements c {

    /* renamed from: a  reason: collision with root package name */
    private Vector f47084a;

    private void b(int i10) {
        int size = this.f47084a.size() - 1;
        if (size < i10) {
            long[] jArr = (long[]) this.f47084a.elementAt(size);
            while (true) {
                long[] jArr2 = new long[2];
                e.I(jArr, jArr2);
                this.f47084a.addElement(jArr2);
                size++;
                if (size < i10) {
                    jArr = jArr2;
                } else {
                    return;
                }
            }
        }
    }

    public void a(long j10, byte[] bArr) {
        long[] G = e.G();
        int i10 = 0;
        while (j10 > 0) {
            if ((1 & j10) != 0) {
                b(i10);
                e.s(G, (long[]) this.f47084a.elementAt(i10));
            }
            i10++;
            j10 >>>= 1;
        }
        e.e(G, bArr);
    }

    public void init(byte[] bArr) {
        long[] k10 = e.k(bArr);
        Vector vector = this.f47084a;
        if (vector == null || 0 == e.c(k10, (long[]) vector.elementAt(0))) {
            Vector vector2 = new Vector(8);
            this.f47084a = vector2;
            vector2.addElement(k10);
        }
    }
}
