package jcifs.smb;

import jcifs.CIFSException;

public class m0 extends g0 {

    /* renamed from: r  reason: collision with root package name */
    private j0 f91915r;

    m0(j0 j0Var, y0 y0Var) throws CIFSException {
        super(j0Var.t3(), y0Var, (e0) null, 0, 0, 0);
        this.f91915r = j0Var;
    }

    /* access modifiers changed from: protected */
    public synchronized e0 a() throws CIFSException {
        return this.f91915r.K0();
    }

    /* access modifiers changed from: protected */
    public synchronized y0 c() throws CIFSException {
        return this.f91915r.i3();
    }

    public void close() {
    }

    /* access modifiers changed from: protected */
    public j0 h() {
        return this.f91915r;
    }

    public boolean isOpen() {
        return this.f91915r.isOpen();
    }
}
