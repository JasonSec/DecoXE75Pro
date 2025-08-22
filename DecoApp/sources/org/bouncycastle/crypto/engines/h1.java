package org.bouncycastle.crypto.engines;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.f;
import org.bouncycastle.crypto.k;
import org.bouncycastle.crypto.params.n1;

public abstract class h1 implements f {

    /* renamed from: g  reason: collision with root package name */
    protected static final int f49836g = 16;

    /* renamed from: h  reason: collision with root package name */
    static final int f49837h = 32;

    /* renamed from: i  reason: collision with root package name */
    static final int f49838i = -1640531527;

    /* renamed from: a  reason: collision with root package name */
    protected boolean f49839a;

    /* renamed from: b  reason: collision with root package name */
    protected int[] f49840b;

    /* renamed from: c  reason: collision with root package name */
    protected int f49841c;

    /* renamed from: d  reason: collision with root package name */
    protected int f49842d;

    /* renamed from: e  reason: collision with root package name */
    protected int f49843e;

    /* renamed from: f  reason: collision with root package name */
    protected int f49844f;

    h1() {
    }

    protected static int q(int i10, int i11) {
        return (i10 >>> (-i11)) | (i10 << i11);
    }

    protected static int r(int i10, int i11) {
        return (i10 << (-i11)) | (i10 >>> i11);
    }

    public void a(boolean z10, k kVar) {
        if (kVar instanceof n1) {
            this.f49839a = z10;
            this.f49840b = p(((n1) kVar).a());
            return;
        }
        throw new IllegalArgumentException("invalid parameter passed to " + b() + " init - " + kVar.getClass().getName());
    }

    public String b() {
        return "Serpent";
    }

    /* access modifiers changed from: protected */
    public final void c() {
        int q10 = q(this.f49841c, 13);
        int q11 = q(this.f49843e, 3);
        this.f49842d = q((this.f49842d ^ q10) ^ q11, 1);
        int q12 = q((this.f49844f ^ q11) ^ (q10 << 3), 7);
        this.f49844f = q12;
        this.f49841c = q((q10 ^ this.f49842d) ^ q12, 5);
        this.f49843e = q((this.f49844f ^ q11) ^ (this.f49842d << 7), 22);
    }

    public final int d(byte[] bArr, int i10, byte[] bArr2, int i11) {
        if (this.f49840b == null) {
            throw new IllegalStateException(b() + " not initialised");
        } else if (i10 + 16 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        } else if (i11 + 16 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        } else if (this.f49839a) {
            f(bArr, i10, bArr2, i11);
            return 16;
        } else {
            e(bArr, i10, bArr2, i11);
            return 16;
        }
    }

    /* access modifiers changed from: protected */
    public abstract void e(byte[] bArr, int i10, byte[] bArr2, int i11);

    /* access modifiers changed from: protected */
    public abstract void f(byte[] bArr, int i10, byte[] bArr2, int i11);

    /* access modifiers changed from: protected */
    public final void g(int i10, int i11, int i12, int i13) {
        int i14 = ~i10;
        int i15 = i11 ^ i10;
        int i16 = (i14 | i15) ^ i13;
        int i17 = i12 ^ i16;
        int i18 = i15 ^ i17;
        this.f49843e = i18;
        int i19 = (i15 & i13) ^ i14;
        int i20 = (i18 & i19) ^ i16;
        this.f49842d = i20;
        int i21 = (i10 & i16) ^ (i20 | i17);
        this.f49844f = i21;
        this.f49841c = i21 ^ (i19 ^ i17);
    }

    public int getBlockSize() {
        return 16;
    }

    /* access modifiers changed from: protected */
    public final void h(int i10, int i11, int i12, int i13) {
        int i14 = i13 ^ i11;
        int i15 = i10 ^ (i11 & i14);
        int i16 = i14 ^ i15;
        int i17 = i12 ^ i16;
        this.f49844f = i17;
        int i18 = i11 ^ (i14 & i15);
        int i19 = i15 ^ (i17 | i18);
        this.f49842d = i19;
        int i20 = ~i19;
        int i21 = i18 ^ i17;
        this.f49841c = i20 ^ i21;
        this.f49843e = (i20 | i21) ^ i16;
    }

    /* access modifiers changed from: protected */
    public final void i(int i10, int i11, int i12, int i13) {
        int i14 = i11 ^ i13;
        int i15 = ~i14;
        int i16 = i10 ^ i12;
        int i17 = i12 ^ i14;
        int i18 = (i11 & i17) ^ i16;
        this.f49841c = i18;
        int i19 = (((i10 | i15) ^ i13) | i16) ^ i14;
        this.f49844f = i19;
        int i20 = ~i17;
        int i21 = i19 | i18;
        this.f49842d = i20 ^ i21;
        this.f49843e = (i21 ^ i16) ^ (i13 & i20);
    }

    /* access modifiers changed from: protected */
    public final void j(int i10, int i11, int i12, int i13) {
        int i14 = i10 | i11;
        int i15 = i11 ^ i12;
        int i16 = i10 ^ (i11 & i15);
        int i17 = i12 ^ i16;
        int i18 = i13 | i16;
        int i19 = i15 ^ i18;
        this.f49841c = i19;
        int i20 = (i18 | i15) ^ i13;
        this.f49843e = i17 ^ i20;
        int i21 = i14 ^ i20;
        int i22 = i16 ^ (i19 & i21);
        this.f49844f = i22;
        this.f49842d = i22 ^ (i21 ^ i19);
    }

    /* access modifiers changed from: protected */
    public final void k(int i10, int i11, int i12, int i13) {
        int i14 = i11 ^ ((i12 | i13) & i10);
        int i15 = i12 ^ (i10 & i14);
        int i16 = i13 ^ i15;
        this.f49842d = i16;
        int i17 = ~i10;
        int i18 = (i15 & i16) ^ i14;
        this.f49844f = i18;
        int i19 = i13 ^ (i16 | i17);
        this.f49841c = i18 ^ i19;
        this.f49843e = (i17 ^ i16) ^ (i14 & i19);
    }

    /* access modifiers changed from: protected */
    public final void l(int i10, int i11, int i12, int i13) {
        int i14 = ~i12;
        int i15 = (i11 & i14) ^ i13;
        int i16 = i10 & i15;
        int i17 = (i11 ^ i14) ^ i16;
        this.f49844f = i17;
        int i18 = i17 | i11;
        this.f49842d = i15 ^ (i10 & i18);
        int i19 = i13 | i10;
        this.f49841c = (i14 ^ i18) ^ i19;
        this.f49843e = ((i10 ^ i12) | i16) ^ (i11 & i19);
    }

    /* access modifiers changed from: protected */
    public final void m(int i10, int i11, int i12, int i13) {
        int i14 = ~i10;
        int i15 = i10 ^ i11;
        int i16 = i12 ^ i15;
        int i17 = (i12 | i14) ^ i13;
        this.f49842d = i16 ^ i17;
        int i18 = i15 ^ (i16 & i17);
        int i19 = i17 ^ (i11 | i18);
        this.f49844f = i19;
        int i20 = i11 | i19;
        this.f49841c = i18 ^ i20;
        this.f49843e = (i13 & i14) ^ (i20 ^ i16);
    }

    /* access modifiers changed from: protected */
    public final void n(int i10, int i11, int i12, int i13) {
        int i14 = (i10 & i11) | i12;
        int i15 = (i10 | i11) & i13;
        int i16 = i14 ^ i15;
        this.f49844f = i16;
        int i17 = i11 ^ i15;
        int i18 = ((i16 ^ (~i13)) | i17) ^ i10;
        this.f49842d = i18;
        int i19 = (i17 ^ i12) ^ (i13 | i18);
        this.f49841c = i19;
        this.f49843e = ((i10 & i16) ^ i19) ^ (i14 ^ i18);
    }

    /* access modifiers changed from: protected */
    public final void o() {
        int r10 = (r(this.f49843e, 22) ^ this.f49844f) ^ (this.f49842d << 7);
        int r11 = r(this.f49841c, 5) ^ this.f49842d;
        int i10 = this.f49844f;
        int i11 = r11 ^ i10;
        int r12 = r(i10, 7);
        int r13 = r(this.f49842d, 1);
        this.f49844f = (r12 ^ r10) ^ (i11 << 3);
        this.f49842d = (r13 ^ i11) ^ r10;
        this.f49843e = r(r10, 3);
        this.f49841c = r(i11, 13);
    }

    /* access modifiers changed from: protected */
    public abstract int[] p(byte[] bArr);

    public void reset() {
    }

    /* access modifiers changed from: protected */
    public final void s(int i10, int i11, int i12, int i13) {
        int i14 = i10 ^ i13;
        int i15 = i12 ^ i14;
        int i16 = i11 ^ i15;
        int i17 = (i13 & i10) ^ i16;
        this.f49844f = i17;
        int i18 = i10 ^ (i11 & i14);
        this.f49843e = (i12 | i18) ^ i16;
        int i19 = (i15 ^ i18) & i17;
        this.f49842d = (~i15) ^ i19;
        this.f49841c = (~i18) ^ i19;
    }

    /* access modifiers changed from: protected */
    public final void t(int i10, int i11, int i12, int i13) {
        int i14 = (~i10) ^ i11;
        int i15 = (i10 | i14) ^ i12;
        int i16 = i13 ^ i15;
        this.f49843e = i16;
        int i17 = i11 ^ (i13 | i14);
        int i18 = i16 ^ i14;
        int i19 = (i15 & i17) ^ i18;
        this.f49844f = i19;
        int i20 = i17 ^ i15;
        this.f49842d = i19 ^ i20;
        this.f49841c = i15 ^ (i20 & i18);
    }

    /* access modifiers changed from: protected */
    public final void u(int i10, int i11, int i12, int i13) {
        int i14 = ~i10;
        int i15 = i11 ^ i13;
        int i16 = (i12 & i14) ^ i15;
        this.f49841c = i16;
        int i17 = i12 ^ i14;
        int i18 = i11 & (i12 ^ i16);
        int i19 = i17 ^ i18;
        this.f49844f = i19;
        int i20 = i10 ^ ((i18 | i13) & (i16 | i17));
        this.f49843e = i20;
        this.f49842d = (i20 ^ (i13 | i14)) ^ (i15 ^ i19);
    }

    /* access modifiers changed from: protected */
    public final void v(int i10, int i11, int i12, int i13) {
        int i14 = i10 ^ i11;
        int i15 = i10 & i12;
        int i16 = i10 | i13;
        int i17 = i12 ^ i13;
        int i18 = i15 | (i14 & i16);
        int i19 = i17 ^ i18;
        this.f49843e = i19;
        int i20 = (i16 ^ i11) ^ i18;
        int i21 = i14 ^ (i17 & i20);
        this.f49841c = i21;
        int i22 = i21 & i19;
        this.f49842d = i20 ^ i22;
        this.f49844f = (i11 | i13) ^ (i17 ^ i22);
    }

    /* access modifiers changed from: protected */
    public final void w(int i10, int i11, int i12, int i13) {
        int i14 = i10 ^ i13;
        int i15 = i12 ^ (i13 & i14);
        int i16 = i11 | i15;
        this.f49844f = i14 ^ i16;
        int i17 = ~i11;
        int i18 = (i14 | i17) ^ i15;
        this.f49841c = i18;
        int i19 = i17 ^ i14;
        int i20 = (i16 & i19) ^ (i18 & i10);
        this.f49843e = i20;
        this.f49842d = (i10 ^ i15) ^ (i19 & i20);
    }

    /* access modifiers changed from: protected */
    public final void x(int i10, int i11, int i12, int i13) {
        int i14 = ~i10;
        int i15 = i10 ^ i11;
        int i16 = i10 ^ i13;
        int i17 = (i12 ^ i14) ^ (i15 | i16);
        this.f49841c = i17;
        int i18 = i13 & i17;
        int i19 = (i15 ^ i17) ^ i18;
        this.f49842d = i19;
        int i20 = i16 ^ (i17 | i14);
        this.f49843e = (i15 | i18) ^ i20;
        this.f49844f = (i20 & i19) ^ (i11 ^ i18);
    }

    /* access modifiers changed from: protected */
    public final void y(int i10, int i11, int i12, int i13) {
        int i14 = ~i10;
        int i15 = i10 ^ i13;
        int i16 = i11 ^ i15;
        int i17 = i12 ^ (i14 | i15);
        int i18 = i11 ^ i17;
        this.f49842d = i18;
        int i19 = (i15 | i18) ^ i13;
        int i20 = (i17 & i19) ^ i16;
        this.f49843e = i20;
        int i21 = i19 ^ i17;
        this.f49841c = i20 ^ i21;
        this.f49844f = (i21 & i16) ^ (~i17);
    }

    /* access modifiers changed from: protected */
    public final void z(int i10, int i11, int i12, int i13) {
        int i14 = i11 ^ i12;
        int i15 = (i12 & i14) ^ i13;
        int i16 = i10 ^ i15;
        int i17 = i11 ^ ((i13 | i14) & i16);
        this.f49842d = i17;
        int i18 = (i10 & i16) ^ i14;
        this.f49844f = i18;
        int i19 = (i17 | i15) ^ i16;
        int i20 = i15 ^ (i18 & i19);
        this.f49843e = i20;
        this.f49841c = (i18 & i20) ^ (~i19);
    }
}
