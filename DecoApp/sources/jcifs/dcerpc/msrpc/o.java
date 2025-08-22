package jcifs.dcerpc.msrpc;

import jcifs.dcerpc.msrpc.w;
import jcifs.internal.smb1.net.e;
import jcifs.smb.j;

public class o extends w.d {

    class a extends e {
        a(w.g gVar) {
            this.f91188j0 = gVar.f90926a;
            this.f91189k0 = gVar.f90927b;
            this.f91190l0 = gVar.f90928c;
        }
    }

    public o(String str) {
        super("\\\\" + str, 1, new w.j(), -1, 0, 0);
        this.f90702a = 0;
        this.f90703b = 3;
    }

    public j[] D() {
        w.j jVar = (w.j) this.f90916j;
        a[] aVarArr = new a[jVar.f90941a];
        for (int i10 = 0; i10 < jVar.f90941a; i10++) {
            aVarArr[i10] = new a(jVar.f90942b[i10]);
        }
        return aVarArr;
    }
}
