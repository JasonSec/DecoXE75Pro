package jcifs.internal.smb2;

import jcifs.internal.SMBProtocolDecodingException;
import tl.g;
import ul.c;

public abstract class d extends b implements ul.d {

    /* renamed from: h1  reason: collision with root package name */
    private boolean f91357h1;

    /* renamed from: i1  reason: collision with root package name */
    private boolean f91358i1;

    /* renamed from: j1  reason: collision with root package name */
    private Long f91359j1;

    /* renamed from: k1  reason: collision with root package name */
    private boolean f91360k1;

    /* renamed from: l1  reason: collision with root package name */
    private Exception f91361l1;

    /* renamed from: m1  reason: collision with root package name */
    private boolean f91362m1;

    public d(g gVar) {
        super(gVar);
    }

    public d(g gVar, int i10) {
        super(gVar, i10);
    }

    public final void B() {
        if (!p0() || N0() != 259) {
            this.f91357h1 = true;
            synchronized (this) {
                notifyAll();
            }
            return;
        }
        synchronized (this) {
            notifyAll();
        }
    }

    public final boolean C() {
        return this.f91360k1;
    }

    public boolean F(byte[] bArr, int i10, int i11) {
        i D0 = c();
        if (D0 == null || p0() || (!A0().P() && getErrorCode() != 0)) {
            return true;
        }
        boolean a10 = D0.a(bArr, i10, i11, 0, this);
        this.f91360k1 = a10;
        return !a10;
    }

    public final boolean L() {
        return this.f91358i1;
    }

    /* access modifiers changed from: protected */
    public void P0(byte[] bArr, int i10, int i11) throws SMBProtocolDecodingException {
        if (G()) {
            byte[] bArr2 = new byte[i11];
            System.arraycopy(bArr, i10, bArr2, 0, i11);
            R(bArr2);
        }
        if (F(bArr, i10, i11)) {
            h1(false);
            B();
            return;
        }
        throw new SMBProtocolDecodingException("Signature verification failed for " + getClass().getName());
    }

    public int X() {
        return B0();
    }

    public final void e() {
        this.f91358i1 = true;
        synchronized (this) {
            notifyAll();
        }
    }

    public boolean f1() {
        return this.f91362m1;
    }

    public Exception g() {
        return this.f91361l1;
    }

    public boolean g1() {
        return (G0() & 8) != 0;
    }

    public final int getErrorCode() {
        return N0();
    }

    public void h1(boolean z10) {
        this.f91362m1 = z10;
    }

    public final void j0() {
        this.f91357h1 = false;
    }

    public ul.d k() {
        return (ul.d) J0();
    }

    public void k0(Long l10) {
        this.f91359j1 = l10;
    }

    public void n0(c cVar) {
        ul.d k10 = k();
        if (k10 != null) {
            k10.n0(cVar);
        }
    }

    public Long o() {
        return this.f91359j1;
    }

    public final void r(Exception exc) {
        this.f91358i1 = true;
        this.f91361l1 = exc;
        this.f91357h1 = true;
        synchronized (this) {
            notifyAll();
        }
    }

    public void reset() {
        super.reset();
        this.f91357h1 = false;
    }

    public final boolean u0() {
        return this.f91357h1;
    }
}
