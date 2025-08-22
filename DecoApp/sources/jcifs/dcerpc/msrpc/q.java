package jcifs.dcerpc.msrpc;

import java.io.IOException;
import jcifs.dcerpc.e;
import jcifs.dcerpc.k;
import jcifs.smb.SmbException;

public class q extends k.a implements AutoCloseable {

    /* renamed from: c  reason: collision with root package name */
    private final e f90731c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f90732d;

    public q(e eVar, r rVar, int i10, int i11) throws IOException {
        this.f90731c = eVar;
        m mVar = new m(rVar, i10, i11, this);
        eVar.D(mVar);
        if (mVar.f90886g == 0) {
            this.f90732d = true;
            return;
        }
        throw new SmbException(mVar.f90886g, false);
    }

    public synchronized void close() throws IOException {
        if (this.f90732d) {
            this.f90732d = false;
            j jVar = new j(this);
            this.f90731c.D(jVar);
            if (jVar.f90866g != 0) {
                throw new SmbException(jVar.f90866g, false);
            }
        }
    }
}
