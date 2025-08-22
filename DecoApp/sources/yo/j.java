package yo;

import org.bouncycastle.asn1.c0;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;
import org.bouncycastle.pqc.crypto.rainbow.util.c;

public class j extends w {

    /* renamed from: a  reason: collision with root package name */
    private t f104544a;

    /* renamed from: b  reason: collision with root package name */
    private y f104545b;

    /* renamed from: c  reason: collision with root package name */
    private t f104546c;

    /* renamed from: d  reason: collision with root package name */
    private byte[][] f104547d;

    /* renamed from: e  reason: collision with root package name */
    private byte[][] f104548e;

    /* renamed from: f  reason: collision with root package name */
    private byte[] f104549f;

    public j(int i10, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.f104544a = new t(0);
        this.f104546c = new t((long) i10);
        this.f104547d = c.c(sArr);
        this.f104548e = c.c(sArr2);
        this.f104549f = c.a(sArr3);
    }

    private j(f0 f0Var) {
        if (f0Var.c0(0) instanceof t) {
            this.f104544a = t.Z(f0Var.c0(0));
        } else {
            this.f104545b = y.e0(f0Var.c0(0));
        }
        this.f104546c = t.Z(f0Var.c0(1));
        f0 a02 = f0.a0(f0Var.c0(2));
        this.f104547d = new byte[a02.size()][];
        for (int i10 = 0; i10 < a02.size(); i10++) {
            this.f104547d[i10] = z.Z(a02.c0(i10)).b0();
        }
        f0 f0Var2 = (f0) f0Var.c0(3);
        this.f104548e = new byte[f0Var2.size()][];
        for (int i11 = 0; i11 < f0Var2.size(); i11++) {
            this.f104548e[i11] = z.Z(f0Var2.c0(i11)).b0();
        }
        this.f104549f = z.Z(((f0) f0Var.c0(4)).c0(0)).b0();
    }

    public static j S(Object obj) {
        if (obj instanceof j) {
            return (j) obj;
        }
        if (obj != null) {
            return new j(f0.a0(obj));
        }
        return null;
    }

    public short[][] J() {
        return c.d(this.f104547d);
    }

    public short[] K() {
        return c.b(this.f104549f);
    }

    public short[][] L() {
        return c.d(this.f104548e);
    }

    public int Q() {
        return this.f104546c.i0();
    }

    public t T() {
        return this.f104544a;
    }

    public c0 o() {
        i iVar = new i();
        h hVar = this.f104544a;
        if (hVar == null) {
            hVar = this.f104545b;
        }
        iVar.a(hVar);
        iVar.a(this.f104546c);
        i iVar2 = new i();
        for (byte[] f2Var : this.f104547d) {
            iVar2.a(new f2(f2Var));
        }
        iVar.a(new j2(iVar2));
        i iVar3 = new i();
        for (byte[] f2Var2 : this.f104548e) {
            iVar3.a(new f2(f2Var2));
        }
        iVar.a(new j2(iVar3));
        i iVar4 = new i();
        iVar4.a(new f2(this.f104549f));
        iVar.a(new j2(iVar4));
        return new j2(iVar);
    }
}
