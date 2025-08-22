package org.bouncycastle.crypto.macs;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.a0;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;
import org.bouncycastle.crypto.params.v1;
import org.bouncycastle.util.o;

public class q implements a0 {

    /* renamed from: w  reason: collision with root package name */
    private static final int f50594w = 16;

    /* renamed from: a  reason: collision with root package name */
    private final f f50595a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f50596b;

    /* renamed from: c  reason: collision with root package name */
    private int f50597c;

    /* renamed from: d  reason: collision with root package name */
    private int f50598d;

    /* renamed from: e  reason: collision with root package name */
    private int f50599e;

    /* renamed from: f  reason: collision with root package name */
    private int f50600f;

    /* renamed from: g  reason: collision with root package name */
    private int f50601g;

    /* renamed from: h  reason: collision with root package name */
    private int f50602h;

    /* renamed from: i  reason: collision with root package name */
    private int f50603i;

    /* renamed from: j  reason: collision with root package name */
    private int f50604j;

    /* renamed from: k  reason: collision with root package name */
    private int f50605k;

    /* renamed from: l  reason: collision with root package name */
    private int f50606l;

    /* renamed from: m  reason: collision with root package name */
    private int f50607m;

    /* renamed from: n  reason: collision with root package name */
    private int f50608n;

    /* renamed from: o  reason: collision with root package name */
    private int f50609o;

    /* renamed from: p  reason: collision with root package name */
    private final byte[] f50610p;

    /* renamed from: q  reason: collision with root package name */
    private int f50611q;

    /* renamed from: r  reason: collision with root package name */
    private int f50612r;

    /* renamed from: s  reason: collision with root package name */
    private int f50613s;

    /* renamed from: t  reason: collision with root package name */
    private int f50614t;

    /* renamed from: u  reason: collision with root package name */
    private int f50615u;

    /* renamed from: v  reason: collision with root package name */
    private int f50616v;

    public q() {
        this.f50596b = new byte[1];
        this.f50610p = new byte[16];
        this.f50611q = 0;
        this.f50595a = null;
    }

    public q(f fVar) {
        this.f50596b = new byte[1];
        this.f50610p = new byte[16];
        this.f50611q = 0;
        if (fVar.getBlockSize() == 16) {
            this.f50595a = fVar;
            return;
        }
        throw new IllegalArgumentException("Poly1305 requires a 128 bit block cipher.");
    }

    private static final long d(int i10, int i11) {
        return (((long) i10) & 4294967295L) * ((long) i11);
    }

    private void e() {
        int i10 = this.f50611q;
        if (i10 < 16) {
            this.f50610p[i10] = 1;
            for (int i11 = i10 + 1; i11 < 16; i11++) {
                this.f50610p[i11] = 0;
            }
        }
        long r10 = ((long) o.r(this.f50610p, 0)) & 4294967295L;
        long r11 = ((long) o.r(this.f50610p, 4)) & 4294967295L;
        long r12 = ((long) o.r(this.f50610p, 8)) & 4294967295L;
        long r13 = 4294967295L & ((long) o.r(this.f50610p, 12));
        int i12 = (int) (((long) this.f50612r) + (r10 & 67108863));
        this.f50612r = i12;
        this.f50613s = (int) (((long) this.f50613s) + ((((r11 << 32) | r10) >>> 26) & 67108863));
        this.f50614t = (int) (((long) this.f50614t) + (((r11 | (r12 << 32)) >>> 20) & 67108863));
        this.f50615u = (int) (((long) this.f50615u) + ((((r13 << 32) | r12) >>> 14) & 67108863));
        int i13 = (int) (((long) this.f50616v) + (r13 >>> 8));
        this.f50616v = i13;
        if (this.f50611q == 16) {
            this.f50616v = i13 + 16777216;
        }
        long d10 = d(i12, this.f50597c) + d(this.f50613s, this.f50605k) + d(this.f50614t, this.f50604j) + d(this.f50615u, this.f50603i) + d(this.f50616v, this.f50602h);
        long d11 = d(this.f50612r, this.f50598d) + d(this.f50613s, this.f50597c) + d(this.f50614t, this.f50605k) + d(this.f50615u, this.f50604j) + d(this.f50616v, this.f50603i);
        long d12 = d(this.f50612r, this.f50599e) + d(this.f50613s, this.f50598d) + d(this.f50614t, this.f50597c) + d(this.f50615u, this.f50605k) + d(this.f50616v, this.f50604j);
        long d13 = d(this.f50612r, this.f50600f) + d(this.f50613s, this.f50599e) + d(this.f50614t, this.f50598d) + d(this.f50615u, this.f50597c) + d(this.f50616v, this.f50605k);
        long d14 = d(this.f50612r, this.f50601g) + d(this.f50613s, this.f50600f) + d(this.f50614t, this.f50599e) + d(this.f50615u, this.f50598d) + d(this.f50616v, this.f50597c);
        long j10 = d11 + (d10 >>> 26);
        long j11 = d12 + (j10 >>> 26);
        this.f50614t = ((int) j11) & 67108863;
        long j12 = d13 + (j11 >>> 26);
        this.f50615u = ((int) j12) & 67108863;
        long j13 = d14 + (j12 >>> 26);
        this.f50616v = ((int) j13) & 67108863;
        int i14 = (((int) d10) & 67108863) + (((int) (j13 >>> 26)) * 5);
        this.f50613s = (((int) j10) & 67108863) + (i14 >>> 26);
        this.f50612r = i14 & 67108863;
    }

    private void f(byte[] bArr, byte[] bArr2) {
        if (bArr.length == 32) {
            int i10 = 16;
            if (this.f50595a == null || (bArr2 != null && bArr2.length == 16)) {
                int r10 = o.r(bArr, 0);
                int r11 = o.r(bArr, 4);
                int r12 = o.r(bArr, 8);
                int r13 = o.r(bArr, 12);
                this.f50597c = 67108863 & r10;
                int i11 = ((r10 >>> 26) | (r11 << 6)) & 67108611;
                this.f50598d = i11;
                int i12 = ((r11 >>> 20) | (r12 << 12)) & 67092735;
                this.f50599e = i12;
                int i13 = ((r12 >>> 14) | (r13 << 18)) & 66076671;
                this.f50600f = i13;
                int i14 = (r13 >>> 8) & 1048575;
                this.f50601g = i14;
                this.f50602h = i11 * 5;
                this.f50603i = i12 * 5;
                this.f50604j = i13 * 5;
                this.f50605k = i14 * 5;
                f fVar = this.f50595a;
                if (fVar != null) {
                    byte[] bArr3 = new byte[16];
                    fVar.a(true, new n1(bArr, 16, 16));
                    this.f50595a.d(bArr2, 0, bArr3, 0);
                    i10 = 0;
                    bArr = bArr3;
                }
                this.f50606l = o.r(bArr, i10 + 0);
                this.f50607m = o.r(bArr, i10 + 4);
                this.f50608n = o.r(bArr, i10 + 8);
                this.f50609o = o.r(bArr, i10 + 12);
                return;
            }
            throw new IllegalArgumentException("Poly1305 requires a 128 bit IV.");
        }
        throw new IllegalArgumentException("Poly1305 key must be 256 bits.");
    }

    public void a(k kVar) throws IllegalArgumentException {
        byte[] bArr;
        if (this.f50595a == null) {
            bArr = null;
        } else if (kVar instanceof v1) {
            v1 v1Var = (v1) kVar;
            bArr = v1Var.a();
            kVar = v1Var.b();
        } else {
            throw new IllegalArgumentException("Poly1305 requires an IV when used with a block cipher.");
        }
        if (kVar instanceof n1) {
            f(((n1) kVar).a(), bArr);
            reset();
            return;
        }
        throw new IllegalArgumentException("Poly1305 requires a key.");
    }

    public String b() {
        if (this.f50595a == null) {
            return "Poly1305";
        }
        return "Poly1305-" + this.f50595a.b();
    }

    public int c() {
        return 16;
    }

    public int doFinal(byte[] bArr, int i10) throws DataLengthException, IllegalStateException {
        if (i10 + 16 <= bArr.length) {
            if (this.f50611q > 0) {
                e();
            }
            int i11 = this.f50613s;
            int i12 = this.f50612r;
            int i13 = i11 + (i12 >>> 26);
            int i14 = this.f50614t + (i13 >>> 26);
            int i15 = this.f50615u + (i14 >>> 26);
            int i16 = i14 & 67108863;
            int i17 = this.f50616v + (i15 >>> 26);
            int i18 = i15 & 67108863;
            int i19 = (i12 & 67108863) + ((i17 >>> 26) * 5);
            int i20 = i17 & 67108863;
            int i21 = (i13 & 67108863) + (i19 >>> 26);
            int i22 = i19 & 67108863;
            int i23 = i22 + 5;
            int i24 = (i23 >>> 26) + i21;
            int i25 = (i24 >>> 26) + i16;
            int i26 = (i25 >>> 26) + i18;
            int i27 = 67108863 & i26;
            int i28 = ((i26 >>> 26) + i20) - 67108864;
            int i29 = (i28 >>> 31) - 1;
            int i30 = ~i29;
            int i31 = (i22 & i30) | (i23 & 67108863 & i29);
            this.f50612r = i31;
            int i32 = (i21 & i30) | (i24 & 67108863 & i29);
            this.f50613s = i32;
            int i33 = (i16 & i30) | (i25 & 67108863 & i29);
            this.f50614t = i33;
            int i34 = (i27 & i29) | (i18 & i30);
            this.f50615u = i34;
            int i35 = (i20 & i30) | (i28 & i29);
            this.f50616v = i35;
            long j10 = (((long) (i31 | (i32 << 26))) & 4294967295L) + (((long) this.f50606l) & 4294967295L);
            long j11 = (((long) ((i32 >>> 6) | (i33 << 20))) & 4294967295L) + (((long) this.f50607m) & 4294967295L);
            long j12 = (((long) ((i33 >>> 12) | (i34 << 14))) & 4294967295L) + (((long) this.f50608n) & 4294967295L);
            o.m((int) j10, bArr, i10);
            long j13 = j11 + (j10 >>> 32);
            o.m((int) j13, bArr, i10 + 4);
            long j14 = j12 + (j13 >>> 32);
            o.m((int) j14, bArr, i10 + 8);
            o.m((int) ((((long) ((i34 >>> 18) | (i35 << 8))) & 4294967295L) + (4294967295L & ((long) this.f50609o)) + (j14 >>> 32)), bArr, i10 + 12);
            reset();
            return 16;
        }
        throw new OutputLengthException("Output buffer is too short.");
    }

    public void reset() {
        this.f50611q = 0;
        this.f50616v = 0;
        this.f50615u = 0;
        this.f50614t = 0;
        this.f50613s = 0;
        this.f50612r = 0;
    }

    public void update(byte b10) throws IllegalStateException {
        byte[] bArr = this.f50596b;
        bArr[0] = b10;
        update(bArr, 0, 1);
    }

    public void update(byte[] bArr, int i10, int i11) throws DataLengthException, IllegalStateException {
        int i12 = 0;
        while (i11 > i12) {
            if (this.f50611q == 16) {
                e();
                this.f50611q = 0;
            }
            int min = Math.min(i11 - i12, 16 - this.f50611q);
            System.arraycopy(bArr, i12 + i10, this.f50610p, this.f50611q, min);
            i12 += min;
            this.f50611q += min;
        }
    }
}
