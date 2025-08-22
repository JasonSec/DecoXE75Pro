package jcifs.dcerpc.ndr;

public class b extends d {

    /* renamed from: a  reason: collision with root package name */
    public long f90966a;

    public b(long j10) {
        this.f90966a = j10;
    }

    public void j(a aVar) throws NdrException {
        this.f90966a = aVar.d();
    }

    public void l(a aVar) throws NdrException {
        aVar.j(this.f90966a);
    }
}
