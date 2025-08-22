package jcifs.dcerpc;

import jcifs.dcerpc.ndr.NdrException;
import jcifs.dcerpc.ndr.a;
import jcifs.dcerpc.ndr.d;

public abstract class f extends d implements c {

    /* renamed from: a  reason: collision with root package name */
    protected int f90702a = -1;

    /* renamed from: b  reason: collision with root package name */
    protected int f90703b = 0;

    /* renamed from: c  reason: collision with root package name */
    protected int f90704c = 0;

    /* renamed from: d  reason: collision with root package name */
    protected int f90705d = 0;

    /* renamed from: e  reason: collision with root package name */
    protected int f90706e = 0;

    /* renamed from: f  reason: collision with root package name */
    protected int f90707f = 0;

    public boolean A(int i10) {
        return (this.f90703b & i10) == i10;
    }

    public void B(int i10) {
        this.f90703b = i10 | this.f90703b;
    }

    public void C(int i10) {
        this.f90703b = (~i10) & this.f90703b;
    }

    public void j(a aVar) throws NdrException {
        m(aVar);
        int i10 = this.f90702a;
        if (i10 == 12 || i10 == 2 || i10 == 3 || i10 == 13) {
            if (i10 == 2 || i10 == 3) {
                this.f90706e = aVar.e();
                aVar.f();
                aVar.f();
            }
            int i11 = this.f90702a;
            if (i11 == 3 || i11 == 13) {
                this.f90707f = aVar.e();
            } else {
                q(aVar);
            }
        } else {
            throw new NdrException("Unexpected ptype: " + this.f90702a);
        }
    }

    public void l(a aVar) throws NdrException {
        int s10 = aVar.s();
        aVar.a(16);
        int i10 = 0;
        if (this.f90702a == 0) {
            int s11 = aVar.s();
            aVar.k(0);
            aVar.m(0);
            aVar.m(y());
            i10 = s11;
        }
        x(aVar);
        this.f90704c = aVar.s() - s10;
        if (this.f90702a == 0) {
            aVar.x(i10);
            int i11 = this.f90704c - i10;
            this.f90706e = i11;
            aVar.k(i11);
        }
        aVar.x(s10);
        r(aVar);
        aVar.x(s10 + this.f90704c);
    }

    /* access modifiers changed from: package-private */
    public void m(a aVar) throws NdrException {
        if (aVar.g() == 5 && aVar.g() == 0) {
            this.f90702a = aVar.g();
            this.f90703b = aVar.g();
            if (aVar.e() == 16) {
                this.f90704c = aVar.f();
                if (aVar.f() == 0) {
                    this.f90705d = aVar.e();
                    return;
                }
                throw new NdrException("DCERPC authentication not supported");
            }
            throw new NdrException("Data representation not supported");
        }
        throw new NdrException("DCERPC version not supported");
    }

    public abstract void q(a aVar) throws NdrException;

    /* access modifiers changed from: package-private */
    public void r(a aVar) {
        aVar.n(5);
        aVar.n(0);
        aVar.n(this.f90702a);
        aVar.n(this.f90703b);
        aVar.k(16);
        aVar.m(this.f90704c);
        aVar.m(0);
        aVar.k(this.f90705d);
    }

    public abstract void x(a aVar) throws NdrException;

    public abstract int y();

    public DcerpcException z() {
        if (this.f90707f != 0) {
            return new DcerpcException(this.f90707f);
        }
        return null;
    }
}
