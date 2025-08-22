package jcifs.smb;

import jcifs.CIFSException;
import jcifs.internal.smb1.com.h;
import jcifs.internal.smb1.trans2.a;
import jcifs.internal.smb1.trans2.b;
import jcifs.internal.smb1.trans2.c;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import tl.a0;
import tl.b0;
import tl.s;

class e extends g {

    /* renamed from: l  reason: collision with root package name */
    private static final Logger f91803l = LoggerFactory.getLogger((Class<?>) e.class);

    /* renamed from: j  reason: collision with root package name */
    private c f91804j;

    /* renamed from: k  reason: collision with root package name */
    private b f91805k;

    public e(y0 y0Var, a0 a0Var, String str, s sVar, int i10) throws CIFSException {
        super(y0Var, a0Var, str, sVar, i10);
    }

    /* access modifiers changed from: protected */
    public void e() throws CIFSException {
        try {
            y0 q10 = q();
            if (this.f91805k != null) {
                q10.h(new h(q10.b(), this.f91805k.A1()), new jcifs.internal.smb1.com.c(q10.b()), new RequestParam[0]);
            }
        } catch (SmbException e10) {
            f91803l.debug("SmbComFindClose2 failed", (Throwable) e10);
        }
    }

    /* access modifiers changed from: protected */
    public boolean g() throws CIFSException {
        this.f91804j.m1(this.f91805k.z1(), this.f91805k.y1());
        this.f91805k.reset();
        try {
            q().h(this.f91804j, this.f91805k, new RequestParam[0]);
            return this.f91805k.i1() != -2147483642;
        } catch (SmbException e10) {
            if (e10.getNtStatus() == -2147483642) {
                f91803l.debug("No more entries", (Throwable) e10);
                return false;
            }
            throw e10;
        }
    }

    /* access modifiers changed from: protected */
    public j[] l() {
        return this.f91805k.h1();
    }

    /* access modifiers changed from: protected */
    public boolean x() {
        return this.f91805k.B1();
    }

    /* access modifiers changed from: protected */
    public final j z() throws CIFSException {
        b0 D2 = j().D2();
        String p10 = D2.p();
        String path = D2.l().getPath();
        if (path.lastIndexOf(47) != path.length() - 1) {
            throw new SmbException(D2.l() + " directory must end with '/'");
        } else if (p10.lastIndexOf(92) == p10.length() - 1) {
            y0 q10 = q();
            this.f91805k = new b(q10.b());
            try {
                q10.h(new a(q10.b(), p10, r(), m(), q10.b().Y(), q10.b().v0()), this.f91805k, new RequestParam[0]);
                this.f91804j = new c(q10.b(), this.f91805k.A1(), this.f91805k.z1(), this.f91805k.y1(), q10.b().Y(), q10.b().v0());
                this.f91805k.u1((byte) 2);
                j a10 = a(false);
                if (a10 == null) {
                    c();
                }
                return a10;
            } catch (SmbException e10) {
                b bVar = this.f91805k;
                if (bVar == null || !bVar.u0() || e10.getNtStatus() != -1073741809) {
                    throw e10;
                }
                c();
                return null;
            }
        } else {
            throw new SmbException(p10 + " UNC must end with '\\'");
        }
    }
}
