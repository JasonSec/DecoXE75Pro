package jcifs.smb;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.net.UnknownHostException;
import jcifs.CIFSException;
import jcifs.context.e;
import jcifs.internal.smb1.com.l;
import jcifs.internal.smb1.com.q;
import jcifs.internal.smb1.com.z;
import jcifs.internal.smb1.trans2.f;
import jcifs.internal.smb1.trans2.g;
import jcifs.internal.smb1.trans2.h;
import jcifs.internal.smb1.trans2.j;
import jcifs.internal.smb2.info.c;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.a0;
import tl.b0;
import tl.d;
import tl.g0;
import tl.r;
import tl.s;
import tl.v;
import ul.a;
import ul.i;
import vl.b;
import vl.k;

public class c0 extends URLConnection implements a0, v {

    /* renamed from: m  reason: collision with root package name */
    protected static final int f91771m = 32767;

    /* renamed from: n  reason: collision with root package name */
    protected static final int f91772n = 12455;

    /* renamed from: o  reason: collision with root package name */
    protected static final int f91773o = 5000;

    /* renamed from: p  reason: collision with root package name */
    protected static final int f91774p = 46;

    /* renamed from: q  reason: collision with root package name */
    protected static final int f91775q = 1472;

    /* renamed from: r  reason: collision with root package name */
    private static Logger f91776r = LoggerFactory.getLogger((Class<?>) c0.class);

    /* renamed from: a  reason: collision with root package name */
    private long f91777a;

    /* renamed from: b  reason: collision with root package name */
    private long f91778b;

    /* renamed from: c  reason: collision with root package name */
    private long f91779c;

    /* renamed from: d  reason: collision with root package name */
    private int f91780d;

    /* renamed from: e  reason: collision with root package name */
    private long f91781e;

    /* renamed from: f  reason: collision with root package name */
    private long f91782f;

    /* renamed from: g  reason: collision with root package name */
    private long f91783g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f91784h;

    /* renamed from: i  reason: collision with root package name */
    private d f91785i;

    /* renamed from: j  reason: collision with root package name */
    private w0 f91786j;

    /* renamed from: k  reason: collision with root package name */
    protected final p0 f91787k;

    /* renamed from: l  reason: collision with root package name */
    private y0 f91788l;

    @Deprecated
    public c0(String str) throws MalformedURLException {
        this(new URL((URL) null, str, e.q().m()));
    }

    public c0(String str, d dVar) throws MalformedURLException {
        this(new URL((URL) null, str, dVar.m()), dVar);
    }

    @Deprecated
    public c0(URL url) throws MalformedURLException {
        this(url, e.q().f(new NtlmPasswordAuthentication(e.q(), url.getUserInfo())));
    }

    public c0(URL url, d dVar) throws MalformedURLException {
        super(url);
        if (url.getPath() == null || url.getPath().isEmpty() || url.getPath().charAt(0) == '/') {
            this.f91785i = dVar;
            this.f91787k = new p0(dVar, url);
            this.f91786j = w0.i(dVar);
            return;
        }
        throw new MalformedURLException("Invalid SMB URL: " + url);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public c0(tl.a0 r5, java.lang.String r6) throws java.net.MalformedURLException, java.net.UnknownHostException {
        /*
            r4 = this;
            boolean r0 = U(r5)
            if (r0 == 0) goto L_0x002a
            java.net.URL r0 = new java.net.URL
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "smb://"
            r1.append(r2)
            java.lang.String r2 = a(r6)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            tl.d r2 = r5.getContext()
            java.net.URLStreamHandler r2 = r2.m()
            r3 = 0
            r0.<init>(r3, r1, r2)
            goto L_0x0043
        L_0x002a:
            java.net.URL r0 = new java.net.URL
            tl.b0 r1 = r5.D2()
            java.net.URL r1 = r1.l()
            java.lang.String r2 = a(r6)
            tl.d r3 = r5.getContext()
            java.net.URLStreamHandler r3 = r3.m()
            r0.<init>(r1, r2, r3)
        L_0x0043:
            tl.d r1 = r5.getContext()
            r4.<init>((java.net.URL) r0, (tl.d) r1)
            r4.F2(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.c0.<init>(tl.a0, java.lang.String):void");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    c0(tl.a0 r9, java.lang.String r10, boolean r11, int r12, int r13, long r14, long r16, long r18, long r20) throws java.net.MalformedURLException {
        /*
            r8 = this;
            r0 = r8
            r1 = r13
            boolean r2 = U(r9)
            java.lang.String r3 = ""
            java.lang.String r4 = "/"
            if (r2 == 0) goto L_0x002d
            java.net.URL r2 = new java.net.URL
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "smb://"
            r5.append(r6)
            java.lang.String r6 = a(r10)
            r5.append(r6)
            r5.append(r4)
            java.lang.String r5 = r5.toString()
            java.net.URLStreamHandler r6 = jcifs.smb.l.f91896c
            r7 = 0
            r2.<init>(r7, r5, r6)
            goto L_0x0054
        L_0x002d:
            java.net.URL r2 = new java.net.URL
            tl.b0 r5 = r9.D2()
            java.net.URL r5 = r5.l()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r7 = a(r10)
            r6.append(r7)
            r7 = r1 & 16
            if (r7 <= 0) goto L_0x0049
            r7 = r4
            goto L_0x004a
        L_0x0049:
            r7 = r3
        L_0x004a:
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            r2.<init>(r5, r6)
        L_0x0054:
            tl.d r5 = r9.getContext()
            r8.<init>((java.net.URL) r2, (tl.d) r5)
            boolean r2 = U(r9)
            if (r2 != 0) goto L_0x007a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r5 = r10
            r2.append(r10)
            r5 = r1 & 16
            if (r5 <= 0) goto L_0x006f
            r3 = r4
        L_0x006f:
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r3 = r9
            r8.F2(r9, r2)
        L_0x007a:
            jcifs.smb.p0 r2 = r0.f91787k
            r3 = r12
            r2.B(r12)
            r0.f91780d = r1
            r1 = r14
            r0.f91777a = r1
            r1 = r16
            r0.f91778b = r1
            r1 = r18
            r0.f91779c = r1
            r1 = r20
            r0.f91782f = r1
            r1 = 1
            r0.f91784h = r1
            if (r11 == 0) goto L_0x00ab
            long r1 = java.lang.System.currentTimeMillis()
            tl.d r3 = r8.getContext()
            tl.g r3 = r3.b()
            long r3 = r3.L()
            long r1 = r1 + r3
            r0.f91783g = r1
            r0.f91781e = r1
        L_0x00ab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.c0.<init>(tl.a0, java.lang.String, boolean, int, int, long, long, long, long):void");
    }

    private void F2(a0 a0Var, String str) {
        this.f91787k.A(a0Var.D2(), str);
        this.f91786j = (a0Var.D2().d() == null || !(a0Var instanceof c0)) ? w0.i(a0Var.getContext()) : w0.h(((c0) a0Var).f91786j);
    }

    private static boolean U(a0 a0Var) {
        try {
            return a0Var.D2().f();
        } catch (CIFSException e10) {
            f91776r.debug("Failed to check for workgroup", (Throwable) e10);
            return false;
        }
    }

    private static String a(String str) throws MalformedURLException {
        if (str != null && str.length() != 0) {
            return str;
        }
        throw new MalformedURLException("Name must not be empty");
    }

    private a l(y0 y0Var) throws CIFSException, SmbException {
        Class cls = a.class;
        try {
            return (a) u2(y0Var, cls, (byte) 3);
        } catch (SmbException e10) {
            f91776r.debug("getDiskFreeSpace", (Throwable) e10);
            int ntStatus = e10.getNtStatus();
            if ((ntStatus == -1073741823 || ntStatus == -1073741821) && !y0Var.t()) {
                return (a) u2(y0Var, cls, (byte) -1);
            }
            throw e10;
        }
    }

    private void o2(jcifs.internal.dtyp.a[] aVarArr, boolean z10) throws IOException {
        String h10 = this.f91787k.h();
        if (z10) {
            int length = aVarArr.length;
            u[] uVarArr = new u[length];
            for (int i10 = 0; i10 < aVarArr.length; i10++) {
                uVarArr[i10] = aVarArr[i10].g();
            }
            for (int i11 = 0; i11 < length; i11 += 64) {
                int i12 = length - i11;
                getContext().l().c(getContext(), h10, uVarArr, i11, i12 > 64 ? 64 : i12);
            }
            return;
        }
        for (jcifs.internal.dtyp.a m10 : aVarArr) {
            m10.g().r(h10, getContext());
        }
    }

    private <T extends k> T u2(y0 y0Var, Class<T> cls, byte b10) throws CIFSException {
        if (y0Var.t()) {
            c cVar = new c(y0Var.b());
            cVar.o1(b10);
            return (k) ((jcifs.internal.smb2.info.d) c3(y0Var, cVar, new jcifs.internal.smb2.c[0])).o1(cls);
        }
        g gVar = new g(y0Var.b(), b10);
        y0Var.h(new f(y0Var.b(), b10), gVar, new RequestParam[0]);
        return gVar.A1(cls);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0051, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0052, code lost:
        if (r0 != null) goto L_0x0054;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0058, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0059, code lost:
        r6.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x005c, code lost:
        throw r1;
     */
    /* renamed from: A */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public jcifs.smb.u b1(boolean r6) throws java.io.IOException {
        /*
            r5 = this;
            jcifs.smb.y0 r0 = r5.j()
            r1 = 1
            jcifs.internal.dtyp.b r1 = r5.z2(r0, r1)     // Catch:{ all -> 0x004f }
            jcifs.smb.u r1 = r1.g()     // Catch:{ all -> 0x004f }
            if (r1 != 0) goto L_0x0016
            if (r0 == 0) goto L_0x0014
            r0.close()
        L_0x0014:
            r6 = 0
            return r6
        L_0x0016:
            jcifs.smb.p0 r2 = r5.f91787k     // Catch:{ all -> 0x004f }
            java.lang.String r2 = r2.h()     // Catch:{ all -> 0x004f }
            if (r6 == 0) goto L_0x0042
            tl.d r6 = r5.getContext()     // Catch:{ IOException -> 0x0026 }
            r1.z(r2, r6)     // Catch:{ IOException -> 0x0026 }
            goto L_0x0049
        L_0x0026:
            r6 = move-exception
            org.slf4j.Logger r2 = f91776r     // Catch:{ all -> 0x004f }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x004f }
            r3.<init>()     // Catch:{ all -> 0x004f }
            java.lang.String r4 = "Failed to resolve SID "
            r3.append(r4)     // Catch:{ all -> 0x004f }
            java.lang.String r4 = r1.toString()     // Catch:{ all -> 0x004f }
            r3.append(r4)     // Catch:{ all -> 0x004f }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x004f }
            r2.warn((java.lang.String) r3, (java.lang.Throwable) r6)     // Catch:{ all -> 0x004f }
            goto L_0x0049
        L_0x0042:
            tl.d r6 = r5.getContext()     // Catch:{ all -> 0x004f }
            r1.r(r2, r6)     // Catch:{ all -> 0x004f }
        L_0x0049:
            if (r0 == 0) goto L_0x004e
            r0.close()
        L_0x004e:
            return r1
        L_0x004f:
            r6 = move-exception
            throw r6     // Catch:{ all -> 0x0051 }
        L_0x0051:
            r1 = move-exception
            if (r0 == 0) goto L_0x005c
            r0.close()     // Catch:{ all -> 0x0058 }
            goto L_0x005c
        L_0x0058:
            r0 = move-exception
            r6.addSuppressed(r0)
        L_0x005c:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.c0.b1(boolean):jcifs.smb.u");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00ee, code lost:
        r13 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00ef, code lost:
        if (r8 != null) goto L_0x00f1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:?, code lost:
        r8.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00f5, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:?, code lost:
        r12.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x00f9, code lost:
        throw r13;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00fc, code lost:
        r13 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00fd, code lost:
        if (r7 != null) goto L_0x00ff;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:?, code lost:
        r7.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0107, code lost:
        throw r13;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void A0(tl.a0 r12, boolean r13) throws jcifs.smb.SmbException {
        /*
            r11 = this;
            boolean r0 = r12 instanceof jcifs.smb.c0
            if (r0 == 0) goto L_0x010e
            jcifs.smb.c0 r12 = (jcifs.smb.c0) r12
            jcifs.smb.y0 r7 = r11.j()     // Catch:{ CIFSException -> 0x0108 }
            jcifs.smb.y0 r8 = r12.j()     // Catch:{ all -> 0x00fa }
            boolean r0 = r11.c1()     // Catch:{ all -> 0x00ec }
            if (r0 == 0) goto L_0x00e2
            r12.c1()     // Catch:{ all -> 0x00ec }
            jcifs.smb.p0 r0 = r11.f91787k     // Catch:{ all -> 0x00ec }
            boolean r0 = r0.x()     // Catch:{ all -> 0x00ec }
            if (r0 != 0) goto L_0x00da
            jcifs.smb.p0 r0 = r12.f91787k     // Catch:{ all -> 0x00ec }
            boolean r0 = r0.x()     // Catch:{ all -> 0x00ec }
            if (r0 != 0) goto L_0x00da
            boolean r0 = r7.p0(r8)     // Catch:{ all -> 0x00ec }
            if (r0 != 0) goto L_0x0042
            r11.c1()     // Catch:{ all -> 0x00ec }
            r12.c1()     // Catch:{ all -> 0x00ec }
            boolean r0 = r7.p0(r8)     // Catch:{ all -> 0x00ec }
            if (r0 == 0) goto L_0x003a
            goto L_0x0042
        L_0x003a:
            jcifs.smb.SmbException r12 = new jcifs.smb.SmbException     // Catch:{ all -> 0x00ec }
            java.lang.String r13 = "Cannot rename between different trees"
            r12.<init>(r13)     // Catch:{ all -> 0x00ec }
            throw r12     // Catch:{ all -> 0x00ec }
        L_0x0042:
            org.slf4j.Logger r0 = f91776r     // Catch:{ all -> 0x00ec }
            boolean r0 = r0.isDebugEnabled()     // Catch:{ all -> 0x00ec }
            if (r0 == 0) goto L_0x0070
            org.slf4j.Logger r0 = f91776r     // Catch:{ all -> 0x00ec }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ all -> 0x00ec }
            r1.<init>()     // Catch:{ all -> 0x00ec }
            java.lang.String r2 = "renameTo: "
            r1.append(r2)     // Catch:{ all -> 0x00ec }
            java.lang.String r2 = r11.R()     // Catch:{ all -> 0x00ec }
            r1.append(r2)     // Catch:{ all -> 0x00ec }
            java.lang.String r2 = " -> "
            r1.append(r2)     // Catch:{ all -> 0x00ec }
            java.lang.String r2 = r12.R()     // Catch:{ all -> 0x00ec }
            r1.append(r2)     // Catch:{ all -> 0x00ec }
            java.lang.String r1 = r1.toString()     // Catch:{ all -> 0x00ec }
            r0.debug(r1)     // Catch:{ all -> 0x00ec }
        L_0x0070:
            r9 = 0
            r12.f91783g = r9     // Catch:{ all -> 0x00ec }
            r12.f91781e = r9     // Catch:{ all -> 0x00ec }
            boolean r0 = r7.t()     // Catch:{ all -> 0x00ec }
            r1 = 0
            if (r0 == 0) goto L_0x00a4
            jcifs.internal.smb2.info.e r5 = new jcifs.internal.smb2.info.e     // Catch:{ all -> 0x00ec }
            tl.g r0 = r7.b()     // Catch:{ all -> 0x00ec }
            r5.<init>(r0)     // Catch:{ all -> 0x00ec }
            vl.i r0 = new vl.i     // Catch:{ all -> 0x00ec }
            java.lang.String r12 = r12.R()     // Catch:{ all -> 0x00ec }
            r2 = 1
            java.lang.String r12 = r12.substring(r2)     // Catch:{ all -> 0x00ec }
            r0.<init>(r12, r13)     // Catch:{ all -> 0x00ec }
            r5.o1(r0)     // Catch:{ all -> 0x00ec }
            r2 = 1
            r3 = 65792(0x10100, float:9.2194E-41)
            r4 = 3
            jcifs.internal.smb2.c[] r6 = new jcifs.internal.smb2.c[r1]     // Catch:{ all -> 0x00ec }
            r0 = r11
            r1 = r7
            r0.P2(r1, r2, r3, r4, r5, r6)     // Catch:{ all -> 0x00ec }
            goto L_0x00c5
        L_0x00a4:
            if (r13 != 0) goto L_0x00d2
            jcifs.internal.smb1.com.u r13 = new jcifs.internal.smb1.com.u     // Catch:{ all -> 0x00ec }
            tl.g r0 = r7.b()     // Catch:{ all -> 0x00ec }
            java.lang.String r2 = r11.R()     // Catch:{ all -> 0x00ec }
            java.lang.String r12 = r12.R()     // Catch:{ all -> 0x00ec }
            r13.<init>(r0, r2, r12)     // Catch:{ all -> 0x00ec }
            jcifs.internal.smb1.com.c r12 = new jcifs.internal.smb1.com.c     // Catch:{ all -> 0x00ec }
            tl.g r0 = r7.b()     // Catch:{ all -> 0x00ec }
            r12.<init>(r0)     // Catch:{ all -> 0x00ec }
            jcifs.smb.RequestParam[] r0 = new jcifs.smb.RequestParam[r1]     // Catch:{ all -> 0x00ec }
            r7.h(r13, r12, r0)     // Catch:{ all -> 0x00ec }
        L_0x00c5:
            r11.f91783g = r9     // Catch:{ all -> 0x00ec }
            r11.f91781e = r9     // Catch:{ all -> 0x00ec }
            if (r8 == 0) goto L_0x00ce
            r8.close()     // Catch:{ all -> 0x00fa }
        L_0x00ce:
            r7.close()     // Catch:{ CIFSException -> 0x0108 }
            return
        L_0x00d2:
            jcifs.smb.SmbUnsupportedOperationException r12 = new jcifs.smb.SmbUnsupportedOperationException     // Catch:{ all -> 0x00ec }
            java.lang.String r13 = "Replacing rename only supported with SMB2"
            r12.<init>(r13)     // Catch:{ all -> 0x00ec }
            throw r12     // Catch:{ all -> 0x00ec }
        L_0x00da:
            jcifs.smb.SmbException r12 = new jcifs.smb.SmbException     // Catch:{ all -> 0x00ec }
            java.lang.String r13 = "Invalid operation for workgroups, servers, or shares"
            r12.<init>(r13)     // Catch:{ all -> 0x00ec }
            throw r12     // Catch:{ all -> 0x00ec }
        L_0x00e2:
            jcifs.smb.SmbException r12 = new jcifs.smb.SmbException     // Catch:{ all -> 0x00ec }
            r13 = -1073741772(0xffffffffc0000034, float:-2.0000124)
            r0 = 0
            r12.<init>((int) r13, (java.lang.Throwable) r0)     // Catch:{ all -> 0x00ec }
            throw r12     // Catch:{ all -> 0x00ec }
        L_0x00ec:
            r12 = move-exception
            throw r12     // Catch:{ all -> 0x00ee }
        L_0x00ee:
            r13 = move-exception
            if (r8 == 0) goto L_0x00f9
            r8.close()     // Catch:{ all -> 0x00f5 }
            goto L_0x00f9
        L_0x00f5:
            r0 = move-exception
            r12.addSuppressed(r0)     // Catch:{ all -> 0x00fa }
        L_0x00f9:
            throw r13     // Catch:{ all -> 0x00fa }
        L_0x00fa:
            r12 = move-exception
            throw r12     // Catch:{ all -> 0x00fc }
        L_0x00fc:
            r13 = move-exception
            if (r7 == 0) goto L_0x0107
            r7.close()     // Catch:{ all -> 0x0103 }
            goto L_0x0107
        L_0x0103:
            r0 = move-exception
            r12.addSuppressed(r0)     // Catch:{ CIFSException -> 0x0108 }
        L_0x0107:
            throw r13     // Catch:{ CIFSException -> 0x0108 }
        L_0x0108:
            r12 = move-exception
            jcifs.smb.SmbException r12 = jcifs.smb.SmbException.wrap(r12)
            throw r12
        L_0x010e:
            jcifs.smb.SmbException r12 = new jcifs.smb.SmbException
            java.lang.String r13 = "Invalid target resource"
            r12.<init>(r13)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.c0.A0(tl.a0, boolean):void");
    }

    public String B() {
        return this.f91787k.getParent();
    }

    public void B0() throws SmbException {
        O0(d() & -2);
    }

    /* renamed from: C */
    public jcifs.internal.dtyp.a[] R1() throws IOException {
        return I2(false);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001a, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001b, code lost:
        if (r0 != null) goto L_0x001d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0021, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0022, code lost:
        r3.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0025, code lost:
        throw r1;
     */
    /* renamed from: D */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public jcifs.internal.dtyp.a[] I2(boolean r3) throws java.io.IOException {
        /*
            r2 = this;
            jcifs.smb.y0 r0 = r2.j()
            r1 = 4
            jcifs.internal.dtyp.b r1 = r2.z2(r0, r1)     // Catch:{ all -> 0x0018 }
            jcifs.internal.dtyp.a[] r1 = r1.a()     // Catch:{ all -> 0x0018 }
            if (r1 == 0) goto L_0x0012
            r2.o2(r1, r3)     // Catch:{ all -> 0x0018 }
        L_0x0012:
            if (r0 == 0) goto L_0x0017
            r0.close()
        L_0x0017:
            return r1
        L_0x0018:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x001a }
        L_0x001a:
            r1 = move-exception
            if (r0 == 0) goto L_0x0025
            r0.close()     // Catch:{ all -> 0x0021 }
            goto L_0x0025
        L_0x0021:
            r0 = move-exception
            r3.addSuppressed(r0)
        L_0x0025:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.c0.I2(boolean):jcifs.internal.dtyp.a[]");
    }

    public c0[] D0(d0 d0Var) throws SmbException {
        return b0.h(this, "*", 22, (h0) null, d0Var);
    }

    public b0 D2() {
        return this.f91787k;
    }

    public c0[] E0(h0 h0Var) throws SmbException {
        return b0.h(this, "*", 22, h0Var, (d0) null);
    }

    public String F() {
        return this.f91787k.b();
    }

    public boolean H0() throws SmbException {
        if (this.f91787k.x()) {
            return true;
        }
        if (!c1()) {
            return false;
        }
        return (this.f91780d & 16) == 16;
    }

    /* renamed from: H1 */
    public g0 k0(boolean z10, int i10, int i11, int i12) throws SmbException {
        return new g0(this, z10, i10, i11, i12);
    }

    public String I() {
        return this.f91787k.h();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0088, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0089, code lost:
        if (r1 != null) goto L_0x008b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0093, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void I0() throws jcifs.smb.SmbException {
        /*
            r7 = this;
            jcifs.smb.p0 r0 = r7.f91787k
            java.lang.String r0 = r0.getParent()
            jcifs.smb.y0 r1 = r7.j()     // Catch:{ CIFSException -> 0x009d, MalformedURLException -> 0x0094 }
            jcifs.smb.c0 r2 = new jcifs.smb.c0     // Catch:{ all -> 0x0086 }
            tl.d r3 = r7.getContext()     // Catch:{ all -> 0x0086 }
            r2.<init>((java.lang.String) r0, (tl.d) r3)     // Catch:{ all -> 0x0086 }
            boolean r3 = r2.c1()     // Catch:{ SmbException -> 0x005b }
            if (r3 != 0) goto L_0x003a
            org.slf4j.Logger r3 = f91776r     // Catch:{ SmbException -> 0x005b }
            boolean r3 = r3.isDebugEnabled()     // Catch:{ SmbException -> 0x005b }
            if (r3 == 0) goto L_0x0037
            org.slf4j.Logger r3 = f91776r     // Catch:{ SmbException -> 0x005b }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ SmbException -> 0x005b }
            r4.<init>()     // Catch:{ SmbException -> 0x005b }
            java.lang.String r5 = "Parent does not exist "
            r4.append(r5)     // Catch:{ SmbException -> 0x005b }
            r4.append(r0)     // Catch:{ SmbException -> 0x005b }
            java.lang.String r4 = r4.toString()     // Catch:{ SmbException -> 0x005b }
            r3.debug(r4)     // Catch:{ SmbException -> 0x005b }
        L_0x0037:
            r2.I0()     // Catch:{ SmbException -> 0x005b }
        L_0x003a:
            r7.Y1()     // Catch:{ SmbException -> 0x003e }
            goto L_0x004f
        L_0x003e:
            r0 = move-exception
            org.slf4j.Logger r3 = f91776r     // Catch:{ all -> 0x0059 }
            java.lang.String r4 = "mkdirs"
            r3.debug((java.lang.String) r4, (java.lang.Throwable) r0)     // Catch:{ all -> 0x0059 }
            int r3 = r0.getNtStatus()     // Catch:{ all -> 0x0059 }
            r4 = -1073741771(0xffffffffc0000035, float:-2.0000126)
            if (r3 != r4) goto L_0x0058
        L_0x004f:
            r2.close()     // Catch:{ all -> 0x0086 }
            if (r1 == 0) goto L_0x0057
            r1.close()     // Catch:{ CIFSException -> 0x009d, MalformedURLException -> 0x0094 }
        L_0x0057:
            return
        L_0x0058:
            throw r0     // Catch:{ all -> 0x0059 }
        L_0x0059:
            r0 = move-exception
            goto L_0x007b
        L_0x005b:
            r3 = move-exception
            org.slf4j.Logger r4 = f91776r     // Catch:{ all -> 0x0059 }
            boolean r4 = r4.isDebugEnabled()     // Catch:{ all -> 0x0059 }
            if (r4 == 0) goto L_0x007a
            org.slf4j.Logger r4 = f91776r     // Catch:{ all -> 0x0059 }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x0059 }
            r5.<init>()     // Catch:{ all -> 0x0059 }
            java.lang.String r6 = "Failed to ensure parent exists "
            r5.append(r6)     // Catch:{ all -> 0x0059 }
            r5.append(r0)     // Catch:{ all -> 0x0059 }
            java.lang.String r0 = r5.toString()     // Catch:{ all -> 0x0059 }
            r4.debug((java.lang.String) r0, (java.lang.Throwable) r3)     // Catch:{ all -> 0x0059 }
        L_0x007a:
            throw r3     // Catch:{ all -> 0x0059 }
        L_0x007b:
            throw r0     // Catch:{ all -> 0x007c }
        L_0x007c:
            r3 = move-exception
            r2.close()     // Catch:{ all -> 0x0081 }
            goto L_0x0085
        L_0x0081:
            r2 = move-exception
            r0.addSuppressed(r2)     // Catch:{ all -> 0x0086 }
        L_0x0085:
            throw r3     // Catch:{ all -> 0x0086 }
        L_0x0086:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x0088 }
        L_0x0088:
            r2 = move-exception
            if (r1 == 0) goto L_0x0093
            r1.close()     // Catch:{ all -> 0x008f }
            goto L_0x0093
        L_0x008f:
            r1 = move-exception
            r0.addSuppressed(r1)     // Catch:{ CIFSException -> 0x009d, MalformedURLException -> 0x0094 }
        L_0x0093:
            throw r2     // Catch:{ CIFSException -> 0x009d, MalformedURLException -> 0x0094 }
        L_0x0094:
            r0 = move-exception
            jcifs.smb.SmbException r1 = new jcifs.smb.SmbException
            java.lang.String r2 = "Invalid URL in mkdirs"
            r1.<init>((java.lang.String) r2, (java.lang.Throwable) r0)
            throw r1
        L_0x009d:
            r0 = move-exception
            jcifs.smb.SmbException r0 = jcifs.smb.SmbException.wrap(r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.c0.I0():void");
    }

    /* access modifiers changed from: protected */
    public void J2(boolean z10) {
        this.f91786j.B(z10);
    }

    /* access modifiers changed from: package-private */
    public void K2(int i10, long j10, long j11, long j12) throws CIFSException {
        Throwable th2;
        y0 j13 = j();
        try {
            if (c1()) {
                int i11 = this.f91780d & 16;
                if (j13.t()) {
                    jcifs.internal.smb2.info.e eVar = new jcifs.internal.smb2.info.e(j13.b());
                    eVar.o1(new b(j10, j12, j11, 0, i10 | i11));
                    P2(j13, 1, 256, 3, eVar, new jcifs.internal.smb2.c[0]);
                } else if (j13.w(16)) {
                    e0 X1 = X1(1, 256, 3, i11, i11 != 0 ? 1 : 64);
                    try {
                        j13.h(new j(j13.b(), X1.e(), i10 | i11, j10, j11, j12), new jcifs.internal.smb1.trans2.k(j13.b()), RequestParam.NO_RETRY);
                        X1.close();
                    } catch (Throwable th3) {
                        Throwable th4 = th3;
                        if (X1 != null) {
                            X1.close();
                        }
                        throw th4;
                    }
                } else if (j10 == 0 && j12 == 0) {
                    j13.h(new z(j13.b(), R(), i10, j11 - j13.C1()), new jcifs.internal.smb1.com.a0(j13.b()), new RequestParam[0]);
                } else {
                    throw new SmbUnsupportedOperationException("Cannot set creation or access time without CAP_NT_SMBS");
                }
                this.f91781e = 0;
                j13.close();
                return;
            }
            throw new SmbException((int) q.G1, (Throwable) null);
        } catch (Throwable th5) {
            th2.addSuppressed(th5);
        } finally {
            th2 = th5;
            try {
            } catch (Throwable th6) {
                Throwable th7 = th6;
                if (j13 != null) {
                    try {
                        j13.close();
                    } catch (Throwable th8) {
                        th2.addSuppressed(th8);
                    }
                }
                throw th7;
            }
        }
    }

    /* renamed from: L0 */
    public f0 q2() throws SmbException {
        return new f0(this);
    }

    /* renamed from: L1 */
    public n0 E2(String str) throws SmbException {
        return new n0(this, str);
    }

    public tl.e<a0> L2(r rVar) throws CIFSException {
        return b0.b(this, "*", 22, (s) null, rVar);
    }

    public String M() {
        return this.f91787k.d();
    }

    public void M1(long j10) throws SmbException {
        if (!this.f91787k.x()) {
            try {
                K2(0, 0, j10, 0);
            } catch (CIFSException e10) {
                throw SmbException.wrap(e10);
            }
        } else {
            throw new SmbException("Invalid operation for workgroups, servers, or shares");
        }
    }

    @Deprecated
    public URL M2() {
        return getURL();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0053, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0054, code lost:
        if (r1 != null) goto L_0x0056;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x005a, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        r6.addSuppressed(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x005e, code lost:
        throw r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0061, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0062, code lost:
        if (r0 != null) goto L_0x0064;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0068, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0069, code lost:
        r6.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x006c, code lost:
        throw r1;
     */
    /* renamed from: N */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public jcifs.internal.dtyp.a[] B2(boolean r6) throws java.io.IOException {
        /*
            r5 = this;
            jcifs.smb.y0 r0 = r5.j()
            jcifs.smb.p0 r1 = r5.f91787k     // Catch:{ all -> 0x005f }
            java.lang.String r1 = r1.h()     // Catch:{ all -> 0x005f }
            jcifs.dcerpc.msrpc.p r2 = new jcifs.dcerpc.msrpc.p     // Catch:{ all -> 0x005f }
            java.lang.String r3 = r0.g3()     // Catch:{ all -> 0x005f }
            r2.<init>(r1, r3)     // Catch:{ all -> 0x005f }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x005f }
            r3.<init>()     // Catch:{ all -> 0x005f }
            java.lang.String r4 = "ncacn_np:"
            r3.append(r4)     // Catch:{ all -> 0x005f }
            r3.append(r1)     // Catch:{ all -> 0x005f }
            java.lang.String r1 = "[\\PIPE\\srvsvc]"
            r3.append(r1)     // Catch:{ all -> 0x005f }
            java.lang.String r1 = r3.toString()     // Catch:{ all -> 0x005f }
            tl.d r3 = r5.getContext()     // Catch:{ all -> 0x005f }
            jcifs.dcerpc.e r1 = jcifs.dcerpc.e.l(r1, r3)     // Catch:{ all -> 0x005f }
            r1.D(r2)     // Catch:{ all -> 0x0051 }
            int r3 = r2.f90920g     // Catch:{ all -> 0x0051 }
            if (r3 != 0) goto L_0x0048
            jcifs.internal.dtyp.a[] r2 = r2.D()     // Catch:{ all -> 0x0051 }
            if (r2 == 0) goto L_0x0041
            r5.o2(r2, r6)     // Catch:{ all -> 0x0051 }
        L_0x0041:
            r1.close()     // Catch:{ all -> 0x005f }
            r0.close()
            return r2
        L_0x0048:
            jcifs.smb.SmbException r6 = new jcifs.smb.SmbException     // Catch:{ all -> 0x0051 }
            int r2 = r2.f90920g     // Catch:{ all -> 0x0051 }
            r3 = 1
            r6.<init>((int) r2, (boolean) r3)     // Catch:{ all -> 0x0051 }
            throw r6     // Catch:{ all -> 0x0051 }
        L_0x0051:
            r6 = move-exception
            throw r6     // Catch:{ all -> 0x0053 }
        L_0x0053:
            r2 = move-exception
            if (r1 == 0) goto L_0x005e
            r1.close()     // Catch:{ all -> 0x005a }
            goto L_0x005e
        L_0x005a:
            r1 = move-exception
            r6.addSuppressed(r1)     // Catch:{ all -> 0x005f }
        L_0x005e:
            throw r2     // Catch:{ all -> 0x005f }
        L_0x005f:
            r6 = move-exception
            throw r6     // Catch:{ all -> 0x0061 }
        L_0x0061:
            r1 = move-exception
            if (r0 == 0) goto L_0x006c
            r0.close()     // Catch:{ all -> 0x0068 }
            goto L_0x006c
        L_0x0068:
            r0 = move-exception
            r6.addSuppressed(r0)
        L_0x006c:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.c0.B2(boolean):jcifs.internal.dtyp.a[]");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v4, resolved type: jcifs.internal.smb2.create.d} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: jcifs.internal.smb2.create.f} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v9, resolved type: jcifs.internal.smb2.create.f} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v2, resolved type: jcifs.internal.smb2.create.e} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v11, resolved type: jcifs.internal.smb2.create.f} */
    /* access modifiers changed from: protected */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public <T extends jcifs.internal.smb2.d> T N2(jcifs.smb.y0 r4, int r5, int r6, int r7, int r8, int r9, jcifs.internal.smb2.c<T> r10, jcifs.internal.smb2.c<?>... r11) throws jcifs.CIFSException {
        /*
            r3 = this;
            jcifs.internal.smb2.create.e r0 = new jcifs.internal.smb2.create.e
            tl.g r1 = r4.b()
            java.lang.String r2 = r3.R()
            r0.<init>(r1, r2)
            r1 = 0
            r2 = 1
            r0.m1(r5)     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            r0.n1(r6)     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            r0.p1(r7)     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            r0.o1(r8)     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            r0.t1(r9)     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            if (r10 == 0) goto L_0x0030
            r0.w0(r10)     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            int r5 = r11.length     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            r6 = r1
        L_0x0025:
            if (r6 >= r5) goto L_0x0031
            r7 = r11[r6]     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            r10.w0(r7)     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            int r6 = r6 + 1
            r10 = r7
            goto L_0x0025
        L_0x0030:
            r10 = r0
        L_0x0031:
            jcifs.internal.smb2.create.c r5 = new jcifs.internal.smb2.create.c     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            tl.g r6 = r4.b()     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            java.lang.String r7 = r3.R()     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            r5.<init>((tl.g) r6, (java.lang.String) r7)     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            r5.m1(r2)     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            r10.w0(r5)     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            jcifs.smb.RequestParam[] r6 = new jcifs.smb.RequestParam[r1]     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            ul.d r6 = r4.V2(r0, r6)     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            jcifs.internal.smb2.create.f r6 = (jcifs.internal.smb2.create.f) r6     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            jcifs.internal.smb2.d r5 = r5.f()     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            jcifs.internal.smb2.create.d r5 = (jcifs.internal.smb2.create.d) r5     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            int r7 = r5.k1()     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            r7 = r7 & r2
            if (r7 == 0) goto L_0x005a
            goto L_0x005b
        L_0x005a:
            r5 = r6
        L_0x005b:
            r3.f91784h = r2     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            long r7 = r5.e0()     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            r3.f91777a = r7     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            long r7 = r5.o0()     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            r3.f91778b = r7     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            long r7 = r5.A()     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            r3.f91779c = r7     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            int r7 = r5.d()     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            r7 = r7 & 32767(0x7fff, float:4.5916E-41)
            r3.f91780d = r7     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            long r7 = java.lang.System.currentTimeMillis()     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            tl.g r9 = r4.b()     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            long r9 = r9.L()     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            long r7 = r7 + r9
            r3.f91781e = r7     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            long r7 = r5.a()     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            r3.f91782f = r7     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            long r7 = java.lang.System.currentTimeMillis()     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            tl.g r5 = r4.b()     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            long r9 = r5.L()     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            long r7 = r7 + r9
            r3.f91783g = r7     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            ul.d r5 = r6.k()     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            jcifs.internal.smb2.d r5 = (jcifs.internal.smb2.d) r5     // Catch:{ CIFSException -> 0x00a4, RuntimeException -> 0x00a2 }
            return r5
        L_0x00a2:
            r5 = move-exception
            goto L_0x00a5
        L_0x00a4:
            r5 = move-exception
        L_0x00a5:
            jcifs.internal.smb2.d r6 = r0.f()     // Catch:{ Exception -> 0x00ce }
            jcifs.internal.smb2.create.f r6 = (jcifs.internal.smb2.create.f) r6     // Catch:{ Exception -> 0x00ce }
            boolean r7 = r6.u0()     // Catch:{ Exception -> 0x00ce }
            if (r7 == 0) goto L_0x00d9
            int r7 = r6.N0()     // Catch:{ Exception -> 0x00ce }
            if (r7 != 0) goto L_0x00d9
            jcifs.internal.smb2.create.c r7 = new jcifs.internal.smb2.create.c     // Catch:{ Exception -> 0x00ce }
            tl.g r8 = r4.b()     // Catch:{ Exception -> 0x00ce }
            byte[] r6 = r6.q1()     // Catch:{ Exception -> 0x00ce }
            r7.<init>((tl.g) r8, (byte[]) r6)     // Catch:{ Exception -> 0x00ce }
            jcifs.smb.RequestParam[] r6 = new jcifs.smb.RequestParam[r2]     // Catch:{ Exception -> 0x00ce }
            jcifs.smb.RequestParam r8 = jcifs.smb.RequestParam.NO_RETRY     // Catch:{ Exception -> 0x00ce }
            r6[r1] = r8     // Catch:{ Exception -> 0x00ce }
            r4.V2(r7, r6)     // Catch:{ Exception -> 0x00ce }
            goto L_0x00d9
        L_0x00ce:
            r4 = move-exception
            org.slf4j.Logger r6 = f91776r
            java.lang.String r7 = "Failed to close after failure"
            r6.debug((java.lang.String) r7, (java.lang.Throwable) r4)
            r5.addSuppressed(r4)
        L_0x00d9:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.c0.N2(jcifs.smb.y0, int, int, int, int, int, jcifs.internal.smb2.c, jcifs.internal.smb2.c[]):jcifs.internal.smb2.d");
    }

    @Deprecated
    public d O() {
        return getContext();
    }

    public void O0(int i10) throws SmbException {
        if (!this.f91787k.x()) {
            try {
                K2(i10 & f91772n, 0, 0, 0);
            } catch (SmbException e10) {
                if (e10.getNtStatus() != -1073741637) {
                    throw e10;
                }
                throw new SmbUnsupportedOperationException("Attribute not supported by server");
            } catch (CIFSException e11) {
                throw SmbException.wrap(e11);
            }
        } else {
            throw new SmbException("Invalid operation for workgroups, servers, or shares");
        }
    }

    public g0 P() throws CIFSException {
        return j();
    }

    /* access modifiers changed from: protected */
    public <T extends jcifs.internal.smb2.d> T P2(y0 y0Var, int i10, int i11, int i12, jcifs.internal.smb2.c<T> cVar, jcifs.internal.smb2.c<?>... cVarArr) throws CIFSException {
        return N2(y0Var, i10, 0, 128, i11, i12, cVar, cVarArr);
    }

    public long Q() throws SmbException {
        if (this.f91787k.x()) {
            return 0;
        }
        c1();
        return this.f91779c;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0039, code lost:
        r10 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x003a, code lost:
        if (r0 != null) goto L_0x003c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0040, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0041, code lost:
        r9.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0044, code lost:
        throw r10;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public tl.h0 Q3(int r9, boolean r10) throws jcifs.CIFSException {
        /*
            r8 = this;
            if (r9 == 0) goto L_0x004d
            boolean r0 = r8.H0()
            if (r0 == 0) goto L_0x0045
            jcifs.smb.y0 r0 = r8.j()
            boolean r1 = r0.t()     // Catch:{ all -> 0x0037 }
            if (r1 != 0) goto L_0x0023
            r1 = 16
            boolean r1 = r0.w(r1)     // Catch:{ all -> 0x0037 }
            if (r1 == 0) goto L_0x001b
            goto L_0x0023
        L_0x001b:
            jcifs.smb.SmbUnsupportedOperationException r9 = new jcifs.smb.SmbUnsupportedOperationException     // Catch:{ all -> 0x0037 }
            java.lang.String r10 = "Not supported without CAP_NT_SMBS"
            r9.<init>(r10)     // Catch:{ all -> 0x0037 }
            throw r9     // Catch:{ all -> 0x0037 }
        L_0x0023:
            jcifs.smb.c1 r1 = new jcifs.smb.c1     // Catch:{ all -> 0x0037 }
            r3 = 1
            r4 = -2147352576(0xffffffff80020000, float:-1.83671E-40)
            r5 = 7
            r6 = 0
            r7 = 1
            r2 = r8
            jcifs.smb.e0 r2 = r2.X1(r3, r4, r5, r6, r7)     // Catch:{ all -> 0x0037 }
            r1.<init>(r2, r9, r10)     // Catch:{ all -> 0x0037 }
            r0.close()
            return r1
        L_0x0037:
            r9 = move-exception
            throw r9     // Catch:{ all -> 0x0039 }
        L_0x0039:
            r10 = move-exception
            if (r0 == 0) goto L_0x0044
            r0.close()     // Catch:{ all -> 0x0040 }
            goto L_0x0044
        L_0x0040:
            r0 = move-exception
            r9.addSuppressed(r0)
        L_0x0044:
            throw r10
        L_0x0045:
            jcifs.smb.SmbException r9 = new jcifs.smb.SmbException
            java.lang.String r10 = "Is not a directory"
            r9.<init>(r10)
            throw r9
        L_0x004d:
            java.lang.IllegalArgumentException r9 = new java.lang.IllegalArgumentException
            java.lang.String r10 = "filter must not be 0"
            r9.<init>(r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.c0.Q3(int, boolean):tl.h0");
    }

    public String R() {
        return this.f91787k.p();
    }

    public long S() throws SmbException {
        if (this.f91787k.x()) {
            return 0;
        }
        c1();
        return this.f91778b;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:61:0x00bd, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00be, code lost:
        if (r13 != null) goto L_0x00c0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:?, code lost:
        r13.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x00c8, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void S2(tl.a0 r13) throws jcifs.smb.SmbException {
        /*
            r12 = this;
            java.lang.String r0 = "Interrupted while joining copy thread"
            boolean r1 = r13 instanceof jcifs.smb.c0
            if (r1 == 0) goto L_0x00cf
            r3 = r13
            jcifs.smb.c0 r3 = (jcifs.smb.c0) r3
            jcifs.smb.y0 r13 = r12.j()     // Catch:{ CIFSException -> 0x00c9 }
            jcifs.smb.y0 r1 = r3.j()     // Catch:{ all -> 0x00bb }
            boolean r2 = r12.c1()     // Catch:{ all -> 0x00ad }
            r9 = 0
            if (r2 == 0) goto L_0x00a4
            jcifs.smb.p0 r2 = r12.f91787k     // Catch:{ all -> 0x00ad }
            java.lang.String r2 = r2.d()     // Catch:{ all -> 0x00ad }
            if (r2 == 0) goto L_0x009c
            tl.b0 r2 = r3.D2()     // Catch:{ all -> 0x00ad }
            java.lang.String r2 = r2.d()     // Catch:{ all -> 0x00ad }
            if (r2 == 0) goto L_0x009c
            jcifs.smb.p0 r2 = r12.f91787k     // Catch:{ all -> 0x00ad }
            tl.b0 r4 = r3.D2()     // Catch:{ all -> 0x00ad }
            boolean r2 = r2.g(r4)     // Catch:{ all -> 0x00ad }
            if (r2 != 0) goto L_0x0094
            jcifs.smb.f1 r10 = new jcifs.smb.f1     // Catch:{ all -> 0x00ad }
            r10.<init>()     // Catch:{ all -> 0x00ad }
            r2 = 1
            r10.setDaemon(r2)     // Catch:{ all -> 0x00ad }
            r11 = -1
            r10.start()     // Catch:{ all -> 0x0082 }
            int r4 = r13.getReceiveBufferSize()     // Catch:{ all -> 0x0082 }
            int r4 = r4 + -70
            int r5 = r1.getSendBufferSize()     // Catch:{ all -> 0x0082 }
            int r5 = r5 + -70
            int r5 = java.lang.Math.min(r4, r5)     // Catch:{ all -> 0x0082 }
            r4 = 2
            int[] r6 = new int[r4]     // Catch:{ all -> 0x0082 }
            r6[r2] = r5     // Catch:{ all -> 0x0082 }
            r2 = 0
            r6[r2] = r4     // Catch:{ all -> 0x0082 }
            java.lang.Class r2 = java.lang.Byte.TYPE     // Catch:{ all -> 0x0082 }
            java.lang.Object r2 = java.lang.reflect.Array.newInstance(r2, r6)     // Catch:{ all -> 0x0082 }
            r4 = r2
            byte[][] r4 = (byte[][]) r4     // Catch:{ all -> 0x0082 }
            r2 = r12
            r6 = r10
            r7 = r13
            r8 = r1
            r2.e(r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0082 }
            r10.c(r9, r11, r9)     // Catch:{ all -> 0x00ad }
            r10.interrupt()     // Catch:{ all -> 0x00ad }
            r10.join()     // Catch:{ InterruptedException -> 0x0075 }
            goto L_0x007b
        L_0x0075:
            r2 = move-exception
            org.slf4j.Logger r3 = f91776r     // Catch:{ all -> 0x00ad }
            r3.warn((java.lang.String) r0, (java.lang.Throwable) r2)     // Catch:{ all -> 0x00ad }
        L_0x007b:
            r1.close()     // Catch:{ all -> 0x00bb }
            r13.close()     // Catch:{ CIFSException -> 0x00c9 }
            return
        L_0x0082:
            r2 = move-exception
            r10.c(r9, r11, r9)     // Catch:{ all -> 0x00ad }
            r10.interrupt()     // Catch:{ all -> 0x00ad }
            r10.join()     // Catch:{ InterruptedException -> 0x008d }
            goto L_0x0093
        L_0x008d:
            r3 = move-exception
            org.slf4j.Logger r4 = f91776r     // Catch:{ all -> 0x00ad }
            r4.warn((java.lang.String) r0, (java.lang.Throwable) r3)     // Catch:{ all -> 0x00ad }
        L_0x0093:
            throw r2     // Catch:{ all -> 0x00ad }
        L_0x0094:
            jcifs.smb.SmbException r0 = new jcifs.smb.SmbException     // Catch:{ all -> 0x00ad }
            java.lang.String r2 = "Source and destination paths overlap."
            r0.<init>(r2)     // Catch:{ all -> 0x00ad }
            throw r0     // Catch:{ all -> 0x00ad }
        L_0x009c:
            jcifs.smb.SmbException r0 = new jcifs.smb.SmbException     // Catch:{ all -> 0x00ad }
            java.lang.String r2 = "Invalid operation for workgroups or servers"
            r0.<init>(r2)     // Catch:{ all -> 0x00ad }
            throw r0     // Catch:{ all -> 0x00ad }
        L_0x00a4:
            jcifs.smb.SmbException r0 = new jcifs.smb.SmbException     // Catch:{ all -> 0x00ad }
            r2 = -1073741772(0xffffffffc0000034, float:-2.0000124)
            r0.<init>((int) r2, (java.lang.Throwable) r9)     // Catch:{ all -> 0x00ad }
            throw r0     // Catch:{ all -> 0x00ad }
        L_0x00ad:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x00af }
        L_0x00af:
            r2 = move-exception
            if (r1 == 0) goto L_0x00ba
            r1.close()     // Catch:{ all -> 0x00b6 }
            goto L_0x00ba
        L_0x00b6:
            r1 = move-exception
            r0.addSuppressed(r1)     // Catch:{ all -> 0x00bb }
        L_0x00ba:
            throw r2     // Catch:{ all -> 0x00bb }
        L_0x00bb:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x00bd }
        L_0x00bd:
            r1 = move-exception
            if (r13 == 0) goto L_0x00c8
            r13.close()     // Catch:{ all -> 0x00c4 }
            goto L_0x00c8
        L_0x00c4:
            r13 = move-exception
            r0.addSuppressed(r13)     // Catch:{ CIFSException -> 0x00c9 }
        L_0x00c8:
            throw r1     // Catch:{ CIFSException -> 0x00c9 }
        L_0x00c9:
            r13 = move-exception
            jcifs.smb.SmbException r13 = jcifs.smb.SmbException.wrap(r13)
            throw r13
        L_0x00cf:
            jcifs.smb.SmbException r13 = new jcifs.smb.SmbException
            java.lang.String r0 = "Invalid target resource"
            r13.<init>(r0)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.c0.S2(tl.a0):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0041, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0042, code lost:
        if (r0 != null) goto L_0x0044;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x004c, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long U2() throws jcifs.smb.SmbException {
        /*
            r6 = this;
            jcifs.smb.y0 r0 = r6.j()     // Catch:{ CIFSException -> 0x004d }
            int r1 = r6.getType()     // Catch:{ all -> 0x003f }
            r2 = 8
            if (r1 == r2) goto L_0x0018
            r2 = 1
            if (r1 != r2) goto L_0x0010
            goto L_0x0018
        L_0x0010:
            if (r0 == 0) goto L_0x0015
            r0.close()     // Catch:{ CIFSException -> 0x004d }
        L_0x0015:
            r0 = 0
            return r0
        L_0x0018:
            ul.a r1 = r6.l(r0)     // Catch:{ all -> 0x003f }
            long r2 = r1.j()     // Catch:{ all -> 0x003f }
            r6.f91782f = r2     // Catch:{ all -> 0x003f }
            long r2 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x003f }
            tl.d r4 = r6.getContext()     // Catch:{ all -> 0x003f }
            tl.g r4 = r4.b()     // Catch:{ all -> 0x003f }
            long r4 = r4.L()     // Catch:{ all -> 0x003f }
            long r2 = r2 + r4
            r6.f91783g = r2     // Catch:{ all -> 0x003f }
            long r1 = r1.c()     // Catch:{ all -> 0x003f }
            if (r0 == 0) goto L_0x003e
            r0.close()     // Catch:{ CIFSException -> 0x004d }
        L_0x003e:
            return r1
        L_0x003f:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0041 }
        L_0x0041:
            r2 = move-exception
            if (r0 == 0) goto L_0x004c
            r0.close()     // Catch:{ all -> 0x0048 }
            goto L_0x004c
        L_0x0048:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch:{ CIFSException -> 0x004d }
        L_0x004c:
            throw r2     // Catch:{ CIFSException -> 0x004d }
        L_0x004d:
            r0 = move-exception
            jcifs.smb.SmbException r0 = jcifs.smb.SmbException.wrap(r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.c0.U2():long");
    }

    public boolean V1() throws SmbException {
        if (getType() == 16) {
            return true;
        }
        return c1();
    }

    public boolean W() throws SmbException {
        if (this.f91787k.d() == null) {
            return false;
        }
        if (this.f91787k.x()) {
            return this.f91787k.d().endsWith("$");
        }
        c1();
        return (this.f91780d & 2) == 2;
    }

    /* renamed from: W1 */
    public n0 Q2(String str, int i10) throws SmbException {
        return new n0(this, str, i10, false);
    }

    /* access modifiers changed from: package-private */
    public e0 X1(int i10, int i11, int i12, int i13, int i14) throws CIFSException {
        return j2(R(), i10, i11, i12, i13, i14);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0084, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0085, code lost:
        if (r0 != null) goto L_0x0087;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x008f, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Y1() throws jcifs.smb.SmbException {
        /*
            r6 = this;
            jcifs.smb.p0 r0 = r6.f91787k
            java.lang.String r0 = r0.p()
            int r0 = r0.length()
            r1 = 1
            if (r0 == r1) goto L_0x0096
            jcifs.smb.y0 r0 = r6.j()     // Catch:{ CIFSException -> 0x0090 }
            r6.c1()     // Catch:{ all -> 0x0082 }
            jcifs.smb.p0 r2 = r6.f91787k     // Catch:{ all -> 0x0082 }
            java.lang.String r2 = r2.p()     // Catch:{ all -> 0x0082 }
            org.slf4j.Logger r3 = f91776r     // Catch:{ all -> 0x0082 }
            boolean r3 = r3.isDebugEnabled()     // Catch:{ all -> 0x0082 }
            if (r3 == 0) goto L_0x0038
            org.slf4j.Logger r3 = f91776r     // Catch:{ all -> 0x0082 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0082 }
            r4.<init>()     // Catch:{ all -> 0x0082 }
            java.lang.String r5 = "mkdir: "
            r4.append(r5)     // Catch:{ all -> 0x0082 }
            r4.append(r2)     // Catch:{ all -> 0x0082 }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x0082 }
            r3.debug(r4)     // Catch:{ all -> 0x0082 }
        L_0x0038:
            boolean r3 = r0.t()     // Catch:{ all -> 0x0082 }
            r4 = 0
            if (r3 == 0) goto L_0x0061
            jcifs.internal.smb2.create.e r3 = new jcifs.internal.smb2.create.e     // Catch:{ all -> 0x0082 }
            tl.g r5 = r0.b()     // Catch:{ all -> 0x0082 }
            r3.<init>(r5, r2)     // Catch:{ all -> 0x0082 }
            r5 = 2
            r3.m1(r5)     // Catch:{ all -> 0x0082 }
            r3.n1(r1)     // Catch:{ all -> 0x0082 }
            jcifs.internal.smb2.create.c r1 = new jcifs.internal.smb2.create.c     // Catch:{ all -> 0x0082 }
            tl.g r5 = r0.b()     // Catch:{ all -> 0x0082 }
            r1.<init>((tl.g) r5, (java.lang.String) r2)     // Catch:{ all -> 0x0082 }
            r3.w0(r1)     // Catch:{ all -> 0x0082 }
            jcifs.smb.RequestParam[] r1 = new jcifs.smb.RequestParam[r4]     // Catch:{ all -> 0x0082 }
            r0.V2(r3, r1)     // Catch:{ all -> 0x0082 }
            goto L_0x0078
        L_0x0061:
            jcifs.internal.smb1.com.e r1 = new jcifs.internal.smb1.com.e     // Catch:{ all -> 0x0082 }
            tl.g r3 = r0.b()     // Catch:{ all -> 0x0082 }
            r1.<init>(r3, r2)     // Catch:{ all -> 0x0082 }
            jcifs.internal.smb1.com.c r2 = new jcifs.internal.smb1.com.c     // Catch:{ all -> 0x0082 }
            tl.g r3 = r0.b()     // Catch:{ all -> 0x0082 }
            r2.<init>(r3)     // Catch:{ all -> 0x0082 }
            jcifs.smb.RequestParam[] r3 = new jcifs.smb.RequestParam[r4]     // Catch:{ all -> 0x0082 }
            r0.h(r1, r2, r3)     // Catch:{ all -> 0x0082 }
        L_0x0078:
            r1 = 0
            r6.f91783g = r1     // Catch:{ all -> 0x0082 }
            r6.f91781e = r1     // Catch:{ all -> 0x0082 }
            r0.close()     // Catch:{ CIFSException -> 0x0090 }
            return
        L_0x0082:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0084 }
        L_0x0084:
            r2 = move-exception
            if (r0 == 0) goto L_0x008f
            r0.close()     // Catch:{ all -> 0x008b }
            goto L_0x008f
        L_0x008b:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch:{ CIFSException -> 0x0090 }
        L_0x008f:
            throw r2     // Catch:{ CIFSException -> 0x0090 }
        L_0x0090:
            r0 = move-exception
            jcifs.smb.SmbException r0 = jcifs.smb.SmbException.wrap(r0)
            throw r0
        L_0x0096:
            jcifs.smb.SmbException r0 = new jcifs.smb.SmbException
            java.lang.String r1 = "Invalid operation for workgroups, servers, or shares"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.c0.Y1():void");
    }

    /* renamed from: a1 */
    public f0 A2(int i10) throws SmbException {
        return e0(0, 1, i10);
    }

    public String[] b0() throws SmbException {
        return b0.g(this, "*", 22, (h0) null, (d0) null);
    }

    public void b2(long j10) throws SmbException {
        if (!this.f91787k.x()) {
            try {
                K2(0, 0, 0, j10);
            } catch (CIFSException e10) {
                throw SmbException.wrap(e10);
            }
        } else {
            throw new SmbException("Invalid operation for workgroups, servers, or shares");
        }
    }

    /* access modifiers changed from: package-private */
    public void c() {
        this.f91781e = 0;
        this.f91783g = 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0096, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0097, code lost:
        if (r0 != null) goto L_0x0099;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00a1, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean c1() throws jcifs.smb.SmbException {
        /*
            r4 = this;
            long r0 = r4.f91781e
            long r2 = java.lang.System.currentTimeMillis()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x0014
            org.slf4j.Logger r0 = f91776r
            java.lang.String r1 = "Using cached attributes"
            r0.trace(r1)
        L_0x0011:
            boolean r0 = r4.f91784h
            return r0
        L_0x0014:
            r0 = 17
            r4.f91780d = r0
            r0 = 0
            r4.f91777a = r0
            r4.f91778b = r0
            r4.f91779c = r0
            r0 = 0
            r4.f91784h = r0
            java.net.URL r0 = r4.url     // Catch:{ UnknownHostException -> 0x00b8, SmbException -> 0x00a8, CIFSException -> 0x00a2 }
            java.lang.String r0 = r0.getHost()     // Catch:{ UnknownHostException -> 0x00b8, SmbException -> 0x00a8, CIFSException -> 0x00a2 }
            int r0 = r0.length()     // Catch:{ UnknownHostException -> 0x00b8, SmbException -> 0x00a8, CIFSException -> 0x00a2 }
            r1 = 1
            if (r0 != 0) goto L_0x0031
            goto L_0x0091
        L_0x0031:
            jcifs.smb.p0 r0 = r4.f91787k     // Catch:{ UnknownHostException -> 0x00b8, SmbException -> 0x00a8, CIFSException -> 0x00a2 }
            java.lang.String r0 = r0.d()     // Catch:{ UnknownHostException -> 0x00b8, SmbException -> 0x00a8, CIFSException -> 0x00a2 }
            if (r0 != 0) goto L_0x006a
            jcifs.smb.p0 r0 = r4.f91787k     // Catch:{ UnknownHostException -> 0x00b8, SmbException -> 0x00a8, CIFSException -> 0x00a2 }
            int r0 = r0.getType()     // Catch:{ UnknownHostException -> 0x00b8, SmbException -> 0x00a8, CIFSException -> 0x00a2 }
            r2 = 2
            if (r0 != r2) goto L_0x0054
            tl.d r0 = r4.getContext()     // Catch:{ UnknownHostException -> 0x00b8, SmbException -> 0x00a8, CIFSException -> 0x00a2 }
            tl.o r0 = r0.g()     // Catch:{ UnknownHostException -> 0x00b8, SmbException -> 0x00a8, CIFSException -> 0x00a2 }
            java.net.URL r2 = r4.url     // Catch:{ UnknownHostException -> 0x00b8, SmbException -> 0x00a8, CIFSException -> 0x00a2 }
            java.lang.String r2 = r2.getHost()     // Catch:{ UnknownHostException -> 0x00b8, SmbException -> 0x00a8, CIFSException -> 0x00a2 }
            r0.h(r2, r1)     // Catch:{ UnknownHostException -> 0x00b8, SmbException -> 0x00a8, CIFSException -> 0x00a2 }
            goto L_0x0091
        L_0x0054:
            tl.d r0 = r4.getContext()     // Catch:{ UnknownHostException -> 0x00b8, SmbException -> 0x00a8, CIFSException -> 0x00a2 }
            tl.o r0 = r0.g()     // Catch:{ UnknownHostException -> 0x00b8, SmbException -> 0x00a8, CIFSException -> 0x00a2 }
            java.net.URL r2 = r4.url     // Catch:{ UnknownHostException -> 0x00b8, SmbException -> 0x00a8, CIFSException -> 0x00a2 }
            java.lang.String r2 = r2.getHost()     // Catch:{ UnknownHostException -> 0x00b8, SmbException -> 0x00a8, CIFSException -> 0x00a2 }
            tl.b r0 = r0.j(r2)     // Catch:{ UnknownHostException -> 0x00b8, SmbException -> 0x00a8, CIFSException -> 0x00a2 }
            r0.i()     // Catch:{ UnknownHostException -> 0x00b8, SmbException -> 0x00a8, CIFSException -> 0x00a2 }
            goto L_0x0091
        L_0x006a:
            jcifs.smb.y0 r0 = r4.j()     // Catch:{ UnknownHostException -> 0x00b8, SmbException -> 0x00a8, CIFSException -> 0x00a2 }
            jcifs.smb.p0 r2 = r4.f91787k     // Catch:{ all -> 0x0094 }
            int r2 = r2.getType()     // Catch:{ all -> 0x0094 }
            r3 = 8
            if (r2 != r3) goto L_0x0082
            jcifs.smb.y0 r2 = r4.j()     // Catch:{ all -> 0x0094 }
            if (r2 == 0) goto L_0x008c
            r2.close()     // Catch:{ all -> 0x0094 }
            goto L_0x008c
        L_0x0082:
            jcifs.smb.p0 r2 = r4.f91787k     // Catch:{ all -> 0x0094 }
            java.lang.String r2 = r2.p()     // Catch:{ all -> 0x0094 }
            r3 = 4
            r4.w2(r0, r2, r3)     // Catch:{ all -> 0x0094 }
        L_0x008c:
            if (r0 == 0) goto L_0x0091
            r0.close()     // Catch:{ UnknownHostException -> 0x00b8, SmbException -> 0x00a8, CIFSException -> 0x00a2 }
        L_0x0091:
            r4.f91784h = r1     // Catch:{ UnknownHostException -> 0x00b8, SmbException -> 0x00a8, CIFSException -> 0x00a2 }
            goto L_0x00c0
        L_0x0094:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0096 }
        L_0x0096:
            r2 = move-exception
            if (r0 == 0) goto L_0x00a1
            r0.close()     // Catch:{ all -> 0x009d }
            goto L_0x00a1
        L_0x009d:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch:{ UnknownHostException -> 0x00b8, SmbException -> 0x00a8, CIFSException -> 0x00a2 }
        L_0x00a1:
            throw r2     // Catch:{ UnknownHostException -> 0x00b8, SmbException -> 0x00a8, CIFSException -> 0x00a2 }
        L_0x00a2:
            r0 = move-exception
            jcifs.smb.SmbException r0 = jcifs.smb.SmbException.wrap(r0)
            throw r0
        L_0x00a8:
            r0 = move-exception
            org.slf4j.Logger r1 = f91776r
            java.lang.String r2 = "exists:"
            r1.trace((java.lang.String) r2, (java.lang.Throwable) r0)
            int r1 = r0.getNtStatus()
            switch(r1) {
                case -1073741809: goto L_0x00c0;
                case -1073741773: goto L_0x00c0;
                case -1073741772: goto L_0x00c0;
                case -1073741766: goto L_0x00c0;
                default: goto L_0x00b7;
            }
        L_0x00b7:
            throw r0
        L_0x00b8:
            r0 = move-exception
            org.slf4j.Logger r1 = f91776r
            java.lang.String r2 = "Unknown host"
            r1.debug((java.lang.String) r2, (java.lang.Throwable) r0)
        L_0x00c0:
            long r0 = java.lang.System.currentTimeMillis()
            tl.d r2 = r4.getContext()
            tl.g r2 = r2.b()
            long r2 = r2.L()
            long r0 = r0 + r2
            r4.f91781e = r0
            goto L_0x0011
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.c0.c1():boolean");
    }

    /* access modifiers changed from: protected */
    public <T extends jcifs.internal.smb2.d> T c3(y0 y0Var, jcifs.internal.smb2.c<T> cVar, jcifs.internal.smb2.c<?>... cVarArr) throws CIFSException {
        return P2(y0Var, 1, 1179785, 3, cVar, cVarArr);
    }

    public synchronized void close() {
        y0 y0Var = this.f91788l;
        if (y0Var != null) {
            this.f91788l = null;
            if (this.f91785i.b().E()) {
                y0Var.close();
            }
        }
    }

    public void connect() throws IOException {
        y0 j10 = j();
        if (j10 != null) {
            j10.close();
        }
    }

    public int d() throws SmbException {
        if (this.f91787k.x()) {
            return 0;
        }
        c1();
        return this.f91780d & f91771m;
    }

    public String[] d0(h0 h0Var) throws SmbException {
        return b0.g(this, "*", 22, h0Var, (d0) null);
    }

    public void delete() throws SmbException {
        try {
            h(this.f91787k.p());
            close();
        } catch (CIFSException e10) {
            throw SmbException.wrap(e10);
        }
    }

    /* access modifiers changed from: package-private */
    public void e(c0 c0Var, byte[][] bArr, int i10, f1 f1Var, y0 y0Var, y0 y0Var2) throws CIFSException {
        if (H0()) {
            a0.a(this, c0Var, bArr, i10, f1Var, y0Var, y0Var2);
        } else {
            a0.b(this, c0Var, bArr, i10, f1Var, y0Var, y0Var2);
        }
        c0Var.c();
    }

    public boolean e2() throws SmbException {
        if (getType() == 16) {
            return true;
        }
        return c1() && (this.f91780d & 1) == 0;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        if (this == a0Var) {
            return true;
        }
        return this.f91787k.equals(a0Var.D2());
    }

    /* access modifiers changed from: protected */
    public void g(jcifs.internal.smb1.com.k kVar, l lVar) {
    }

    /* renamed from: g1 */
    public f0 e0(int i10, int i11, int i12) throws SmbException {
        return new f0(this, i10, i11, i12, false);
    }

    @Deprecated
    public int getContentLength() {
        try {
            return (int) (length() & 4294967295L);
        } catch (SmbException e10) {
            f91776r.debug("getContentLength", (Throwable) e10);
            return 0;
        }
    }

    public long getContentLengthLong() {
        try {
            return length();
        } catch (SmbException e10) {
            f91776r.debug("getContentLength", (Throwable) e10);
            return 0;
        }
    }

    public d getContext() {
        return this.f91785i;
    }

    public long getDate() {
        try {
            return S();
        } catch (SmbException e10) {
            f91776r.debug("getDate", (Throwable) e10);
            return 0;
        }
    }

    public InputStream getInputStream() throws IOException {
        return new f0(this);
    }

    public long getLastModified() {
        try {
            return S();
        } catch (SmbException e10) {
            f91776r.debug("getLastModified", (Throwable) e10);
            return 0;
        }
    }

    public String getName() {
        return this.f91787k.getName();
    }

    public OutputStream getOutputStream() throws IOException {
        return new g0(this);
    }

    public String getPath() {
        return this.f91787k.getPath();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x001d, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001e, code lost:
        if (r1 != null) goto L_0x0020;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0028, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int getType() throws jcifs.smb.SmbException {
        /*
            r4 = this;
            jcifs.smb.p0 r0 = r4.f91787k     // Catch:{ CIFSException -> 0x002a }
            int r0 = r0.getType()     // Catch:{ CIFSException -> 0x002a }
            r1 = 8
            if (r0 != r1) goto L_0x0029
            jcifs.smb.y0 r1 = r4.j()     // Catch:{ CIFSException -> 0x002a }
            jcifs.smb.p0 r2 = r4.f91787k     // Catch:{ all -> 0x001b }
            int r3 = r1.A1()     // Catch:{ all -> 0x001b }
            r2.B(r3)     // Catch:{ all -> 0x001b }
            r1.close()     // Catch:{ CIFSException -> 0x002a }
            goto L_0x0029
        L_0x001b:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x001d }
        L_0x001d:
            r2 = move-exception
            if (r1 == 0) goto L_0x0028
            r1.close()     // Catch:{ all -> 0x0024 }
            goto L_0x0028
        L_0x0024:
            r1 = move-exception
            r0.addSuppressed(r1)     // Catch:{ CIFSException -> 0x002a }
        L_0x0028:
            throw r2     // Catch:{ CIFSException -> 0x002a }
        L_0x0029:
            return r0
        L_0x002a:
            r0 = move-exception
            jcifs.smb.SmbException r0 = jcifs.smb.SmbException.wrap(r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.c0.getType():int");
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0079, code lost:
        r6 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x007a, code lost:
        if (r1 != null) goto L_0x007c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0084, code lost:
        throw r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0136, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0137, code lost:
        if (r0 != null) goto L_0x0139;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x013d, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x013e, code lost:
        r9.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x0141, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void h(java.lang.String r9) throws jcifs.CIFSException {
        /*
            r8 = this;
            jcifs.smb.p0 r0 = r8.f91787k
            boolean r0 = r0.x()
            if (r0 != 0) goto L_0x0142
            jcifs.smb.y0 r0 = r8.j()
            boolean r1 = r8.c1()     // Catch:{ all -> 0x0134 }
            r2 = 0
            if (r1 == 0) goto L_0x012b
            int r1 = r8.f91780d     // Catch:{ all -> 0x0134 }
            r3 = 1
            r1 = r1 & r3
            if (r1 == 0) goto L_0x001c
            r8.B0()     // Catch:{ all -> 0x0134 }
        L_0x001c:
            org.slf4j.Logger r1 = f91776r     // Catch:{ all -> 0x0134 }
            boolean r1 = r1.isDebugEnabled()     // Catch:{ all -> 0x0134 }
            if (r1 == 0) goto L_0x003a
            org.slf4j.Logger r1 = f91776r     // Catch:{ all -> 0x0134 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x0134 }
            r4.<init>()     // Catch:{ all -> 0x0134 }
            java.lang.String r5 = "delete: "
            r4.append(r5)     // Catch:{ all -> 0x0134 }
            r4.append(r9)     // Catch:{ all -> 0x0134 }
            java.lang.String r4 = r4.toString()     // Catch:{ all -> 0x0134 }
            r1.debug(r4)     // Catch:{ all -> 0x0134 }
        L_0x003a:
            int r1 = r8.f91780d     // Catch:{ all -> 0x0134 }
            r1 = r1 & 16
            r4 = 65536(0x10000, float:9.18355E-41)
            r5 = 0
            if (r1 == 0) goto L_0x00db
            java.lang.String r1 = "*"
            r6 = 22
            tl.e r1 = jcifs.smb.b0.b(r8, r1, r6, r2, r2)     // Catch:{ SmbException -> 0x0085 }
        L_0x004b:
            boolean r2 = r1.hasNext()     // Catch:{ all -> 0x0077 }
            if (r2 == 0) goto L_0x0073
            java.lang.Object r2 = r1.next()     // Catch:{ all -> 0x0077 }
            tl.a0 r2 = (tl.a0) r2     // Catch:{ all -> 0x0077 }
            r2.delete()     // Catch:{ CIFSException -> 0x0060 }
            r2.close()     // Catch:{ all -> 0x0077 }
            goto L_0x004b
        L_0x005e:
            r6 = move-exception
            goto L_0x0066
        L_0x0060:
            r6 = move-exception
            jcifs.smb.SmbException r6 = jcifs.smb.SmbException.wrap(r6)     // Catch:{ all -> 0x005e }
            throw r6     // Catch:{ all -> 0x005e }
        L_0x0066:
            throw r6     // Catch:{ all -> 0x0067 }
        L_0x0067:
            r7 = move-exception
            if (r2 == 0) goto L_0x0072
            r2.close()     // Catch:{ all -> 0x006e }
            goto L_0x0072
        L_0x006e:
            r2 = move-exception
            r6.addSuppressed(r2)     // Catch:{ all -> 0x0077 }
        L_0x0072:
            throw r7     // Catch:{ all -> 0x0077 }
        L_0x0073:
            r1.close()     // Catch:{ SmbException -> 0x0085 }
            goto L_0x0096
        L_0x0077:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x0079 }
        L_0x0079:
            r6 = move-exception
            if (r1 == 0) goto L_0x0084
            r1.close()     // Catch:{ all -> 0x0080 }
            goto L_0x0084
        L_0x0080:
            r1 = move-exception
            r2.addSuppressed(r1)     // Catch:{ SmbException -> 0x0085 }
        L_0x0084:
            throw r6     // Catch:{ SmbException -> 0x0085 }
        L_0x0085:
            r1 = move-exception
            org.slf4j.Logger r2 = f91776r     // Catch:{ all -> 0x0134 }
            java.lang.String r6 = "delete"
            r2.debug((java.lang.String) r6, (java.lang.Throwable) r1)     // Catch:{ all -> 0x0134 }
            int r2 = r1.getNtStatus()     // Catch:{ all -> 0x0134 }
            r6 = -1073741809(0xffffffffc000000f, float:-2.0000036)
            if (r2 != r6) goto L_0x00da
        L_0x0096:
            boolean r1 = r0.t()     // Catch:{ all -> 0x0134 }
            if (r1 == 0) goto L_0x00c2
            jcifs.internal.smb2.create.e r1 = new jcifs.internal.smb2.create.e     // Catch:{ all -> 0x0134 }
            tl.g r2 = r0.b()     // Catch:{ all -> 0x0134 }
            r1.<init>(r2, r9)     // Catch:{ all -> 0x0134 }
            r1.o1(r4)     // Catch:{ all -> 0x0134 }
            r2 = 4097(0x1001, float:5.741E-42)
            r1.n1(r2)     // Catch:{ all -> 0x0134 }
            r1.m1(r3)     // Catch:{ all -> 0x0134 }
            jcifs.internal.smb2.create.c r2 = new jcifs.internal.smb2.create.c     // Catch:{ all -> 0x0134 }
            tl.g r3 = r0.b()     // Catch:{ all -> 0x0134 }
            r2.<init>((tl.g) r3, (java.lang.String) r9)     // Catch:{ all -> 0x0134 }
            r1.w0(r2)     // Catch:{ all -> 0x0134 }
            jcifs.smb.RequestParam[] r9 = new jcifs.smb.RequestParam[r5]     // Catch:{ all -> 0x0134 }
            r0.V2(r1, r9)     // Catch:{ all -> 0x0134 }
            goto L_0x011f
        L_0x00c2:
            jcifs.internal.smb1.com.g r1 = new jcifs.internal.smb1.com.g     // Catch:{ all -> 0x0134 }
            tl.g r2 = r0.b()     // Catch:{ all -> 0x0134 }
            r1.<init>(r2, r9)     // Catch:{ all -> 0x0134 }
            jcifs.internal.smb1.com.c r9 = new jcifs.internal.smb1.com.c     // Catch:{ all -> 0x0134 }
            tl.g r2 = r0.b()     // Catch:{ all -> 0x0134 }
            r9.<init>(r2)     // Catch:{ all -> 0x0134 }
            jcifs.smb.RequestParam[] r2 = new jcifs.smb.RequestParam[r5]     // Catch:{ all -> 0x0134 }
            r0.h(r1, r9, r2)     // Catch:{ all -> 0x0134 }
            goto L_0x011f
        L_0x00da:
            throw r1     // Catch:{ all -> 0x0134 }
        L_0x00db:
            boolean r1 = r0.t()     // Catch:{ all -> 0x0134 }
            if (r1 == 0) goto L_0x0108
            jcifs.internal.smb2.create.e r1 = new jcifs.internal.smb2.create.e     // Catch:{ all -> 0x0134 }
            tl.g r2 = r0.b()     // Catch:{ all -> 0x0134 }
            java.lang.String r3 = r9.substring(r3)     // Catch:{ all -> 0x0134 }
            r1.<init>(r2, r3)     // Catch:{ all -> 0x0134 }
            r1.o1(r4)     // Catch:{ all -> 0x0134 }
            r2 = 4096(0x1000, float:5.74E-42)
            r1.n1(r2)     // Catch:{ all -> 0x0134 }
            jcifs.internal.smb2.create.c r2 = new jcifs.internal.smb2.create.c     // Catch:{ all -> 0x0134 }
            tl.g r3 = r0.b()     // Catch:{ all -> 0x0134 }
            r2.<init>((tl.g) r3, (java.lang.String) r9)     // Catch:{ all -> 0x0134 }
            r1.w0(r2)     // Catch:{ all -> 0x0134 }
            jcifs.smb.RequestParam[] r9 = new jcifs.smb.RequestParam[r5]     // Catch:{ all -> 0x0134 }
            r0.V2(r1, r9)     // Catch:{ all -> 0x0134 }
            goto L_0x011f
        L_0x0108:
            jcifs.internal.smb1.com.f r1 = new jcifs.internal.smb1.com.f     // Catch:{ all -> 0x0134 }
            tl.g r2 = r0.b()     // Catch:{ all -> 0x0134 }
            r1.<init>(r2, r9)     // Catch:{ all -> 0x0134 }
            jcifs.internal.smb1.com.c r9 = new jcifs.internal.smb1.com.c     // Catch:{ all -> 0x0134 }
            tl.g r2 = r0.b()     // Catch:{ all -> 0x0134 }
            r9.<init>(r2)     // Catch:{ all -> 0x0134 }
            jcifs.smb.RequestParam[] r2 = new jcifs.smb.RequestParam[r5]     // Catch:{ all -> 0x0134 }
            r0.h(r1, r9, r2)     // Catch:{ all -> 0x0134 }
        L_0x011f:
            r1 = 0
            r8.f91783g = r1     // Catch:{ all -> 0x0134 }
            r8.f91781e = r1     // Catch:{ all -> 0x0134 }
            if (r0 == 0) goto L_0x012a
            r0.close()
        L_0x012a:
            return
        L_0x012b:
            jcifs.smb.SmbException r9 = new jcifs.smb.SmbException     // Catch:{ all -> 0x0134 }
            r1 = -1073741772(0xffffffffc0000034, float:-2.0000124)
            r9.<init>((int) r1, (java.lang.Throwable) r2)     // Catch:{ all -> 0x0134 }
            throw r9     // Catch:{ all -> 0x0134 }
        L_0x0134:
            r9 = move-exception
            throw r9     // Catch:{ all -> 0x0136 }
        L_0x0136:
            r1 = move-exception
            if (r0 == 0) goto L_0x0141
            r0.close()     // Catch:{ all -> 0x013d }
            goto L_0x0141
        L_0x013d:
            r0 = move-exception
            r9.addSuppressed(r0)
        L_0x0141:
            throw r1
        L_0x0142:
            jcifs.smb.SmbException r9 = new jcifs.smb.SmbException
            java.lang.String r0 = "Invalid operation for workgroups, servers, or shares"
            r9.<init>(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.c0.h(java.lang.String):void");
    }

    public tl.e<a0> h2(String str) throws CIFSException {
        return b0.b(this, str, 22, (s) null, (r) null);
    }

    public int hashCode() {
        return this.f91787k.hashCode();
    }

    public void i2(long j10) throws SmbException {
        if (!this.f91787k.x()) {
            try {
                K2(0, j10, 0, 0);
            } catch (CIFSException e10) {
                throw SmbException.wrap(e10);
            }
        } else {
            throw new SmbException("Invalid operation for workgroups, servers, or shares");
        }
    }

    /* access modifiers changed from: package-private */
    public synchronized y0 j() throws CIFSException {
        y0 y0Var = this.f91788l;
        if (y0Var != null) {
            if (y0Var.isConnected()) {
                return this.f91788l.a();
            }
        }
        if (this.f91788l != null && this.f91785i.b().E()) {
            this.f91788l.release();
        }
        y0 g10 = this.f91786j.g(this.f91787k);
        this.f91788l = g10;
        g10.y3();
        if (this.f91785i.b().E()) {
            return this.f91788l.a();
        }
        return this.f91788l;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0038, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0039, code lost:
        if (r0 != null) goto L_0x003b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0043, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long j0() throws jcifs.smb.SmbException {
        /*
            r3 = this;
            jcifs.smb.y0 r0 = r3.j()     // Catch:{ CIFSException -> 0x0044 }
            boolean r1 = r0.t()     // Catch:{ all -> 0x0036 }
            if (r1 == 0) goto L_0x0030
            jcifs.internal.smb2.info.c r1 = new jcifs.internal.smb2.info.c     // Catch:{ all -> 0x0036 }
            tl.g r2 = r0.b()     // Catch:{ all -> 0x0036 }
            r1.<init>(r2)     // Catch:{ all -> 0x0036 }
            r2 = 6
            r1.n1(r2)     // Catch:{ all -> 0x0036 }
            r2 = 0
            jcifs.internal.smb2.c[] r2 = new jcifs.internal.smb2.c[r2]     // Catch:{ all -> 0x0036 }
            jcifs.internal.smb2.d r1 = r3.c3(r0, r1, r2)     // Catch:{ all -> 0x0036 }
            jcifs.internal.smb2.info.d r1 = (jcifs.internal.smb2.info.d) r1     // Catch:{ all -> 0x0036 }
            java.lang.Class<vl.h> r2 = vl.h.class
            tl.i r1 = r1.o1(r2)     // Catch:{ all -> 0x0036 }
            vl.h r1 = (vl.h) r1     // Catch:{ all -> 0x0036 }
            long r1 = r1.a()     // Catch:{ all -> 0x0036 }
            r0.close()     // Catch:{ CIFSException -> 0x0044 }
            return r1
        L_0x0030:
            r0.close()     // Catch:{ CIFSException -> 0x0044 }
            r0 = 0
            return r0
        L_0x0036:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0038 }
        L_0x0038:
            r2 = move-exception
            if (r0 == 0) goto L_0x0043
            r0.close()     // Catch:{ all -> 0x003f }
            goto L_0x0043
        L_0x003f:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch:{ CIFSException -> 0x0044 }
        L_0x0043:
            throw r2     // Catch:{ CIFSException -> 0x0044 }
        L_0x0044:
            r0 = move-exception
            jcifs.smb.SmbException r0 = jcifs.smb.SmbException.wrap(r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.c0.j0():long");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: jcifs.internal.smb1.com.p} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v24, resolved type: jcifs.internal.smb1.com.l} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v27, resolved type: jcifs.internal.smb2.create.f} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v30, resolved type: jcifs.internal.smb1.com.p} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v31, resolved type: jcifs.internal.smb1.com.p} */
    /* access modifiers changed from: package-private */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x01c0 A[Catch:{ Exception -> 0x018a, all -> 0x01e9 }] */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x01c6 A[Catch:{ Exception -> 0x018a, all -> 0x01e9 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public jcifs.smb.e0 j2(java.lang.String r22, int r23, int r24, int r25, int r26, int r27) throws jcifs.CIFSException {
        /*
            r21 = this;
            r1 = r21
            r11 = r22
            jcifs.smb.y0 r13 = r21.j()
            org.slf4j.Logger r0 = f91776r     // Catch:{ all -> 0x01e9 }
            boolean r0 = r0.isDebugEnabled()     // Catch:{ all -> 0x01e9 }
            r2 = 3
            r3 = 4
            r4 = 5
            r10 = 2
            r14 = 1
            r15 = 0
            if (r0 == 0) goto L_0x003d
            org.slf4j.Logger r0 = f91776r     // Catch:{ all -> 0x01e9 }
            java.lang.String r5 = "openUnshared: %s flags: %x access: %x attrs: %x options: %x"
            java.lang.Object[] r6 = new java.lang.Object[r4]     // Catch:{ all -> 0x01e9 }
            r6[r15] = r11     // Catch:{ all -> 0x01e9 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r23)     // Catch:{ all -> 0x01e9 }
            r6[r14] = r7     // Catch:{ all -> 0x01e9 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r24)     // Catch:{ all -> 0x01e9 }
            r6[r10] = r7     // Catch:{ all -> 0x01e9 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r26)     // Catch:{ all -> 0x01e9 }
            r6[r2] = r7     // Catch:{ all -> 0x01e9 }
            java.lang.Integer r7 = java.lang.Integer.valueOf(r27)     // Catch:{ all -> 0x01e9 }
            r6[r3] = r7     // Catch:{ all -> 0x01e9 }
            java.lang.String r5 = java.lang.String.format(r5, r6)     // Catch:{ all -> 0x01e9 }
            r0.debug(r5)     // Catch:{ all -> 0x01e9 }
        L_0x003d:
            tl.g r12 = r13.b()     // Catch:{ all -> 0x01e9 }
            boolean r0 = r13.t()     // Catch:{ all -> 0x01e9 }
            r5 = 16
            if (r0 == 0) goto L_0x00b4
            jcifs.internal.smb2.create.e r0 = new jcifs.internal.smb2.create.e     // Catch:{ all -> 0x01e9 }
            r0.<init>(r12, r11)     // Catch:{ all -> 0x01e9 }
            r9 = r24
            r0.o1(r9)     // Catch:{ all -> 0x01e9 }
            r6 = r23 & 64
            r7 = 64
            if (r6 != r7) goto L_0x0061
            r8 = r23 & 16
            if (r8 != r5) goto L_0x0061
            r0.m1(r4)     // Catch:{ all -> 0x01e9 }
            goto L_0x0066
        L_0x0061:
            if (r6 != r7) goto L_0x0069
            r0.m1(r3)     // Catch:{ all -> 0x01e9 }
        L_0x0066:
            r7 = r25
            goto L_0x007f
        L_0x0069:
            r3 = r23 & 32
            r4 = 32
            if (r3 != r4) goto L_0x0073
            r0.m1(r10)     // Catch:{ all -> 0x01e9 }
            goto L_0x0066
        L_0x0073:
            r3 = r23 & 16
            if (r3 != r5) goto L_0x007b
            r0.m1(r2)     // Catch:{ all -> 0x01e9 }
            goto L_0x0066
        L_0x007b:
            r0.m1(r14)     // Catch:{ all -> 0x01e9 }
            goto L_0x0066
        L_0x007f:
            r0.t1(r7)     // Catch:{ all -> 0x01e9 }
            r8 = r26
            r0.p1(r8)     // Catch:{ all -> 0x01e9 }
            jcifs.smb.RequestParam[] r2 = new jcifs.smb.RequestParam[r15]     // Catch:{ all -> 0x01e9 }
            ul.d r0 = r13.V2(r0, r2)     // Catch:{ all -> 0x01e9 }
            jcifs.internal.smb2.create.f r0 = (jcifs.internal.smb2.create.f) r0     // Catch:{ all -> 0x01e9 }
            long r15 = r0.o1()     // Catch:{ all -> 0x01e9 }
            jcifs.smb.e0 r17 = new jcifs.smb.e0     // Catch:{ all -> 0x01e9 }
            byte[] r4 = r0.q1()     // Catch:{ all -> 0x01e9 }
            r10 = 0
            r18 = 0
            long r19 = r0.o1()     // Catch:{ all -> 0x01e9 }
            r2 = r17
            r3 = r12
            r5 = r13
            r6 = r22
            r7 = r23
            r8 = r24
            r9 = r10
            r10 = r18
            r14 = r12
            r11 = r19
            r2.<init>((tl.g) r3, (byte[]) r4, (jcifs.smb.y0) r5, (java.lang.String) r6, (int) r7, (int) r8, (int) r9, (int) r10, (long) r11)     // Catch:{ all -> 0x01e9 }
            goto L_0x010c
        L_0x00b4:
            r9 = r24
            r7 = r25
            r8 = r26
            r14 = r12
            boolean r0 = r13.w(r5)     // Catch:{ all -> 0x01e9 }
            if (r0 == 0) goto L_0x0111
            jcifs.internal.smb1.com.l r0 = new jcifs.internal.smb1.com.l     // Catch:{ all -> 0x01e9 }
            r0.<init>(r14)     // Catch:{ all -> 0x01e9 }
            jcifs.internal.smb1.com.k r12 = new jcifs.internal.smb1.com.k     // Catch:{ all -> 0x01e9 }
            r10 = 0
            r2 = r12
            r3 = r14
            r4 = r22
            r5 = r23
            r6 = r24
            r7 = r25
            r8 = r26
            r9 = r27
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch:{ all -> 0x01e9 }
            r1.g(r12, r0)     // Catch:{ all -> 0x01e9 }
            jcifs.smb.RequestParam[] r2 = new jcifs.smb.RequestParam[r15]     // Catch:{ all -> 0x01e9 }
            r13.h(r12, r0, r2)     // Catch:{ all -> 0x01e9 }
            long r15 = r0.o1()     // Catch:{ all -> 0x01e9 }
            jcifs.smb.p0 r2 = r1.f91787k     // Catch:{ all -> 0x01e9 }
            int r3 = r0.r1()     // Catch:{ all -> 0x01e9 }
            r2.B(r3)     // Catch:{ all -> 0x01e9 }
            jcifs.smb.e0 r17 = new jcifs.smb.e0     // Catch:{ all -> 0x01e9 }
            int r4 = r0.q1()     // Catch:{ all -> 0x01e9 }
            long r19 = r0.o1()     // Catch:{ all -> 0x01e9 }
            r2 = r17
            r3 = r14
            r5 = r13
            r6 = r22
            r7 = r23
            r8 = r24
            r9 = r26
            r10 = r27
            r11 = r19
            r2.<init>((tl.g) r3, (int) r4, (jcifs.smb.y0) r5, (java.lang.String) r6, (int) r7, (int) r8, (int) r9, (int) r10, (long) r11)     // Catch:{ all -> 0x01e9 }
        L_0x010c:
            r2 = r15
            r8 = 1
            r15 = 1
            goto L_0x01b5
        L_0x0111:
            jcifs.internal.smb1.com.p r12 = new jcifs.internal.smb1.com.p     // Catch:{ all -> 0x01e9 }
            r12.<init>(r14)     // Catch:{ all -> 0x01e9 }
            jcifs.internal.smb1.com.o r0 = new jcifs.internal.smb1.com.o     // Catch:{ all -> 0x01e9 }
            r9 = 0
            r2 = r0
            r3 = r14
            r4 = r22
            r5 = r24
            r6 = r25
            r7 = r23
            r8 = r26
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)     // Catch:{ all -> 0x01e9 }
            jcifs.smb.RequestParam[] r2 = new jcifs.smb.RequestParam[r15]     // Catch:{ all -> 0x01e9 }
            r13.h(r0, r12, r2)     // Catch:{ all -> 0x01e9 }
            jcifs.smb.p0 r0 = r1.f91787k     // Catch:{ all -> 0x01e9 }
            int r2 = r12.p1()     // Catch:{ all -> 0x01e9 }
            r0.B(r2)     // Catch:{ all -> 0x01e9 }
            int r0 = r12.l1()     // Catch:{ all -> 0x01e9 }
            long r2 = (long) r0     // Catch:{ all -> 0x01e9 }
            jcifs.internal.smb1.com.v r0 = new jcifs.internal.smb1.com.v     // Catch:{ all -> 0x01e9 }
            r0.<init>(r14, r15)     // Catch:{ all -> 0x01e9 }
            r0.g1(r10)     // Catch:{ all -> 0x01e9 }
            jcifs.internal.smb1.com.w r4 = new jcifs.internal.smb1.com.w     // Catch:{ all -> 0x01e9 }
            r4.<init>(r14)     // Catch:{ all -> 0x01e9 }
            int r5 = r12.n1()     // Catch:{ all -> 0x01e9 }
            r0.f1(r5)     // Catch:{ all -> 0x01e9 }
            jcifs.smb.RequestParam[] r5 = new jcifs.smb.RequestParam[r15]     // Catch:{ Exception -> 0x018a }
            r13.h(r0, r4, r5)     // Catch:{ Exception -> 0x018a }
            org.slf4j.Logger r0 = f91776r     // Catch:{ Exception -> 0x018a }
            boolean r0 = r0.isDebugEnabled()     // Catch:{ Exception -> 0x018a }
            if (r0 == 0) goto L_0x0182
            long r5 = r4.f1()     // Catch:{ Exception -> 0x018a }
            int r0 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r0 == 0) goto L_0x0182
            org.slf4j.Logger r0 = f91776r     // Catch:{ Exception -> 0x018a }
            java.lang.String r5 = "Open returned wrong size %d != %d"
            java.lang.Object[] r6 = new java.lang.Object[r10]     // Catch:{ Exception -> 0x018a }
            java.lang.Long r7 = java.lang.Long.valueOf(r2)     // Catch:{ Exception -> 0x018a }
            r6[r15] = r7     // Catch:{ Exception -> 0x018a }
            long r7 = r4.f1()     // Catch:{ Exception -> 0x018a }
            java.lang.Long r7 = java.lang.Long.valueOf(r7)     // Catch:{ Exception -> 0x018a }
            r8 = 1
            r6[r8] = r7     // Catch:{ Exception -> 0x018a }
            java.lang.String r5 = java.lang.String.format(r5, r6)     // Catch:{ Exception -> 0x018a }
            r0.debug(r5)     // Catch:{ Exception -> 0x018a }
        L_0x0182:
            long r2 = r4.f1()     // Catch:{ Exception -> 0x018a }
            r16 = r2
            r0 = 1
            goto L_0x0195
        L_0x018a:
            r0 = move-exception
            org.slf4j.Logger r4 = f91776r     // Catch:{ all -> 0x01e9 }
            java.lang.String r5 = "Seek failed"
            r4.debug((java.lang.String) r5, (java.lang.Throwable) r0)     // Catch:{ all -> 0x01e9 }
            r16 = r2
            r0 = r15
        L_0x0195:
            jcifs.smb.e0 r19 = new jcifs.smb.e0     // Catch:{ all -> 0x01e9 }
            int r4 = r12.n1()     // Catch:{ all -> 0x01e9 }
            r9 = 0
            r10 = 0
            r2 = r19
            r3 = r14
            r5 = r13
            r6 = r22
            r7 = r23
            r8 = r24
            r20 = r12
            r11 = r16
            r2.<init>((tl.g) r3, (int) r4, (jcifs.smb.y0) r5, (java.lang.String) r6, (int) r7, (int) r8, (int) r9, (int) r10, (long) r11)     // Catch:{ all -> 0x01e9 }
            r8 = r0
            r2 = r16
            r17 = r19
            r0 = r20
        L_0x01b5:
            long r4 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x01e9 }
            long r6 = r14.L()     // Catch:{ all -> 0x01e9 }
            long r4 = r4 + r6
            if (r8 == 0) goto L_0x01c4
            r1.f91782f = r2     // Catch:{ all -> 0x01e9 }
            r1.f91783g = r4     // Catch:{ all -> 0x01e9 }
        L_0x01c4:
            if (r15 == 0) goto L_0x01e2
            long r2 = r0.e0()     // Catch:{ all -> 0x01e9 }
            r1.f91777a = r2     // Catch:{ all -> 0x01e9 }
            long r2 = r0.o0()     // Catch:{ all -> 0x01e9 }
            r1.f91778b = r2     // Catch:{ all -> 0x01e9 }
            long r2 = r0.A()     // Catch:{ all -> 0x01e9 }
            r1.f91779c = r2     // Catch:{ all -> 0x01e9 }
            int r0 = r0.d()     // Catch:{ all -> 0x01e9 }
            r0 = r0 & 32767(0x7fff, float:4.5916E-41)
            r1.f91780d = r0     // Catch:{ all -> 0x01e9 }
            r1.f91781e = r4     // Catch:{ all -> 0x01e9 }
        L_0x01e2:
            r2 = 1
            r1.f91784h = r2     // Catch:{ all -> 0x01e9 }
            r13.close()
            return r17
        L_0x01e9:
            r0 = move-exception
            r2 = r0
            throw r2     // Catch:{ all -> 0x01ec }
        L_0x01ec:
            r0 = move-exception
            r3 = r0
            if (r13 == 0) goto L_0x01f9
            r13.close()     // Catch:{ all -> 0x01f4 }
            goto L_0x01f9
        L_0x01f4:
            r0 = move-exception
            r4 = r0
            r2.addSuppressed(r4)
        L_0x01f9:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.c0.j2(java.lang.String, int, int, int, int, int):jcifs.smb.e0");
    }

    public void j3(a0 a0Var) throws SmbException {
        A0(a0Var, false);
    }

    public void k2() throws SmbException {
        O0(d() | 1);
    }

    public c0[] l0() throws SmbException {
        return b0.h(this, "*", 22, (h0) null, (d0) null);
    }

    /* renamed from: l1 */
    public g0 k3() throws SmbException {
        return new g0(this);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x005c, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x005d, code lost:
        if (r0 != null) goto L_0x005f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0067, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long length() throws jcifs.smb.SmbException {
        /*
            r5 = this;
            long r0 = r5.f91783g
            long r2 = java.lang.System.currentTimeMillis()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x000d
            long r0 = r5.f91782f
            return r0
        L_0x000d:
            jcifs.smb.y0 r0 = r5.j()     // Catch:{ CIFSException -> 0x0068 }
            int r1 = r5.getType()     // Catch:{ all -> 0x005a }
            r2 = 8
            if (r1 != r2) goto L_0x0024
            ul.a r1 = r5.l(r0)     // Catch:{ all -> 0x005a }
            long r1 = r1.j()     // Catch:{ all -> 0x005a }
            r5.f91782f = r1     // Catch:{ all -> 0x005a }
            goto L_0x003f
        L_0x0024:
            jcifs.smb.p0 r2 = r5.f91787k     // Catch:{ all -> 0x005a }
            boolean r2 = r2.i()     // Catch:{ all -> 0x005a }
            if (r2 != 0) goto L_0x003b
            r2 = 16
            if (r1 == r2) goto L_0x003b
            jcifs.smb.p0 r1 = r5.f91787k     // Catch:{ all -> 0x005a }
            java.lang.String r1 = r1.p()     // Catch:{ all -> 0x005a }
            r2 = 5
            r5.w2(r0, r1, r2)     // Catch:{ all -> 0x005a }
            goto L_0x003f
        L_0x003b:
            r1 = 0
            r5.f91782f = r1     // Catch:{ all -> 0x005a }
        L_0x003f:
            long r1 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x005a }
            tl.d r3 = r5.getContext()     // Catch:{ all -> 0x005a }
            tl.g r3 = r3.b()     // Catch:{ all -> 0x005a }
            long r3 = r3.L()     // Catch:{ all -> 0x005a }
            long r1 = r1 + r3
            r5.f91783g = r1     // Catch:{ all -> 0x005a }
            long r1 = r5.f91782f     // Catch:{ all -> 0x005a }
            if (r0 == 0) goto L_0x0059
            r0.close()     // Catch:{ CIFSException -> 0x0068 }
        L_0x0059:
            return r1
        L_0x005a:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x005c }
        L_0x005c:
            r2 = move-exception
            if (r0 == 0) goto L_0x0067
            r0.close()     // Catch:{ all -> 0x0063 }
            goto L_0x0067
        L_0x0063:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch:{ CIFSException -> 0x0068 }
        L_0x0067:
            throw r2     // Catch:{ CIFSException -> 0x0068 }
        L_0x0068:
            r0 = move-exception
            jcifs.smb.SmbException r0 = jcifs.smb.SmbException.wrap(r0)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.c0.length():long");
    }

    public String m() {
        return this.f91787k.a();
    }

    public tl.e<a0> o3() throws CIFSException {
        return b0.b(this, "*", 22, (s) null, (r) null);
    }

    public String q() {
        return this.f91787k.a();
    }

    public String r() throws SmbException {
        try {
            String q10 = this.f91786j.k(this.f91787k).q();
            if (q10 == null || !H0()) {
                return q10;
            }
            return q10 + i.c.f16177b;
        } catch (CIFSException e10) {
            throw SmbException.wrap(e10);
        }
    }

    public a0 resolve(String str) throws CIFSException {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    return new c0((a0) this, str);
                }
            } catch (MalformedURLException | UnknownHostException e10) {
                throw new SmbException("Failed to resolve child element", e10);
            }
        }
        throw new SmbException("Name must not be empty");
    }

    public tl.e<a0> s1(s sVar) throws CIFSException {
        return b0.b(this, "*", 22, sVar, (r) null);
    }

    public String toString() {
        return this.url.toString();
    }

    public long v() throws SmbException {
        if (this.f91787k.x()) {
            return 0;
        }
        c1();
        return this.f91777a;
    }

    /* renamed from: v1 */
    public g0 m0(boolean z10) throws SmbException {
        return J0(z10, 1);
    }

    /* access modifiers changed from: package-private */
    public i w2(y0 y0Var, String str, int i10) throws CIFSException {
        if (f91776r.isDebugEnabled()) {
            Logger logger = f91776r;
            logger.debug("queryPath: " + str);
        }
        if (y0Var.t()) {
            return (i) c3(y0Var, (jcifs.internal.smb2.c) null, new jcifs.internal.smb2.c[0]);
        }
        if (y0Var.w(16)) {
            jcifs.internal.smb1.trans2.i iVar = (jcifs.internal.smb1.trans2.i) y0Var.h(new h(y0Var.b(), str, i10), new jcifs.internal.smb1.trans2.i(y0Var.b(), i10), new RequestParam[0]);
            if (f91776r.isDebugEnabled()) {
                Logger logger2 = f91776r;
                logger2.debug("Path information " + iVar);
            }
            vl.a aVar = (vl.a) iVar.A1(vl.a.class);
            this.f91784h = true;
            if (aVar instanceof b) {
                this.f91780d = aVar.d() & f91771m;
                this.f91777a = aVar.e0();
                this.f91778b = aVar.o0();
                this.f91779c = aVar.A();
                this.f91781e = System.currentTimeMillis() + y0Var.b().L();
            } else if (aVar instanceof vl.j) {
                this.f91782f = aVar.a();
                this.f91783g = System.currentTimeMillis() + y0Var.b().L();
            }
            return aVar;
        }
        jcifs.internal.smb1.com.r rVar = (jcifs.internal.smb1.com.r) y0Var.h(new q(y0Var.b(), str), new jcifs.internal.smb1.com.r(y0Var.b(), y0Var.C1()), new RequestParam[0]);
        if (f91776r.isDebugEnabled()) {
            Logger logger3 = f91776r;
            logger3.debug("Legacy path information " + rVar);
        }
        this.f91784h = true;
        this.f91780d = rVar.d() & f91771m;
        this.f91778b = rVar.o0();
        this.f91781e = System.currentTimeMillis() + y0Var.b().L();
        this.f91782f = rVar.a();
        this.f91783g = System.currentTimeMillis() + y0Var.b().L();
        return rVar;
    }

    /* renamed from: x */
    public u T2() throws IOException {
        return O1(true);
    }

    public c0[] x0(String str) throws SmbException {
        return b0.h(this, str, 22, (h0) null, (d0) null);
    }

    /* renamed from: x1 */
    public g0 J0(boolean z10, int i10) throws SmbException {
        return k0(z10, z10 ? 22 : 82, 0, i10);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0051, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0052, code lost:
        if (r0 != null) goto L_0x0054;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0058, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0059, code lost:
        r6.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x005c, code lost:
        throw r1;
     */
    /* renamed from: y */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public jcifs.smb.u O1(boolean r6) throws java.io.IOException {
        /*
            r5 = this;
            jcifs.smb.y0 r0 = r5.j()
            r1 = 2
            jcifs.internal.dtyp.b r1 = r5.z2(r0, r1)     // Catch:{ all -> 0x004f }
            jcifs.smb.u r1 = r1.d()     // Catch:{ all -> 0x004f }
            if (r1 != 0) goto L_0x0016
            if (r0 == 0) goto L_0x0014
            r0.close()
        L_0x0014:
            r6 = 0
            return r6
        L_0x0016:
            jcifs.smb.p0 r2 = r5.f91787k     // Catch:{ all -> 0x004f }
            java.lang.String r2 = r2.h()     // Catch:{ all -> 0x004f }
            if (r6 == 0) goto L_0x0042
            tl.d r6 = r5.getContext()     // Catch:{ IOException -> 0x0026 }
            r1.z(r2, r6)     // Catch:{ IOException -> 0x0026 }
            goto L_0x0049
        L_0x0026:
            r6 = move-exception
            org.slf4j.Logger r2 = f91776r     // Catch:{ all -> 0x004f }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x004f }
            r3.<init>()     // Catch:{ all -> 0x004f }
            java.lang.String r4 = "Failed to resolve SID "
            r3.append(r4)     // Catch:{ all -> 0x004f }
            java.lang.String r4 = r1.toString()     // Catch:{ all -> 0x004f }
            r3.append(r4)     // Catch:{ all -> 0x004f }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x004f }
            r2.warn((java.lang.String) r3, (java.lang.Throwable) r6)     // Catch:{ all -> 0x004f }
            goto L_0x0049
        L_0x0042:
            tl.d r6 = r5.getContext()     // Catch:{ all -> 0x004f }
            r1.r(r2, r6)     // Catch:{ all -> 0x004f }
        L_0x0049:
            if (r0 == 0) goto L_0x004e
            r0.close()
        L_0x004e:
            return r1
        L_0x004f:
            r6 = move-exception
            throw r6     // Catch:{ all -> 0x0051 }
        L_0x0051:
            r1 = move-exception
            if (r0 == 0) goto L_0x005c
            r0.close()     // Catch:{ all -> 0x0058 }
            goto L_0x005c
        L_0x0058:
            r0 = move-exception
            r6.addSuppressed(r0)
        L_0x005c:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.c0.O1(boolean):jcifs.smb.u");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0039, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x003a, code lost:
        if (r1 != null) goto L_0x003c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:?, code lost:
        r1.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0040, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        r2.addSuppressed(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0044, code lost:
        throw r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0047, code lost:
        r2 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0048, code lost:
        if (r0 != null) goto L_0x004a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0052, code lost:
        throw r2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void y2() throws jcifs.smb.SmbException {
        /*
            r8 = this;
            jcifs.smb.p0 r0 = r8.f91787k
            boolean r0 = r0.x()
            if (r0 != 0) goto L_0x0059
            jcifs.smb.y0 r0 = r8.j()     // Catch:{ CIFSException -> 0x0053 }
            boolean r1 = r0.t()     // Catch:{ all -> 0x0045 }
            if (r1 == 0) goto L_0x001f
            r3 = 3
            r4 = 3
            r5 = 0
            r6 = 0
            r1 = 0
            jcifs.internal.smb2.c[] r7 = new jcifs.internal.smb2.c[r1]     // Catch:{ all -> 0x0045 }
            r1 = r8
            r2 = r0
            r1.P2(r2, r3, r4, r5, r6, r7)     // Catch:{ all -> 0x0045 }
            goto L_0x0033
        L_0x001f:
            r3 = 51
            r4 = 3
            r5 = 0
            r6 = 128(0x80, float:1.794E-43)
            r7 = 0
            r2 = r8
            jcifs.smb.e0 r1 = r2.X1(r3, r4, r5, r6, r7)     // Catch:{ all -> 0x0045 }
            r2 = 0
            r1.s2(r2)     // Catch:{ all -> 0x0037 }
            r1.close()     // Catch:{ all -> 0x0045 }
        L_0x0033:
            r0.close()     // Catch:{ CIFSException -> 0x0053 }
            return
        L_0x0037:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x0039 }
        L_0x0039:
            r3 = move-exception
            if (r1 == 0) goto L_0x0044
            r1.close()     // Catch:{ all -> 0x0040 }
            goto L_0x0044
        L_0x0040:
            r1 = move-exception
            r2.addSuppressed(r1)     // Catch:{ all -> 0x0045 }
        L_0x0044:
            throw r3     // Catch:{ all -> 0x0045 }
        L_0x0045:
            r1 = move-exception
            throw r1     // Catch:{ all -> 0x0047 }
        L_0x0047:
            r2 = move-exception
            if (r0 == 0) goto L_0x0052
            r0.close()     // Catch:{ all -> 0x004e }
            goto L_0x0052
        L_0x004e:
            r0 = move-exception
            r1.addSuppressed(r0)     // Catch:{ CIFSException -> 0x0053 }
        L_0x0052:
            throw r2     // Catch:{ CIFSException -> 0x0053 }
        L_0x0053:
            r0 = move-exception
            jcifs.smb.SmbException r0 = jcifs.smb.SmbException.wrap(r0)
            throw r0
        L_0x0059:
            jcifs.smb.SmbException r0 = new jcifs.smb.SmbException
            java.lang.String r1 = "Invalid operation for workgroups, servers, or shares"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.c0.y2():void");
    }

    /* renamed from: z */
    public u i0() throws IOException {
        return b1(true);
    }

    public boolean z1() throws SmbException {
        if (this.f91787k.x()) {
            return false;
        }
        c1();
        return (this.f91780d & 16) == 0;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0073, code lost:
        r11 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0074, code lost:
        if (r2 != null) goto L_0x0076;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
        r2.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x007a, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x007b, code lost:
        r10.addSuppressed(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x007e, code lost:
        throw r11;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public jcifs.internal.dtyp.b z2(jcifs.smb.y0 r10, int r11) throws jcifs.CIFSException {
        /*
            r9 = this;
            boolean r0 = r10.t()
            r1 = 0
            if (r0 == 0) goto L_0x0028
            jcifs.internal.smb2.info.c r0 = new jcifs.internal.smb2.info.c
            tl.g r2 = r10.b()
            r0.<init>(r2)
            r2 = 3
            r0.p1(r2)
            r0.m1(r11)
            jcifs.internal.smb2.c[] r11 = new jcifs.internal.smb2.c[r1]
            jcifs.internal.smb2.d r10 = r9.c3(r10, r0, r11)
            jcifs.internal.smb2.info.d r10 = (jcifs.internal.smb2.info.d) r10
            java.lang.Class<jcifs.internal.dtyp.b> r11 = jcifs.internal.dtyp.b.class
            tl.i r10 = r10.o1(r11)
            jcifs.internal.dtyp.b r10 = (jcifs.internal.dtyp.b) r10
            return r10
        L_0x0028:
            r0 = 16
            boolean r0 = r10.w(r0)
            if (r0 == 0) goto L_0x007f
            jcifs.internal.smb1.trans.nt.e r0 = new jcifs.internal.smb1.trans.nt.e
            tl.d r2 = r9.getContext()
            tl.g r2 = r2.b()
            r0.<init>(r2)
            r4 = 1
            r5 = 131072(0x20000, float:1.83671E-40)
            r6 = 7
            r7 = 0
            boolean r8 = r9.H0()
            r3 = r9
            jcifs.smb.e0 r2 = r3.X1(r4, r5, r6, r7, r8)
            jcifs.internal.smb1.trans.nt.d r3 = new jcifs.internal.smb1.trans.nt.d     // Catch:{ all -> 0x0071 }
            tl.d r4 = r9.getContext()     // Catch:{ all -> 0x0071 }
            tl.g r4 = r4.b()     // Catch:{ all -> 0x0071 }
            int r5 = r2.e()     // Catch:{ all -> 0x0071 }
            r3.<init>(r4, r5, r11)     // Catch:{ all -> 0x0071 }
            r11 = 1
            jcifs.smb.RequestParam[] r11 = new jcifs.smb.RequestParam[r11]     // Catch:{ all -> 0x0071 }
            jcifs.smb.RequestParam r4 = jcifs.smb.RequestParam.NO_RETRY     // Catch:{ all -> 0x0071 }
            r11[r1] = r4     // Catch:{ all -> 0x0071 }
            ul.d r10 = r10.h(r3, r0, r11)     // Catch:{ all -> 0x0071 }
            jcifs.internal.smb1.trans.nt.e r10 = (jcifs.internal.smb1.trans.nt.e) r10     // Catch:{ all -> 0x0071 }
            jcifs.internal.dtyp.b r10 = r10.y1()     // Catch:{ all -> 0x0071 }
            r2.close()
            return r10
        L_0x0071:
            r10 = move-exception
            throw r10     // Catch:{ all -> 0x0073 }
        L_0x0073:
            r11 = move-exception
            if (r2 == 0) goto L_0x007e
            r2.close()     // Catch:{ all -> 0x007a }
            goto L_0x007e
        L_0x007a:
            r0 = move-exception
            r10.addSuppressed(r0)
        L_0x007e:
            throw r11
        L_0x007f:
            jcifs.smb.SmbUnsupportedOperationException r10 = new jcifs.smb.SmbUnsupportedOperationException
            java.lang.String r11 = "Not supported without CAP_NT_SMBS/SMB2"
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: jcifs.smb.c0.z2(jcifs.smb.y0, int):jcifs.internal.dtyp.b");
    }
}
