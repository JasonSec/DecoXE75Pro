package vl;

import java.util.Date;
import jcifs.internal.SMBProtocolDecodingException;
import jcifs.util.e;
import wl.a;

public class b implements a {

    /* renamed from: j0  reason: collision with root package name */
    private long f98378j0;

    /* renamed from: k0  reason: collision with root package name */
    private long f98379k0;

    /* renamed from: l0  reason: collision with root package name */
    private long f98380l0;

    /* renamed from: m0  reason: collision with root package name */
    private long f98381m0;

    /* renamed from: n0  reason: collision with root package name */
    private int f98382n0;

    public b() {
    }

    public b(long j10, long j11, long j12, long j13, int i10) {
        this.f98378j0 = j10;
        this.f98379k0 = j11;
        this.f98380l0 = j12;
        this.f98381m0 = j13;
        this.f98382n0 = i10;
    }

    public long A() {
        return this.f98379k0;
    }

    public long a() {
        return 0;
    }

    public int d() {
        return this.f98382n0;
    }

    public byte e() {
        return 4;
    }

    public long e0() {
        return this.f98378j0;
    }

    public int f(byte[] bArr, int i10, int i11) throws SMBProtocolDecodingException {
        this.f98378j0 = a.d(bArr, i10);
        int i12 = i10 + 8;
        this.f98379k0 = a.d(bArr, i12);
        int i13 = i12 + 8;
        this.f98380l0 = a.d(bArr, i13);
        int i14 = i13 + 8;
        this.f98381m0 = a.d(bArr, i14);
        int i15 = i14 + 8;
        this.f98382n0 = a.b(bArr, i15);
        return (i15 + 4) - i10;
    }

    public long o0() {
        return this.f98380l0;
    }

    public int p(byte[] bArr, int i10) {
        a.i(this.f98378j0, bArr, i10);
        int i11 = i10 + 8;
        a.i(this.f98379k0, bArr, i11);
        int i12 = i11 + 8;
        a.i(this.f98380l0, bArr, i12);
        int i13 = i12 + 8;
        a.i(this.f98381m0, bArr, i13);
        int i14 = i13 + 8;
        a.g((long) this.f98382n0, bArr, i14);
        return ((i14 + 4) + 4) - i10;
    }

    public int size() {
        return 40;
    }

    public String toString() {
        return new String("SmbQueryFileBasicInfo[createTime=" + new Date(this.f98378j0) + ",lastAccessTime=" + new Date(this.f98379k0) + ",lastWriteTime=" + new Date(this.f98380l0) + ",changeTime=" + new Date(this.f98381m0) + ",attributes=0x" + e.c(this.f98382n0, 4) + "]");
    }
}
