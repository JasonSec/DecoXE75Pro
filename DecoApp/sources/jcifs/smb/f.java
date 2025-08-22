package jcifs.smb;

import jcifs.CIFSException;
import jcifs.internal.smb2.create.c;
import jcifs.internal.smb2.create.e;
import jcifs.internal.smb2.info.a;
import jcifs.internal.smb2.info.b;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.a0;
import tl.s;

public class f extends g {

    /* renamed from: l  reason: collision with root package name */
    private static final Logger f91826l = LoggerFactory.getLogger((Class<?>) f.class);

    /* renamed from: j  reason: collision with root package name */
    private byte[] f91827j;

    /* renamed from: k  reason: collision with root package name */
    private b f91828k;

    public f(y0 y0Var, a0 a0Var, String str, s sVar, int i10) throws CIFSException {
        super(y0Var, a0Var, str, sVar, i10);
    }

    /* access modifiers changed from: protected */
    public void e() throws CIFSException {
        try {
            y0 q10 = q();
            if (this.f91827j != null && q10.isConnected()) {
                q10.V2(new c(q10.b(), this.f91827j), new RequestParam[0]);
            }
        } finally {
            this.f91827j = null;
        }
    }

    /* access modifiers changed from: protected */
    public boolean g() throws CIFSException {
        j[] j12 = this.f91828k.j1();
        y0 q10 = q();
        a aVar = new a(q10.b(), this.f91827j);
        aVar.o1(r());
        aVar.m1(j12[j12.length - 1].T());
        aVar.p1((byte) 4);
        try {
            b bVar = (b) q10.V2(aVar, new RequestParam[0]);
            if (bVar.N0() == -2147483642) {
                return false;
            }
            this.f91828k = bVar;
            return true;
        } catch (SmbException e10) {
            if (e10.getNtStatus() == -2147483642) {
                f91826l.debug("End of listing", (Throwable) e10);
                return false;
            }
            throw e10;
        }
    }

    /* access modifiers changed from: protected */
    public j[] l() {
        j[] j12 = this.f91828k.j1();
        return j12 == null ? new j[0] : j12;
    }

    /* access modifiers changed from: protected */
    public boolean x() {
        return false;
    }

    /* access modifiers changed from: protected */
    public j z() throws CIFSException {
        y0 q10 = q();
        e eVar = new e(q10.b(), j().D2().p());
        eVar.n1(1);
        a aVar = new a(q10.b());
        aVar.o1(r());
        eVar.w0(aVar);
        try {
            this.f91827j = ((jcifs.internal.smb2.create.f) q10.V2(eVar, new RequestParam[0])).q1();
            this.f91828k = (b) aVar.f();
            j a10 = a(false);
            if (a10 == null) {
                c();
            }
            return a10;
        } catch (SmbException e10) {
            jcifs.internal.smb2.create.f fVar = (jcifs.internal.smb2.create.f) eVar.f();
            if (fVar != null && fVar.u0() && fVar.N0() == 0) {
                try {
                    q10.V2(new c(q10.b(), fVar.q1()), new RequestParam[0]);
                } catch (SmbException e11) {
                    e10.addSuppressed(e11);
                }
            }
            b bVar = (b) aVar.f();
            if (bVar == null || !bVar.u0() || bVar.N0() != -1073741809) {
                throw e10;
            }
            c();
            return null;
        }
    }
}
