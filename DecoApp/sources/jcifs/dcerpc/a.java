package jcifs.dcerpc;

import jcifs.dcerpc.ndr.NdrException;
import jcifs.util.e;

public class a extends f {

    /* renamed from: j  reason: collision with root package name */
    private static final String[] f90675j = {"0", "DCERPC_BIND_ERR_ABSTRACT_SYNTAX_NOT_SUPPORTED", "DCERPC_BIND_ERR_PROPOSED_TRANSFER_SYNTAXES_NOT_SUPPORTED", "DCERPC_BIND_ERR_LOCAL_LIMIT_EXCEEDED"};

    /* renamed from: g  reason: collision with root package name */
    private b f90676g;

    /* renamed from: h  reason: collision with root package name */
    private int f90677h;

    /* renamed from: i  reason: collision with root package name */
    private int f90678i;

    public a() {
    }

    a(b bVar, e eVar) {
        this.f90676g = bVar;
        this.f90677h = eVar.r();
        this.f90678i = eVar.q();
        this.f90702a = 11;
        this.f90703b = 3;
    }

    private static String D(int i10) {
        if (i10 < 4) {
            return f90675j[i10];
        }
        return "0x" + e.c(i10, 4);
    }

    public void q(jcifs.dcerpc.ndr.a aVar) throws NdrException {
        aVar.f();
        aVar.f();
        aVar.e();
        aVar.a(aVar.f());
        aVar.b(4);
        aVar.g();
        aVar.b(4);
        this.f90707f = aVar.f();
        aVar.f();
        aVar.a(20);
    }

    public void x(jcifs.dcerpc.ndr.a aVar) throws NdrException {
        aVar.m(this.f90677h);
        aVar.m(this.f90678i);
        aVar.k(0);
        aVar.n(1);
        aVar.n(0);
        aVar.m(0);
        aVar.m(0);
        aVar.n(1);
        aVar.n(0);
        this.f90676g.i().l(aVar);
        aVar.m(this.f90676g.c());
        aVar.m(this.f90676g.d());
        c.O0.l(aVar);
        aVar.k(2);
    }

    public int y() {
        return 0;
    }

    public DcerpcException z() {
        if (this.f90707f != 0) {
            return new DcerpcException(D(this.f90707f));
        }
        return null;
    }
}
