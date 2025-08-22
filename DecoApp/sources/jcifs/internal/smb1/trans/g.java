package jcifs.internal.smb1.trans;

import jcifs.internal.smb1.c;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import wl.a;

public class g extends a {

    /* renamed from: r2  reason: collision with root package name */
    private static final Logger f91223r2 = LoggerFactory.getLogger((Class<?>) g.class);

    /* renamed from: n2  reason: collision with root package name */
    private byte[] f91224n2;

    /* renamed from: o2  reason: collision with root package name */
    private int f91225o2;

    /* renamed from: p2  reason: collision with root package name */
    private int f91226p2;

    /* renamed from: q2  reason: collision with root package name */
    private int f91227q2;

    public g(tl.g gVar, int i10, byte[] bArr, int i11, int i12) {
        super(gVar, c.f91083b1, (byte) 38);
        this.f91225o2 = i10;
        this.f91224n2 = bArr;
        this.f91226p2 = i11;
        this.f91227q2 = i12;
        this.K1 = 0;
        this.L1 = 65535;
        this.M1 = 0;
        this.O1 = 2;
        this.Q1 = "\\PIPE\\";
    }

    /* access modifiers changed from: protected */
    public int i1(byte[] bArr, int i10, int i11) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int j1(byte[] bArr, int i10, int i11) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int k1(byte[] bArr, int i10, int i11) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int r1(byte[] bArr, int i10) {
        int length = bArr.length - i10;
        int i11 = this.f91227q2;
        if (length < i11) {
            f91223r2.debug("TransTransactNamedPipe data too long for buffer");
            return 0;
        }
        System.arraycopy(this.f91224n2, this.f91226p2, bArr, i10, i11);
        return this.f91227q2;
    }

    /* access modifiers changed from: protected */
    public int s1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int t1(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        bArr[i10] = g1();
        bArr[i11] = 0;
        a.f((long) this.f91225o2, bArr, i11 + 1);
        return 4;
    }

    public String toString() {
        return new String("TransTransactNamedPipe[" + super.toString() + ",pipeFid=" + this.f91225o2 + "]");
    }
}
