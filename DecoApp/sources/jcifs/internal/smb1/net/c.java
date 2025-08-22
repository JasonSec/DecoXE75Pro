package jcifs.internal.smb1.net;

import java.io.UnsupportedEncodingException;
import jcifs.internal.smb1.trans.a;
import tl.g;

public class c extends a {

    /* renamed from: n2  reason: collision with root package name */
    private static final String f91187n2 = "WrLeh\u0000B13BWz\u0000";

    public c(g gVar) {
        super(gVar, jcifs.internal.smb1.c.f91083b1, (byte) 0);
        this.Q1 = new String("\\PIPE\\LANMAN");
        this.K1 = 8;
        this.M1 = 0;
        this.O1 = 0;
        this.N1 = 5000;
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
        return 0;
    }

    /* access modifiers changed from: protected */
    public int s1(byte[] bArr, int i10) {
        try {
            byte[] bytes = f91187n2.getBytes("ASCII");
            wl.a.f(0, bArr, i10);
            int i11 = i10 + 2;
            System.arraycopy(bytes, 0, bArr, i11, bytes.length);
            int length = i11 + bytes.length;
            wl.a.f(1, bArr, length);
            int i12 = length + 2;
            wl.a.f((long) this.L1, bArr, i12);
            return (i12 + 2) - i10;
        } catch (UnsupportedEncodingException unused) {
            return 0;
        }
    }

    /* access modifiers changed from: protected */
    public int t1(byte[] bArr, int i10) {
        return 0;
    }

    public String toString() {
        return new String("NetShareEnum[" + super.toString() + "]");
    }
}
