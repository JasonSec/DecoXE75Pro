package jcifs.internal.smb1.com;

import java.util.Date;
import jcifs.internal.smb1.c;
import jcifs.util.e;
import tl.g;
import ul.i;
import wl.a;

public class r extends c implements i {

    /* renamed from: t1  reason: collision with root package name */
    private int f91162t1 = 0;

    /* renamed from: u1  reason: collision with root package name */
    private long f91163u1 = 0;

    /* renamed from: v1  reason: collision with root package name */
    private long f91164v1;

    /* renamed from: w1  reason: collision with root package name */
    private int f91165w1 = 0;

    public r(g gVar, long j10) {
        super(gVar, (byte) 8);
        this.f91164v1 = j10;
    }

    private long f1(long j10) {
        return j10 + this.f91164v1;
    }

    public long A() {
        return f1(this.f91163u1);
    }

    /* access modifiers changed from: protected */
    public int K0(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int M0(byte[] bArr, int i10) {
        if (this.f91111t0 == 0) {
            return 0;
        }
        this.f91162t1 = a.a(bArr, i10);
        int i11 = i10 + 2;
        this.f91163u1 = a.e(bArr, i11);
        this.f91165w1 = a.b(bArr, i11 + 4);
        return 20;
    }

    public long a() {
        return (long) this.f91165w1;
    }

    /* access modifiers changed from: protected */
    public int a1(byte[] bArr, int i10) {
        return 0;
    }

    /* access modifiers changed from: protected */
    public int c1(byte[] bArr, int i10) {
        return 0;
    }

    public int d() {
        return this.f91162t1;
    }

    public long e0() {
        return f1(this.f91163u1);
    }

    public long o0() {
        return f1(this.f91163u1);
    }

    public String toString() {
        return new String("SmbComQueryInformationResponse[" + super.toString() + ",fileAttributes=0x" + e.c(this.f91162t1, 4) + ",lastWriteTime=" + new Date(this.f91163u1) + ",fileSize=" + this.f91165w1 + "]");
    }
}
