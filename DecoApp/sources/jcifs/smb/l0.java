package jcifs.smb;

import jcifs.CIFSException;

public class l0 extends f0 {

    /* renamed from: m  reason: collision with root package name */
    private j0 f91898m;

    l0(j0 j0Var, y0 y0Var) throws CIFSException {
        super(j0Var.t3(), y0Var, (e0) null);
        this.f91898m = j0Var;
    }

    /* access modifiers changed from: protected */
    public synchronized e0 a() throws CIFSException {
        return this.f91898m.K0();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0091, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0092, code lost:
        if (r1 != null) goto L_0x0094;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0098, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:?, code lost:
        r2.addSuppressed(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x009c, code lost:
        throw r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x009f, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00a0, code lost:
        if (r0 != null) goto L_0x00a2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00aa, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int available() throws java.io.IOException {
        /*
            r8 = this;
            jcifs.smb.j0 r0 = r8.f91898m     // Catch:{ SmbException -> 0x00ab }
            jcifs.smb.e0 r0 = r0.K0()     // Catch:{ SmbException -> 0x00ab }
            jcifs.smb.y0 r1 = r0.M3()     // Catch:{ all -> 0x009d }
            boolean r2 = r1.t()     // Catch:{ all -> 0x008f }
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x0047
            jcifs.internal.smb2.ioctl.a r2 = new jcifs.internal.smb2.ioctl.a     // Catch:{ all -> 0x008f }
            tl.g r5 = r1.b()     // Catch:{ all -> 0x008f }
            byte[] r6 = r0.g()     // Catch:{ all -> 0x008f }
            r7 = 1130508(0x11400c, float:1.584179E-39)
            r2.<init>(r5, r7, r6)     // Catch:{ all -> 0x008f }
            r5 = 16
            r2.p1(r5)     // Catch:{ all -> 0x008f }
            r2.m1(r4)     // Catch:{ all -> 0x008f }
            jcifs.smb.RequestParam[] r4 = new jcifs.smb.RequestParam[r4]     // Catch:{ all -> 0x008f }
            jcifs.smb.RequestParam r5 = jcifs.smb.RequestParam.NO_RETRY     // Catch:{ all -> 0x008f }
            r4[r3] = r5     // Catch:{ all -> 0x008f }
            ul.d r2 = r1.V2(r2, r4)     // Catch:{ all -> 0x008f }
            jcifs.internal.smb2.ioctl.b r2 = (jcifs.internal.smb2.ioctl.b) r2     // Catch:{ all -> 0x008f }
            tl.i r2 = r2.o1()     // Catch:{ all -> 0x008f }
            jcifs.internal.smb2.ioctl.f r2 = (jcifs.internal.smb2.ioctl.f) r2     // Catch:{ all -> 0x008f }
            int r2 = r2.k()     // Catch:{ all -> 0x008f }
            r1.close()     // Catch:{ all -> 0x009d }
            r0.close()     // Catch:{ SmbException -> 0x00ab }
            return r2
        L_0x0047:
            jcifs.internal.smb1.trans.e r2 = new jcifs.internal.smb1.trans.e     // Catch:{ all -> 0x008f }
            tl.g r5 = r1.b()     // Catch:{ all -> 0x008f }
            jcifs.smb.j0 r6 = r8.f91898m     // Catch:{ all -> 0x008f }
            java.lang.String r6 = r6.g()     // Catch:{ all -> 0x008f }
            int r7 = r0.e()     // Catch:{ all -> 0x008f }
            r2.<init>(r5, r6, r7)     // Catch:{ all -> 0x008f }
            jcifs.internal.smb1.trans.f r5 = new jcifs.internal.smb1.trans.f     // Catch:{ all -> 0x008f }
            tl.g r6 = r1.b()     // Catch:{ all -> 0x008f }
            r5.<init>(r6)     // Catch:{ all -> 0x008f }
            jcifs.smb.RequestParam[] r6 = new jcifs.smb.RequestParam[r4]     // Catch:{ all -> 0x008f }
            jcifs.smb.RequestParam r7 = jcifs.smb.RequestParam.NO_RETRY     // Catch:{ all -> 0x008f }
            r6[r3] = r7     // Catch:{ all -> 0x008f }
            r1.h(r2, r5, r6)     // Catch:{ all -> 0x008f }
            int r2 = r5.i1()     // Catch:{ all -> 0x008f }
            if (r2 == r4) goto L_0x0085
            int r2 = r5.i1()     // Catch:{ all -> 0x008f }
            r4 = 4
            if (r2 != r4) goto L_0x007a
            goto L_0x0085
        L_0x007a:
            int r2 = r5.y1()     // Catch:{ all -> 0x008f }
            r1.close()     // Catch:{ all -> 0x009d }
            r0.close()     // Catch:{ SmbException -> 0x00ab }
            return r2
        L_0x0085:
            r0.j()     // Catch:{ all -> 0x008f }
            r1.close()     // Catch:{ all -> 0x009d }
            r0.close()     // Catch:{ SmbException -> 0x00ab }
            return r3
        L_0x008f:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x0091 }
        L_0x0091:
            r3 = move-exception
            if (r1 == 0) goto L_0x009c
            r1.close()     // Catch:{ all -> 0x0098 }
            goto L_0x009c
        L_0x0098:
            r1 = move-exception
            r2.addSuppressed(r1)     // Catch:{ all -> 0x009d }
        L_0x009c:
            throw r3     // Catch:{ all -> 0x009d }
        L_0x009d:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x009f }
        L_0x009f:
            r2 = move-exception
            if (r0 == 0) goto L_0x00aa
            r0.close()     // Catch:{ all -> 0x00a6 }
            goto L_0x00aa
        L_0x00a6:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch:{ SmbException -> 0x00ab }
        L_0x00aa:
            throw r2     // Catch:{ SmbException -> 0x00ab }
        L_0x00ab:
            r0 = move-exception
            java.io.IOException r0 = jcifs.smb.f0.g(r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.l0.available():int");
    }

    public void close() {
    }

    /* access modifiers changed from: protected */
    public synchronized y0 h() throws CIFSException {
        return this.f91898m.i3();
    }
}
