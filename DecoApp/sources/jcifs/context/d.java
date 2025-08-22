package jcifs.context;

import java.net.MalformedURLException;
import java.net.URLStreamHandler;
import jcifs.CIFSException;
import jcifs.smb.c0;
import jcifs.smb.i0;
import jcifs.smb.l;
import tl.a0;
import tl.c;
import tl.e0;
import tl.g;
import tl.h;
import tl.k;
import tl.o;
import tl.u;
import tl.y;

public class d implements tl.d {

    /* renamed from: a  reason: collision with root package name */
    private final tl.d f90671a;

    /* renamed from: b  reason: collision with root package name */
    private l f90672b;

    public d(tl.d dVar) {
        this.f90671a = dVar;
    }

    public tl.d a() {
        return p(this.f90671a.a());
    }

    public g b() {
        return this.f90671a.b();
    }

    public boolean c() {
        return this.f90671a.c();
    }

    public boolean close() throws CIFSException {
        return this.f90671a.close();
    }

    public h d() {
        return this.f90671a.d();
    }

    public y e(String str, int i10) throws CIFSException {
        try {
            return new i0(str, i10, this);
        } catch (MalformedURLException e10) {
            throw new CIFSException("Invalid URL " + str, e10);
        }
    }

    public tl.d f(h hVar) {
        return p(this.f90671a.f(hVar));
    }

    public o g() {
        return this.f90671a.g();
    }

    public a0 get(String str) throws CIFSException {
        try {
            return new c0(str, (tl.d) this);
        } catch (MalformedURLException e10) {
            throw new CIFSException("Invalid URL " + str, e10);
        }
    }

    public boolean h(String str, Throwable th2) {
        return this.f90671a.h(str, th2);
    }

    public k i() {
        return this.f90671a.i();
    }

    public e0 j() {
        return this.f90671a.j();
    }

    public tl.d k() {
        return p(this.f90671a.k());
    }

    public u l() {
        return this.f90671a.l();
    }

    public URLStreamHandler m() {
        if (this.f90672b == null) {
            this.f90672b = new l(this);
        }
        return this.f90672b;
    }

    public c n() {
        return this.f90671a.n();
    }

    public tl.d o() {
        return p(this.f90671a.o());
    }

    /* access modifiers changed from: protected */
    public tl.d p(tl.d dVar) {
        return dVar;
    }
}
