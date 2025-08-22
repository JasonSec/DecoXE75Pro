package jcifs.internal.smb1.com;

import jcifs.internal.smb1.b;
import jcifs.internal.smb1.c;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.g;
import ul.f;
import wl.a;

public class d extends c implements f<c> {

    /* renamed from: v1  reason: collision with root package name */
    private static final Logger f91141v1 = LoggerFactory.getLogger((Class<?>) d.class);

    /* renamed from: t1  reason: collision with root package name */
    private int f91142t1;

    /* renamed from: u1  reason: collision with root package name */
    private long f91143u1;

    public d(g gVar, int i10, long j10) {
        super(gVar, (byte) 4);
        this.f91142t1 = i10;
        this.f91143u1 = j10;
    }

    /* access modifiers changed from: protected */
    public int K0(byte[] bArr, int i10) {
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
        a.f((long) this.f91142t1, bArr, i10);
        int i11 = i10 + 2;
        if (this.D0 != null) {
            b.e(w0(), this.f91143u1, bArr, i11);
            return 6;
        }
        f91141v1.trace("SmbComClose without a digest");
        return 6;
    }

    /* renamed from: f1 */
    public final c f() {
        return (c) super.f();
    }

    /* renamed from: g1 */
    public c i0(tl.d dVar) {
        c cVar = new c(dVar.b());
        K(cVar);
        return cVar;
    }

    public String toString() {
        return new String("SmbComClose[" + super.toString() + ",fid=" + this.f91142t1 + ",lastWriteTime=" + this.f91143u1 + "]");
    }
}
