package jcifs.internal.smb1.trans;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.g;

public class c extends a {

    /* renamed from: q2  reason: collision with root package name */
    private static final Logger f91218q2 = LoggerFactory.getLogger((Class<?>) c.class);

    /* renamed from: n2  reason: collision with root package name */
    private byte[] f91219n2;

    /* renamed from: o2  reason: collision with root package name */
    private int f91220o2;

    /* renamed from: p2  reason: collision with root package name */
    private int f91221p2;

    public c(g gVar, String str, byte[] bArr, int i10, int i11) {
        super(gVar, jcifs.internal.smb1.c.f91083b1, a.f91202l2);
        this.Q1 = str;
        this.f91219n2 = bArr;
        this.f91220o2 = i10;
        this.f91221p2 = i11;
        this.N1 = -1;
        this.K1 = 0;
        this.L1 = 65535;
        this.M1 = 0;
        this.O1 = 2;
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
        int i11 = this.f91221p2;
        if (length < i11) {
            f91218q2.debug("TransCallNamedPipe data too long for buffer");
            return 0;
        }
        System.arraycopy(this.f91219n2, this.f91220o2, bArr, i10, i11);
        return this.f91221p2;
    }

    /* access modifiers changed from: protected */
    public int s1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int t1(byte[] bArr, int i10) {
        int i11 = i10 + 1;
        bArr[i10] = g1();
        int i12 = i11 + 1;
        bArr[i11] = 0;
        bArr[i12] = 0;
        bArr[i12 + 1] = 0;
        return 4;
    }

    public String toString() {
        return new String("TransCallNamedPipe[" + super.toString() + ",pipeName=" + this.Q1 + "]");
    }
}
