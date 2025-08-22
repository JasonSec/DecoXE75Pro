package wn;

import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.y;

public class e {

    /* renamed from: a  reason: collision with root package name */
    private i f98492a = new i();

    public void a(y yVar) {
        this.f98492a.a(new j2((h) yVar));
    }

    public void b(y yVar, int i10) {
        i iVar = new i(2);
        iVar.a(yVar);
        iVar.a(new t((long) i10));
        this.f98492a.a(new j2(iVar));
    }

    public void c(y yVar, h hVar) {
        i iVar = new i(2);
        iVar.a(yVar);
        iVar.a(hVar);
        this.f98492a.a(new j2(iVar));
    }

    public i d() {
        return this.f98492a;
    }
}
