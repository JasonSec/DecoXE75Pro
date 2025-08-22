package jcifs.smb;

import tl.c;
import tl.g;

public class a implements c {

    /* renamed from: a  reason: collision with root package name */
    private final Object[] f91734a;

    /* renamed from: b  reason: collision with root package name */
    private final int f91735b;

    /* renamed from: c  reason: collision with root package name */
    private int f91736c;

    public a(int i10, int i11) {
        this.f91736c = 0;
        this.f91734a = new Object[i10];
        this.f91735b = i11;
    }

    public a(g gVar) {
        this(gVar.a0(), gVar.u());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0025, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(byte[] r5) {
        /*
            r4 = this;
            r0 = 0
            java.util.Arrays.fill(r5, r0)
            java.lang.Object[] r1 = r4.f91734a
            monitor-enter(r1)
            int r2 = r4.f91736c     // Catch:{ all -> 0x0026 }
            java.lang.Object[] r3 = r4.f91734a     // Catch:{ all -> 0x0026 }
            int r3 = r3.length     // Catch:{ all -> 0x0026 }
            if (r2 >= r3) goto L_0x0024
        L_0x000e:
            java.lang.Object[] r2 = r4.f91734a     // Catch:{ all -> 0x0026 }
            int r3 = r2.length     // Catch:{ all -> 0x0026 }
            if (r0 >= r3) goto L_0x0024
            r3 = r2[r0]     // Catch:{ all -> 0x0026 }
            if (r3 != 0) goto L_0x0021
            r2[r0] = r5     // Catch:{ all -> 0x0026 }
            int r5 = r4.f91736c     // Catch:{ all -> 0x0026 }
            int r5 = r5 + 1
            r4.f91736c = r5     // Catch:{ all -> 0x0026 }
            monitor-exit(r1)     // Catch:{ all -> 0x0026 }
            return
        L_0x0021:
            int r0 = r0 + 1
            goto L_0x000e
        L_0x0024:
            monitor-exit(r1)     // Catch:{ all -> 0x0026 }
            return
        L_0x0026:
            r5 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0026 }
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.a.a(byte[]):void");
    }

    public byte[] f() {
        synchronized (this.f91734a) {
            if (this.f91736c > 0) {
                int i10 = 0;
                while (true) {
                    Object[] objArr = this.f91734a;
                    if (i10 >= objArr.length) {
                        break;
                    }
                    Object obj = objArr[i10];
                    if (obj != null) {
                        byte[] bArr = (byte[]) obj;
                        objArr[i10] = null;
                        this.f91736c--;
                        return bArr;
                    }
                    i10++;
                }
            }
            byte[] bArr2 = new byte[this.f91735b];
            return bArr2;
        }
    }
}
