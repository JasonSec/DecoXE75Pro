package org.bouncycastle.pqc.crypto.lms;

import java.io.IOException;
import org.bouncycastle.util.a;

public class v extends s implements p {

    /* renamed from: b  reason: collision with root package name */
    private final LMSigParameters f101508b;

    /* renamed from: c  reason: collision with root package name */
    private final LMOtsParameters f101509c;

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f101510d;

    /* renamed from: e  reason: collision with root package name */
    private final byte[] f101511e;

    public v(LMSigParameters lMSigParameters, LMOtsParameters lMOtsParameters, byte[] bArr, byte[] bArr2) {
        super(false);
        this.f101508b = lMSigParameters;
        this.f101509c = lMOtsParameters;
        this.f101510d = a.p(bArr2);
        this.f101511e = a.p(bArr);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0052  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.bouncycastle.pqc.crypto.lms.v h(java.lang.Object r4) throws java.io.IOException {
        /*
            boolean r0 = r4 instanceof org.bouncycastle.pqc.crypto.lms.v
            if (r0 == 0) goto L_0x0007
            org.bouncycastle.pqc.crypto.lms.v r4 = (org.bouncycastle.pqc.crypto.lms.v) r4
            return r4
        L_0x0007:
            boolean r0 = r4 instanceof java.io.DataInputStream
            if (r0 == 0) goto L_0x0033
            java.io.DataInputStream r4 = (java.io.DataInputStream) r4
            int r0 = r4.readInt()
            org.bouncycastle.pqc.crypto.lms.LMSigParameters r0 = org.bouncycastle.pqc.crypto.lms.LMSigParameters.e(r0)
            int r1 = r4.readInt()
            org.bouncycastle.pqc.crypto.lms.LMOtsParameters r1 = org.bouncycastle.pqc.crypto.lms.LMOtsParameters.f(r1)
            r2 = 16
            byte[] r2 = new byte[r2]
            r4.readFully(r2)
            int r3 = r0.d()
            byte[] r3 = new byte[r3]
            r4.readFully(r3)
            org.bouncycastle.pqc.crypto.lms.v r4 = new org.bouncycastle.pqc.crypto.lms.v
            r4.<init>(r0, r1, r3, r2)
            return r4
        L_0x0033:
            boolean r0 = r4 instanceof byte[]
            if (r0 == 0) goto L_0x0056
            r0 = 0
            java.io.DataInputStream r1 = new java.io.DataInputStream     // Catch:{ all -> 0x004f }
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch:{ all -> 0x004f }
            byte[] r4 = (byte[]) r4     // Catch:{ all -> 0x004f }
            r2.<init>(r4)     // Catch:{ all -> 0x004f }
            r1.<init>(r2)     // Catch:{ all -> 0x004f }
            org.bouncycastle.pqc.crypto.lms.v r4 = h(r1)     // Catch:{ all -> 0x004c }
            r1.close()
            return r4
        L_0x004c:
            r4 = move-exception
            r0 = r1
            goto L_0x0050
        L_0x004f:
            r4 = move-exception
        L_0x0050:
            if (r0 == 0) goto L_0x0055
            r0.close()
        L_0x0055:
            throw r4
        L_0x0056:
            boolean r0 = r4 instanceof java.io.InputStream
            if (r0 == 0) goto L_0x0065
            java.io.InputStream r4 = (java.io.InputStream) r4
            byte[] r4 = dp.c.e(r4)
            org.bouncycastle.pqc.crypto.lms.v r4 = h(r4)
            return r4
        L_0x0065:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "cannot parse "
            r1.append(r2)
            r1.append(r4)
            java.lang.String r4 = r1.toString()
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.crypto.lms.v.h(java.lang.Object):org.bouncycastle.pqc.crypto.lms.v");
    }

    public n c(byte[] bArr) {
        try {
            return f(w.a(bArr));
        } catch (IOException e10) {
            throw new IllegalStateException("cannot parse signature: " + e10.getMessage());
        }
    }

    public boolean d(n nVar) {
        return m.d(this, nVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        v vVar = (v) obj;
        if (this.f101508b.equals(vVar.f101508b) && this.f101509c.equals(vVar.f101509c) && a.g(this.f101510d, vVar.f101510d)) {
            return a.g(this.f101511e, vVar.f101511e);
        }
        return false;
    }

    /* access modifiers changed from: package-private */
    public n f(w wVar) {
        int h10 = j().h();
        if (wVar.b().c().h() == h10) {
            return new k(LMOtsParameters.f(h10), this.f101510d, wVar.d(), (byte[]) null).b(wVar);
        }
        throw new IllegalArgumentException("ots type from lsm signature does not match ots signature type from embedded ots signature");
    }

    public byte[] g() {
        return a.p(this.f101510d);
    }

    public byte[] getEncoded() throws IOException {
        return r();
    }

    public int hashCode() {
        return (((((this.f101508b.hashCode() * 31) + this.f101509c.hashCode()) * 31) + a.s0(this.f101510d)) * 31) + a.s0(this.f101511e);
    }

    public t i() {
        return new t(k(), j());
    }

    public LMOtsParameters j() {
        return this.f101509c;
    }

    public LMSigParameters k() {
        return this.f101508b;
    }

    public byte[] l() {
        return a.p(this.f101511e);
    }

    /* access modifiers changed from: package-private */
    public boolean m(byte[] bArr) {
        return a.I(this.f101511e, bArr);
    }

    /* access modifiers changed from: package-private */
    public byte[] n() {
        return this.f101510d;
    }

    /* access modifiers changed from: package-private */
    public byte[] r() {
        return a.i().m(this.f101508b.f()).m(this.f101509c.h()).d(this.f101510d).d(this.f101511e).b();
    }
}
