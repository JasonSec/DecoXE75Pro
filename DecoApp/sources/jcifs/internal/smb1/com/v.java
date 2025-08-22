package jcifs.internal.smb1.com;

import jcifs.internal.SMBProtocolDecodingException;
import jcifs.internal.smb1.c;
import tl.g;
import wl.a;

public class v extends c {

    /* renamed from: t1  reason: collision with root package name */
    private int f91169t1;

    /* renamed from: u1  reason: collision with root package name */
    private int f91170u1;

    /* renamed from: v1  reason: collision with root package name */
    private long f91171v1;

    public v(g gVar, int i10) {
        super(gVar, (byte) 18);
        this.f91169t1 = i10;
    }

    /* access modifiers changed from: protected */
    public int K0(byte[] bArr, int i10) throws SMBProtocolDecodingException {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int M0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int a1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int c1(byte[] bArr, int i10) {
        a.f((long) this.f91169t1, bArr, i10);
        int i11 = i10 + 2;
        a.f((long) this.f91170u1, bArr, i11);
        int i12 = i11 + 2;
        a.g(this.f91171v1, bArr, i12);
        return (i12 + 4) - i10;
    }

    public void f1(int i10) {
        this.f91169t1 = i10;
    }

    public final void g1(int i10) {
        this.f91170u1 = i10;
    }

    public final void h1(long j10) {
        this.f91171v1 = j10;
    }
}
