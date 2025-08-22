package jcifs.dcerpc.msrpc;

import java.io.IOException;
import jcifs.dcerpc.e;
import jcifs.dcerpc.k;
import jcifs.smb.SmbException;

public class r extends k.a implements AutoCloseable {

    /* renamed from: c  reason: collision with root package name */
    private final e f90733c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f90734d;

    public r(e eVar, s sVar, int i10, k.b bVar) throws IOException {
        this.f90733c = eVar;
        n nVar = new n(sVar, i10, bVar, this);
        eVar.D(nVar);
        if (nVar.f90891g == 0) {
            this.f90734d = true;
            return;
        }
        throw new SmbException(nVar.f90891g, false);
    }

    public synchronized void close() throws IOException {
        if (this.f90734d) {
            this.f90734d = false;
            j jVar = new j(this);
            this.f90733c.D(jVar);
            if (jVar.f90866g != 0) {
                throw new SmbException(jVar.f90866g, false);
            }
        }
    }
}
