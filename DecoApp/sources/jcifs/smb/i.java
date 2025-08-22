package jcifs.smb;

public class i implements d0 {

    /* renamed from: a  reason: collision with root package name */
    protected String f91874a;

    /* renamed from: b  reason: collision with root package name */
    protected int f91875b;

    public i(String str, int i10) {
        this.f91874a = str;
        this.f91875b = i10;
    }

    public boolean a(c0 c0Var) throws SmbException {
        return (c0Var.d() & this.f91875b) != 0;
    }
}
