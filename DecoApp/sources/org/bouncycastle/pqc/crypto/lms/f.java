package org.bouncycastle.pqc.crypto.lms;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class f extends s implements o {

    /* renamed from: b  reason: collision with root package name */
    private final int f101456b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f101457c;

    /* renamed from: d  reason: collision with root package name */
    private List<u> f101458d;

    /* renamed from: e  reason: collision with root package name */
    private List<w> f101459e;

    /* renamed from: f  reason: collision with root package name */
    private final long f101460f;

    /* renamed from: g  reason: collision with root package name */
    private long f101461g = 0;

    /* renamed from: h  reason: collision with root package name */
    private g f101462h;

    public f(int i10, List<u> list, List<w> list2, long j10, long j11) {
        super(true);
        this.f101456b = i10;
        this.f101458d = Collections.unmodifiableList(list);
        this.f101459e = Collections.unmodifiableList(list2);
        this.f101461g = j10;
        this.f101460f = j11;
        this.f101457c = false;
        v();
    }

    private f(int i10, List<u> list, List<w> list2, long j10, long j11, boolean z10) {
        super(true);
        this.f101456b = i10;
        this.f101458d = Collections.unmodifiableList(list);
        this.f101459e = Collections.unmodifiableList(list2);
        this.f101461g = j10;
        this.f101460f = j11;
        this.f101457c = z10;
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x0078  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.bouncycastle.pqc.crypto.lms.f i(java.lang.Object r11) throws java.io.IOException {
        /*
            boolean r0 = r11 instanceof org.bouncycastle.pqc.crypto.lms.f
            if (r0 == 0) goto L_0x0007
            org.bouncycastle.pqc.crypto.lms.f r11 = (org.bouncycastle.pqc.crypto.lms.f) r11
            return r11
        L_0x0007:
            boolean r0 = r11 instanceof java.io.DataInputStream
            if (r0 == 0) goto L_0x0059
            r0 = r11
            java.io.DataInputStream r0 = (java.io.DataInputStream) r0
            int r1 = r0.readInt()
            if (r1 != 0) goto L_0x0051
            int r3 = r0.readInt()
            long r6 = r0.readLong()
            long r8 = r0.readLong()
            boolean r10 = r0.readBoolean()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r0 = 0
            r1 = r0
        L_0x0030:
            if (r1 >= r3) goto L_0x003c
            org.bouncycastle.pqc.crypto.lms.u r2 = org.bouncycastle.pqc.crypto.lms.u.m(r11)
            r4.add(r2)
            int r1 = r1 + 1
            goto L_0x0030
        L_0x003c:
            int r1 = r3 + -1
            if (r0 >= r1) goto L_0x004a
            org.bouncycastle.pqc.crypto.lms.w r1 = org.bouncycastle.pqc.crypto.lms.w.a(r11)
            r5.add(r1)
            int r0 = r0 + 1
            goto L_0x003c
        L_0x004a:
            org.bouncycastle.pqc.crypto.lms.f r11 = new org.bouncycastle.pqc.crypto.lms.f
            r2 = r11
            r2.<init>(r3, r4, r5, r6, r8, r10)
            return r11
        L_0x0051:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "unknown version for hss private key"
            r11.<init>(r0)
            throw r11
        L_0x0059:
            boolean r0 = r11 instanceof byte[]
            if (r0 == 0) goto L_0x007c
            r0 = 0
            java.io.DataInputStream r1 = new java.io.DataInputStream     // Catch:{ all -> 0x0075 }
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch:{ all -> 0x0075 }
            byte[] r11 = (byte[]) r11     // Catch:{ all -> 0x0075 }
            r2.<init>(r11)     // Catch:{ all -> 0x0075 }
            r1.<init>(r2)     // Catch:{ all -> 0x0075 }
            org.bouncycastle.pqc.crypto.lms.f r11 = i(r1)     // Catch:{ all -> 0x0072 }
            r1.close()
            return r11
        L_0x0072:
            r11 = move-exception
            r0 = r1
            goto L_0x0076
        L_0x0075:
            r11 = move-exception
        L_0x0076:
            if (r0 == 0) goto L_0x007b
            r0.close()
        L_0x007b:
            throw r11
        L_0x007c:
            boolean r0 = r11 instanceof java.io.InputStream
            if (r0 == 0) goto L_0x008b
            java.io.InputStream r11 = (java.io.InputStream) r11
            byte[] r11 = dp.c.e(r11)
            org.bouncycastle.pqc.crypto.lms.f r11 = i(r11)
            return r11
        L_0x008b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "cannot parse "
            r1.append(r2)
            r1.append(r11)
            java.lang.String r11 = r1.toString()
            r0.<init>(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.crypto.lms.f.i(java.lang.Object):org.bouncycastle.pqc.crypto.lms.f");
    }

    public static f j(byte[] bArr, byte[] bArr2) throws IOException {
        f i10 = i(bArr);
        i10.f101462h = g.f(bArr2);
        return i10;
    }

    private static f t(f fVar) {
        try {
            return i(fVar.getEncoded());
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    public n a() {
        u uVar;
        x[] xVarArr;
        int l10 = l();
        synchronized (this) {
            c.e(this);
            List<u> k10 = k();
            List<w> p10 = p();
            int i10 = l10 - 1;
            uVar = k().get(i10);
            xVarArr = new x[i10];
            int i11 = 0;
            while (i11 < i10) {
                int i12 = i11 + 1;
                xVarArr[i11] = new x(p10.get(i11), k10.get(i12).s());
                i11 = i12;
            }
            q();
        }
        return uVar.a().n(xVarArr);
    }

    public byte[] b(n nVar) {
        try {
            return c.b(l(), nVar).getEncoded();
        } catch (IOException e10) {
            throw new IllegalStateException("unable to encode signature: " + e10.getMessage(), e10);
        }
    }

    /* access modifiers changed from: protected */
    public Object clone() throws CloneNotSupportedException {
        return t(this);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f101456b == fVar.f101456b && this.f101457c == fVar.f101457c && this.f101460f == fVar.f101460f && this.f101461g == fVar.f101461g && this.f101458d.equals(fVar.f101458d)) {
            return this.f101459e.equals(fVar.f101459e);
        }
        return false;
    }

    public f f(int i10) {
        f t10;
        synchronized (this) {
            long j10 = (long) i10;
            if (getUsagesRemaining() >= j10) {
                long j11 = this.f101461g;
                this.f101461g = j10 + j11;
                ArrayList arrayList = new ArrayList(k());
                ArrayList arrayList2 = new ArrayList(p());
                t10 = t(new f(this.f101456b, arrayList, arrayList2, j11, j11 + j10, true));
                v();
            } else {
                throw new IllegalArgumentException("usageCount exceeds usages remaining in current leaf");
            }
        }
        return t10;
    }

    public synchronized long g() {
        return this.f101461g;
    }

    public synchronized byte[] getEncoded() throws IOException {
        a a10;
        a10 = a.i().m(0).m(this.f101456b).n(this.f101461g).n(this.f101460f).a(this.f101457c);
        for (u c10 : this.f101458d) {
            a10.c(c10);
        }
        for (w c11 : this.f101459e) {
            a10.c(c11);
        }
        return a10.b();
    }

    public long getUsagesRemaining() {
        return this.f101460f - this.f101461g;
    }

    /* access modifiers changed from: package-private */
    public long h() {
        return this.f101460f;
    }

    public int hashCode() {
        long j10 = this.f101460f;
        long j11 = this.f101461g;
        return (((((((((this.f101456b * 31) + (this.f101457c ? 1 : 0)) * 31) + this.f101458d.hashCode()) * 31) + this.f101459e.hashCode()) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31) + ((int) (j11 ^ (j11 >>> 32)));
    }

    /* access modifiers changed from: package-private */
    public synchronized List<u> k() {
        return this.f101458d;
    }

    public int l() {
        return this.f101456b;
    }

    public synchronized t[] m() {
        t[] tVarArr;
        int size = this.f101458d.size();
        tVarArr = new t[size];
        for (int i10 = 0; i10 < size; i10++) {
            u uVar = this.f101458d.get(i10);
            tVarArr[i10] = new t(uVar.t(), uVar.q());
        }
        return tVarArr;
    }

    public synchronized g n() {
        return new g(this.f101456b, o().s());
    }

    /* access modifiers changed from: package-private */
    public u o() {
        return this.f101458d.get(0);
    }

    /* access modifiers changed from: package-private */
    public synchronized List<w> p() {
        return this.f101459e;
    }

    /* access modifiers changed from: package-private */
    public synchronized void q() {
        this.f101461g++;
    }

    /* access modifiers changed from: package-private */
    public boolean s() {
        return this.f101457c;
    }

    /* access modifiers changed from: package-private */
    public void u(int i10) {
        int i11 = i10 - 1;
        b0 a10 = this.f101458d.get(i11).j().a();
        a10.h(-2);
        byte[] bArr = new byte[32];
        a10.a(bArr, true);
        byte[] bArr2 = new byte[32];
        a10.a(bArr2, false);
        byte[] bArr3 = new byte[16];
        System.arraycopy(bArr2, 0, bArr3, 0, 16);
        ArrayList arrayList = new ArrayList(this.f101458d);
        u uVar = this.f101458d.get(i10);
        arrayList.set(i10, m.a(uVar.t(), uVar.q(), 0, bArr3, bArr));
        ArrayList arrayList2 = new ArrayList(this.f101459e);
        arrayList2.set(i11, m.c((u) arrayList.get(i11), ((u) arrayList.get(i10)).s().r()));
        this.f101458d = Collections.unmodifiableList(arrayList);
        this.f101459e = Collections.unmodifiableList(arrayList2);
    }

    /* access modifiers changed from: package-private */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x00d1, code lost:
        if (r3[r9] == ((long) (r4[r9].l() - 1))) goto L_0x00e1;
     */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x00fc  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0101  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0130  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void v() {
        /*
            r18 = this;
            r0 = r18
            java.util.List r1 = r18.k()
            int r2 = r1.size()
            long[] r3 = new long[r2]
            long r4 = r18.g()
            int r6 = r1.size()
            r7 = 1
            int r6 = r6 - r7
        L_0x0016:
            if (r6 < 0) goto L_0x0035
            java.lang.Object r8 = r1.get(r6)
            org.bouncycastle.pqc.crypto.lms.u r8 = (org.bouncycastle.pqc.crypto.lms.u) r8
            org.bouncycastle.pqc.crypto.lms.LMSigParameters r8 = r8.t()
            int r9 = r8.c()
            int r9 = r7 << r9
            int r9 = r9 - r7
            long r9 = (long) r9
            long r9 = r9 & r4
            r3[r6] = r9
            int r8 = r8.c()
            long r4 = r4 >>> r8
            int r6 = r6 + -1
            goto L_0x0016
        L_0x0035:
            int r4 = r1.size()
            org.bouncycastle.pqc.crypto.lms.u[] r4 = new org.bouncycastle.pqc.crypto.lms.u[r4]
            java.lang.Object[] r4 = r1.toArray(r4)
            org.bouncycastle.pqc.crypto.lms.u[] r4 = (org.bouncycastle.pqc.crypto.lms.u[]) r4
            java.util.List<org.bouncycastle.pqc.crypto.lms.w> r5 = r0.f101459e
            int r6 = r5.size()
            org.bouncycastle.pqc.crypto.lms.w[] r6 = new org.bouncycastle.pqc.crypto.lms.w[r6]
            java.lang.Object[] r5 = r5.toArray(r6)
            org.bouncycastle.pqc.crypto.lms.w[] r5 = (org.bouncycastle.pqc.crypto.lms.w[]) r5
            org.bouncycastle.pqc.crypto.lms.u r6 = r18.o()
            r8 = 0
            r9 = r4[r8]
            int r9 = r9.l()
            int r9 = r9 - r7
            long r9 = (long) r9
            r11 = r3[r8]
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L_0x007d
            org.bouncycastle.pqc.crypto.lms.LMSigParameters r9 = r6.t()
            org.bouncycastle.pqc.crypto.lms.LMOtsParameters r10 = r6.q()
            r11 = r3[r8]
            int r11 = (int) r11
            byte[] r12 = r6.k()
            byte[] r6 = r6.o()
            org.bouncycastle.pqc.crypto.lms.u r6 = org.bouncycastle.pqc.crypto.lms.m.a(r9, r10, r11, r12, r6)
            r4[r8] = r6
            r6 = r7
            goto L_0x007e
        L_0x007d:
            r6 = r8
        L_0x007e:
            r9 = r7
        L_0x007f:
            if (r9 >= r2) goto L_0x0156
            int r10 = r9 + -1
            r11 = r4[r10]
            r12 = 16
            byte[] r13 = new byte[r12]
            r14 = 32
            byte[] r15 = new byte[r14]
            org.bouncycastle.pqc.crypto.lms.b0 r12 = new org.bouncycastle.pqc.crypto.lms.b0
            byte[] r8 = r11.k()
            byte[] r14 = r11.o()
            org.bouncycastle.pqc.crypto.lms.LMOtsParameters r11 = r11.q()
            org.bouncycastle.asn1.y r11 = r11.b()
            org.bouncycastle.crypto.s r11 = org.bouncycastle.pqc.crypto.lms.b.a(r11)
            r12.<init>(r8, r14, r11)
            r7 = r3[r10]
            int r7 = (int) r7
            r12.i(r7)
            r7 = -2
            r12.h(r7)
            r7 = 1
            r12.a(r15, r7)
            r8 = 32
            byte[] r8 = new byte[r8]
            r11 = 0
            r12.a(r8, r11)
            r12 = 16
            java.lang.System.arraycopy(r8, r11, r13, r11, r12)
            int r8 = r2 + -1
            if (r9 >= r8) goto L_0x00d4
            r16 = r3[r9]
            r8 = r4[r9]
            int r8 = r8.l()
            int r8 = r8 - r7
            long r7 = (long) r8
            int r7 = (r16 > r7 ? 1 : (r16 == r7 ? 0 : -1))
            if (r7 != 0) goto L_0x00e4
            goto L_0x00e1
        L_0x00d4:
            r7 = r3[r9]
            r14 = r4[r9]
            int r14 = r14.l()
            long r11 = (long) r14
            int r7 = (r7 > r11 ? 1 : (r7 == r11 ? 0 : -1))
            if (r7 != 0) goto L_0x00e3
        L_0x00e1:
            r11 = 1
            goto L_0x00e4
        L_0x00e3:
            r11 = 0
        L_0x00e4:
            r7 = r4[r9]
            byte[] r7 = r7.k()
            boolean r7 = org.bouncycastle.util.a.g(r13, r7)
            if (r7 == 0) goto L_0x00fe
            r7 = r4[r9]
            byte[] r7 = r7.o()
            boolean r7 = org.bouncycastle.util.a.g(r15, r7)
            if (r7 == 0) goto L_0x00fe
            r7 = 1
            goto L_0x00ff
        L_0x00fe:
            r7 = 0
        L_0x00ff:
            if (r7 != 0) goto L_0x0130
            java.lang.Object r6 = r1.get(r9)
            org.bouncycastle.pqc.crypto.lms.u r6 = (org.bouncycastle.pqc.crypto.lms.u) r6
            org.bouncycastle.pqc.crypto.lms.LMSigParameters r6 = r6.t()
            java.lang.Object r7 = r1.get(r9)
            org.bouncycastle.pqc.crypto.lms.u r7 = (org.bouncycastle.pqc.crypto.lms.u) r7
            org.bouncycastle.pqc.crypto.lms.LMOtsParameters r7 = r7.q()
            r11 = r3[r9]
            int r8 = (int) r11
            org.bouncycastle.pqc.crypto.lms.u r6 = org.bouncycastle.pqc.crypto.lms.m.a(r6, r7, r8, r13, r15)
            r4[r9] = r6
            r7 = r4[r10]
            org.bouncycastle.pqc.crypto.lms.v r6 = r6.s()
            byte[] r6 = r6.r()
            org.bouncycastle.pqc.crypto.lms.w r6 = org.bouncycastle.pqc.crypto.lms.m.c(r7, r6)
            r5[r10] = r6
        L_0x012e:
            r6 = 1
            goto L_0x0150
        L_0x0130:
            if (r11 != 0) goto L_0x0150
            java.lang.Object r6 = r1.get(r9)
            org.bouncycastle.pqc.crypto.lms.u r6 = (org.bouncycastle.pqc.crypto.lms.u) r6
            org.bouncycastle.pqc.crypto.lms.LMSigParameters r6 = r6.t()
            java.lang.Object r7 = r1.get(r9)
            org.bouncycastle.pqc.crypto.lms.u r7 = (org.bouncycastle.pqc.crypto.lms.u) r7
            org.bouncycastle.pqc.crypto.lms.LMOtsParameters r7 = r7.q()
            r10 = r3[r9]
            int r8 = (int) r10
            org.bouncycastle.pqc.crypto.lms.u r6 = org.bouncycastle.pqc.crypto.lms.m.a(r6, r7, r8, r13, r15)
            r4[r9] = r6
            goto L_0x012e
        L_0x0150:
            int r9 = r9 + 1
            r7 = 1
            r8 = 0
            goto L_0x007f
        L_0x0156:
            if (r6 == 0) goto L_0x015b
            r0.w(r4, r5)
        L_0x015b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.crypto.lms.f.v():void");
    }

    /* access modifiers changed from: protected */
    public void w(u[] uVarArr, w[] wVarArr) {
        synchronized (this) {
            this.f101458d = Collections.unmodifiableList(Arrays.asList(uVarArr));
            this.f101459e = Collections.unmodifiableList(Arrays.asList(wVarArr));
        }
    }
}
