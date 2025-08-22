package t3;

import com.google.zxing.ChecksumException;
import com.google.zxing.DecodeHintType;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import com.google.zxing.b;
import com.google.zxing.j;
import com.google.zxing.k;
import com.google.zxing.l;
import java.util.Map;

public final class a implements j {

    /* renamed from: a  reason: collision with root package name */
    private final j f34955a;

    public a(j jVar) {
        this.f34955a = jVar;
    }

    private static void b(l[] lVarArr, int i10, int i11) {
        if (lVarArr != null) {
            for (int i12 = 0; i12 < lVarArr.length; i12++) {
                l lVar = lVarArr[i12];
                lVarArr[i12] = new l(lVar.c() + ((float) i10), lVar.d() + ((float) i11));
            }
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(3:10|11|12) */
    /* JADX WARNING: Can't wrap try/catch for region: R(3:4|5|6) */
    /* JADX WARNING: Can't wrap try/catch for region: R(3:7|8|9) */
    /* JADX WARNING: Code restructure failed: missing block: B:11:?, code lost:
        r2 = r5.f34955a.a(r6.a(r0, r1, r0, r1), r7);
        b(r2.f(), r0, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x004d, code lost:
        return r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x004e, code lost:
        r2 = r0 / 2;
        r3 = r1 / 2;
        r6 = r5.f34955a.a(r6.a(r2, r3, r0, r1), r7);
        b(r6.f(), r2, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0063, code lost:
        return r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:?, code lost:
        r3 = r5.f34955a.a(r6.a(r0, 0, r0, r1), r7);
        b(r3.f(), r0, 0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0029, code lost:
        return r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:?, code lost:
        r3 = r5.f34955a.a(r6.a(0, r1, r0, r1), r7);
        b(r3.f(), 0, r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x003b, code lost:
        return r3;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:10:0x003c */
    /* JADX WARNING: Missing exception handler attribute for start block: B:4:0x0018 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x002a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.google.zxing.k a(com.google.zxing.b r6, java.util.Map<com.google.zxing.DecodeHintType, ?> r7) throws com.google.zxing.NotFoundException, com.google.zxing.ChecksumException, com.google.zxing.FormatException {
        /*
            r5 = this;
            int r0 = r6.e()
            int r1 = r6.d()
            int r0 = r0 / 2
            int r1 = r1 / 2
            r2 = 0
            com.google.zxing.j r3 = r5.f34955a     // Catch:{ NotFoundException -> 0x0018 }
            com.google.zxing.b r4 = r6.a(r2, r2, r0, r1)     // Catch:{ NotFoundException -> 0x0018 }
            com.google.zxing.k r6 = r3.a(r4, r7)     // Catch:{ NotFoundException -> 0x0018 }
            return r6
        L_0x0018:
            com.google.zxing.j r3 = r5.f34955a     // Catch:{ NotFoundException -> 0x002a }
            com.google.zxing.b r4 = r6.a(r0, r2, r0, r1)     // Catch:{ NotFoundException -> 0x002a }
            com.google.zxing.k r3 = r3.a(r4, r7)     // Catch:{ NotFoundException -> 0x002a }
            com.google.zxing.l[] r4 = r3.f()     // Catch:{ NotFoundException -> 0x002a }
            b(r4, r0, r2)     // Catch:{ NotFoundException -> 0x002a }
            return r3
        L_0x002a:
            com.google.zxing.j r3 = r5.f34955a     // Catch:{ NotFoundException -> 0x003c }
            com.google.zxing.b r4 = r6.a(r2, r1, r0, r1)     // Catch:{ NotFoundException -> 0x003c }
            com.google.zxing.k r3 = r3.a(r4, r7)     // Catch:{ NotFoundException -> 0x003c }
            com.google.zxing.l[] r4 = r3.f()     // Catch:{ NotFoundException -> 0x003c }
            b(r4, r2, r1)     // Catch:{ NotFoundException -> 0x003c }
            return r3
        L_0x003c:
            com.google.zxing.j r2 = r5.f34955a     // Catch:{ NotFoundException -> 0x004e }
            com.google.zxing.b r3 = r6.a(r0, r1, r0, r1)     // Catch:{ NotFoundException -> 0x004e }
            com.google.zxing.k r2 = r2.a(r3, r7)     // Catch:{ NotFoundException -> 0x004e }
            com.google.zxing.l[] r3 = r2.f()     // Catch:{ NotFoundException -> 0x004e }
            b(r3, r0, r1)     // Catch:{ NotFoundException -> 0x004e }
            return r2
        L_0x004e:
            int r2 = r0 / 2
            int r3 = r1 / 2
            com.google.zxing.b r6 = r6.a(r2, r3, r0, r1)
            com.google.zxing.j r0 = r5.f34955a
            com.google.zxing.k r6 = r0.a(r6, r7)
            com.google.zxing.l[] r7 = r6.f()
            b(r7, r2, r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: t3.a.a(com.google.zxing.b, java.util.Map):com.google.zxing.k");
    }

    public k c(b bVar) throws NotFoundException, ChecksumException, FormatException {
        return a(bVar, (Map<DecodeHintType, ?>) null);
    }

    public void reset() {
        this.f34955a.reset();
    }
}
