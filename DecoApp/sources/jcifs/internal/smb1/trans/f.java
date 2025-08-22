package jcifs.internal.smb1.trans;

import tl.g;
import wl.a;

public class f extends b {
    public static final int T1 = 1;
    public static final int U1 = 2;
    public static final int V1 = 3;
    public static final int W1 = 4;
    private int S1;

    public f(g gVar) {
        super(gVar);
    }

    /* access modifiers changed from: protected */
    public int l1(byte[] bArr, int i10, int i11) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int m1(byte[] bArr, int i10, int i11) {
        this.S1 = a.a(bArr, i10);
        int i12 = i10 + 2;
        a.a(bArr, i12);
        t1(a.a(bArr, i12 + 2));
        return 6;
    }

    /* access modifiers changed from: protected */
    public int n1(byte[] bArr, int i10, int i11) {
        return 0;
    }

    public String toString() {
        return new String("TransPeekNamedPipeResponse[" + super.toString() + "]");
    }

    /* access modifiers changed from: protected */
    public int v1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int w1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int x1(byte[] bArr, int i10) {
        return 0;
    }

    public final int y1() {
        return this.S1;
    }
}
