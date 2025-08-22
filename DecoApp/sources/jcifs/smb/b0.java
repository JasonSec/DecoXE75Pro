package jcifs.smb;

import java.net.MalformedURLException;
import jcifs.CIFSException;
import jcifs.dcerpc.DcerpcException;
import jcifs.dcerpc.e;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.a0;
import tl.r;
import tl.s;

final class b0 {

    /* renamed from: a  reason: collision with root package name */
    private static final Logger f91755a = LoggerFactory.getLogger((Class<?>) b0.class);

    static class a implements s {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ h0 f91756a;

        a(h0 h0Var) {
            this.f91756a = h0Var;
        }

        public boolean a(a0 a0Var, String str) throws CIFSException {
            if (!(a0Var instanceof c0)) {
                return false;
            }
            return this.f91756a.a((c0) a0Var, str);
        }
    }

    static class b implements r {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ d0 f91757a;

        b(d0 d0Var) {
            this.f91757a = d0Var;
        }

        public boolean a(a0 a0Var) throws CIFSException {
            if (!(a0Var instanceof c0)) {
                return false;
            }
            return this.f91757a.a((c0) a0Var);
        }
    }

    private static final class c implements r {

        /* renamed from: a  reason: collision with root package name */
        private final d0 f91758a;

        c(d0 d0Var) {
            this.f91758a = d0Var;
        }

        public boolean a(a0 a0Var) throws CIFSException {
            if (!(a0Var instanceof c0)) {
                return false;
            }
            return this.f91758a.a((c0) a0Var);
        }

        /* access modifiers changed from: package-private */
        public d0 b() {
            return this.f91758a;
        }
    }

    private static final class d implements s {

        /* renamed from: a  reason: collision with root package name */
        private final h0 f91759a;

        d(h0 h0Var) {
            this.f91759a = h0Var;
        }

        public boolean a(a0 a0Var, String str) throws CIFSException {
            if (!(a0Var instanceof c0)) {
                return false;
            }
            return this.f91759a.a((c0) a0Var, str);
        }
    }

    private b0() {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0029, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002a, code lost:
        if (r1 != null) goto L_0x002c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0030, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0031, code lost:
        r2.addSuppressed(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0034, code lost:
        throw r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static jcifs.smb.j[] a(tl.d r1, tl.b0 r2, tl.b r3) throws java.io.IOException {
        /*
            java.lang.String r0 = "\\PIPE\\netdfs"
            jcifs.dcerpc.e r1 = f(r1, r2, r3, r0)
            jcifs.dcerpc.msrpc.c r3 = new jcifs.dcerpc.msrpc.c     // Catch:{ all -> 0x0027 }
            java.lang.String r2 = r2.b()     // Catch:{ all -> 0x0027 }
            r3.<init>(r2)     // Catch:{ all -> 0x0027 }
            r1.D(r3)     // Catch:{ all -> 0x0027 }
            int r2 = r3.f90836g     // Catch:{ all -> 0x0027 }
            if (r2 != 0) goto L_0x001e
            jcifs.smb.j[] r2 = r3.D()     // Catch:{ all -> 0x0027 }
            r1.close()
            return r2
        L_0x001e:
            jcifs.smb.SmbException r2 = new jcifs.smb.SmbException     // Catch:{ all -> 0x0027 }
            int r3 = r3.f90836g     // Catch:{ all -> 0x0027 }
            r0 = 1
            r2.<init>((int) r3, (boolean) r0)     // Catch:{ all -> 0x0027 }
            throw r2     // Catch:{ all -> 0x0027 }
        L_0x0027:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x0029 }
        L_0x0029:
            r3 = move-exception
            if (r1 == 0) goto L_0x0034
            r1.close()     // Catch:{ all -> 0x0030 }
            goto L_0x0034
        L_0x0030:
            r1 = move-exception
            r2.addSuppressed(r1)
        L_0x0034:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.b0.a(tl.d, tl.b0, tl.b):jcifs.smb.j[]");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0057, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0058, code lost:
        if (r10 != null) goto L_0x005a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        r10.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x005e, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        r8.addSuppressed(r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0062, code lost:
        throw r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0065, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0066, code lost:
        if (r9 != null) goto L_0x0068;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:?, code lost:
        r9.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x006c, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x006d, code lost:
        r8.addSuppressed(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0070, code lost:
        throw r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x00b4, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x00b5, code lost:
        if (r9 != null) goto L_0x00b7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:?, code lost:
        r9.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x00bb, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x00bc, code lost:
        r8.addSuppressed(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:72:0x00bf, code lost:
        throw r10;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x00fb, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x00fc, code lost:
        if (r9 != null) goto L_0x00fe;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:94:?, code lost:
        r9.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0102, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x0103, code lost:
        r8.addSuppressed(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x0106, code lost:
        throw r10;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static tl.e<tl.a0> b(jcifs.smb.c0 r8, java.lang.String r9, int r10, tl.s r11, tl.r r12) throws jcifs.CIFSException {
        /*
            jcifs.smb.i r0 = i(r12)
            if (r0 == 0) goto L_0x000d
            java.lang.String r10 = r0.f91874a
            if (r10 == 0) goto L_0x000b
            r9 = r10
        L_0x000b:
            int r10 = r0.f91875b
        L_0x000d:
            r3 = r9
            r5 = r10
            tl.b0 r9 = r8.D2()
            java.net.URL r10 = r9.l()
            java.lang.String r10 = r10.getHost()
            boolean r10 = r10.isEmpty()
            if (r10 == 0) goto L_0x0088
            tl.b r9 = r9.e()     // Catch:{ CIFSException -> 0x0071 }
            java.lang.String r9 = r9.g()
            tl.a0 r9 = r8.resolve(r9)
            jcifs.smb.c0 r9 = (jcifs.smb.c0) r9
            jcifs.smb.y0 r10 = r9.j()     // Catch:{ all -> 0x0063 }
            boolean r0 = r10.t()     // Catch:{ all -> 0x0055 }
            if (r0 != 0) goto L_0x004f
            jcifs.smb.p r6 = new jcifs.smb.p     // Catch:{ all -> 0x0055 }
            jcifs.smb.o r7 = new jcifs.smb.o     // Catch:{ all -> 0x0055 }
            r0 = r7
            r1 = r8
            r2 = r10
            r4 = r5
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)     // Catch:{ all -> 0x0055 }
            r6.<init>(r8, r7, r12)     // Catch:{ all -> 0x0055 }
            r10.close()     // Catch:{ all -> 0x0063 }
            r9.close()
            return r6
        L_0x004f:
            jcifs.smb.SmbUnsupportedOperationException r8 = new jcifs.smb.SmbUnsupportedOperationException     // Catch:{ all -> 0x0055 }
            r8.<init>()     // Catch:{ all -> 0x0055 }
            throw r8     // Catch:{ all -> 0x0055 }
        L_0x0055:
            r8 = move-exception
            throw r8     // Catch:{ all -> 0x0057 }
        L_0x0057:
            r11 = move-exception
            if (r10 == 0) goto L_0x0062
            r10.close()     // Catch:{ all -> 0x005e }
            goto L_0x0062
        L_0x005e:
            r10 = move-exception
            r8.addSuppressed(r10)     // Catch:{ all -> 0x0063 }
        L_0x0062:
            throw r11     // Catch:{ all -> 0x0063 }
        L_0x0063:
            r8 = move-exception
            throw r8     // Catch:{ all -> 0x0065 }
        L_0x0065:
            r10 = move-exception
            if (r9 == 0) goto L_0x0070
            r9.close()     // Catch:{ all -> 0x006c }
            goto L_0x0070
        L_0x006c:
            r9 = move-exception
            r8.addSuppressed(r9)
        L_0x0070:
            throw r10
        L_0x0071:
            r8 = move-exception
            java.lang.Throwable r9 = r8.getCause()
            boolean r9 = r9 instanceof java.net.UnknownHostException
            if (r9 == 0) goto L_0x0087
            org.slf4j.Logger r9 = f91755a
            java.lang.String r10 = "Failed to find master browser"
            r9.debug((java.lang.String) r10, (java.lang.Throwable) r8)
            jcifs.smb.SmbUnsupportedOperationException r8 = new jcifs.smb.SmbUnsupportedOperationException
            r8.<init>()
            throw r8
        L_0x0087:
            throw r8
        L_0x0088:
            int r10 = r9.getType()
            r0 = 2
            if (r10 != r0) goto L_0x00c0
            jcifs.smb.y0 r9 = r8.j()
            boolean r10 = r9.t()     // Catch:{ all -> 0x00b2 }
            if (r10 != 0) goto L_0x00ac
            jcifs.smb.p r10 = new jcifs.smb.p     // Catch:{ all -> 0x00b2 }
            jcifs.smb.o r6 = new jcifs.smb.o     // Catch:{ all -> 0x00b2 }
            r0 = r6
            r1 = r8
            r2 = r9
            r4 = r5
            r5 = r11
            r0.<init>(r1, r2, r3, r4, r5)     // Catch:{ all -> 0x00b2 }
            r10.<init>(r8, r6, r12)     // Catch:{ all -> 0x00b2 }
            r9.close()
            return r10
        L_0x00ac:
            jcifs.smb.SmbUnsupportedOperationException r8 = new jcifs.smb.SmbUnsupportedOperationException     // Catch:{ all -> 0x00b2 }
            r8.<init>()     // Catch:{ all -> 0x00b2 }
            throw r8     // Catch:{ all -> 0x00b2 }
        L_0x00b2:
            r8 = move-exception
            throw r8     // Catch:{ all -> 0x00b4 }
        L_0x00b4:
            r10 = move-exception
            if (r9 == 0) goto L_0x00bf
            r9.close()     // Catch:{ all -> 0x00bb }
            goto L_0x00bf
        L_0x00bb:
            r9 = move-exception
            r8.addSuppressed(r9)
        L_0x00bf:
            throw r10
        L_0x00c0:
            boolean r9 = r9.i()
            if (r9 == 0) goto L_0x00cb
            tl.e r8 = e(r8, r3, r5, r11, r12)
            return r8
        L_0x00cb:
            jcifs.smb.y0 r9 = r8.j()
            boolean r10 = r9.t()     // Catch:{ all -> 0x00f9 }
            if (r10 == 0) goto L_0x00e7
            jcifs.smb.d r10 = new jcifs.smb.d     // Catch:{ all -> 0x00f9 }
            jcifs.smb.f r6 = new jcifs.smb.f     // Catch:{ all -> 0x00f9 }
            r0 = r6
            r1 = r9
            r2 = r8
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5)     // Catch:{ all -> 0x00f9 }
            r10.<init>(r8, r6, r12)     // Catch:{ all -> 0x00f9 }
            r9.close()
            return r10
        L_0x00e7:
            jcifs.smb.d r10 = new jcifs.smb.d     // Catch:{ all -> 0x00f9 }
            jcifs.smb.e r6 = new jcifs.smb.e     // Catch:{ all -> 0x00f9 }
            r0 = r6
            r1 = r9
            r2 = r8
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5)     // Catch:{ all -> 0x00f9 }
            r10.<init>(r8, r6, r12)     // Catch:{ all -> 0x00f9 }
            r9.close()
            return r10
        L_0x00f9:
            r8 = move-exception
            throw r8     // Catch:{ all -> 0x00fb }
        L_0x00fb:
            r10 = move-exception
            if (r9 == 0) goto L_0x0106
            r9.close()     // Catch:{ all -> 0x0102 }
            goto L_0x0106
        L_0x0102:
            r9 = move-exception
            r8.addSuppressed(r9)
        L_0x0106:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.b0.b(jcifs.smb.c0, java.lang.String, int, tl.s, tl.r):tl.e");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0029, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002a, code lost:
        if (r1 != null) goto L_0x002c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0030, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0031, code lost:
        r2.addSuppressed(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0034, code lost:
        throw r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static jcifs.smb.j[] c(tl.d r1, tl.b0 r2, tl.b r3) throws java.io.IOException {
        /*
            java.lang.String r0 = "\\PIPE\\srvsvc"
            jcifs.dcerpc.e r1 = f(r1, r2, r3, r0)
            jcifs.dcerpc.msrpc.o r3 = new jcifs.dcerpc.msrpc.o     // Catch:{ all -> 0x0027 }
            java.lang.String r2 = r2.b()     // Catch:{ all -> 0x0027 }
            r3.<init>(r2)     // Catch:{ all -> 0x0027 }
            r1.D(r3)     // Catch:{ all -> 0x0027 }
            int r2 = r3.f90913g     // Catch:{ all -> 0x0027 }
            if (r2 != 0) goto L_0x001e
            jcifs.smb.j[] r2 = r3.D()     // Catch:{ all -> 0x0027 }
            r1.close()
            return r2
        L_0x001e:
            jcifs.smb.SmbException r2 = new jcifs.smb.SmbException     // Catch:{ all -> 0x0027 }
            int r3 = r3.f90913g     // Catch:{ all -> 0x0027 }
            r0 = 1
            r2.<init>((int) r3, (boolean) r0)     // Catch:{ all -> 0x0027 }
            throw r2     // Catch:{ all -> 0x0027 }
        L_0x0027:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x0029 }
        L_0x0029:
            r3 = move-exception
            if (r1 == 0) goto L_0x0034
            r1.close()     // Catch:{ all -> 0x0030 }
            goto L_0x0034
        L_0x0030:
            r1 = move-exception
            r2.addSuppressed(r1)
        L_0x0034:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.b0.c(tl.d, tl.b0, tl.b):jcifs.smb.j[]");
    }

    static j[] d(y0 y0Var) throws CIFSException {
        jcifs.internal.smb1.net.c cVar = new jcifs.internal.smb1.net.c(y0Var.b());
        jcifs.internal.smb1.net.d dVar = new jcifs.internal.smb1.net.d(y0Var.b());
        y0Var.h(cVar, dVar, new RequestParam[0]);
        if (dVar.i1() == 0) {
            return dVar.h1();
        }
        throw new SmbException(dVar.i1(), true);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:67:0x00e0, code lost:
        r8 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x00e1, code lost:
        if (r4 != null) goto L_0x00e3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:?, code lost:
        r4.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:0x00e7, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:73:?, code lost:
        r7.addSuppressed(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:74:0x00eb, code lost:
        throw r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x00ee, code lost:
        r8 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x00ef, code lost:
        if (r2 != null) goto L_0x00f1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:?, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x00f9, code lost:
        throw r8;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static tl.e<tl.a0> e(jcifs.smb.c0 r7, java.lang.String r8, int r9, tl.s r10, tl.r r11) throws jcifs.CIFSException {
        /*
            jcifs.smb.p0 r8 = r7.f91787k
            jcifs.smb.p0 r8 = r8.clone()
            tl.d r9 = r7.getContext()
            java.net.URL r0 = r8.l()
            java.lang.String r1 = r0.getPath()
            r2 = 47
            int r1 = r1.lastIndexOf(r2)
            java.lang.String r2 = r0.getPath()
            int r2 = r2.length()
            int r2 = r2 + -1
            if (r1 != r2) goto L_0x0129
            int r1 = r8.getType()
            r2 = 4
            if (r1 != r2) goto L_0x010e
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            tl.k r2 = r9.i()
            java.lang.String r3 = r8.b()
            boolean r2 = r2.d(r9, r3)
            r3 = 0
            if (r2 == 0) goto L_0x006d
            tl.b r2 = r8.e()     // Catch:{ IOException -> 0x0065 }
            jcifs.smb.j[] r2 = a(r9, r8, r2)     // Catch:{ IOException -> 0x0065 }
            r4 = r3
        L_0x0048:
            int r5 = r2.length     // Catch:{ IOException -> 0x0065 }
            if (r4 >= r5) goto L_0x006d
            r5 = r2[r4]     // Catch:{ IOException -> 0x0065 }
            boolean r6 = r1.contains(r5)     // Catch:{ IOException -> 0x0065 }
            if (r6 != 0) goto L_0x0062
            if (r10 == 0) goto L_0x005f
            java.lang.String r6 = r5.getName()     // Catch:{ IOException -> 0x0065 }
            boolean r6 = r10.a(r7, r6)     // Catch:{ IOException -> 0x0065 }
            if (r6 == 0) goto L_0x0062
        L_0x005f:
            r1.add(r5)     // Catch:{ IOException -> 0x0065 }
        L_0x0062:
            int r4 = r4 + 1
            goto L_0x0048
        L_0x0065:
            r2 = move-exception
            org.slf4j.Logger r4 = f91755a
            java.lang.String r5 = "DS enumeration failed"
            r4.debug((java.lang.String) r5, (java.lang.Throwable) r2)
        L_0x006d:
            jcifs.smb.w0 r2 = jcifs.smb.w0.i(r9)
            java.lang.String r4 = r8.h()     // Catch:{ SmbException -> 0x010c, IOException -> 0x00fa }
            jcifs.smb.y0 r2 = r2.d(r8, r4)     // Catch:{ SmbException -> 0x010c, IOException -> 0x00fa }
            jcifs.smb.r0 r4 = r2.J()     // Catch:{ all -> 0x00ec }
            jcifs.smb.t0 r5 = r4.a0()     // Catch:{ all -> 0x00de }
            tl.b r6 = r5.O3()     // Catch:{ IOException -> 0x008c }
            jcifs.smb.j[] r8 = c(r9, r8, r6)     // Catch:{ IOException -> 0x008c }
            goto L_0x009e
        L_0x008a:
            r7 = move-exception
            goto L_0x00d1
        L_0x008c:
            r8 = move-exception
            boolean r9 = r2.t()     // Catch:{ all -> 0x008a }
            if (r9 != 0) goto L_0x00d0
            org.slf4j.Logger r9 = f91755a     // Catch:{ all -> 0x008a }
            java.lang.String r6 = "doMsrpcShareEnum failed"
            r9.debug((java.lang.String) r6, (java.lang.Throwable) r8)     // Catch:{ all -> 0x008a }
            jcifs.smb.j[] r8 = d(r2)     // Catch:{ all -> 0x008a }
        L_0x009e:
            int r9 = r8.length     // Catch:{ all -> 0x008a }
            if (r3 >= r9) goto L_0x00bb
            r9 = r8[r3]     // Catch:{ all -> 0x008a }
            boolean r6 = r1.contains(r9)     // Catch:{ all -> 0x008a }
            if (r6 != 0) goto L_0x00b8
            if (r10 == 0) goto L_0x00b5
            java.lang.String r6 = r9.getName()     // Catch:{ all -> 0x008a }
            boolean r6 = r10.a(r7, r6)     // Catch:{ all -> 0x008a }
            if (r6 == 0) goto L_0x00b8
        L_0x00b5:
            r1.add(r9)     // Catch:{ all -> 0x008a }
        L_0x00b8:
            int r3 = r3 + 1
            goto L_0x009e
        L_0x00bb:
            if (r5 == 0) goto L_0x00c0
            r5.close()     // Catch:{ all -> 0x00de }
        L_0x00c0:
            r4.close()     // Catch:{ all -> 0x00ec }
            r2.close()     // Catch:{ SmbException -> 0x010c, IOException -> 0x00fa }
            jcifs.smb.z r8 = new jcifs.smb.z
            java.util.Iterator r9 = r1.iterator()
            r8.<init>(r7, r9, r11)
            return r8
        L_0x00d0:
            throw r8     // Catch:{ all -> 0x008a }
        L_0x00d1:
            throw r7     // Catch:{ all -> 0x00d2 }
        L_0x00d2:
            r8 = move-exception
            if (r5 == 0) goto L_0x00dd
            r5.close()     // Catch:{ all -> 0x00d9 }
            goto L_0x00dd
        L_0x00d9:
            r9 = move-exception
            r7.addSuppressed(r9)     // Catch:{ all -> 0x00de }
        L_0x00dd:
            throw r8     // Catch:{ all -> 0x00de }
        L_0x00de:
            r7 = move-exception
            throw r7     // Catch:{ all -> 0x00e0 }
        L_0x00e0:
            r8 = move-exception
            if (r4 == 0) goto L_0x00eb
            r4.close()     // Catch:{ all -> 0x00e7 }
            goto L_0x00eb
        L_0x00e7:
            r9 = move-exception
            r7.addSuppressed(r9)     // Catch:{ all -> 0x00ec }
        L_0x00eb:
            throw r8     // Catch:{ all -> 0x00ec }
        L_0x00ec:
            r7 = move-exception
            throw r7     // Catch:{ all -> 0x00ee }
        L_0x00ee:
            r8 = move-exception
            if (r2 == 0) goto L_0x00f9
            r2.close()     // Catch:{ all -> 0x00f5 }
            goto L_0x00f9
        L_0x00f5:
            r9 = move-exception
            r7.addSuppressed(r9)     // Catch:{ SmbException -> 0x010c, IOException -> 0x00fa }
        L_0x00f9:
            throw r8     // Catch:{ SmbException -> 0x010c, IOException -> 0x00fa }
        L_0x00fa:
            r7 = move-exception
            org.slf4j.Logger r8 = f91755a
            java.lang.String r9 = "doNetShareEnum failed"
            r8.debug((java.lang.String) r9, (java.lang.Throwable) r7)
            jcifs.smb.SmbException r8 = new jcifs.smb.SmbException
            java.lang.String r9 = r0.toString()
            r8.<init>((java.lang.String) r9, (java.lang.Throwable) r7)
            throw r8
        L_0x010c:
            r7 = move-exception
            throw r7
        L_0x010e:
            jcifs.smb.SmbException r7 = new jcifs.smb.SmbException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "The requested list operations is invalid: "
            r8.append(r9)
            java.lang.String r9 = r0.toString()
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L_0x0129:
            jcifs.smb.SmbException r7 = new jcifs.smb.SmbException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = r0.toString()
            r8.append(r9)
            java.lang.String r9 = " directory must end with '/'"
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.b0.e(jcifs.smb.c0, java.lang.String, int, tl.s, tl.r):tl.e");
    }

    private static e f(tl.d dVar, tl.b0 b0Var, tl.b bVar, String str) throws MalformedURLException, DcerpcException {
        return e.l(String.format("ncacn_np:%s[endpoint=%s,address=%s]", new Object[]{b0Var.b(), str, bVar.g()}), dVar);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0034, code lost:
        r5 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0035, code lost:
        if (r4 != null) goto L_0x0037;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        r4.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x003b, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        r3.addSuppressed(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x003f, code lost:
        throw r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0052, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0053, code lost:
        if (r2 != null) goto L_0x0055;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:?, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x005d, code lost:
        throw r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static java.lang.String[] g(jcifs.smb.c0 r2, java.lang.String r3, int r4, jcifs.smb.h0 r5, jcifs.smb.d0 r6) throws jcifs.smb.SmbException {
        /*
            r0 = 0
            if (r5 != 0) goto L_0x0005
            r1 = r0
            goto L_0x000a
        L_0x0005:
            jcifs.smb.b0$a r1 = new jcifs.smb.b0$a     // Catch:{ CIFSException -> 0x005e }
            r1.<init>(r5)     // Catch:{ CIFSException -> 0x005e }
        L_0x000a:
            if (r6 != 0) goto L_0x000d
            goto L_0x0012
        L_0x000d:
            jcifs.smb.b0$b r0 = new jcifs.smb.b0$b     // Catch:{ CIFSException -> 0x005e }
            r0.<init>(r6)     // Catch:{ CIFSException -> 0x005e }
        L_0x0012:
            tl.e r2 = b(r2, r3, r4, r1, r0)     // Catch:{ CIFSException -> 0x005e }
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ all -> 0x0050 }
            r3.<init>()     // Catch:{ all -> 0x0050 }
        L_0x001b:
            boolean r4 = r2.hasNext()     // Catch:{ all -> 0x0050 }
            if (r4 == 0) goto L_0x0040
            java.lang.Object r4 = r2.next()     // Catch:{ all -> 0x0050 }
            tl.a0 r4 = (tl.a0) r4     // Catch:{ all -> 0x0050 }
            java.lang.String r5 = r4.getName()     // Catch:{ all -> 0x0032 }
            r3.add(r5)     // Catch:{ all -> 0x0032 }
            r4.close()     // Catch:{ all -> 0x0050 }
            goto L_0x001b
        L_0x0032:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0034 }
        L_0x0034:
            r5 = move-exception
            if (r4 == 0) goto L_0x003f
            r4.close()     // Catch:{ all -> 0x003b }
            goto L_0x003f
        L_0x003b:
            r4 = move-exception
            r3.addSuppressed(r4)     // Catch:{ all -> 0x0050 }
        L_0x003f:
            throw r5     // Catch:{ all -> 0x0050 }
        L_0x0040:
            int r4 = r3.size()     // Catch:{ all -> 0x0050 }
            java.lang.String[] r4 = new java.lang.String[r4]     // Catch:{ all -> 0x0050 }
            java.lang.Object[] r3 = r3.toArray(r4)     // Catch:{ all -> 0x0050 }
            java.lang.String[] r3 = (java.lang.String[]) r3     // Catch:{ all -> 0x0050 }
            r2.close()     // Catch:{ CIFSException -> 0x005e }
            return r3
        L_0x0050:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0052 }
        L_0x0052:
            r4 = move-exception
            if (r2 == 0) goto L_0x005d
            r2.close()     // Catch:{ all -> 0x0059 }
            goto L_0x005d
        L_0x0059:
            r2 = move-exception
            r3.addSuppressed(r2)     // Catch:{ CIFSException -> 0x005e }
        L_0x005d:
            throw r4     // Catch:{ CIFSException -> 0x005e }
        L_0x005e:
            r2 = move-exception
            jcifs.smb.SmbException r2 = jcifs.smb.SmbException.wrap(r2)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.b0.g(jcifs.smb.c0, java.lang.String, int, jcifs.smb.h0, jcifs.smb.d0):java.lang.String[]");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0039, code lost:
        r5 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x003a, code lost:
        if (r4 != null) goto L_0x003c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        r4.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0040, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:?, code lost:
        r3.addSuppressed(r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0044, code lost:
        throw r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0057, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0058, code lost:
        if (r2 != null) goto L_0x005a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:?, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0062, code lost:
        throw r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static jcifs.smb.c0[] h(jcifs.smb.c0 r2, java.lang.String r3, int r4, jcifs.smb.h0 r5, jcifs.smb.d0 r6) throws jcifs.smb.SmbException {
        /*
            r0 = 0
            if (r5 != 0) goto L_0x0005
            r1 = r0
            goto L_0x000a
        L_0x0005:
            jcifs.smb.b0$d r1 = new jcifs.smb.b0$d     // Catch:{ CIFSException -> 0x0063 }
            r1.<init>(r5)     // Catch:{ CIFSException -> 0x0063 }
        L_0x000a:
            if (r6 != 0) goto L_0x000d
            goto L_0x0012
        L_0x000d:
            jcifs.smb.b0$c r0 = new jcifs.smb.b0$c     // Catch:{ CIFSException -> 0x0063 }
            r0.<init>(r6)     // Catch:{ CIFSException -> 0x0063 }
        L_0x0012:
            tl.e r2 = b(r2, r3, r4, r1, r0)     // Catch:{ CIFSException -> 0x0063 }
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch:{ all -> 0x0055 }
            r3.<init>()     // Catch:{ all -> 0x0055 }
        L_0x001b:
            boolean r4 = r2.hasNext()     // Catch:{ all -> 0x0055 }
            if (r4 == 0) goto L_0x0045
            java.lang.Object r4 = r2.next()     // Catch:{ all -> 0x0055 }
            tl.a0 r4 = (tl.a0) r4     // Catch:{ all -> 0x0055 }
            boolean r5 = r4 instanceof jcifs.smb.c0     // Catch:{ all -> 0x0037 }
            if (r5 == 0) goto L_0x0031
            r5 = r4
            jcifs.smb.c0 r5 = (jcifs.smb.c0) r5     // Catch:{ all -> 0x0037 }
            r3.add(r5)     // Catch:{ all -> 0x0037 }
        L_0x0031:
            if (r4 == 0) goto L_0x001b
            r4.close()     // Catch:{ all -> 0x0055 }
            goto L_0x001b
        L_0x0037:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0039 }
        L_0x0039:
            r5 = move-exception
            if (r4 == 0) goto L_0x0044
            r4.close()     // Catch:{ all -> 0x0040 }
            goto L_0x0044
        L_0x0040:
            r4 = move-exception
            r3.addSuppressed(r4)     // Catch:{ all -> 0x0055 }
        L_0x0044:
            throw r5     // Catch:{ all -> 0x0055 }
        L_0x0045:
            int r4 = r3.size()     // Catch:{ all -> 0x0055 }
            jcifs.smb.c0[] r4 = new jcifs.smb.c0[r4]     // Catch:{ all -> 0x0055 }
            java.lang.Object[] r3 = r3.toArray(r4)     // Catch:{ all -> 0x0055 }
            jcifs.smb.c0[] r3 = (jcifs.smb.c0[]) r3     // Catch:{ all -> 0x0055 }
            r2.close()     // Catch:{ CIFSException -> 0x0063 }
            return r3
        L_0x0055:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0057 }
        L_0x0057:
            r4 = move-exception
            if (r2 == 0) goto L_0x0062
            r2.close()     // Catch:{ all -> 0x005e }
            goto L_0x0062
        L_0x005e:
            r2 = move-exception
            r3.addSuppressed(r2)     // Catch:{ CIFSException -> 0x0063 }
        L_0x0062:
            throw r4     // Catch:{ CIFSException -> 0x0063 }
        L_0x0063:
            r2 = move-exception
            jcifs.smb.SmbException r2 = jcifs.smb.SmbException.wrap(r2)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.b0.h(jcifs.smb.c0, java.lang.String, int, jcifs.smb.h0, jcifs.smb.d0):jcifs.smb.c0[]");
    }

    private static i i(r rVar) {
        if (!(rVar instanceof c)) {
            return null;
        }
        d0 b10 = ((c) rVar).b();
        if (b10 instanceof i) {
            return (i) b10;
        }
        return null;
    }
}
