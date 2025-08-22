package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

class q1 extends InputStream {

    /* renamed from: a  reason: collision with root package name */
    private final j0 f96911a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f96912b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f96913c = true;

    /* renamed from: d  reason: collision with root package name */
    private int f96914d = 0;

    /* renamed from: e  reason: collision with root package name */
    private e f96915e;

    /* renamed from: f  reason: collision with root package name */
    private InputStream f96916f;

    q1(j0 j0Var, boolean z10) {
        this.f96911a = j0Var;
        this.f96912b = z10;
    }

    private e a() throws IOException {
        h j10 = this.f96911a.j();
        if (j10 == null) {
            if (!this.f96912b || this.f96914d == 0) {
                return null;
            }
            throw new IOException("expected octet-aligned bitstring, but found padBits: " + this.f96914d);
        } else if (!(j10 instanceof e)) {
            throw new IOException("unknown object encountered: " + j10.getClass());
        } else if (this.f96914d == 0) {
            return (e) j10;
        } else {
            throw new IOException("only the last nested bitstring can have padding");
        }
    }

    /* access modifiers changed from: package-private */
    public int c() {
        return this.f96914d;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0020  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public int read() throws java.io.IOException {
        /*
            r3 = this;
            java.io.InputStream r0 = r3.f96916f
            r1 = -1
            if (r0 != 0) goto L_0x0017
            boolean r0 = r3.f96913c
            if (r0 != 0) goto L_0x000a
            return r1
        L_0x000a:
            org.bouncycastle.asn1.e r0 = r3.a()
            r3.f96915e = r0
            if (r0 != 0) goto L_0x0013
            return r1
        L_0x0013:
            r2 = 0
            r3.f96913c = r2
            goto L_0x0034
        L_0x0017:
            java.io.InputStream r0 = r3.f96916f
            int r0 = r0.read()
            if (r0 < 0) goto L_0x0020
            return r0
        L_0x0020:
            org.bouncycastle.asn1.e r0 = r3.f96915e
            int r0 = r0.i()
            r3.f96914d = r0
            org.bouncycastle.asn1.e r0 = r3.a()
            r3.f96915e = r0
            if (r0 != 0) goto L_0x0034
            r0 = 0
            r3.f96916f = r0
            return r1
        L_0x0034:
            java.io.InputStream r0 = r0.s()
            r3.f96916f = r0
            goto L_0x0017
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.q1.read():int");
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x002c A[EDGE_INSN: B:20:0x002c->B:15:0x002c ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x002b A[SYNTHETIC] */
    public int read(byte[] r6, int r7, int r8) throws java.io.IOException {
        /*
            r5 = this;
            java.io.InputStream r0 = r5.f96916f
            r1 = 0
            r2 = -1
            if (r0 != 0) goto L_0x001c
            boolean r0 = r5.f96913c
            if (r0 != 0) goto L_0x000b
            return r2
        L_0x000b:
            org.bouncycastle.asn1.e r0 = r5.a()
            r5.f96915e = r0
            if (r0 != 0) goto L_0x0014
            return r2
        L_0x0014:
            r5.f96913c = r1
        L_0x0016:
            java.io.InputStream r0 = r0.s()
            r5.f96916f = r0
        L_0x001c:
            java.io.InputStream r0 = r5.f96916f
            int r3 = r7 + r1
            int r4 = r8 - r1
            int r0 = r0.read(r6, r3, r4)
            if (r0 < 0) goto L_0x002c
            int r1 = r1 + r0
            if (r1 != r8) goto L_0x001c
            return r1
        L_0x002c:
            org.bouncycastle.asn1.e r0 = r5.f96915e
            int r0 = r0.i()
            r5.f96914d = r0
            org.bouncycastle.asn1.e r0 = r5.a()
            r5.f96915e = r0
            if (r0 != 0) goto L_0x0016
            r6 = 0
            r5.f96916f = r6
            r6 = 1
            if (r1 >= r6) goto L_0x0043
            goto L_0x0044
        L_0x0043:
            r2 = r1
        L_0x0044:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.asn1.q1.read(byte[], int, int):int");
    }
}
