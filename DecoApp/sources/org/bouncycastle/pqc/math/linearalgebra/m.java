package org.bouncycastle.pqc.math.linearalgebra;

import android.support.v4.media.session.PlaybackStateCompat;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.tplink.libtpnetwork.cloud.basic.bean.TerminalMeta;
import java.math.BigInteger;
import java.security.SecureRandom;
import kotlin.time.f;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import org.bouncycastle.util.a;
import org.xbill.DNS.TTL;

public class m extends k {

    /* renamed from: f  reason: collision with root package name */
    private static final long[] f102232f = {1, 2, 4, 8, 16, 32, 64, 128, 256, 512, 1024, PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH, PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM, 8192, 16384, PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID, PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH, PlaybackStateCompat.ACTION_PREPARE_FROM_URI, PlaybackStateCompat.ACTION_SET_REPEAT_MODE, PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED, PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED, 2097152, 4194304, 8388608, 16777216, 33554432, 67108864, 134217728, 268435456, 536870912, 1073741824, 2147483648L, 4294967296L, 8589934592L, 17179869184L, 34359738368L, 68719476736L, 137438953472L, 274877906944L, 549755813888L, 1099511627776L, 2199023255552L, 4398046511104L, 8796093022208L, 17592186044416L, 35184372088832L, 70368744177664L, 140737488355328L, 281474976710656L, 562949953421312L, 1125899906842624L, 2251799813685248L, 4503599627370496L, 9007199254740992L, 18014398509481984L, 36028797018963968L, 72057594037927936L, 144115188075855872L, 288230376151711744L, 576460752303423488L, LockFreeTaskQueueCore.FROZEN_MASK, LockFreeTaskQueueCore.CLOSED_MASK, 4611686018427387904L, Long.MIN_VALUE};

    /* renamed from: g  reason: collision with root package name */
    private static final long[] f102233g = {1, 3, 7, 15, 31, 63, 127, 255, 511, 1023, 2047, 4095, 8191, 16383, 32767, 65535, 131071, 262143, 524287, 1048575, 2097151, 4194303, 8388607, 16777215, 33554431, 67108863, 134217727, 268435455, 536870911, LockFreeTaskQueueCore.HEAD_MASK, TTL.MAX_VALUE, 4294967295L, 8589934591L, 17179869183L, 34359738367L, 68719476735L, 137438953471L, 274877906943L, 549755813887L, 1099511627775L, 2199023255551L, 4398046511103L, 8796093022207L, 17592186044415L, 35184372088831L, 70368744177663L, 140737488355327L, 281474976710655L, 562949953421311L, 1125899906842623L, 2251799813685247L, 4503599627370495L, 9007199254740991L, 18014398509481983L, 36028797018963967L, 72057594037927935L, 144115188075855871L, 288230376151711743L, 576460752303423487L, 1152921504606846975L, 2305843009213693951L, f.f92939c, Long.MAX_VALUE, -1};

    /* renamed from: h  reason: collision with root package name */
    private static final int[] f102234h = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5};

    /* renamed from: i  reason: collision with root package name */
    private static final int f102235i = 64;

    /* renamed from: c  reason: collision with root package name */
    private int f102236c;

    /* renamed from: d  reason: collision with root package name */
    private int f102237d;

    /* renamed from: e  reason: collision with root package name */
    private long[] f102238e;

    public m(m mVar) {
        l lVar = mVar.f102225a;
        this.f102225a = lVar;
        this.f102226b = lVar.d();
        this.f102236c = ((n) this.f102225a).l();
        this.f102237d = ((n) this.f102225a).k();
        this.f102238e = new long[this.f102236c];
        E(mVar.F());
    }

    public m(n nVar, BigInteger bigInteger) {
        this.f102225a = nVar;
        this.f102226b = nVar.d();
        this.f102236c = nVar.l();
        this.f102237d = nVar.k();
        this.f102238e = new long[this.f102236c];
        C(bigInteger);
    }

    public m(n nVar, SecureRandom secureRandom) {
        this.f102225a = nVar;
        this.f102226b = nVar.d();
        this.f102236c = nVar.l();
        this.f102237d = nVar.k();
        int i10 = this.f102236c;
        long[] jArr = new long[i10];
        this.f102238e = jArr;
        if (i10 > 1) {
            for (int i11 = 0; i11 < this.f102236c - 1; i11++) {
                this.f102238e[i11] = secureRandom.nextLong();
            }
            this.f102238e[this.f102236c - 1] = secureRandom.nextLong() >>> (64 - this.f102237d);
            return;
        }
        jArr[0] = secureRandom.nextLong();
        long[] jArr2 = this.f102238e;
        jArr2[0] = jArr2[0] >>> (64 - this.f102237d);
    }

    public m(n nVar, byte[] bArr) {
        this.f102225a = nVar;
        this.f102226b = nVar.d();
        this.f102236c = nVar.l();
        this.f102237d = nVar.k();
        this.f102238e = new long[this.f102236c];
        D(bArr);
    }

    private m(n nVar, long[] jArr) {
        this.f102225a = nVar;
        this.f102226b = nVar.d();
        this.f102236c = nVar.l();
        this.f102237d = nVar.k();
        this.f102238e = jArr;
    }

    public static m A(n nVar) {
        int l10 = nVar.l();
        long[] jArr = new long[l10];
        int i10 = 0;
        while (true) {
            int i11 = l10 - 1;
            if (i10 < i11) {
                jArr[i10] = -1;
                i10++;
            } else {
                jArr[i11] = f102233g[nVar.k() - 1];
                return new m(nVar, jArr);
            }
        }
    }

    public static m B(n nVar) {
        return new m(nVar, new long[nVar.l()]);
    }

    private void C(BigInteger bigInteger) {
        D(bigInteger.toByteArray());
    }

    private void D(byte[] bArr) {
        this.f102238e = new long[this.f102236c];
        for (int i10 = 0; i10 < bArr.length; i10++) {
            long[] jArr = this.f102238e;
            int i11 = i10 >>> 3;
            jArr[i11] = jArr[i11] | ((((long) bArr[(bArr.length - 1) - i10]) & 255) << ((i10 & 7) << 3));
        }
    }

    private void E(long[] jArr) {
        System.arraycopy(jArr, 0, this.f102238e, 0, this.f102236c);
    }

    private long[] F() {
        long[] jArr = this.f102238e;
        long[] jArr2 = new long[jArr.length];
        System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
        return jArr2;
    }

    private long[] G() {
        long[] jArr = new long[this.f102238e.length];
        int i10 = 0;
        while (true) {
            int i11 = this.f102226b;
            if (i10 >= i11) {
                return jArr;
            }
            if (x((i11 - i10) - 1)) {
                int i12 = i10 >>> 6;
                jArr[i12] = jArr[i12] | f102232f[i10 & 63];
            }
            i10++;
        }
    }

    public void H() throws ArithmeticException {
        if (!b()) {
            int i10 = 31;
            boolean z10 = false;
            while (!z10 && i10 >= 0) {
                if ((((long) (this.f102226b - 1)) & f102232f[i10]) != 0) {
                    z10 = true;
                }
                i10--;
            }
            B((n) this.f102225a);
            m mVar = new m(this);
            int i11 = 1;
            for (int i12 = (i10 + 1) - 1; i12 >= 0; i12--) {
                k kVar = (k) mVar.clone();
                for (int i13 = 1; i13 <= i11; i13++) {
                    kVar.w();
                }
                mVar.k(kVar);
                i11 <<= 1;
                if ((((long) (this.f102226b - 1)) & f102232f[i12]) != 0) {
                    mVar.w();
                    mVar.k(this);
                    i11++;
                }
            }
            mVar.w();
            return;
        }
        throw new ArithmeticException();
    }

    /* access modifiers changed from: package-private */
    public void I() {
        this.f102238e = G();
    }

    public r a() throws ArithmeticException {
        m mVar = new m(this);
        mVar.H();
        return mVar;
    }

    public boolean b() {
        boolean z10 = true;
        for (int i10 = 0; i10 < this.f102236c && z10; i10++) {
            z10 = z10 && (this.f102238e[i10] & -1) == 0;
        }
        return z10;
    }

    public Object clone() {
        return new m(this);
    }

    public String d(int i10) {
        StringBuilder sb2;
        String str;
        long[] F = F();
        int i11 = this.f102237d;
        String str2 = "";
        if (i10 == 2) {
            while (true) {
                i11--;
                if (i11 < 0) {
                    break;
                }
                if ((F[F.length - 1] & (1 << i11)) == 0) {
                    str = str2 + "0";
                } else {
                    str = str2 + TerminalMeta.ANDROID;
                }
                str2 = str;
            }
            for (int length = F.length - 2; length >= 0; length--) {
                for (int i12 = 63; i12 >= 0; i12--) {
                    if ((F[length] & f102232f[i12]) == 0) {
                        sb2 = new StringBuilder();
                        sb2.append(str2);
                        sb2.append("0");
                    } else {
                        sb2 = new StringBuilder();
                        sb2.append(str2);
                        sb2.append(TerminalMeta.ANDROID);
                    }
                    str2 = sb2.toString();
                }
            }
        } else if (i10 == 16) {
            char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
            for (int length2 = F.length - 1; length2 >= 0; length2--) {
                str2 = ((((((((((((((((str2 + cArr[((int) (F[length2] >>> 60)) & 15]) + cArr[((int) (F[length2] >>> 56)) & 15]) + cArr[((int) (F[length2] >>> 52)) & 15]) + cArr[((int) (F[length2] >>> 48)) & 15]) + cArr[((int) (F[length2] >>> 44)) & 15]) + cArr[((int) (F[length2] >>> 40)) & 15]) + cArr[((int) (F[length2] >>> 36)) & 15]) + cArr[((int) (F[length2] >>> 32)) & 15]) + cArr[((int) (F[length2] >>> 28)) & 15]) + cArr[((int) (F[length2] >>> 24)) & 15]) + cArr[((int) (F[length2] >>> 20)) & 15]) + cArr[((int) (F[length2] >>> 16)) & 15]) + cArr[((int) (F[length2] >>> 12)) & 15]) + cArr[((int) (F[length2] >>> 8)) & 15]) + cArr[((int) (F[length2] >>> 4)) & 15]) + cArr[((int) F[length2]) & 15]) + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
            }
        }
        return str2;
    }

    public void e(r rVar) throws RuntimeException {
        if (rVar instanceof m) {
            m mVar = (m) rVar;
            if (this.f102225a.equals(mVar.f102225a)) {
                for (int i10 = 0; i10 < this.f102236c; i10++) {
                    long[] jArr = this.f102238e;
                    jArr[i10] = jArr[i10] ^ mVar.f102238e[i10];
                }
                return;
            }
            throw new RuntimeException();
        }
        throw new RuntimeException();
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        for (int i10 = 0; i10 < this.f102236c; i10++) {
            if (this.f102238e[i10] != mVar.f102238e[i10]) {
                return false;
            }
        }
        return true;
    }

    public r f(r rVar) throws RuntimeException {
        m mVar = new m(this);
        mVar.k(rVar);
        return mVar;
    }

    public r h(r rVar) throws RuntimeException {
        m mVar = new m(this);
        mVar.e(rVar);
        return mVar;
    }

    public int hashCode() {
        return a.x0(this.f102238e);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0037, code lost:
        if ((r3 & r2[r5 - 1]) == r2[r5 - 1]) goto L_0x003b;
     */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0022  */
    /* JADX WARNING: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean i() {
        /*
            r8 = this;
            r0 = 1
            r1 = 0
            r3 = r0
            r2 = r1
        L_0x0004:
            int r4 = r8.f102236c
            int r5 = r4 + -1
            if (r2 >= r5) goto L_0x0020
            if (r3 == 0) goto L_0x0020
            if (r3 == 0) goto L_0x001c
            long[] r3 = r8.f102238e
            r4 = r3[r2]
            r6 = -1
            long r3 = r4 & r6
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 != 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r1
        L_0x001d:
            int r2 = r2 + 1
            goto L_0x0004
        L_0x0020:
            if (r3 == 0) goto L_0x003c
            if (r3 == 0) goto L_0x003a
            long[] r2 = r8.f102238e
            int r4 = r4 - r0
            r3 = r2[r4]
            long[] r2 = f102233g
            int r5 = r8.f102237d
            int r6 = r5 + -1
            r6 = r2[r6]
            long r3 = r3 & r6
            int r5 = r5 - r0
            r5 = r2[r5]
            int r2 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r2 != 0) goto L_0x003a
            goto L_0x003b
        L_0x003a:
            r0 = r1
        L_0x003b:
            r3 = r0
        L_0x003c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: org.bouncycastle.pqc.math.linearalgebra.m.i():boolean");
    }

    public BigInteger j() {
        return new BigInteger(1, r());
    }

    public void k(r rVar) throws RuntimeException {
        boolean z10;
        int i10;
        boolean z11;
        boolean z12;
        boolean z13;
        r rVar2 = rVar;
        if (rVar2 instanceof m) {
            m mVar = (m) rVar2;
            if (!this.f102225a.equals(mVar.f102225a)) {
                throw new RuntimeException();
            } else if (equals(rVar)) {
                w();
            } else {
                long[] jArr = this.f102238e;
                long[] jArr2 = mVar.f102238e;
                int i11 = this.f102236c;
                long[] jArr3 = new long[i11];
                int[][] iArr = ((n) this.f102225a).f102243i;
                int i12 = i11 - 1;
                long[] jArr4 = f102232f;
                long j10 = jArr4[63];
                long j11 = jArr4[this.f102237d - 1];
                int i13 = 0;
                int i14 = 0;
                while (i14 < this.f102226b) {
                    int i15 = i13;
                    int i16 = i15;
                    while (i15 < this.f102226b) {
                        int[] iArr2 = f102234h;
                        int i17 = iArr2[i15];
                        int[] iArr3 = iArr[i15];
                        int i18 = iArr3[i13];
                        int i19 = iArr2[i18];
                        int i20 = i18 & 63;
                        long j12 = jArr[i17];
                        long[] jArr5 = f102232f;
                        if ((j12 & jArr5[i15 & 63]) != 0) {
                            if ((jArr2[i19] & jArr5[i20]) != 0) {
                                i16 ^= 1;
                            }
                            int i21 = iArr3[1];
                            if (i21 != -1) {
                                if ((jArr2[iArr2[i21]] & jArr5[i21 & 63]) != 0) {
                                    i16 ^= 1;
                                }
                            }
                        }
                        i15++;
                        i13 = 0;
                    }
                    int i22 = f102234h[i14];
                    int i23 = i14 & 63;
                    if (i16 != 0) {
                        jArr3[i22] = jArr3[i22] ^ f102232f[i23];
                    }
                    if (this.f102236c > 1) {
                        boolean z14 = (jArr[i12] & 1) == 1;
                        int i24 = i12 - 1;
                        int i25 = i24;
                        while (i25 >= 0) {
                            long j13 = jArr[i25];
                            boolean z15 = (j13 & 1) != 0;
                            long j14 = j13 >>> 1;
                            jArr[i25] = j14;
                            if (z14) {
                                jArr[i25] = j14 ^ j10;
                            }
                            i25--;
                            z14 = z15;
                        }
                        long j15 = jArr[i12] >>> 1;
                        jArr[i12] = j15;
                        if (z14) {
                            jArr[i12] = j15 ^ j11;
                        }
                        boolean z16 = (jArr2[i12] & 1) == 1;
                        while (i24 >= 0) {
                            long j16 = jArr2[i24];
                            boolean z17 = (j16 & 1) != 0;
                            long j17 = j16 >>> 1;
                            jArr2[i24] = j17;
                            if (z16) {
                                jArr2[i24] = j17 ^ j10;
                            }
                            i24--;
                            z16 = z17;
                        }
                        long j18 = jArr2[i12] >>> 1;
                        jArr2[i12] = j18;
                        if (z16) {
                            jArr2[i12] = j18 ^ j11;
                        }
                        i10 = 0;
                        z10 = true;
                    } else {
                        i10 = 0;
                        long j19 = jArr[0];
                        if ((j19 & 1) == 1) {
                            z12 = true;
                            z11 = true;
                        } else {
                            z11 = false;
                            z12 = true;
                        }
                        long j20 = j19 >>> (z12 ? 1 : 0);
                        jArr[0] = j20;
                        if (z11) {
                            jArr[0] = j20 ^ j11;
                        }
                        long j21 = jArr2[0];
                        if ((j21 & 1) == 1) {
                            z10 = true;
                            z13 = true;
                        } else {
                            z13 = false;
                            z10 = true;
                        }
                        long j22 = j21 >>> (z10 ? 1 : 0);
                        jArr2[0] = j22;
                        if (z13) {
                            jArr2[0] = j22 ^ j11;
                        }
                    }
                    i14++;
                    i13 = i10;
                    boolean z18 = z10;
                }
                E(jArr3);
            }
        } else {
            throw new RuntimeException("The elements have different representation: not yet implemented");
        }
    }

    /* access modifiers changed from: package-private */
    public void l() {
        int i10 = 0;
        while (true) {
            int i11 = this.f102236c;
            if (i10 < i11 - 1) {
                this.f102238e[i10] = -1;
                i10++;
            } else {
                this.f102238e[i11 - 1] = f102233g[this.f102237d - 1];
                return;
            }
        }
    }

    /* access modifiers changed from: package-private */
    public void m() {
        this.f102238e = new long[this.f102236c];
    }

    public k p() {
        m mVar = new m(this);
        mVar.q();
        return mVar;
    }

    public void q() {
        e(A((n) this.f102225a));
    }

    public byte[] r() {
        int i10 = ((this.f102226b - 1) >> 3) + 1;
        byte[] bArr = new byte[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = (i11 & 7) << 3;
            bArr[(i10 - i11) - 1] = (byte) ((int) ((this.f102238e[i11 >>> 3] & (255 << i12)) >>> i12));
        }
        return bArr;
    }

    public k s() throws RuntimeException {
        int i10;
        if (z() != 1) {
            long j10 = f102232f[63];
            long[] jArr = new long[this.f102236c];
            int i11 = 0;
            long j11 = 0;
            while (true) {
                i10 = this.f102236c;
                if (i11 >= i10 - 1) {
                    break;
                }
                for (int i12 = 1; i12 < 64; i12++) {
                    long[] jArr2 = f102232f;
                    long j12 = jArr2[i12];
                    long j13 = this.f102238e[i11];
                    if (((j12 & j13) == 0 || (j11 & jArr2[i12 - 1]) == 0) && !((j13 & j12) == 0 && (jArr2[i12 - 1] & j11) == 0)) {
                        j11 ^= j12;
                    }
                }
                jArr[i11] = j11;
                int i13 = ((j11 & j10) > 0 ? 1 : ((j11 & j10) == 0 ? 0 : -1));
                j11 = ((i13 == 0 || (1 & this.f102238e[i11 + 1]) != 1) && !(i13 == 0 && (this.f102238e[i11 + 1] & 1) == 0)) ? 1 : 0;
                i11++;
            }
            int i14 = 63 & this.f102226b;
            long j14 = this.f102238e[i10 - 1];
            for (int i15 = 1; i15 < i14; i15++) {
                long[] jArr3 = f102232f;
                long j15 = jArr3[i15];
                if (((j15 & j14) == 0 || (jArr3[i15 - 1] & j11) == 0) && !((j15 & j14) == 0 && (jArr3[i15 - 1] & j11) == 0)) {
                    j11 ^= j15;
                }
            }
            jArr[this.f102236c - 1] = j11;
            return new m((n) this.f102225a, jArr);
        }
        throw new RuntimeException();
    }

    public k t() {
        m mVar = new m(this);
        mVar.w();
        return mVar;
    }

    public String toString() {
        return d(16);
    }

    public k u() {
        m mVar = new m(this);
        mVar.v();
        return mVar;
    }

    public void v() {
        long[] F = F();
        int i10 = this.f102236c - 1;
        int i11 = this.f102237d - 1;
        long j10 = f102232f[63];
        boolean z10 = (F[0] & 1) != 0;
        int i12 = i10;
        while (i12 >= 0) {
            long j11 = F[i12];
            boolean z11 = (j11 & 1) != 0;
            long j12 = j11 >>> 1;
            F[i12] = j12;
            if (z10) {
                if (i12 == i10) {
                    F[i12] = j12 ^ f102232f[i11];
                } else {
                    F[i12] = j12 ^ j10;
                }
            }
            i12--;
            z10 = z11;
        }
        E(F);
    }

    public void w() {
        long[] F = F();
        int i10 = this.f102236c - 1;
        int i11 = this.f102237d - 1;
        long[] jArr = f102232f;
        long j10 = jArr[63];
        boolean z10 = false;
        boolean z11 = (F[i10] & jArr[i11]) != 0;
        int i12 = 0;
        while (i12 < i10) {
            long j11 = F[i12];
            boolean z12 = (j11 & j10) != 0;
            long j12 = j11 << 1;
            F[i12] = j12;
            if (z11) {
                F[i12] = 1 ^ j12;
            }
            i12++;
            z11 = z12;
        }
        long j13 = F[i10];
        long[] jArr2 = f102232f;
        if ((jArr2[i11] & j13) != 0) {
            z10 = true;
        }
        long j14 = j13 << 1;
        F[i10] = j14;
        if (z11) {
            F[i10] = j14 ^ 1;
        }
        if (z10) {
            F[i10] = jArr2[i11 + 1] ^ F[i10];
        }
        E(F);
    }

    /* access modifiers changed from: package-private */
    public boolean x(int i10) {
        return i10 >= 0 && i10 <= this.f102226b && (this.f102238e[i10 >>> 6] & f102232f[i10 & 63]) != 0;
    }

    public boolean y() {
        return (this.f102238e[this.f102236c - 1] & f102232f[this.f102237d - 1]) != 0;
    }

    public int z() {
        int i10 = this.f102236c - 1;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            for (int i13 = 0; i13 < 64; i13++) {
                if ((this.f102238e[i12] & f102232f[i13]) != 0) {
                    i11 ^= 1;
                }
            }
        }
        int i14 = this.f102237d;
        for (int i15 = 0; i15 < i14; i15++) {
            if ((this.f102238e[i10] & f102232f[i15]) != 0) {
                i11 ^= 1;
            }
        }
        return i11;
    }
}
