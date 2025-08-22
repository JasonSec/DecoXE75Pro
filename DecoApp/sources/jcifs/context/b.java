package jcifs.context;

import java.net.MalformedURLException;
import java.net.URLStreamHandler;
import jcifs.CIFSException;
import jcifs.netbios.e;
import jcifs.smb.NtlmPasswordAuthenticator;
import jcifs.smb.a;
import jcifs.smb.c;
import jcifs.smb.c0;
import jcifs.smb.i0;
import jcifs.smb.l;
import jcifs.smb.v;
import jcifs.smb.v0;
import tl.a0;
import tl.d;
import tl.e0;
import tl.g;
import tl.h;
import tl.k;
import tl.o;
import tl.u;
import tl.y;

public class b extends a {

    /* renamed from: c  reason: collision with root package name */
    private final g f90662c;

    /* renamed from: d  reason: collision with root package name */
    private final k f90663d = new c(this);

    /* renamed from: e  reason: collision with root package name */
    private final u f90664e = new v(this);

    /* renamed from: f  reason: collision with root package name */
    private final l f90665f = new l(this);

    /* renamed from: g  reason: collision with root package name */
    private final o f90666g = new e(this);

    /* renamed from: h  reason: collision with root package name */
    private final tl.c f90667h;

    /* renamed from: i  reason: collision with root package name */
    private final e0 f90668i;

    /* renamed from: j  reason: collision with root package name */
    private final jcifs.smb.b f90669j;

    public b(g gVar) {
        this.f90662c = gVar;
        this.f90667h = new a(gVar);
        this.f90668i = new v0();
        this.f90669j = new NtlmPasswordAuthenticator();
    }

    public g b() {
        return this.f90662c;
    }

    public boolean close() throws CIFSException {
        return super.close() | this.f90668i.close();
    }

    public y e(String str, int i10) throws CIFSException {
        try {
            return new i0(str, i10, this);
        } catch (MalformedURLException e10) {
            throw new CIFSException("Invalid URL " + str, e10);
        }
    }

    public o g() {
        return this.f90666g;
    }

    public a0 get(String str) throws CIFSException {
        try {
            return new c0(str, (d) this);
        } catch (MalformedURLException e10) {
            throw new CIFSException("Invalid URL " + str, e10);
        }
    }

    public k i() {
        return this.f90663d;
    }

    public e0 j() {
        return this.f90668i;
    }

    public u l() {
        return this.f90664e;
    }

    public URLStreamHandler m() {
        return this.f90665f;
    }

    public tl.c n() {
        return this.f90667h;
    }

    /* access modifiers changed from: protected */
    public h p() {
        return this.f90669j;
    }
}
