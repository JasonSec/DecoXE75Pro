package org.bouncycastle.crypto.engines;

import java.math.BigInteger;
import java.security.SecureRandom;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.digests.k0;
import org.bouncycastle.crypto.params.g0;
import org.bouncycastle.crypto.params.j0;
import org.bouncycastle.crypto.params.l0;
import org.bouncycastle.crypto.params.m0;
import org.bouncycastle.crypto.params.w1;
import org.bouncycastle.crypto.s;
import org.bouncycastle.math.ec.f;
import org.bouncycastle.math.ec.h;
import org.bouncycastle.math.ec.i;
import org.bouncycastle.math.ec.k;
import org.bouncycastle.util.b;
import org.bouncycastle.util.m;
import org.bouncycastle.util.o;

public class SM2Engine {

    /* renamed from: a  reason: collision with root package name */
    private final s f49668a;

    /* renamed from: b  reason: collision with root package name */
    private final Mode f49669b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f49670c;

    /* renamed from: d  reason: collision with root package name */
    private j0 f49671d;

    /* renamed from: e  reason: collision with root package name */
    private g0 f49672e;

    /* renamed from: f  reason: collision with root package name */
    private int f49673f;

    /* renamed from: g  reason: collision with root package name */
    private SecureRandom f49674g;

    public enum Mode {
        C1C2C3,
        C1C3C2
    }

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f49675a;

        static {
            int[] iArr = new int[Mode.values().length];
            f49675a = iArr;
            try {
                iArr[Mode.C1C3C2.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public SM2Engine() {
        this((s) new k0());
    }

    public SM2Engine(Mode mode) {
        this(new k0(), mode);
    }

    public SM2Engine(s sVar) {
        this(sVar, Mode.C1C2C3);
    }

    public SM2Engine(s sVar, Mode mode) {
        if (mode != null) {
            this.f49668a = sVar;
            this.f49669b = mode;
            return;
        }
        throw new IllegalArgumentException("mode cannot be NULL");
    }

    private void a(s sVar, f fVar) {
        byte[] b10 = b.b(this.f49673f, fVar.v());
        sVar.update(b10, 0, b10.length);
    }

    private byte[] c(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        byte b10;
        int i12 = (this.f49673f * 2) + 1;
        byte[] bArr2 = new byte[i12];
        System.arraycopy(bArr, i10, bArr2, 0, i12);
        i k10 = this.f49672e.a().k(bArr2);
        if (!k10.z(this.f49672e.c()).v()) {
            i B = k10.z(((l0) this.f49671d).g()).B();
            int e10 = this.f49668a.e();
            int i13 = (i11 - i12) - e10;
            byte[] bArr3 = new byte[i13];
            Mode mode = this.f49669b;
            Mode mode2 = Mode.C1C3C2;
            if (mode == mode2) {
                System.arraycopy(bArr, i10 + i12 + e10, bArr3, 0, i13);
            } else {
                System.arraycopy(bArr, i10 + i12, bArr3, 0, i13);
            }
            g(this.f49668a, B, bArr3);
            int e11 = this.f49668a.e();
            byte[] bArr4 = new byte[e11];
            a(this.f49668a, B.f());
            this.f49668a.update(bArr3, 0, i13);
            a(this.f49668a, B.g());
            this.f49668a.doFinal(bArr4, 0);
            if (this.f49669b == mode2) {
                b10 = 0;
                for (int i14 = 0; i14 != e11; i14++) {
                    b10 |= bArr4[i14] ^ bArr[(i10 + i12) + i14];
                }
            } else {
                byte b11 = 0;
                for (int i15 = 0; i15 != e11; i15++) {
                    b11 = b10 | (bArr4[i15] ^ bArr[((i10 + i12) + i13) + i15]);
                }
            }
            org.bouncycastle.util.a.d0(bArr2, (byte) 0);
            org.bouncycastle.util.a.d0(bArr4, (byte) 0);
            if (b10 == 0) {
                return bArr3;
            }
            org.bouncycastle.util.a.d0(bArr3, (byte) 0);
            throw new InvalidCipherTextException("invalid cipher text");
        }
        throw new InvalidCipherTextException("[h]C1 at infinity");
    }

    private byte[] d(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        byte[] l10;
        i B;
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        h b10 = b();
        do {
            BigInteger h10 = h();
            l10 = b10.a(this.f49672e.b(), h10).B().l(false);
            B = ((m0) this.f49671d).g().z(h10).B();
            g(this.f49668a, B, bArr2);
        } while (i(bArr2, bArr, i10));
        byte[] bArr3 = new byte[this.f49668a.e()];
        a(this.f49668a, B.f());
        this.f49668a.update(bArr, i10, i11);
        a(this.f49668a, B.g());
        this.f49668a.doFinal(bArr3, 0);
        return a.f49675a[this.f49669b.ordinal()] != 1 ? org.bouncycastle.util.a.C(l10, bArr2, bArr3) : org.bouncycastle.util.a.C(l10, bArr3, bArr2);
    }

    private void g(s sVar, i iVar, byte[] bArr) {
        m mVar;
        m mVar2;
        int e10 = sVar.e();
        byte[] bArr2 = new byte[Math.max(4, e10)];
        if (sVar instanceof m) {
            a(sVar, iVar.f());
            a(sVar, iVar.g());
            mVar2 = (m) sVar;
            mVar = mVar2.copy();
        } else {
            mVar2 = null;
            mVar = null;
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 < bArr.length) {
            if (mVar2 != null) {
                mVar2.i(mVar);
            } else {
                a(sVar, iVar.f());
                a(sVar, iVar.g());
            }
            i11++;
            o.h(i11, bArr2, 0);
            sVar.update(bArr2, 0, 4);
            sVar.doFinal(bArr2, 0);
            int min = Math.min(e10, bArr.length - i10);
            k(bArr, bArr2, i10, min);
            i10 += min;
        }
    }

    private BigInteger h() {
        int bitLength = this.f49672e.e().bitLength();
        while (true) {
            BigInteger f10 = b.f(bitLength, this.f49674g);
            if (!f10.equals(b.f102378a) && f10.compareTo(this.f49672e.e()) < 0) {
                return f10;
            }
        }
    }

    private boolean i(byte[] bArr, byte[] bArr2, int i10) {
        for (int i11 = 0; i11 != bArr.length; i11++) {
            if (bArr[i11] != bArr2[i10 + i11]) {
                return false;
            }
        }
        return true;
    }

    private void k(byte[] bArr, byte[] bArr2, int i10, int i11) {
        for (int i12 = 0; i12 != i11; i12++) {
            int i13 = i10 + i12;
            bArr[i13] = (byte) (bArr[i13] ^ bArr2[i12]);
        }
    }

    /* access modifiers changed from: protected */
    public h b() {
        return new k();
    }

    public int e(int i10) {
        return (this.f49673f * 2) + 1 + i10 + this.f49668a.e();
    }

    public void f(boolean z10, org.bouncycastle.crypto.k kVar) {
        this.f49670c = z10;
        if (z10) {
            w1 w1Var = (w1) kVar;
            j0 j0Var = (j0) w1Var.a();
            this.f49671d = j0Var;
            this.f49672e = j0Var.f();
            if (!((m0) this.f49671d).g().z(this.f49672e.c()).v()) {
                this.f49674g = w1Var.b();
            } else {
                throw new IllegalArgumentException("invalid key: [h]Q at infinity");
            }
        } else {
            j0 j0Var2 = (j0) kVar;
            this.f49671d = j0Var2;
            this.f49672e = j0Var2.f();
        }
        this.f49673f = (this.f49672e.a().v() + 7) / 8;
    }

    public byte[] j(byte[] bArr, int i10, int i11) throws InvalidCipherTextException {
        return this.f49670c ? d(bArr, i10, i11) : c(bArr, i10, i11);
    }
}
