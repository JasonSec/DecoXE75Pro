package jcifs.dcerpc.ndr;

public class e extends d {

    /* renamed from: a  reason: collision with root package name */
    public int f90968a;

    public e(int i10) {
        this.f90968a = i10 & 255;
    }

    public void j(a aVar) throws NdrException {
        this.f90968a = aVar.f();
    }

    public void l(a aVar) throws NdrException {
        aVar.m(this.f90968a);
    }
}
