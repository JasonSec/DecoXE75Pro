package org.bouncycastle.pqc.crypto.lms;

import java.io.IOException;
import java.util.Map;
import java.util.WeakHashMap;
import org.bouncycastle.crypto.s;
import org.bouncycastle.pqc.crypto.ExhaustedPrivateKeyException;

public class u extends s implements o {

    /* renamed from: l  reason: collision with root package name */
    private static a f101495l;

    /* renamed from: m  reason: collision with root package name */
    private static a[] f101496m;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f101497b;

    /* renamed from: c  reason: collision with root package name */
    private final LMSigParameters f101498c;

    /* renamed from: d  reason: collision with root package name */
    private final LMOtsParameters f101499d;

    /* renamed from: e  reason: collision with root package name */
    private final int f101500e;

    /* renamed from: f  reason: collision with root package name */
    private final byte[] f101501f;

    /* renamed from: g  reason: collision with root package name */
    private final Map<a, byte[]> f101502g;

    /* renamed from: h  reason: collision with root package name */
    private final int f101503h;

    /* renamed from: i  reason: collision with root package name */
    private final s f101504i;

    /* renamed from: j  reason: collision with root package name */
    private int f101505j;

    /* renamed from: k  reason: collision with root package name */
    private v f101506k;

    private static class a {
        /* access modifiers changed from: private */

        /* renamed from: a  reason: collision with root package name */
        public final int f101507a;

        a(int i10) {
            this.f101507a = i10;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && ((a) obj).f101507a == this.f101507a;
        }

        public int hashCode() {
            return this.f101507a;
        }
    }

    static {
        a aVar = new a(1);
        f101495l = aVar;
        a[] aVarArr = new a[129];
        f101496m = aVarArr;
        aVarArr[1] = aVar;
        int i10 = 2;
        while (true) {
            a[] aVarArr2 = f101496m;
            if (i10 < aVarArr2.length) {
                aVarArr2[i10] = new a(i10);
                i10++;
            } else {
                return;
            }
        }
    }

    public u(LMSigParameters lMSigParameters, LMOtsParameters lMOtsParameters, int i10, byte[] bArr, int i11, byte[] bArr2) {
        super(true);
        this.f101498c = lMSigParameters;
        this.f101499d = lMOtsParameters;
        this.f101505j = i10;
        this.f101497b = org.bouncycastle.util.a.p(bArr);
        this.f101500e = i11;
        this.f101501f = org.bouncycastle.util.a.p(bArr2);
        this.f101503h = 1 << (lMSigParameters.c() + 1);
        this.f101502g = new WeakHashMap();
        this.f101504i = b.a(lMSigParameters.b());
    }

    private u(u uVar, int i10, int i11) {
        super(true);
        LMSigParameters lMSigParameters = uVar.f101498c;
        this.f101498c = lMSigParameters;
        this.f101499d = uVar.f101499d;
        this.f101505j = i10;
        this.f101497b = uVar.f101497b;
        this.f101500e = i11;
        this.f101501f = uVar.f101501f;
        this.f101503h = 1 << lMSigParameters.c();
        this.f101502g = uVar.f101502g;
        this.f101504i = b.a(lMSigParameters.b());
        this.f101506k = uVar.f101506k;
    }

    private byte[] f(int i10) {
        int c10 = 1 << t().c();
        if (i10 >= c10) {
            a0.b(k(), this.f101504i);
            a0.e(i10, this.f101504i);
            a0.d(-32126, this.f101504i);
            a0.b(z.i(q(), k(), i10 - c10, o()), this.f101504i);
            byte[] bArr = new byte[this.f101504i.e()];
            this.f101504i.doFinal(bArr, 0);
            return bArr;
        }
        int i11 = i10 * 2;
        byte[] h10 = h(i11);
        byte[] h11 = h(i11 + 1);
        a0.b(k(), this.f101504i);
        a0.e(i10, this.f101504i);
        a0.d(-31869, this.f101504i);
        a0.b(h10, this.f101504i);
        a0.b(h11, this.f101504i);
        byte[] bArr2 = new byte[this.f101504i.e()];
        this.f101504i.doFinal(bArr2, 0);
        return bArr2;
    }

    private byte[] i(a aVar) {
        synchronized (this.f101502g) {
            byte[] bArr = this.f101502g.get(aVar);
            if (bArr != null) {
                return bArr;
            }
            byte[] f10 = f(aVar.f101507a);
            this.f101502g.put(aVar, f10);
            return f10;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x0094  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.bouncycastle.pqc.crypto.lms.u m(java.lang.Object r8) throws java.io.IOException {
        /*
            boolean r0 = r8 instanceof org.bouncycastle.pqc.crypto.lms.u
            if (r0 == 0) goto L_0x0007
            org.bouncycastle.pqc.crypto.lms.u r8 = (org.bouncycastle.pqc.crypto.lms.u) r8
            return r8
        L_0x0007:
            boolean r0 = r8 instanceof java.io.DataInputStream
            if (r0 == 0) goto L_0x0075
            java.io.DataInputStream r8 = (java.io.DataInputStream) r8
            int r0 = r8.readInt()
            if (r0 != 0) goto L_0x006d
            int r0 = r8.readInt()
            org.bouncycastle.pqc.crypto.lms.LMSigParameters r2 = org.bouncycastle.pqc.crypto.lms.LMSigParameters.e(r0)
            int r0 = r8.readInt()
            org.bouncycastle.pqc.crypto.lms.LMOtsParameters r3 = org.bouncycastle.pqc.crypto.lms.LMOtsParameters.f(r0)
            r0 = 16
            byte[] r5 = new byte[r0]
            r8.readFully(r5)
            int r4 = r8.readInt()
            int r6 = r8.readInt()
            int r0 = r8.readInt()
            if (r0 < 0) goto L_0x0065
            int r1 = r8.available()
            if (r0 > r1) goto L_0x004a
            byte[] r7 = new byte[r0]
            r8.readFully(r7)
            org.bouncycastle.pqc.crypto.lms.u r8 = new org.bouncycastle.pqc.crypto.lms.u
            r1 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r8
        L_0x004a:
            java.io.IOException r0 = new java.io.IOException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "secret length exceeded "
            r1.append(r2)
            int r8 = r8.available()
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            r0.<init>(r8)
            throw r0
        L_0x0065:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "secret length less than zero"
            r8.<init>(r0)
            throw r8
        L_0x006d:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "expected version 0 lms private key"
            r8.<init>(r0)
            throw r8
        L_0x0075:
            boolean r0 = r8 instanceof byte[]
            if (r0 == 0) goto L_0x0098
            r0 = 0
            java.io.DataInputStream r1 = new java.io.DataInputStream     // Catch:{ all -> 0x0091 }
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch:{ all -> 0x0091 }
            byte[] r8 = (byte[]) r8     // Catch:{ all -> 0x0091 }
            r2.<init>(r8)     // Catch:{ all -> 0x0091 }
            r1.<init>(r2)     // Catch:{ all -> 0x0091 }
            org.bouncycastle.pqc.crypto.lms.u r8 = m(r1)     // Catch:{ all -> 0x008e }
            r1.close()
            return r8
        L_0x008e:
            r8 = move-exception
            r0 = r1
            goto L_0x0092
        L_0x0091:
            r8 = move-exception
        L_0x0092:
            if (r0 == 0) goto L_0x0097
            r0.close()
        L_0x0097:
            throw r8
        L_0x0098:
            boolean r0 = r8 instanceof java.io.InputStream
            if (r0 == 0) goto L_0x00a7
            java.io.InputStream r8 = (java.io.InputStream) r8
            byte[] r8 = dp.c.e(r8)
            org.bouncycastle.pqc.crypto.lms.u r8 = m(r8)
            return r8
        L_0x00a7:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "cannot parse "
            r1.append(r2)
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            r0.<init>(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.crypto.lms.u.m(java.lang.Object):org.bouncycastle.pqc.crypto.lms.u");
    }

    public static u n(byte[] bArr, byte[] bArr2) throws IOException {
        u m10 = m(bArr);
        m10.f101506k = v.h(bArr2);
        return m10;
    }

    public n a() {
        int c10 = t().c();
        int l10 = l();
        j p10 = p();
        int i10 = (1 << c10) + l10;
        byte[][] bArr = new byte[c10][];
        for (int i11 = 0; i11 < c10; i11++) {
            bArr[i11] = h((i10 / (1 << i11)) ^ 1);
        }
        return p10.f(t(), bArr);
    }

    public byte[] b(n nVar) {
        try {
            return m.b(nVar).getEncoded();
        } catch (IOException e10) {
            throw new IllegalStateException("unable to encode signature: " + e10.getMessage(), e10);
        }
    }

    public boolean equals(Object obj) {
        v vVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        u uVar = (u) obj;
        if (this.f101505j != uVar.f101505j || this.f101500e != uVar.f101500e || !org.bouncycastle.util.a.g(this.f101497b, uVar.f101497b)) {
            return false;
        }
        LMSigParameters lMSigParameters = this.f101498c;
        if (lMSigParameters == null ? uVar.f101498c != null : !lMSigParameters.equals(uVar.f101498c)) {
            return false;
        }
        LMOtsParameters lMOtsParameters = this.f101499d;
        if (lMOtsParameters == null ? uVar.f101499d != null : !lMOtsParameters.equals(uVar.f101499d)) {
            return false;
        }
        if (!org.bouncycastle.util.a.g(this.f101501f, uVar.f101501f)) {
            return false;
        }
        v vVar2 = this.f101506k;
        if (vVar2 == null || (vVar = uVar.f101506k) == null) {
            return true;
        }
        return vVar2.equals(vVar);
    }

    public u g(int i10) {
        u uVar;
        synchronized (this) {
            int i11 = this.f101505j;
            if (i11 + i10 < this.f101500e) {
                uVar = new u(this, i11, i11 + i10);
                this.f101505j += i10;
            } else {
                throw new IllegalArgumentException("usageCount exceeds usages remaining");
            }
        }
        return uVar;
    }

    public byte[] getEncoded() throws IOException {
        return a.i().m(0).m(this.f101498c.f()).m(this.f101499d.h()).d(this.f101497b).m(this.f101505j).m(this.f101500e).m(this.f101501f.length).d(this.f101501f).b();
    }

    public long getUsagesRemaining() {
        return (long) (this.f101500e - this.f101505j);
    }

    /* access modifiers changed from: package-private */
    public byte[] h(int i10) {
        if (i10 >= this.f101503h) {
            return f(i10);
        }
        a[] aVarArr = f101496m;
        return i(i10 < aVarArr.length ? aVarArr[i10] : new a(i10));
    }

    public int hashCode() {
        int s02 = ((this.f101505j * 31) + org.bouncycastle.util.a.s0(this.f101497b)) * 31;
        LMSigParameters lMSigParameters = this.f101498c;
        int i10 = 0;
        int hashCode = (s02 + (lMSigParameters != null ? lMSigParameters.hashCode() : 0)) * 31;
        LMOtsParameters lMOtsParameters = this.f101499d;
        int hashCode2 = (((((hashCode + (lMOtsParameters != null ? lMOtsParameters.hashCode() : 0)) * 31) + this.f101500e) * 31) + org.bouncycastle.util.a.s0(this.f101501f)) * 31;
        v vVar = this.f101506k;
        if (vVar != null) {
            i10 = vVar.hashCode();
        }
        return hashCode2 + i10;
    }

    /* access modifiers changed from: package-private */
    public j j() {
        j jVar;
        synchronized (this) {
            int i10 = this.f101505j;
            if (i10 < this.f101500e) {
                jVar = new j(this.f101499d, this.f101497b, i10, this.f101501f);
            } else {
                throw new ExhaustedPrivateKeyException("ots private keys expired");
            }
        }
        return jVar;
    }

    public byte[] k() {
        return org.bouncycastle.util.a.p(this.f101497b);
    }

    public synchronized int l() {
        return this.f101505j;
    }

    public byte[] o() {
        return org.bouncycastle.util.a.p(this.f101501f);
    }

    /* access modifiers changed from: package-private */
    public j p() {
        j jVar;
        synchronized (this) {
            int i10 = this.f101505j;
            if (i10 < this.f101500e) {
                jVar = new j(this.f101499d, this.f101497b, i10, this.f101501f);
                u();
            } else {
                throw new ExhaustedPrivateKeyException("ots private key exhausted");
            }
        }
        return jVar;
    }

    public LMOtsParameters q() {
        return this.f101499d;
    }

    public v s() {
        v vVar;
        synchronized (this) {
            if (this.f101506k == null) {
                this.f101506k = new v(this.f101498c, this.f101499d, i(f101495l), this.f101497b);
            }
            vVar = this.f101506k;
        }
        return vVar;
    }

    public LMSigParameters t() {
        return this.f101498c;
    }

    /* access modifiers changed from: package-private */
    public synchronized void u() {
        this.f101505j++;
    }
}
