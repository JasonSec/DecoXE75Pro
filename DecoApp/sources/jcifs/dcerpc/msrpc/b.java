package jcifs.dcerpc.msrpc;

import jcifs.dcerpc.k;
import jcifs.dcerpc.msrpc.t;
import jcifs.smb.u;

class b extends t.k {
    b(u[] uVarArr) {
        this.f90794a = uVarArr.length;
        this.f90795b = new t.l[uVarArr.length];
        for (int i10 = 0; i10 < uVarArr.length; i10++) {
            this.f90795b[i10] = new t.l();
            this.f90795b[i10].f90796a = uVarArr[i10];
        }
    }

    b(tl.t[] tVarArr) {
        this.f90794a = tVarArr.length;
        this.f90795b = new t.l[tVarArr.length];
        for (int i10 = 0; i10 < tVarArr.length; i10++) {
            this.f90795b[i10] = new t.l();
            this.f90795b[i10].f90796a = (k.b) tVarArr[i10].unwrap(k.b.class);
        }
    }
}
