package jcifs.dcerpc.msrpc;

import jcifs.dcerpc.msrpc.u;
import jcifs.internal.smb1.net.e;
import jcifs.smb.j;

public class c extends u.k {
    public c(String str) {
        super(str, 200, 65535, new u.e(), new jcifs.dcerpc.ndr.c(0));
        u.e eVar = this.f90840k;
        eVar.f90822a = this.f90838i;
        eVar.f90823b = new u.b();
        this.f90702a = 0;
        this.f90703b = 3;
    }

    public j[] D() {
        u.b bVar = (u.b) this.f90840k.f90823b;
        e[] eVarArr = new e[bVar.f90816a];
        for (int i10 = 0; i10 < bVar.f90816a; i10++) {
            eVarArr[i10] = new e(bVar.f90817b[i10].f90825a, 0, (String) null);
        }
        return eVarArr;
    }
}
