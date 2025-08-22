package org.apache.commons.net.telnet;

import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.commons.net.g;

class d extends g {
    static final boolean D = false;
    static final boolean E = false;
    static final byte[] F = {-1, -3};
    static final byte[] G = {-1, -2};
    static final byte[] H = {-1, -5};
    static final byte[] I = {-1, -4};
    static final byte[] J = {-1, -6};
    static final byte[] K = {-1, -16};
    static final int L = 1;
    static final int M = 2;
    static final int N = 4;
    static final int O = 8;
    static final int P = 23;
    protected static final int Q = 24;
    protected static final int R = 1;
    protected static final int S = 0;
    static final byte[] T = {BinaryMemcacheOpcodes.FLUSHQ, 0};
    static final byte[] U = {-1, -10};
    private volatile boolean A = true;
    private volatile OutputStream B = null;
    private i C = null;

    /* renamed from: u  reason: collision with root package name */
    int[] f95278u;

    /* renamed from: v  reason: collision with root package name */
    int[] f95279v;

    /* renamed from: w  reason: collision with root package name */
    int[] f95280w;

    /* renamed from: x  reason: collision with root package name */
    private String f95281x = null;

    /* renamed from: y  reason: collision with root package name */
    private final k[] f95282y;

    /* renamed from: z  reason: collision with root package name */
    private final Object f95283z = new Object();

    d() {
        N(23);
        this.f95278u = new int[256];
        this.f95279v = new int[256];
        this.f95280w = new int[256];
        this.f95282y = new k[256];
    }

    d(String str) {
        N(23);
        this.f95278u = new int[256];
        this.f95279v = new int[256];
        this.f95280w = new int[256];
        this.f95281x = str;
        this.f95282y = new k[256];
    }

    /* access modifiers changed from: package-private */
    public void A0(int i10) {
        int[] iArr = this.f95280w;
        iArr[i10] = iArr[i10] | 8;
    }

    /* access modifiers changed from: package-private */
    public void B0(int i10) {
        int[] iArr = this.f95280w;
        iArr[i10] = iArr[i10] & -9;
    }

    /* access modifiers changed from: package-private */
    public void C0(int i10) {
        int[] iArr = this.f95280w;
        iArr[i10] = iArr[i10] | 4;
    }

    /* access modifiers changed from: package-private */
    public void D0(int i10) {
        int[] iArr = this.f95280w;
        iArr[i10] = iArr[i10] & -5;
    }

    /* access modifiers changed from: package-private */
    public void E0(int i10) throws IOException {
        k kVar;
        int[] iArr = this.f95280w;
        iArr[i10] = iArr[i10] | 1;
        if (n0(i10) && (kVar = this.f95282y[i10]) != null) {
            kVar.n(true);
            int[] o10 = this.f95282y[i10].o();
            if (o10 != null) {
                u0(o10);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void F0(int i10) {
        int[] iArr = this.f95280w;
        iArr[i10] = iArr[i10] & -2;
        k kVar = this.f95282y[i10];
        if (kVar != null) {
            kVar.n(false);
        }
    }

    /* access modifiers changed from: package-private */
    public void G0(int i10) {
        OutputStream outputStream = this.B;
        if (outputStream != null && i10 != 13) {
            if (i10 == 10) {
                try {
                    outputStream.write(13);
                } catch (IOException unused) {
                    this.B = null;
                    return;
                }
            }
            outputStream.write(i10);
            outputStream.flush();
        }
    }

    /* access modifiers changed from: package-private */
    public void H0(int i10) {
        OutputStream outputStream;
        if ((!I0(1) || !l0(1)) && (outputStream = this.B) != null) {
            try {
                outputStream.write(i10);
                outputStream.flush();
            } catch (IOException unused) {
                this.B = null;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public boolean I0(int i10) {
        return (this.f95280w[i10] & 2) != 0;
    }

    /* access modifiers changed from: package-private */
    public boolean J0(int i10) {
        return !I0(i10);
    }

    /* access modifiers changed from: package-private */
    public boolean K0(int i10) {
        return (this.f95280w[i10] & 1) != 0;
    }

    /* access modifiers changed from: package-private */
    public boolean L0(int i10) {
        return !K0(i10);
    }

    /* access modifiers changed from: package-private */
    public void M0() {
        this.B = null;
    }

    /* access modifiers changed from: package-private */
    public void N0(k kVar) throws InvalidTelnetOptionException, IOException {
        int g10 = kVar.g();
        if (j.b(g10)) {
            k[] kVarArr = this.f95282y;
            if (kVarArr[g10] == null) {
                kVarArr[g10] = kVar;
                if (J()) {
                    if (kVar.e()) {
                        j0(g10);
                    }
                    if (kVar.f()) {
                        h0(g10);
                        return;
                    }
                    return;
                }
                return;
            }
            throw new InvalidTelnetOptionException("Already registered option", g10);
        }
        throw new InvalidTelnetOptionException("Invalid Option Code", g10);
    }

    /* access modifiers changed from: package-private */
    public void O0(int i10) throws InvalidTelnetOptionException, IOException {
        if (j.b(i10)) {
            k[] kVarArr = this.f95282y;
            k kVar = kVarArr[i10];
            if (kVar != null) {
                kVarArr[i10] = null;
                if (kVar.h()) {
                    k0(i10);
                }
                if (kVar.d()) {
                    i0(i10);
                    return;
                }
                return;
            }
            throw new InvalidTelnetOptionException("Unregistered option", i10);
        }
        throw new InvalidTelnetOptionException("Invalid Option Code", i10);
    }

    public void P0(i iVar) {
        this.C = iVar;
    }

    public void Q0() {
        this.C = null;
    }

    /* access modifiers changed from: package-private */
    public final synchronized void Z() {
        if (!this.A) {
            synchronized (this.f95283z) {
                this.A = true;
                this.f95283z.notifyAll();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void a0(int i10) {
        i iVar = this.C;
        if (iVar != null) {
            iVar.a(5, i10);
        }
    }

    /* access modifiers changed from: protected */
    public void b() throws IOException {
        for (int i10 = 0; i10 < 256; i10++) {
            this.f95278u[i10] = 0;
            this.f95279v[i10] = 0;
            this.f95280w[i10] = 0;
            k kVar = this.f95282y[i10];
            if (kVar != null) {
                kVar.k(false);
                this.f95282y[i10].n(false);
            }
        }
        super.b();
        this.f95003h = new BufferedInputStream(this.f95003h);
        this.f95004i = new BufferedOutputStream(this.f95004i);
        for (int i11 = 0; i11 < 256; i11++) {
            k kVar2 = this.f95282y[i11];
            if (kVar2 != null) {
                if (kVar2.e()) {
                    j0(this.f95282y[i11].g());
                }
                if (this.f95282y[i11].f()) {
                    h0(this.f95282y[i11].g());
                }
            }
        }
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0017, code lost:
        r0 = r4.f95281x;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b0(int r5) throws java.io.IOException {
        /*
            r4 = this;
            org.apache.commons.net.telnet.i r0 = r4.C
            r1 = 1
            if (r0 == 0) goto L_0x0008
            r0.a(r1, r5)
        L_0x0008:
            org.apache.commons.net.telnet.k[] r0 = r4.f95282y
            r0 = r0[r5]
            if (r0 == 0) goto L_0x0013
            boolean r0 = r0.b()
            goto L_0x0024
        L_0x0013:
            r0 = 24
            if (r5 != r0) goto L_0x0023
            java.lang.String r0 = r4.f95281x
            if (r0 == 0) goto L_0x0023
            int r0 = r0.length()
            if (r0 <= 0) goto L_0x0023
            r0 = r1
            goto L_0x0024
        L_0x0023:
            r0 = 0
        L_0x0024:
            int[] r2 = r4.f95279v
            r3 = r2[r5]
            if (r3 <= 0) goto L_0x003c
            int r3 = r3 - r1
            r2[r5] = r3
            if (r3 <= 0) goto L_0x003c
            boolean r2 = r4.K0(r5)
            if (r2 == 0) goto L_0x003c
            int[] r2 = r4.f95279v
            r3 = r2[r5]
            int r3 = r3 - r1
            r2[r5] = r3
        L_0x003c:
            int[] r2 = r4.f95279v
            r2 = r2[r5]
            if (r2 != 0) goto L_0x005b
            boolean r2 = r4.o0(r5)
            if (r2 == 0) goto L_0x005b
            if (r0 == 0) goto L_0x0051
            r4.C0(r5)
            r4.w0(r5)
            goto L_0x005b
        L_0x0051:
            int[] r0 = r4.f95279v
            r2 = r0[r5]
            int r2 = r2 + r1
            r0[r5] = r2
            r4.x0(r5)
        L_0x005b:
            r4.E0(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.telnet.d.b0(int):void");
    }

    /* access modifiers changed from: package-private */
    public void c0(int i10) throws IOException {
        i iVar = this.C;
        if (iVar != null) {
            iVar.a(2, i10);
        }
        int[] iArr = this.f95279v;
        int i11 = iArr[i10];
        if (i11 > 0) {
            int i12 = i11 - 1;
            iArr[i10] = i12;
            if (i12 > 0 && L0(i10)) {
                int[] iArr2 = this.f95279v;
                iArr2[i10] = iArr2[i10] - 1;
            }
        }
        if (this.f95279v[i10] == 0 && n0(i10)) {
            if (K0(i10) || n0(i10)) {
                x0(i10);
            }
            D0(i10);
        }
        F0(i10);
    }

    /* access modifiers changed from: package-private */
    public void d0(int[] iArr, int i10) throws IOException {
        if (i10 > 0) {
            k[] kVarArr = this.f95282y;
            int i11 = iArr[0];
            k kVar = kVarArr[i11];
            if (kVar != null) {
                u0(kVar.a(iArr, i10));
            } else if (i10 > 1 && i11 == 24 && iArr[1] == 1) {
                v0();
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void e0(int i10) throws IOException {
        i iVar = this.C;
        if (iVar != null) {
            iVar.a(3, i10);
        }
        k kVar = this.f95282y[i10];
        boolean c10 = kVar != null ? kVar.c() : false;
        int[] iArr = this.f95278u;
        int i11 = iArr[i10];
        if (i11 > 0) {
            int i12 = i11 - 1;
            iArr[i10] = i12;
            if (i12 > 0 && I0(i10)) {
                int[] iArr2 = this.f95278u;
                iArr2[i10] = iArr2[i10] - 1;
            }
        }
        if (this.f95278u[i10] == 0 && m0(i10)) {
            if (c10) {
                A0(i10);
                s0(i10);
            } else {
                int[] iArr3 = this.f95278u;
                iArr3[i10] = iArr3[i10] + 1;
                t0(i10);
            }
        }
        y0(i10);
    }

    /* access modifiers changed from: package-private */
    public void f0(int i10) throws IOException {
        i iVar = this.C;
        if (iVar != null) {
            iVar.a(4, i10);
        }
        int[] iArr = this.f95278u;
        int i11 = iArr[i10];
        if (i11 > 0) {
            int i12 = i11 - 1;
            iArr[i10] = i12;
            if (i12 > 0 && J0(i10)) {
                int[] iArr2 = this.f95278u;
                iArr2[i10] = iArr2[i10] - 1;
            }
        }
        if (this.f95278u[i10] == 0 && l0(i10)) {
            if (I0(i10) || l0(i10)) {
                t0(i10);
            }
            B0(i10);
        }
        z0(i10);
    }

    /* access modifiers changed from: package-private */
    public void g0(OutputStream outputStream) {
        this.B = outputStream;
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0014, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void h0(int r3) throws java.io.IOException {
        /*
            r2 = this;
            monitor-enter(r2)
            int[] r0 = r2.f95278u     // Catch:{ all -> 0x0025 }
            r0 = r0[r3]     // Catch:{ all -> 0x0025 }
            if (r0 != 0) goto L_0x000d
            boolean r0 = r2.I0(r3)     // Catch:{ all -> 0x0025 }
            if (r0 != 0) goto L_0x0013
        L_0x000d:
            boolean r0 = r2.l0(r3)     // Catch:{ all -> 0x0025 }
            if (r0 == 0) goto L_0x0015
        L_0x0013:
            monitor-exit(r2)
            return
        L_0x0015:
            r2.A0(r3)     // Catch:{ all -> 0x0025 }
            int[] r0 = r2.f95278u     // Catch:{ all -> 0x0025 }
            r1 = r0[r3]     // Catch:{ all -> 0x0025 }
            int r1 = r1 + 1
            r0[r3] = r1     // Catch:{ all -> 0x0025 }
            r2.s0(r3)     // Catch:{ all -> 0x0025 }
            monitor-exit(r2)
            return
        L_0x0025:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.telnet.d.h0(int):void");
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0014, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void i0(int r3) throws java.io.IOException {
        /*
            r2 = this;
            monitor-enter(r2)
            int[] r0 = r2.f95278u     // Catch:{ all -> 0x0025 }
            r0 = r0[r3]     // Catch:{ all -> 0x0025 }
            if (r0 != 0) goto L_0x000d
            boolean r0 = r2.J0(r3)     // Catch:{ all -> 0x0025 }
            if (r0 != 0) goto L_0x0013
        L_0x000d:
            boolean r0 = r2.m0(r3)     // Catch:{ all -> 0x0025 }
            if (r0 == 0) goto L_0x0015
        L_0x0013:
            monitor-exit(r2)
            return
        L_0x0015:
            r2.B0(r3)     // Catch:{ all -> 0x0025 }
            int[] r0 = r2.f95278u     // Catch:{ all -> 0x0025 }
            r1 = r0[r3]     // Catch:{ all -> 0x0025 }
            int r1 = r1 + 1
            r0[r3] = r1     // Catch:{ all -> 0x0025 }
            r2.t0(r3)     // Catch:{ all -> 0x0025 }
            monitor-exit(r2)
            return
        L_0x0025:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.telnet.d.i0(int):void");
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0014, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void j0(int r3) throws java.io.IOException {
        /*
            r2 = this;
            monitor-enter(r2)
            int[] r0 = r2.f95279v     // Catch:{ all -> 0x0025 }
            r0 = r0[r3]     // Catch:{ all -> 0x0025 }
            if (r0 != 0) goto L_0x000d
            boolean r0 = r2.K0(r3)     // Catch:{ all -> 0x0025 }
            if (r0 != 0) goto L_0x0013
        L_0x000d:
            boolean r0 = r2.n0(r3)     // Catch:{ all -> 0x0025 }
            if (r0 == 0) goto L_0x0015
        L_0x0013:
            monitor-exit(r2)
            return
        L_0x0015:
            r2.C0(r3)     // Catch:{ all -> 0x0025 }
            int[] r0 = r2.f95278u     // Catch:{ all -> 0x0025 }
            r1 = r0[r3]     // Catch:{ all -> 0x0025 }
            int r1 = r1 + 1
            r0[r3] = r1     // Catch:{ all -> 0x0025 }
            r2.w0(r3)     // Catch:{ all -> 0x0025 }
            monitor-exit(r2)
            return
        L_0x0025:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.telnet.d.j0(int):void");
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0014, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final synchronized void k0(int r3) throws java.io.IOException {
        /*
            r2 = this;
            monitor-enter(r2)
            int[] r0 = r2.f95279v     // Catch:{ all -> 0x0025 }
            r0 = r0[r3]     // Catch:{ all -> 0x0025 }
            if (r0 != 0) goto L_0x000d
            boolean r0 = r2.L0(r3)     // Catch:{ all -> 0x0025 }
            if (r0 != 0) goto L_0x0013
        L_0x000d:
            boolean r0 = r2.o0(r3)     // Catch:{ all -> 0x0025 }
            if (r0 == 0) goto L_0x0015
        L_0x0013:
            monitor-exit(r2)
            return
        L_0x0015:
            r2.D0(r3)     // Catch:{ all -> 0x0025 }
            int[] r0 = r2.f95278u     // Catch:{ all -> 0x0025 }
            r1 = r0[r3]     // Catch:{ all -> 0x0025 }
            int r1 = r1 + 1
            r0[r3] = r1     // Catch:{ all -> 0x0025 }
            r2.x0(r3)     // Catch:{ all -> 0x0025 }
            monitor-exit(r2)
            return
        L_0x0025:
            r3 = move-exception
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.telnet.d.k0(int):void");
    }

    /* access modifiers changed from: package-private */
    public boolean l0(int i10) {
        return (this.f95280w[i10] & 8) != 0;
    }

    /* access modifiers changed from: package-private */
    public boolean m0(int i10) {
        return !l0(i10);
    }

    /* access modifiers changed from: package-private */
    public boolean n0(int i10) {
        return (this.f95280w[i10] & 4) != 0;
    }

    /* access modifiers changed from: package-private */
    public boolean o0(int i10) {
        return !n0(i10);
    }

    /* access modifiers changed from: package-private */
    public final boolean p0(long j10) throws IOException, IllegalArgumentException, InterruptedException {
        boolean z10;
        synchronized (this.f95283z) {
            synchronized (this) {
                z10 = false;
                this.A = false;
                this.f95004i.write(U);
                this.f95004i.flush();
            }
            this.f95283z.wait(j10);
            if (!this.A) {
                this.A = true;
            } else {
                z10 = true;
            }
        }
        return z10;
    }

    /* access modifiers changed from: package-private */
    public final synchronized void q0(int i10) throws IOException {
        this.f95004i.write(i10);
        H0(i10);
    }

    /* access modifiers changed from: package-private */
    public final synchronized void r0(byte b10) throws IOException {
        this.f95004i.write(255);
        this.f95004i.write(b10);
        this.f95004i.flush();
    }

    /* access modifiers changed from: package-private */
    public final synchronized void s0(int i10) throws IOException {
        this.f95004i.write(F);
        this.f95004i.write(i10);
        this.f95004i.flush();
    }

    /* access modifiers changed from: package-private */
    public final synchronized void t0(int i10) throws IOException {
        this.f95004i.write(G);
        this.f95004i.write(i10);
        this.f95004i.flush();
    }

    /* access modifiers changed from: package-private */
    public final synchronized void u0(int[] iArr) throws IOException {
        if (iArr != null) {
            this.f95004i.write(J);
            for (int i10 : iArr) {
                byte b10 = (byte) i10;
                if (b10 == -1) {
                    this.f95004i.write(b10);
                }
                this.f95004i.write(b10);
            }
            this.f95004i.write(K);
            this.f95004i.flush();
        }
    }

    /* access modifiers changed from: package-private */
    public final synchronized void v0() throws IOException {
        if (this.f95281x != null) {
            this.f95004i.write(J);
            this.f95004i.write(T);
            this.f95004i.write(this.f95281x.getBytes(q()));
            this.f95004i.write(K);
            this.f95004i.flush();
        }
    }

    /* access modifiers changed from: package-private */
    public final synchronized void w0(int i10) throws IOException {
        this.f95004i.write(H);
        this.f95004i.write(i10);
        this.f95004i.flush();
    }

    /* access modifiers changed from: package-private */
    public final synchronized void x0(int i10) throws IOException {
        this.f95004i.write(I);
        this.f95004i.write(i10);
        this.f95004i.flush();
    }

    /* access modifiers changed from: package-private */
    public void y0(int i10) throws IOException {
        k kVar;
        int[] iArr = this.f95280w;
        iArr[i10] = iArr[i10] | 2;
        if (l0(i10) && (kVar = this.f95282y[i10]) != null) {
            kVar.k(true);
            int[] p10 = this.f95282y[i10].p();
            if (p10 != null) {
                u0(p10);
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void z0(int i10) {
        int[] iArr = this.f95280w;
        iArr[i10] = iArr[i10] & -3;
        k kVar = this.f95282y[i10];
        if (kVar != null) {
            kVar.k(false);
        }
    }
}
