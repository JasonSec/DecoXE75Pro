package jcifs.smb;

import java.util.List;
import jcifs.CIFSException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.h0;
import tl.n;

class c1 implements h0 {

    /* renamed from: d  reason: collision with root package name */
    private static final Logger f91789d = LoggerFactory.getLogger((Class<?>) c1.class);

    /* renamed from: a  reason: collision with root package name */
    private final e0 f91790a;

    /* renamed from: b  reason: collision with root package name */
    private final int f91791b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f91792c;

    public c1(e0 e0Var, int i10, boolean z10) {
        this.f91790a = e0Var;
        this.f91791b = i10;
        this.f91792c = z10;
    }

    public List<n> call() throws CIFSException {
        return d1();
    }

    public void close() throws CIFSException {
        if (this.f91790a.isValid()) {
            this.f91790a.s2(0);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v3, resolved type: jcifs.internal.smb1.trans.nt.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v13, resolved type: jcifs.internal.smb2.notify.a} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v14, resolved type: jcifs.internal.smb1.trans.nt.b} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v15, resolved type: jcifs.internal.smb1.trans.nt.b} */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00fa, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00fb, code lost:
        if (r0 != null) goto L_0x00fd;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0101, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0102, code lost:
        r1.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0105, code lost:
        throw r2;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.util.List<tl.n> d1() throws jcifs.CIFSException {
        /*
            r9 = this;
            jcifs.smb.e0 r0 = r9.f91790a
            boolean r0 = r0.isValid()
            if (r0 == 0) goto L_0x0106
            jcifs.smb.e0 r0 = r9.f91790a
            jcifs.smb.y0 r0 = r0.M3()
            boolean r1 = r0.t()     // Catch:{ all -> 0x00f8 }
            r2 = 1
            r3 = 0
            r4 = 0
            if (r1 == 0) goto L_0x0037
            jcifs.internal.smb2.notify.a r1 = new jcifs.internal.smb2.notify.a     // Catch:{ all -> 0x00f8 }
            tl.g r5 = r0.b()     // Catch:{ all -> 0x00f8 }
            jcifs.smb.e0 r6 = r9.f91790a     // Catch:{ all -> 0x00f8 }
            byte[] r6 = r6.g()     // Catch:{ all -> 0x00f8 }
            r1.<init>(r5, r6)     // Catch:{ all -> 0x00f8 }
            int r5 = r9.f91791b     // Catch:{ all -> 0x00f8 }
            r1.m1(r5)     // Catch:{ all -> 0x00f8 }
            boolean r5 = r9.f91792c     // Catch:{ all -> 0x00f8 }
            if (r5 == 0) goto L_0x0031
            r5 = r2
            goto L_0x0032
        L_0x0031:
            r5 = r3
        L_0x0032:
            r1.n1(r5)     // Catch:{ all -> 0x00f8 }
            r5 = r4
            goto L_0x005b
        L_0x0037:
            r1 = 16
            boolean r1 = r0.w(r1)     // Catch:{ all -> 0x00f8 }
            if (r1 == 0) goto L_0x00f0
            jcifs.internal.smb1.trans.nt.b r1 = new jcifs.internal.smb1.trans.nt.b     // Catch:{ all -> 0x00f8 }
            tl.g r5 = r0.b()     // Catch:{ all -> 0x00f8 }
            jcifs.smb.e0 r6 = r9.f91790a     // Catch:{ all -> 0x00f8 }
            int r6 = r6.e()     // Catch:{ all -> 0x00f8 }
            int r7 = r9.f91791b     // Catch:{ all -> 0x00f8 }
            boolean r8 = r9.f91792c     // Catch:{ all -> 0x00f8 }
            r1.<init>(r5, r6, r7, r8)     // Catch:{ all -> 0x00f8 }
            jcifs.internal.smb1.trans.nt.c r5 = new jcifs.internal.smb1.trans.nt.c     // Catch:{ all -> 0x00f8 }
            tl.g r6 = r0.b()     // Catch:{ all -> 0x00f8 }
            r5.<init>(r6)     // Catch:{ all -> 0x00f8 }
        L_0x005b:
            org.slf4j.Logger r6 = f91789d     // Catch:{ all -> 0x00f8 }
            boolean r7 = r6.isTraceEnabled()     // Catch:{ all -> 0x00f8 }
            if (r7 == 0) goto L_0x0079
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch:{ all -> 0x00f8 }
            r7.<init>()     // Catch:{ all -> 0x00f8 }
            java.lang.String r8 = "Sending NtTransNotifyChange for "
            r7.append(r8)     // Catch:{ all -> 0x00f8 }
            jcifs.smb.e0 r8 = r9.f91790a     // Catch:{ all -> 0x00f8 }
            r7.append(r8)     // Catch:{ all -> 0x00f8 }
            java.lang.String r7 = r7.toString()     // Catch:{ all -> 0x00f8 }
            r6.trace(r7)     // Catch:{ all -> 0x00f8 }
        L_0x0079:
            r7 = 2
            jcifs.smb.RequestParam[] r7 = new jcifs.smb.RequestParam[r7]     // Catch:{ SmbException -> 0x00da }
            jcifs.smb.RequestParam r8 = jcifs.smb.RequestParam.NO_TIMEOUT     // Catch:{ SmbException -> 0x00da }
            r7[r3] = r8     // Catch:{ SmbException -> 0x00da }
            jcifs.smb.RequestParam r3 = jcifs.smb.RequestParam.NO_RETRY     // Catch:{ SmbException -> 0x00da }
            r7[r2] = r3     // Catch:{ SmbException -> 0x00da }
            ul.d r1 = r0.h(r1, r5, r7)     // Catch:{ SmbException -> 0x00da }
            ul.e r1 = (ul.e) r1     // Catch:{ SmbException -> 0x00da }
            boolean r2 = r6.isTraceEnabled()     // Catch:{ all -> 0x00f8 }
            if (r2 == 0) goto L_0x00a8
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x00f8 }
            r2.<init>()     // Catch:{ all -> 0x00f8 }
            java.lang.String r3 = "Returned from NtTransNotifyChange "
            r2.append(r3)     // Catch:{ all -> 0x00f8 }
            int r3 = r1.getErrorCode()     // Catch:{ all -> 0x00f8 }
            r2.append(r3)     // Catch:{ all -> 0x00f8 }
            java.lang.String r2 = r2.toString()     // Catch:{ all -> 0x00f8 }
            r6.trace(r2)     // Catch:{ all -> 0x00f8 }
        L_0x00a8:
            boolean r2 = r1.u0()     // Catch:{ all -> 0x00f8 }
            if (r2 == 0) goto L_0x00d2
            int r2 = r1.getErrorCode()     // Catch:{ all -> 0x00f8 }
            r3 = 267(0x10b, float:3.74E-43)
            if (r2 != r3) goto L_0x00bb
            jcifs.smb.e0 r2 = r9.f91790a     // Catch:{ all -> 0x00f8 }
            r2.j()     // Catch:{ all -> 0x00f8 }
        L_0x00bb:
            int r2 = r1.getErrorCode()     // Catch:{ all -> 0x00f8 }
            r3 = 268(0x10c, float:3.76E-43)
            if (r2 != r3) goto L_0x00ca
            java.util.List r2 = r1.V()     // Catch:{ all -> 0x00f8 }
            r2.clear()     // Catch:{ all -> 0x00f8 }
        L_0x00ca:
            java.util.List r1 = r1.V()     // Catch:{ all -> 0x00f8 }
            r0.close()
            return r1
        L_0x00d2:
            jcifs.CIFSException r1 = new jcifs.CIFSException     // Catch:{ all -> 0x00f8 }
            java.lang.String r2 = "Did not receive response"
            r1.<init>((java.lang.String) r2)     // Catch:{ all -> 0x00f8 }
            throw r1     // Catch:{ all -> 0x00f8 }
        L_0x00da:
            r1 = move-exception
            int r2 = r1.getNtStatus()     // Catch:{ all -> 0x00f8 }
            r3 = -1073741536(0xffffffffc0000120, float:-2.0000687)
            if (r2 != r3) goto L_0x00ef
            org.slf4j.Logger r2 = f91789d     // Catch:{ all -> 0x00f8 }
            java.lang.String r3 = "Request was cancelled"
            r2.debug((java.lang.String) r3, (java.lang.Throwable) r1)     // Catch:{ all -> 0x00f8 }
            r0.close()
            return r4
        L_0x00ef:
            throw r1     // Catch:{ all -> 0x00f8 }
        L_0x00f0:
            jcifs.smb.SmbUnsupportedOperationException r1 = new jcifs.smb.SmbUnsupportedOperationException     // Catch:{ all -> 0x00f8 }
            java.lang.String r2 = "Not supported without CAP_NT_SMBS"
            r1.<init>(r2)     // Catch:{ all -> 0x00f8 }
            throw r1     // Catch:{ all -> 0x00f8 }
        L_0x00f8:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x00fa }
        L_0x00fa:
            r2 = move-exception
            if (r0 == 0) goto L_0x0105
            r0.close()     // Catch:{ all -> 0x0101 }
            goto L_0x0105
        L_0x0101:
            r0 = move-exception
            r1.addSuppressed(r0)
        L_0x0105:
            throw r2
        L_0x0106:
            jcifs.smb.SmbException r0 = new jcifs.smb.SmbException
            java.lang.String r1 = "Watch was broken by tree disconnect"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.c1.d1():java.util.List");
    }
}
