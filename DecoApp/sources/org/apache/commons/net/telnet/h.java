package org.apache.commons.net.telnet;

import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;

final class h extends BufferedInputStream implements Runnable {

    /* renamed from: o  reason: collision with root package name */
    private static final int f95309o = -1;

    /* renamed from: p  reason: collision with root package name */
    private static final int f95310p = -2;

    /* renamed from: q  reason: collision with root package name */
    static final int f95311q = 0;

    /* renamed from: r  reason: collision with root package name */
    static final int f95312r = 1;

    /* renamed from: s  reason: collision with root package name */
    static final int f95313s = 2;

    /* renamed from: t  reason: collision with root package name */
    static final int f95314t = 3;

    /* renamed from: u  reason: collision with root package name */
    static final int f95315u = 4;

    /* renamed from: v  reason: collision with root package name */
    static final int f95316v = 5;

    /* renamed from: w  reason: collision with root package name */
    static final int f95317w = 6;

    /* renamed from: x  reason: collision with root package name */
    static final int f95318x = 7;

    /* renamed from: y  reason: collision with root package name */
    static final int f95319y = 8;

    /* renamed from: z  reason: collision with root package name */
    static final int f95320z = 9;

    /* renamed from: a  reason: collision with root package name */
    private boolean f95321a;

    /* renamed from: b  reason: collision with root package name */
    private volatile boolean f95322b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f95323c;

    /* renamed from: d  reason: collision with root package name */
    private int f95324d;

    /* renamed from: e  reason: collision with root package name */
    private int f95325e;

    /* renamed from: f  reason: collision with root package name */
    private int f95326f;

    /* renamed from: g  reason: collision with root package name */
    private int f95327g;

    /* renamed from: h  reason: collision with root package name */
    private final int[] f95328h;

    /* renamed from: i  reason: collision with root package name */
    private final e f95329i;

    /* renamed from: j  reason: collision with root package name */
    private final Thread f95330j;

    /* renamed from: k  reason: collision with root package name */
    private IOException f95331k;

    /* renamed from: l  reason: collision with root package name */
    private final int[] f95332l;

    /* renamed from: m  reason: collision with root package name */
    private int f95333m;

    /* renamed from: n  reason: collision with root package name */
    private volatile boolean f95334n;

    h(InputStream inputStream, e eVar) {
        this(inputStream, eVar, true);
    }

    h(InputStream inputStream, e eVar, boolean z10) {
        super(inputStream);
        this.f95332l = new int[512];
        this.f95333m = 0;
        this.f95329i = eVar;
        this.f95324d = 0;
        this.f95322b = true;
        this.f95321a = false;
        this.f95328h = new int[2049];
        this.f95325e = 0;
        this.f95326f = 0;
        this.f95327g = 0;
        this.f95331k = null;
        this.f95323c = false;
        this.f95334n = false;
        if (z10) {
            this.f95330j = new Thread(this);
        } else {
            this.f95330j = null;
        }
    }

    private boolean a(int i10) throws InterruptedException {
        boolean z10;
        synchronized (this.f95328h) {
            z10 = this.f95327g == 0;
            while (this.f95327g >= this.f95328h.length - 1) {
                if (this.f95334n) {
                    this.f95328h.notify();
                    try {
                        this.f95328h.wait();
                    } catch (InterruptedException e10) {
                        throw e10;
                    }
                } else {
                    throw new IllegalStateException("Queue is full! Cannot process another character.");
                }
            }
            if (this.f95323c && this.f95334n) {
                this.f95328h.notify();
            }
            int[] iArr = this.f95328h;
            int i11 = this.f95326f;
            iArr[i11] = i10;
            this.f95327g++;
            int i12 = i11 + 1;
            this.f95326f = i12;
            if (i12 >= iArr.length) {
                this.f95326f = 0;
            }
        }
        return z10;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:73:0x00c8, code lost:
        r6.f95324d = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x00d5, code lost:
        r6.f95324d = 6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x00d9, code lost:
        r6.f95324d = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x00dd, code lost:
        if (r0 != 255) goto L_0x00e4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:82:0x00df, code lost:
        r0 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x00e0, code lost:
        r6.f95324d = r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x00e6, code lost:
        if (r0 != 13) goto L_0x00c8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x00e8, code lost:
        r7 = r6.f95329i;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x00ea, code lost:
        monitor-enter(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:90:0x00f1, code lost:
        if (r6.f95329i.m0(0) == false) goto L_0x00f8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x00f3, code lost:
        r6.f95324d = 8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:92:0x00f8, code lost:
        r6.f95324d = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x00fa, code lost:
        monitor-exit(r7);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private int c(boolean r7) throws java.io.IOException {
        /*
            r6 = this;
        L_0x0000:
            if (r7 != 0) goto L_0x000a
            int r0 = super.available()
            if (r0 != 0) goto L_0x000a
            r7 = -2
            return r7
        L_0x000a:
            int r0 = super.read()
            if (r0 >= 0) goto L_0x0012
            r7 = -1
            return r7
        L_0x0012:
            r0 = r0 & 255(0xff, float:3.57E-43)
            org.apache.commons.net.telnet.e r1 = r6.f95329i
            monitor-enter(r1)
            org.apache.commons.net.telnet.e r2 = r6.f95329i     // Catch:{ all -> 0x0100 }
            r2.Z()     // Catch:{ all -> 0x0100 }
            monitor-exit(r1)     // Catch:{ all -> 0x0100 }
            org.apache.commons.net.telnet.e r1 = r6.f95329i
            r1.G0(r0)
            int r1 = r6.f95324d
            r2 = 240(0xf0, float:3.36E-43)
            r3 = 6
            r4 = 255(0xff, float:3.57E-43)
            r5 = 0
            switch(r1) {
                case 0: goto L_0x00dd;
                case 1: goto L_0x00ba;
                case 2: goto L_0x00a8;
                case 3: goto L_0x0096;
                case 4: goto L_0x0084;
                case 5: goto L_0x0072;
                case 6: goto L_0x005e;
                case 7: goto L_0x002d;
                case 8: goto L_0x005b;
                case 9: goto L_0x002f;
                default: goto L_0x002d;
            }
        L_0x002d:
            goto L_0x00ff
        L_0x002f:
            if (r0 == r2) goto L_0x0044
            if (r0 == r4) goto L_0x0035
            goto L_0x00d5
        L_0x0035:
            int r1 = r6.f95333m
            int[] r2 = r6.f95332l
            int r4 = r2.length
            if (r1 >= r4) goto L_0x00d5
            int r4 = r1 + 1
            r6.f95333m = r4
            r2[r1] = r0
            goto L_0x00d5
        L_0x0044:
            org.apache.commons.net.telnet.e r1 = r6.f95329i
            monitor-enter(r1)
            org.apache.commons.net.telnet.e r0 = r6.f95329i     // Catch:{ all -> 0x0058 }
            int[] r2 = r6.f95332l     // Catch:{ all -> 0x0058 }
            int r3 = r6.f95333m     // Catch:{ all -> 0x0058 }
            r0.d0(r2, r3)     // Catch:{ all -> 0x0058 }
            org.apache.commons.net.telnet.e r0 = r6.f95329i     // Catch:{ all -> 0x0058 }
            r0.S0()     // Catch:{ all -> 0x0058 }
            monitor-exit(r1)     // Catch:{ all -> 0x0058 }
            goto L_0x00d9
        L_0x0058:
            r7 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0058 }
            throw r7
        L_0x005b:
            if (r0 != 0) goto L_0x00dd
            goto L_0x0000
        L_0x005e:
            if (r0 == r4) goto L_0x006e
            int r1 = r6.f95333m
            int[] r2 = r6.f95332l
            int r4 = r2.length
            if (r1 >= r4) goto L_0x00d5
            int r4 = r1 + 1
            r6.f95333m = r4
            r2[r1] = r0
            goto L_0x00d5
        L_0x006e:
            r0 = 9
            goto L_0x00e0
        L_0x0072:
            org.apache.commons.net.telnet.e r1 = r6.f95329i
            monitor-enter(r1)
            org.apache.commons.net.telnet.e r2 = r6.f95329i     // Catch:{ all -> 0x0081 }
            r2.c0(r0)     // Catch:{ all -> 0x0081 }
            org.apache.commons.net.telnet.e r0 = r6.f95329i     // Catch:{ all -> 0x0081 }
            r0.S0()     // Catch:{ all -> 0x0081 }
            monitor-exit(r1)     // Catch:{ all -> 0x0081 }
            goto L_0x00d9
        L_0x0081:
            r7 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0081 }
            throw r7
        L_0x0084:
            org.apache.commons.net.telnet.e r1 = r6.f95329i
            monitor-enter(r1)
            org.apache.commons.net.telnet.e r2 = r6.f95329i     // Catch:{ all -> 0x0093 }
            r2.b0(r0)     // Catch:{ all -> 0x0093 }
            org.apache.commons.net.telnet.e r0 = r6.f95329i     // Catch:{ all -> 0x0093 }
            r0.S0()     // Catch:{ all -> 0x0093 }
            monitor-exit(r1)     // Catch:{ all -> 0x0093 }
            goto L_0x00d9
        L_0x0093:
            r7 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0093 }
            throw r7
        L_0x0096:
            org.apache.commons.net.telnet.e r1 = r6.f95329i
            monitor-enter(r1)
            org.apache.commons.net.telnet.e r2 = r6.f95329i     // Catch:{ all -> 0x00a5 }
            r2.f0(r0)     // Catch:{ all -> 0x00a5 }
            org.apache.commons.net.telnet.e r0 = r6.f95329i     // Catch:{ all -> 0x00a5 }
            r0.S0()     // Catch:{ all -> 0x00a5 }
            monitor-exit(r1)     // Catch:{ all -> 0x00a5 }
            goto L_0x00d9
        L_0x00a5:
            r7 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x00a5 }
            throw r7
        L_0x00a8:
            org.apache.commons.net.telnet.e r1 = r6.f95329i
            monitor-enter(r1)
            org.apache.commons.net.telnet.e r2 = r6.f95329i     // Catch:{ all -> 0x00b7 }
            r2.e0(r0)     // Catch:{ all -> 0x00b7 }
            org.apache.commons.net.telnet.e r0 = r6.f95329i     // Catch:{ all -> 0x00b7 }
            r0.S0()     // Catch:{ all -> 0x00b7 }
            monitor-exit(r1)     // Catch:{ all -> 0x00b7 }
            goto L_0x00d9
        L_0x00b7:
            r7 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x00b7 }
            throw r7
        L_0x00ba:
            if (r0 == r2) goto L_0x00d9
            switch(r0) {
                case 250: goto L_0x00d3;
                case 251: goto L_0x00d1;
                case 252: goto L_0x00cf;
                case 253: goto L_0x00cd;
                case 254: goto L_0x00cb;
                case 255: goto L_0x00c8;
                default: goto L_0x00bf;
            }
        L_0x00bf:
            r6.f95324d = r5
            org.apache.commons.net.telnet.e r1 = r6.f95329i
            r1.a0(r0)
            goto L_0x0000
        L_0x00c8:
            r6.f95324d = r5
            goto L_0x00ff
        L_0x00cb:
            r0 = 5
            goto L_0x00e0
        L_0x00cd:
            r0 = 4
            goto L_0x00e0
        L_0x00cf:
            r0 = 3
            goto L_0x00e0
        L_0x00d1:
            r0 = 2
            goto L_0x00e0
        L_0x00d3:
            r6.f95333m = r5
        L_0x00d5:
            r6.f95324d = r3
            goto L_0x0000
        L_0x00d9:
            r6.f95324d = r5
            goto L_0x0000
        L_0x00dd:
            if (r0 != r4) goto L_0x00e4
            r0 = 1
        L_0x00e0:
            r6.f95324d = r0
            goto L_0x0000
        L_0x00e4:
            r7 = 13
            if (r0 != r7) goto L_0x00c8
            org.apache.commons.net.telnet.e r7 = r6.f95329i
            monitor-enter(r7)
            org.apache.commons.net.telnet.e r1 = r6.f95329i     // Catch:{ all -> 0x00fc }
            boolean r1 = r1.m0(r5)     // Catch:{ all -> 0x00fc }
            if (r1 == 0) goto L_0x00f8
            r1 = 8
            r6.f95324d = r1     // Catch:{ all -> 0x00fc }
            goto L_0x00fa
        L_0x00f8:
            r6.f95324d = r5     // Catch:{ all -> 0x00fc }
        L_0x00fa:
            monitor-exit(r7)     // Catch:{ all -> 0x00fc }
            goto L_0x00ff
        L_0x00fc:
            r0 = move-exception
            monitor-exit(r7)     // Catch:{ all -> 0x00fc }
            throw r0
        L_0x00ff:
            return r0
        L_0x0100:
            r7 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0100 }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.telnet.h.c(boolean):int");
    }

    public int available() throws IOException {
        synchronized (this.f95328h) {
            if (this.f95334n) {
                int i10 = this.f95327g;
                return i10;
            }
            int available = this.f95327g + super.available();
            return available;
        }
    }

    public void close() throws IOException {
        super.close();
        synchronized (this.f95328h) {
            this.f95321a = true;
            this.f95322b = true;
            Thread thread = this.f95330j;
            if (thread != null && thread.isAlive()) {
                this.f95330j.interrupt();
            }
            this.f95328h.notifyAll();
        }
    }

    /* access modifiers changed from: package-private */
    public void e() {
        if (this.f95330j != null) {
            this.f95322b = false;
            int priority = Thread.currentThread().getPriority() + 1;
            if (priority > 10) {
                priority = 10;
            }
            this.f95330j.setPriority(priority);
            this.f95330j.setDaemon(true);
            this.f95330j.start();
            this.f95334n = true;
        }
    }

    public boolean markSupported() {
        return false;
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(9:47|48|49|50|51|52|53|54|55) */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x002e, code lost:
        throw new java.io.InterruptedIOException("Fatal thread interruption during read.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x005d, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0060, code lost:
        monitor-enter(r7.f95328h);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:?, code lost:
        r7.f95331k = r1;
        r7.f95328h.notifyAll();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:?, code lost:
        r7.f95328h.wait(100);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0071, code lost:
        return -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0092, code lost:
        return r6;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:16:0x0027 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:32:0x0043 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:51:0x006f */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x0047 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int read() throws java.io.IOException {
        /*
            r7 = this;
            int[] r0 = r7.f95328h
            monitor-enter(r0)
        L_0x0003:
            java.io.IOException r1 = r7.f95331k     // Catch:{ all -> 0x0097 }
            if (r1 != 0) goto L_0x0093
            int r1 = r7.f95327g     // Catch:{ all -> 0x0097 }
            r2 = 0
            r3 = 1
            if (r1 != 0) goto L_0x0075
            boolean r1 = r7.f95321a     // Catch:{ all -> 0x0097 }
            r4 = -1
            if (r1 == 0) goto L_0x0014
            monitor-exit(r0)     // Catch:{ all -> 0x0097 }
            return r4
        L_0x0014:
            boolean r1 = r7.f95334n     // Catch:{ all -> 0x0097 }
            if (r1 == 0) goto L_0x002f
            int[] r1 = r7.f95328h     // Catch:{ all -> 0x0097 }
            r1.notify()     // Catch:{ all -> 0x0097 }
            r7.f95323c = r3     // Catch:{ InterruptedException -> 0x0027 }
            int[] r1 = r7.f95328h     // Catch:{ InterruptedException -> 0x0027 }
            r1.wait()     // Catch:{ InterruptedException -> 0x0027 }
            r7.f95323c = r2     // Catch:{ InterruptedException -> 0x0027 }
            goto L_0x0003
        L_0x0027:
            java.io.InterruptedIOException r1 = new java.io.InterruptedIOException     // Catch:{ all -> 0x0097 }
            java.lang.String r2 = "Fatal thread interruption during read."
            r1.<init>(r2)     // Catch:{ all -> 0x0097 }
            throw r1     // Catch:{ all -> 0x0097 }
        L_0x002f:
            r7.f95323c = r3     // Catch:{ all -> 0x0097 }
            r1 = r3
        L_0x0032:
            int r1 = r7.c(r1)     // Catch:{ InterruptedIOException -> 0x005d }
            r5 = -2
            if (r1 >= 0) goto L_0x003d
            if (r1 == r5) goto L_0x003d
            monitor-exit(r0)     // Catch:{ all -> 0x0097 }
            return r1
        L_0x003d:
            if (r1 == r5) goto L_0x0049
            r7.a(r1)     // Catch:{ InterruptedException -> 0x0043 }
            goto L_0x0049
        L_0x0043:
            boolean r1 = r7.f95322b     // Catch:{ all -> 0x0097 }
            if (r1 == 0) goto L_0x0049
            monitor-exit(r0)     // Catch:{ all -> 0x0097 }
            return r4
        L_0x0049:
            int r1 = super.available()     // Catch:{ all -> 0x0097 }
            if (r1 <= 0) goto L_0x005a
            int r1 = r7.f95327g     // Catch:{ all -> 0x0097 }
            int[] r5 = r7.f95328h     // Catch:{ all -> 0x0097 }
            int r5 = r5.length     // Catch:{ all -> 0x0097 }
            int r5 = r5 - r3
            if (r1 < r5) goto L_0x0058
            goto L_0x005a
        L_0x0058:
            r1 = r2
            goto L_0x0032
        L_0x005a:
            r7.f95323c = r2     // Catch:{ all -> 0x0097 }
            goto L_0x0003
        L_0x005d:
            r1 = move-exception
            int[] r2 = r7.f95328h     // Catch:{ all -> 0x0097 }
            monitor-enter(r2)     // Catch:{ all -> 0x0097 }
            r7.f95331k = r1     // Catch:{ all -> 0x0072 }
            int[] r1 = r7.f95328h     // Catch:{ all -> 0x0072 }
            r1.notifyAll()     // Catch:{ all -> 0x0072 }
            int[] r1 = r7.f95328h     // Catch:{ InterruptedException -> 0x006f }
            r5 = 100
            r1.wait(r5)     // Catch:{ InterruptedException -> 0x006f }
        L_0x006f:
            monitor-exit(r2)     // Catch:{ all -> 0x0072 }
            monitor-exit(r0)     // Catch:{ all -> 0x0097 }
            return r4
        L_0x0072:
            r1 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x0072 }
            throw r1     // Catch:{ all -> 0x0097 }
        L_0x0075:
            int[] r4 = r7.f95328h     // Catch:{ all -> 0x0097 }
            int r5 = r7.f95325e     // Catch:{ all -> 0x0097 }
            r6 = r4[r5]     // Catch:{ all -> 0x0097 }
            int r5 = r5 + r3
            r7.f95325e = r5     // Catch:{ all -> 0x0097 }
            int r4 = r4.length     // Catch:{ all -> 0x0097 }
            if (r5 < r4) goto L_0x0083
            r7.f95325e = r2     // Catch:{ all -> 0x0097 }
        L_0x0083:
            int r1 = r1 - r3
            r7.f95327g = r1     // Catch:{ all -> 0x0097 }
            if (r1 != 0) goto L_0x0091
            boolean r1 = r7.f95334n     // Catch:{ all -> 0x0097 }
            if (r1 == 0) goto L_0x0091
            int[] r1 = r7.f95328h     // Catch:{ all -> 0x0097 }
            r1.notify()     // Catch:{ all -> 0x0097 }
        L_0x0091:
            monitor-exit(r0)     // Catch:{ all -> 0x0097 }
            return r6
        L_0x0093:
            r2 = 0
            r7.f95331k = r2     // Catch:{ all -> 0x0097 }
            throw r1     // Catch:{ all -> 0x0097 }
        L_0x0097:
            r1 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0097 }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.telnet.h.read():int");
    }

    public int read(byte[] bArr) throws IOException {
        return read(bArr, 0, bArr.length);
    }

    public int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        if (i11 < 1) {
            return 0;
        }
        synchronized (this.f95328h) {
            int i13 = this.f95327g;
            if (i11 > i13) {
                i11 = i13;
            }
        }
        int read = read();
        if (read == -1) {
            return -1;
        }
        int i14 = i10;
        while (true) {
            i12 = i14 + 1;
            bArr[i14] = (byte) read;
            i11--;
            if (i11 > 0 && (read = read()) != -1) {
                i14 = i12;
            }
        }
        return i12 - i10;
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processExcHandler(RegionMaker.java:1043)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:975)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:52)
        */
    public void run() {
        /*
            r6 = this;
        L_0x0000:
            r0 = 0
            r1 = 1
            boolean r2 = r6.f95322b     // Catch:{ IOException -> 0x0042 }
            if (r2 != 0) goto L_0x004e
            int r2 = r6.c(r1)     // Catch:{ InterruptedIOException -> 0x0024, RuntimeException -> 0x0020 }
            if (r2 >= 0) goto L_0x000d
            goto L_0x004e
        L_0x000d:
            boolean r2 = r6.a(r2)     // Catch:{ InterruptedException -> 0x0012 }
            goto L_0x0018
        L_0x0012:
            boolean r2 = r6.f95322b     // Catch:{ IOException -> 0x0042 }
            if (r2 == 0) goto L_0x0017
            goto L_0x004e
        L_0x0017:
            r2 = r0
        L_0x0018:
            if (r2 == 0) goto L_0x0000
            org.apache.commons.net.telnet.e r2 = r6.f95329i     // Catch:{ IOException -> 0x0042 }
            r2.Y0()     // Catch:{ IOException -> 0x0042 }
            goto L_0x0000
        L_0x0020:
            super.close()     // Catch:{ IOException -> 0x0042 }
            goto L_0x004e
        L_0x0024:
            r2 = move-exception
            int[] r3 = r6.f95328h     // Catch:{ IOException -> 0x0042 }
            monitor-enter(r3)     // Catch:{ IOException -> 0x0042 }
            r6.f95331k = r2     // Catch:{ all -> 0x003f }
            int[] r2 = r6.f95328h     // Catch:{ all -> 0x003f }
            r2.notifyAll()     // Catch:{ all -> 0x003f }
            int[] r2 = r6.f95328h     // Catch:{ InterruptedException -> 0x0037 }
            r4 = 100
            r2.wait(r4)     // Catch:{ InterruptedException -> 0x0037 }
            goto L_0x003d
        L_0x0037:
            boolean r2 = r6.f95322b     // Catch:{ all -> 0x003f }
            if (r2 == 0) goto L_0x003d
            monitor-exit(r3)     // Catch:{ all -> 0x003f }
            goto L_0x004e
        L_0x003d:
            monitor-exit(r3)     // Catch:{ all -> 0x003f }
            goto L_0x0000
        L_0x003f:
            r2 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x003f }
            throw r2     // Catch:{ IOException -> 0x0042 }
        L_0x0042:
            r2 = move-exception
            int[] r3 = r6.f95328h
            monitor-enter(r3)
            r6.f95331k = r2     // Catch:{ all -> 0x0061 }
            monitor-exit(r3)     // Catch:{ all -> 0x0061 }
            org.apache.commons.net.telnet.e r2 = r6.f95329i
            r2.Y0()
        L_0x004e:
            int[] r2 = r6.f95328h
            monitor-enter(r2)
            r6.f95322b = r1     // Catch:{ all -> 0x005e }
            r6.f95321a = r1     // Catch:{ all -> 0x005e }
            int[] r1 = r6.f95328h     // Catch:{ all -> 0x005e }
            r1.notify()     // Catch:{ all -> 0x005e }
            monitor-exit(r2)     // Catch:{ all -> 0x005e }
            r6.f95334n = r0
            return
        L_0x005e:
            r0 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x005e }
            throw r0
        L_0x0061:
            r0 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x0061 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.apache.commons.net.telnet.h.run():void");
    }
}
