package jcifs.dcerpc.ndr;

public class f extends d {

    /* renamed from: a  reason: collision with root package name */
    public int f90969a;

    public f(int i10) {
        this.f90969a = i10 & 255;
    }

    public void j(a aVar) throws NdrException {
        this.f90969a = aVar.g();
    }

    public void l(a aVar) throws NdrException {
        aVar.n(this.f90969a);
    }
}
