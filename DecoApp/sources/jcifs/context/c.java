package jcifs.context;

import jcifs.smb.NtlmPasswordAuthenticator;
import jcifs.smb.SmbAuthException;
import jcifs.smb.b;
import jcifs.smb.o0;
import jcifs.smb.r;
import tl.d;
import tl.h;

public final class c extends d implements d {

    /* renamed from: c  reason: collision with root package name */
    private h f90670c;

    public c(a aVar, h hVar) {
        super(aVar);
        this.f90670c = hVar;
    }

    public h d() {
        return this.f90670c;
    }

    public boolean h(String str, Throwable th2) {
        b renew;
        h d10 = d();
        if (!(d10 instanceof o0) || (renew = ((o0) d10).renew()) == null) {
            r a10 = r.a();
            if (a10 == null) {
                return false;
            }
            NtlmPasswordAuthenticator f10 = r.f(a10, str, th2 instanceof SmbAuthException ? (SmbAuthException) th2 : null);
            if (f10 == null) {
                return false;
            }
            this.f90670c = f10;
            return true;
        }
        this.f90670c = renew;
        return true;
    }
}
