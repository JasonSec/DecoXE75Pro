package jcifs.smb;

import java.net.MalformedURLException;
import jcifs.internal.smb1.com.k;
import jcifs.internal.smb1.com.l;
import tl.d;
import tl.x;
import tl.y;

public class i0 extends c0 implements y {

    /* renamed from: s  reason: collision with root package name */
    private final int f91876s;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public i0(String str, int i10, d dVar) throws MalformedURLException {
        this(str, i10, (i10 & 2048) != 0, dVar);
    }

    public i0(String str, int i10, boolean z10, d dVar) throws MalformedURLException {
        super(str, dVar);
        this.f91876s = i10;
        J2(z10);
        if (D2().o()) {
            this.f91787k.B(16);
            return;
        }
        throw new MalformedURLException("Named pipes are only valid on IPC$");
    }

    /* access modifiers changed from: protected */
    public void g(k kVar, l lVar) {
        kVar.k1(22);
        lVar.u1(true);
    }

    public int getType() throws SmbException {
        return 16;
    }

    public int p() {
        return this.f91876s;
    }

    public x q1() {
        return new j0(this);
    }
}
