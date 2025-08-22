package org.bouncycastle.asn1.x509;

import java.io.IOException;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Set;
import java.util.Vector;
import org.bouncycastle.asn1.ASN1ParsingException;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.f2;
import org.bouncycastle.asn1.h;
import org.bouncycastle.asn1.i;
import org.bouncycastle.asn1.j;
import org.bouncycastle.asn1.j2;
import org.bouncycastle.asn1.y;
import org.bouncycastle.asn1.z;

public class a0 {

    /* renamed from: c  reason: collision with root package name */
    private static final Set f97212c;

    /* renamed from: a  reason: collision with root package name */
    private Hashtable f97213a = new Hashtable();

    /* renamed from: b  reason: collision with root package name */
    private Vector f97214b = new Vector();

    static {
        HashSet hashSet = new HashSet();
        hashSet.add(y.f97630h);
        hashSet.add(y.f97631i);
        hashSet.add(y.f97626d);
        hashSet.add(y.f97639q);
        f97212c = Collections.unmodifiableSet(hashSet);
    }

    public void a(y yVar, boolean z10, h hVar) throws IOException {
        b(yVar, z10, hVar.o().G(j.f96487a));
    }

    public void b(y yVar, boolean z10, byte[] bArr) {
        if (!this.f97213a.containsKey(yVar)) {
            this.f97214b.addElement(yVar);
            this.f97213a.put(yVar, new y(yVar, z10, (z) new f2(bArr)));
        } else if (f97212c.contains(yVar)) {
            f0 a02 = f0.a0(z.Z(((y) this.f97213a.get(yVar)).Q()).b0());
            f0 a03 = f0.a0(bArr);
            i iVar = new i(a02.size() + a03.size());
            Enumeration d02 = a02.d0();
            while (d02.hasMoreElements()) {
                iVar.a((h) d02.nextElement());
            }
            Enumeration d03 = a03.d0();
            while (d03.hasMoreElements()) {
                iVar.a((h) d03.nextElement());
            }
            try {
                this.f97213a.put(yVar, new y(yVar, z10, new j2(iVar).getEncoded()));
            } catch (IOException e10) {
                throw new ASN1ParsingException(e10.getMessage(), e10);
            }
        } else {
            throw new IllegalArgumentException("extension " + yVar + " already added");
        }
    }

    public void c(y yVar) {
        if (!this.f97213a.containsKey(yVar.L())) {
            this.f97214b.addElement(yVar.L());
            this.f97213a.put(yVar.L(), yVar);
            return;
        }
        throw new IllegalArgumentException("extension " + yVar.L() + " already added");
    }

    public void d(z zVar) {
        y[] S = zVar.S();
        for (int i10 = 0; i10 != S.length; i10++) {
            y yVar = S[i10];
            y L = zVar.L(yVar);
            b(y.e0(yVar), L.V(), L.Q().b0());
        }
    }

    public z e() {
        y[] yVarArr = new y[this.f97214b.size()];
        for (int i10 = 0; i10 != this.f97214b.size(); i10++) {
            yVarArr[i10] = (y) this.f97213a.get(this.f97214b.elementAt(i10));
        }
        return new z(yVarArr);
    }

    public y f(y yVar) {
        return (y) this.f97213a.get(yVar);
    }

    public boolean g(y yVar) {
        return this.f97213a.containsKey(yVar);
    }

    public boolean h() {
        return this.f97214b.isEmpty();
    }

    public void i(y yVar) {
        if (this.f97213a.containsKey(yVar)) {
            this.f97214b.removeElement(yVar);
            this.f97213a.remove(yVar);
            return;
        }
        throw new IllegalArgumentException("extension " + yVar + " not present");
    }

    public void j(y yVar, boolean z10, h hVar) throws IOException {
        k(yVar, z10, hVar.o().G(j.f96487a));
    }

    public void k(y yVar, boolean z10, byte[] bArr) {
        l(new y(yVar, z10, bArr));
    }

    public void l(y yVar) {
        if (this.f97213a.containsKey(yVar.L())) {
            this.f97213a.put(yVar.L(), yVar);
            return;
        }
        throw new IllegalArgumentException("extension " + yVar.L() + " not present");
    }

    public void m() {
        this.f97213a = new Hashtable();
        this.f97214b = new Vector();
    }
}
